"""Generate compilable Java declarations from the project's PlantUML class diagram."""
from pathlib import Path
import re
import sys

model = Path("uml/classes-login.puml").read_text(encoding="utf-8")
output = Path(sys.argv[1])
packages = {"UI Layer": "ui", "Business Logic Layer": "business", "Persistence Layer": "persistence"}
classes = re.findall(r'(?m)^  (abstract class|class) (\w+)( <<record>>)? \{\n(.*?)^  }', model, re.S)
layers = {}
for layer, body in re.findall(r'(?m)^package "([^"]+)" \{\n(.*?)^}', model, re.S):
    for name in re.findall(r'(?m)^  (?:abstract )?class (\w+)', body):
        layers[name] = packages[layer]
parents = dict(re.findall(r'(?m)^(\w+) --\|> (\w+)$', model))
imports = {
    "Stage": "javafx.stage.Stage",
    **{t: f"javafx.scene.control.{t}" for t in ("Label", "PasswordField", "TextField")},
    "Optional": "java.util.Optional",
    "Path": "java.nio.file.Path",
    "Connection": "java.sql.Connection",
    **{name: f"polyborrow.{layer}.{name}" for name, layer in layers.items()},
}
assert len(classes) == len(layers) == 9
for kind, name, record, body in classes:
    lines = []
    members = []
    for line in body.strip().splitlines():
        match = re.fullmatch(r'([+~-])(?:\{(static|abstract)\})?\s*(\w+)\(([^()]*)\)(?:: (.+))?', line.strip())
        if not match:
            field = re.fullmatch(r'([+~-])(\{static\})? (\w+): (.+)', line.strip())
            if not field:
                raise ValueError(f"{name}: {line}")
            vis, static, field_name, typ = field.groups()
            lines.append(f"    {'private ' if vis=='-' else 'public ' if vis=='+' else ''}{'static ' if static else ''}{typ} {field_name};")
            continue
        vis, modifier, method, params, returns = match.groups()
        if record:
            assert returns and not params
            members.append(f"{returns} {method}")
            continue
        args = ", ".join(f"{typ} {key}" for key, typ in
                         (param.split(": ",1) for param in params.split(", ") if param))
        prefix = {"-": "private ", "+": "public ", "~": ""}[vis]
        signature = prefix + (modifier + " " if modifier else "") + (returns + " " if returns else "") + f"{method}({args})"
        lines.append(f"    {signature}" + (";" if modifier == "abstract" else " { throw new UnsupportedOperationException(); }"))
    parent = parents.get(name)
    declaration = f"public {kind} {name}" + (f" extends {parent}" if parent else "")
    if record:
        declaration = f"public record {name}({', '.join(members)})"
    source = "\n".join([declaration + " {", *lines, "}"])
    package = f"polyborrow.{layers[name]}"
    used = set(re.findall(r'\b[A-Z]\w*\b', source))
    header = "\n".join(f"import {url};" for key,url in sorted(imports.items())
                       if key in used and url.rsplit(".",1)[0] != package)
    target=output / package.replace(".","/") / f"{name}.java"
    target.parent.mkdir(parents=True,exist_ok=True)
    target.write_text(f"// Généré depuis uml/classes-login.puml\npackage {package};\n\n{header}\n\n{source}\n")
print(f"{len(classes)} classes générées dans {output}")
