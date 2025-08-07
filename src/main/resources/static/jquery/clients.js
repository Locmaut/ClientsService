//JQUERY
const clients_tab = `
<form>
<table>
  <thead>
       <tr>
                <th>ID</th>
                <th>Фамилия</th>
                <th>Имя</th>
                <th>Отчество</th>
                <th>Дата рождения</th>
                <th>Пол</th>
                <th>E-mail</th>
                <th>Адрес</th>
                <th>Действия</th>
            </tr>
            </thead>
            <tbody>
        {{#clients}} <!--цыкл !-->
            <tr>
                <td>{{id}}</td>
                <td>{{surname}}</td>
                <td>{{name}}</td>
                <td>{{patronymic}}</td>
                <td>{{birthDate}}</td>
                <td>{{gender}}</td>
                <td>{{email}}</td>
                 <td>
                    <span>{{address.region}}</span>
                    <span>{{address.district}}</span>
                    <span>{{address.city}}</span>
                    <span>{{address.street}}</span>
                    <span>{{address.house}}</span>
                    <span>{{address.apartment}}</span>
                </td>
                <td>
                    <!--<form action="openClientUpdateForm" method="post">
                        <input type="hidden" name="id" value="{{id}}">
                        <input type="submit" value="&#8942;">
                    </form>-->
                     <button formaction="openClientUpdateForm" method="GET" type="submit" name="id"
                            value="{{id}}">Изменить
                    </button>
                </td>
            </tr>
        {{/clients}}
        </tbody>
</table>
</form>
`;
//обработка события
$(document).ready(function () {
    $('#addClientSubmit').click(function (event) {
        event.preventDefault();
        ajaxSubmitForm();
    })
})

function ajaxSubmitForm() {
    //только форма
    let form = $('#clientForm')[0];
    let formData = new FormData(form);
    let clientData = {};
    let addressData = {};

    for (let [key, value] of formData.entries()) {
        if (key.startsWith('address.')) {
            addressData[key.substring(8)] = value;
        } else {
            clientData[key] = value;
        }
    }

    clientData["address"] = addressData;
    let json = JSON.stringify(clientData);

    //передается обект
    $.ajax({
        type: 'post',
        url: '/rest/addClientForm',
        data: json, //передаем даные
        processData: false,
        contentType: 'application/json; charset=utf-8', //тип содержимого
        headers:{
            'X-CSRF-TOKEN': form.childNodes.item(0).getAttribute('value')
        },
        success: function (data, textStatus, jqXHR) {
            let clients = JSON.parse(jqXHR.responseText);//JSON который содержит масив обектво
            clients = {
                'clients': clients
            }
            let resultHtml = mustache.render(clients_tab, clients);
            $('#clientsTableDiv').html(resultHtml);
        },
        error:function (jqXHR, textStatus, errorThrown){
            console.log(textStatus);
        }

    })
}