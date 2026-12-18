## Arquitectura:
Este proyecto debe mantenerse simple, para no gastar tokens y mantener el enfoque en aprender como usar Claude Code:

Entiendase por simple que para cada funcionalidad hay un archivo DTO (ej. NuevaTareaRequest.java), un modelo (ej. Tarea.java), un controlador (ej. TareaController.java) y un service (ej. TareaService.java).

Los test no tienen relevancia a menos de que sean pedidos explicitamente.