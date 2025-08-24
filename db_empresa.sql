select e.id_empleado,e.codigo,e.nombres,e.apellidos,e.direccion,e.telefono,e.fecha_nacimiento * from empleados as e inner join puestos as p on e.id_puesto = p.id_puesto;

insert empleados(codigo,nombres,apellidos,direccion,telefono,fecha_nacimiento,id_puesto)
values ('E002','Julio','Guzman','Guatemala','222','1993-01-01',1)

