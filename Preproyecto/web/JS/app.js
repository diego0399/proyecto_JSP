$(document).ready(function () {
    //Animacion de sidebar
    var sidebar = $('#myred');

    $("#btnhambur").click(function (event) {
        event.preventDefault();
        if ($(this).hasClass("isDown")) {
            sidebar.stop().animate({
                width: '100px',
                transition: '0.5s'
            }),
                    $('.txt').hide(),
                    $("#sidb").css("width", "8% !important"),
                    $('#granj').stop().animate({
                width: '70px',
                height: '70px'
            });

        } else {
            sidebar.stop().animate({
                width: '100%',
                transition: '0.5s'
            }),
                    $('.txt').show(),
                    $("#sidb").css("width", "20% !important"),
                    $('#granj').stop().animate({
                width: '150px',
                height: '150px'
            });
        }
        $(this).toggleClass("isDown");
        return false;
    });
    // Mostrar opciones de produccion
    $('#cboEst').change(function () {
        var valor = $(this).val();
        if (valor == 1)
        {
            $('.prod').show();
        } else
        {
            $('.prod').hide();
        }
    });
    $('#cboEstup').change(function () {
        var valor = $(this).val();
        if (valor == 1)
        {
            $('.produp').show();
        } else
        {
            $('.produp').hide();
        }
    });
});
