## Arquitectura:
Este proyecto debe mantenerse simple, para no gastar tokens y mantener el enfoque en aprender como usar Claude Code:

Entiendase por simple que para cada funcionalidad hay un archivo DTO (ej. NuevaTareaRequest.java), un modelo (ej. Tarea.java), un controlador (ej. TareaController.java) y un service (ej. TareaService.java).

No se deben crear tests nuevos a menos de que sean pedidos explicitamente. Los tests que ya existen si importan: deben seguir pasando y no se deben debilitar, omitir ni eliminar solo para que pasen.