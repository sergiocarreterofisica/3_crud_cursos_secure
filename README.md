# Microservicio CRUD cursos

Securizar el microservicio de cursos según los siguientes requerimientos:

Definir los siguientes roles:

- Invitado
- Operador
- Admin

Definir los siguientes usuarios dentro de los roles indicados:

- user1 (Invitado)
- user2 (Operador)
- user3 (Admin)
- user4 (Operador y Admin)

Establecer las siguientes restricciones de acceso a los recursos:

- Sólo los miembros del rol Admin pueden dar de alta cursos
- Sólo los miembros de los roles Admin y Operador pueden realizar eliminaciones y actualizaciones de duración
- Las operaciones de búsqueda y recuperación podrán ser realizadas por cualquier usuario autenticado
