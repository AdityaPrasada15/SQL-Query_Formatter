function formatSql() {
    callApi("/format");
}

function deformatSql() {
    callApi("/deformat");
}

function clearText() {
    document.getElementById("sqlInput").value = "";
    document.getElementById("sqlOutput").value = "";
}

function callApi(url) {
    fetch(url, {
        method: "POST",
        headers: { "Content-Type": "text/plain" },
        body: document.getElementById("sqlInput").value
    })
        .then(res => res.text())
        .then(data => document.getElementById("sqlOutput").value = data)
        .catch(err => alert("Error: " + err));
}
