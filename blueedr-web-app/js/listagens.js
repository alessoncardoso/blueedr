//var controller = window.location.pathname;
//Date date1=new SimpleDateFormat("dd/MM/yyyy").parse(sDate1); para a formatação de DATAS

$(document).ready(function () {
    $('#tabelaUsuario').DataTable({    
        processing: true,   
        ajax: {		
            url: 'http://localhost:8080/blueedr-web-api/usuarios',
            dataType: "json",
            dataSrc: ""		
        },
        columns: [
            { title: "Id", data: "id", visible: false },
            { title: "Nome", data: "nome", searchable: true, orderable: true },
            { title: "Email", data: "email", searchable: false, orderable: false },
            { title: "Status", data: "status", searchable: false, orderable: false },
            { title: "Ações" }
        ],
        columnDefs: [        
            {
                targets: -1,
                data: 'id',
                //type: 'DELETE',
                render: function (data, type, full, meta) {
                    var linkEditar = "atualizar-usuario.html?id=" + data;
                    var linkExcluir = 'http://localhost:8080/blueedr-web-api/usuarios' + data;
    
                    var btnEditar = '<a class="btn btn-sm btn-warning" data-toggle="tooltip" title="Editar" href="' + linkEditar + '"> <i class="bi bi-pencil-fill" aria-hidden="true"></i></a> ';
                    var btnExcluir = '<a class="btn btn-sm btn-danger" data-toggle="tooltip" title="Excluir" href="' + linkExcluir + '"  onclick="return confirm(\'Deseja realmente excluir este registro?\')"> <i class="bi bi-trash-fill" aria-hidden="true"></i></a> ';
    
                    return btnEditar + btnExcluir;
                },
            }
        ]
    });
})

//var controller = window.location.pathname;
//Date date1=new SimpleDateFormat("dd/MM/yyyy").parse(sDate1); para a formatação de DATAS

$(document).ready(function () {
    $('#tabelaCategoria').DataTable({    
        processing: true,   
        ajax: {		
            url: 'http://localhost:8080/blueedr-web-api/categorias',
            dataType: "json",
            dataSrc: ""		
        },
        columns: [
            { title: "Id", data: "id", visible: false },
            { title: "Nome", data: "nome", searchable: true, orderable: true },
            { title: "Ações" }
        ],
        columnDefs: [        
            {
                targets: -1,
                data: 'id',
                //type: 'DELETE',
                render: function (data, type, full, meta) {
                    var linkEditar = "atualizar-categoria.html?id=" + data;
                    var linkExcluir = 'http://localhost:8080/blueedr-web-api/categorias' + data;
    
                    var btnEditar = '<a class="btn btn-sm btn-warning" data-toggle="tooltip" title="Editar" href="' + linkEditar + '"> <i class="bi bi-pencil-fill" aria-hidden="true"></i></a> ';
                    var btnExcluir = '<a class="btn btn-sm btn-danger" data-toggle="tooltip" title="Excluir" href="' + linkExcluir + '"  onclick="return confirm(\'Deseja realmente excluir este registro?\')"> <i class="bi bi-trash-fill" aria-hidden="true"></i></a> ';
    
                    return btnEditar + btnExcluir;
                },
            }
        ]
    });
})