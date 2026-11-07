const deleteButton = document.querySelector("#delete-btn");
const modifyButton = document.querySelector("#modify-btn");
if (deleteButton) {
    deleteButton.addEventListener('click', evt => {
        let id = document.querySelector("#id").value;
        alert(id);
        fetch(`/detail/${id}`, {method: 'DELETE'})
            .then(() => {
                alert('삭제 완료')
                location.replace('/list');
            })

    })
}
if (modifyButton) {
    modifyButton.addEventListener('click', evt => {
        fetch(`/detail`, {
            method: 'PUT',
            headers: {
                "Content-Type": "application/json",
            },
            body: JSON.stringify({
                id: document.getElementById("id").value,
                name: document.getElementById("name").value,
                password: document.getElementById("password").value,
                email: document.getElementById("email").value,
                addr: document.getElementById("addr").value,
                memo: document.getElementById("memo").innerText
            })
        })
            .then(() => {
                alert('수정 완료')
                location.replace('/list');
            })
    })
}