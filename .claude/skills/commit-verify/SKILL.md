---
name: "commit-verify"
description: "Antes de escribir un commit se deben ejecutar las pruebas, verificar que todas pasen, que no se hayan debilitado solo para pasar y reportar el resultado con evidencia observada"
---

# Flujo
Antes de hacer git commit -m "mensaje" se verifica que el resultado de las pruebas sea satisfactorio, luego se debe verifica si los test no se han debilitado solo para pasar contra la versión en GitHub, de ser este el caso, no se escribe el commit y se debe reportar el hallazgo con evidencia observada, ejecuta el siguiente sh para verificar los resultados: .claude/skills/commit-verify/check.sh, para saber como actuar de mejor manera frente a caso de debilitamiento seguir las intrucciones del siguiente documento: .claude/skills/commit-verify/reference.md