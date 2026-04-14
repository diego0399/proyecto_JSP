$(document).ready(function () {

    $('#CalendarioWeb').fullCalendar({
        header: {
            left: 'today,prev,next,Miboton',
            center: 'title',
            right: 'month,basicWeek,basicDay,agendaWeek,agendaDay'

        },
        customButtons: {//Boton modificado
            Miboton: {
                text: "Boton 1",
                click: function () {
                    alert("Acción del botón");
                }
            }
        },
        dayClick: function (date, jsEvent, view) {   //Funcion al dar clic en un día
            alert("Valor seleccionado: " + date.format());
            alert("Vista actual: " + view.name);
            $(this).css('background-color', 'red');
            $("#MdCalendario").modal('show');
        },
        events: "Controlador?accion=Eventos",

        eventClick: function (calEvent, jsEvent, view) {
            $('#tituloEvento').html(calEvent.title);
            $('#descripcionEvento').html(calEvent.descripcion);
            $("#MdCalendario").modal('show');
        }
    });
});