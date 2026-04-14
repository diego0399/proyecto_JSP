$(document).ready(function () {
    var Privilegio=$('#UsPrivilegio').val();
    
    
    //Tabla ganado
    var accion = "ListarTablaGanado";
    var tablaganado = $("#gana").DataTable({
        "language": {"url": "//cdn.datatables.net/plug-ins/1.10.15/i18n/Spanish.json"},
        dom: 'Bfrtip',
        buttons: [
            'copy', 'excel', 'pdf', 'print'
        ],
        "bLengthChange": false,
        "responsive": true,
        "ajax": {
            "method": "POST",
            "url": "Controlador",
            "data": {accion: accion},
            "dataSrc": "datosganado"
        },
        "columns": [
            {"data": "ID"},
            {"data": "Sexo"},
            {"data": "Fechanacimiento"},
            {"data": "Madre"},
            {"data": "NombreCat"},
            {"data": "Descripcioncomida"},
            {"data": "Salud"},
            {"data": "Estado"},
            {"data": "Cantidadproducida", "visible": false},
            {"data": "Gestacion"},
            {"data": "Login"},         
            {"defaultContent": "<div class='text-center'><div class='btn-group'><button class='btn btn-primary btn-sm btnEditar upd' title='Editar' data-bs-toggle='modal' data-bs-target='#MdEditar'><i class='bi bi-pencil'></i></button></div></div>"},
            {"visible":Privilegio==1,"defaultContent": "<div class='text-center'><div class='btn-group'><button class='btn btn-danger btn-sm btnBorrar del' title='Eliminar'><i class='bi bi-trash'></i></button></div></div>"}
        ]
    });

    // Formulario ganado
    //Recolectara la informacion de la fila que se seleccionara
    $(document).on("click", ".upd", function () {
        fila = $(this).closest("tr");
        var data = $('#gana').DataTable().row(fila).data();
        idganado = data['ID']; //capturo el ID		            
        sexo = data['Sexo'];
        fechanacimiento = data['Fechanacimiento'];
        madre = data['Madre'];
        tipo = data['NombreCat'];
        alimentacion = data['Descripcioncomida'];
        salud = data['Salud'];
        estado = data['Estado'];
        cantidadpro = data['Cantidadproducida'];
        $("#txtCo").val(idganado);
        $("#txtIdganado").val(idganado);
        $("#cboSex").val(sexo);
        $("#txtFech").val(fechanacimiento);
        if (tipo === "Adulta") {
            $('#cboCat').val(3);
        } else if (tipo === "Ternero")
        {
            $('#cboCat').val(1);
        } else
        {
            $('#cboCat').val(2);
        }
        $("#cboMadr option[value='" + idganado + "']").remove();
        if (madre === "No")
        {
            $('#cboMadr').val(0);
        } else {
            //Recupera el id de la madre que ha sido borrado    
            if ( $("#cboMadr option[value='"+madre+"']").length ==0 ){
                $('#cboMadr').prepend("<option value='"+madre+"' >"+madre+"</option>");
            }

            $('#cboMadr').val(madre);                  
        }
        
        if (estado === "Produciendo")
        {
            $('#cboEstup').val(1);
        } else if (estado === "Horra")
        {
            $('#cboEstup').val(2);
        } else {
            $('#cboEstup').val(3);
        }

        //Muestra opcion de produccion

        var valorEstadoUpd = $('#cboEstup').val();
        if (valorEstadoUpd == 1) {
            $('.produp').css({display: "block"});
            $('#cantidprod').val(cantidadpro);
        } else
        {
            $('.produp').css({display: "none"});
            $('#cantidprod').val('');
        }

        if (alimentacion === "Mazorca")
        {
            $('#cboAlim').val(1);
        } else {
            $('#cboAlim').val(2);
        }

        if (salud === "Sano") {
            $('#chkSa')[0].checked = true;
        } else
        {
            $('#chkSa')[0].checked = false;
        }

    });
    //Eliminara registro ganado
    $(document).on("click", ".del", function () {
        fila = $(this).closest("tr");
        var data = $('#gana').DataTable().row(fila).data();
        idganado = data['ID']; //capturo el ID	

        Swal.fire({
            title: 'Estás seguro de eliminar este ' + idganado + ' registro?',
            text: "Al eliminar un registro no podrá recuperarlo!",
            icon: 'warning',
            showCancelButton: true,
            confirmButtonColor: '#3085d6',
            cancelButtonColor: '#d33',
            confirmButtonText: 'Eliminar!',
            cancelButtonText: 'Cancelar'
        }).then((result) => {
            if (result.isConfirmed) {
                window.location.href = "Controlador?accion=EliminarGanado&CodigoGanado=" + idganado + "";
            }
        });
    });
    
    //Tabla en Gestacion
    var accion = "ListarTablaGestacion";
    var tablaganado = $("#gestacion").DataTable({
        "language": {"url": "//cdn.datatables.net/plug-ins/1.10.15/i18n/Spanish.json"},
        dom: 'Bfrtip',
        buttons: [
            'copy', 'excel', 'pdf', 'print'
        ],
        "bLengthChange": false,
        "responsive": true,
        "ajax": {
            "method": "POST",
            "url": "Controlador",
            "data": {accion: accion},
            "dataSrc": "datosengestacion"
        },
        "columns": [
            {"data": "Vaca"},
            {"data": "id","visible":false},
            {"data": "Descripcion"},
            {"data": "Tiempofertil"},
            {"data": "Embarazos"},
            {"data": "Estado"},
            {"defaultContent": "<div class='text-center'><div class='btn-group'><button class='btn btn-primary btn-sm btnEditar updestages' title='Editar' data-bs-toggle='modal' data-bs-target='#MdEditarEstado'><i class='bi bi-pencil'></i></button></div></div>"},
            {"visible":Privilegio==1,"defaultContent": "<div class='text-center'><div class='btn-group'><button class='btn btn-danger btn-sm btnBorrar delges' title='Eliminar'><i class='bi bi-trash'></i></button></div></div>"}
        ]
    });
    //Formulario Editar Estado Embarazo
    $(document).on("click", ".updestages", function () {
        fila = $(this).closest("tr");
        var data = $('#gestacion').DataTable().row(fila).data();
        idgesta = data['id']; //capturo el ID	
        estado = data['Estado'];
        $('#txtIdgest').val(idgesta);
        if(estado==="Estable")
        {
            $('#chkEstadoges')[0].checked = true;
        }
        else
        {
            $('#chkEstadoges')[0].checked = false;       
        }
        
    });
    
    //Eliminara registro gestacion
    $(document).on("click", ".delges", function () {
        fila = $(this).closest("tr");
        var data = $('#gestacion').DataTable().row(fila).data();
        idgest = data['id']; //capturo el ID
        idvaca = data['Vaca'];

        Swal.fire({
            title: 'Estás seguro de eliminar este ' + idvaca + ' registro?',
            text: "Al eliminar un registro no podrá recuperarlo!",
            icon: 'warning',
            showCancelButton: true,
            confirmButtonColor: '#3085d6',
            cancelButtonColor: '#d33',
            confirmButtonText: 'Eliminar!',
            cancelButtonText: 'Cancelar'
        }).then((result) => {
            if (result.isConfirmed) {
                window.location.href = "Controlador?accion=EliminaGestacion&CodigoGest=" + idgest + "";
            }
        });
    });
    
    //Tabla produccion
    accion = "ListarTablaProduccion";
    $("#prod").DataTable({
        "language": {"url": "//cdn.datatables.net/plug-ins/1.10.15/i18n/Spanish.json"},
        dom: 'Bfrtip',
        buttons: [
            'copy', 'excel', 'pdf', 'print'
        ],
        "bLengthChange": false,
        "responsive": true,
        "ajax": {
            "method": "POST",
            "url": "Controlador",
            "data": {accion: accion},
            "dataSrc": "datosproduccion"
        },
        "columns": [
            {"data": "ID"},
            {"data": "Cantidadproducida"},
            {"data": "IDProduccion", "visible": false},
            {"defaultContent": "<div class='text-center'><div class='btn-group'><button class='btn btn-primary btn-sm btnEditar updpro' title='Editar' data-bs-toggle='modal' data-bs-target='#MdEditarProd'><i class='bi bi-pencil'></i></button></div></div>"}
        ]
    });
    
    //Tabla Ganado Enfermo
    accion = "ListarGanadoEnfermo";
    $("#gansick").DataTable({
        "language": {"url": "//cdn.datatables.net/plug-ins/1.10.15/i18n/Spanish.json"},
        dom: 'Bfrtip',
        buttons: [
            'copy', 'excel', 'pdf', 'print'
        ],
        "bLengthChange": false,
        "responsive": true,
        "ajax": {
            "method": "POST",
            "url": "Controlador",
            "data": {accion: accion},
            "dataSrc": "datosgansick"
        },
        "columns": [
            {"data": "ID" , "visible": false},
            {"data": "Vaca"},
            {"data": "Descripcion"},
            {"defaultContent": "<div class='text-center'><div class='btn-group'><button class='btn btn-success btn-sm btnEditarGanSick' title='Vacunar'><span class='iconify' style='font-size: 150%;' data-icon='tabler:vaccine'></span></button></div></div>"}
        ]
    });
    //Curar Ganado
    $(document).on("click", ".btnEditarGanSick", function () {
        fila = $(this).closest("tr");
        var data = $('#gansick').DataTable().row(fila).data();
        id= data['ID'];
        vaca=data['Vaca'];

        Swal.fire({
            title: 'Estás seguro de aplicar la vacuna a ' + vaca + '?',
            text: "",
            icon: 'warning',
            showCancelButton: true,
            confirmButtonColor: '#228B22',
            cancelButtonColor: '#d33',
            confirmButtonText: 'Aplicar!',
            cancelButtonText: 'Cancelar'
        }).then((result) => {
            if (result.isConfirmed) {
                window.location.href = "Controlador?accion=CurarGanado&IDGanado=" + id + "";
            }
        });
    });
    
    
    //Recolectara la informacion de la fila que se seleccionara
    $(document).on("click", ".updpro", function () {
        filapr = $(this).closest("tr");
        var data = $('#prod').DataTable().row(filapr).data();
        cantidadproducida = data['Cantidadproducida'];
        idproduccion = data['IDProduccion'];
        $("#txtCantidadpro").val(cantidadproducida);
        $("#txtIdprodu").val(idproduccion);
    });

    //Carga Privilegios
    accion = "ListaPrivilegios";
    $.ajax({
        "type": "POST",
        "url": "Controlador",
        "data": {accion: accion},
        success: function (r) {
            var data = r.datosPrivilegios;
            var options = '';
            for (var i = 0; i < data.length; i++) { // Recorre los datos y construya las opciones
                options += '<option value="' + data[i].IdPrivilegio + '">' + data[i].Nombre + '</option>';
            }
            $('#listPrivilegios').append(options);
            $('#listPrivilegiosEdit').append(options);
        }
    });
    
    //Carga Select Vacas
    accion = "ListaVacas";
    $.ajax({
        "type": "POST",
        "url": "Controlador",
        "data": {accion: accion},
        success: function (r) {
            var data = r.datosVacas;
            var options = '';
            for (var i = 0; i < data.length; i++) { // Recorre los datos y construya las opciones
                options += '<option value="' + data[i].ID + '">' + data[i].Vaca + '</option>';
            }
            $('#listVacas').append(options);
        }
    });

    //Llena la tabla de usuarios
    accion="ListarTablaUsuario";
    var tablausuarios = $("#listausuarios").DataTable({
        "language": {"url": "//cdn.datatables.net/plug-ins/1.10.15/i18n/Spanish.json"},
        dom: 'Bfrtip',
        buttons: [
            'copy', 'excel', 'pdf', 'print'
        ],
        "bLengthChange": false,
        "responsive": true,
        "ajax": {
            "method": "POST",
            "url": "Controlador",
            "data": {accion: accion},
            "dataSrc": "datosusuarios"
        },
        "columns": [
            {"data": "ID"},
            {"data": "Nombre"},
            {"data": "Login"},
            {"data" : "Password" , "visible" : false},
            {"data": "Email"},
            {"data": "Estado"},
            {"data": "Privilegio"},
            {"data": "Fecha"},
            {"defaultContent": "<div class='text-center'><div class='btn-group'><button class='btn btn-primary btn-sm btnEditar updus' title='Editar' data-bs-toggle='modal' data-bs-target='#MdEditarUs'><i class='bi bi-pencil'></i></button><button class='btn btn-danger btn-sm btnBorrar delUs' title='Eliminar'><i class='bi bi-trash'></i></button></div></div>"}
        ]
    });
    
    //Recolecta informacion de la fila seleccionada y la manda al formulario editar usuario
    $(document).on("click", ".updus", function () {
        filapr = $(this).closest("tr");
        var data = $('#listausuarios').DataTable().row(filapr).data();
        id = data['ID'];
        nombre = data['Nombre'];
        login = data['Login'];
        email = data['Email'];
        passw= data['Password'];
        estado = data['Estado'];
        privilegio = data['Privilegio'];
        $("#txtIDUsuario").val(id);
        $("#txtNombreUs").val(nombre); 
        $("#txtLoginus").val(login);
        $("#txtEmailus").val(email);
        $("#txtPass").val(passw);
        if(estado === "Activo")
        {
            $('#chkEstadous')[0].checked = true;
        }
        else
        {
            $('#chkEstadous')[0].checked = false;
        }
        
        if(privilegio==="Administrador")
        {
            $('#listPrivilegiosEdit').val(1);
        }
        else if(privilegio==="Usuario")
        {
            $('#listPrivilegiosEdit').val(2);
        }
    });
    $(document).on("click", ".delUs", function () {
        fila = $(this).closest("tr");
        var data = $('#listausuarios').DataTable().row(fila).data();
        id= data['ID'];
        login=data['Login'];

        Swal.fire({
            title: 'Estás seguro de eliminar a ' + login + '?',
            text: "Al eliminar un registro no podrá recuperarlo!",
            icon: 'warning',
            showCancelButton: true,
            confirmButtonColor: '#3085d6',
            cancelButtonColor: '#d33',
            confirmButtonText: 'Eliminar!',
            cancelButtonText: 'Cancelar'
        }).then((result) => {
            if (result.isConfirmed) {
                window.location.href = "Controlador?accion=EliminarUsuario&CodigoUs=" + id + "";
            }
        });
    });
    
    //DATOS GENERALES
     accion = "DatosGenerales";
    var tabladatosgenerales = $("#datosgenerales").DataTable({
        "language": {"url": "//cdn.datatables.net/plug-ins/1.10.15/i18n/Spanish.json"},
        dom: 'Bfrtip',
        buttons: [
            'copy', 'excel', 'pdf', 'print'
        ],
        "bLengthChange": false,
        "responsive": true,
        "ajax": {
            "method": "POST",
            "url": "Controlador",
            "data": {accion: accion},
            "dataSrc": "datosgenerales"
        },
        "columns": [
            {"data": "Total"},
            {"data": "Machos"},
            {"data": "Hembras"},
            {"data": "Teneros"},
            {"data": "Novillos"},
            {"data": "Adultos"},
            {"data": "Cargadas"},
            {"data": "Enfermas"},
            {"data": "TotalProduciendo"},
            {"data": "Horras"},
            {"data": "NoProduciendo"},   
            {"data": "Fallecidas"}
        ]
    });
});