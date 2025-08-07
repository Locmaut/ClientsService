document.addEventListener('DOMContentLoaded', function () {
    let status = document.querySelectorAll('.status-select');
    let role = document.querySelectorAll('.role-select');
    status.forEach((select) => {
        select.addEventListener('change', function () {
            const userId = this.dataset.userId;
            const value = this.value;
            ajaxUpdateUser(userId, 'status', value, 'role');
        });
    });
    role.forEach((select) => {
        select.addEventListener('change', function () {
            const userId = this.dataset.userId;
            const value = this.value;
            ajaxUpdateUser(userId, 'role', value, 'status');
        });
    });
});

function ajaxUpdateUser(userId, fieldName, fieldValue, twoFieldName) {

    let data = {
        id: userId,
        [fieldName]: fieldValue,
        [twoFieldName]: null
    };
    let csrfMetaTag = document.querySelector('meta[name="_csrf"]');
    let csrfToken = csrfMetaTag.getAttribute('content');
    let request = new XMLHttpRequest();
    request.open('post', "/rest/userUpdate");
    request.setRequestHeader("Content-Type", "application/json; charset=utf-8");
    request.setRequestHeader("x-csrf-token", csrfToken);
    request.send(JSON.stringify(data));
    //
    request.onreadystatechange = function() {
        if (request.readyState === 4)
            return;
        if (request.status === 200)
            console.log('Изменения сохранены!');
        else
            console.log('Ошибка сохранения изменений.');
    };

}