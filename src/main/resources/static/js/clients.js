//JS
//html шаблон страницы склиентов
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
//страница полностью загружена (разметка, не фото, другие файлы)
document.addEventListener('DOMContentLoaded', function () {
    document.getElementById('addClientSubmit').onclick = function (event) {
        event.preventDefault();//блокирует стандартное событие
        ajaxSubmitForm();//заменяет станд. событие
    }
});

function ajaxSubmitForm() {
    let form = document.getElementById('clientForm');
    let formData = new FormData(form); //-entries, набор пар ключ значение

  //  let json = JSON.stringify(Object.fromEntries(formDate));

    let clientData = {};
    let addressData = {};
    //fromEntries - создать обект из вхождений(ключ знач), превратить набор  в обект
    for (let [key, value] of formData.entries()) {
        if (key.startsWith('address.')) {
            addressData[key.substring(8)] = value;
        } else {
            clientData[key] = value;
        }
    }
    clientData["address"] = addressData;
    //превращение обекта в строку
    let json = JSON.stringify(clientData);
    //
    let request = new XMLHttpRequest();
    request.open('post', '/rest/addClientForm'); //обр. к контролеру, и отправ. данные клиента котрые получили из формы
    request.setRequestHeader('Content-Type', 'application/json; charset=utf-8'); //ключ - тип содер. которого будем отправлять в етом запросе
    request.setRequestHeader("x-csrf-token", form.childNodes[0].getAttribute('value'));
    request.send(json)//тело запроса
    //
    //получать ответ из сервера
    request.addEventListener('readystatechange', function () {
        //разное состояние и статус запросов
        if (request.readyState !== 4) {
            return;
        }
        //мы получили список клиентов
        if (request.status === 200) {
            let clients = JSON.parse(request.responseText); //из контролера(неуверен)
            // масив обарачиваем в обект
            clients = {
                'clients': clients
            }
            //сопоставление
            let resultHtml = mustache.render(clients_tab, clients);
            document.getElementById('clientsTableDiv').innerHTML = resultHtml;
        } else
            console.log(request.statusText);
    })
}

