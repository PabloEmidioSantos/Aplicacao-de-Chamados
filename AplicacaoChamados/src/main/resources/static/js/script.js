function enviarChamado() {

    const nome = document.getElementById("nome").value;
    const departamento = document.getElementById("departamento").value;
    const problema = document.getElementById("problema").value;

    if (!nome || !departamento || !problema) {
        alert("Preenche tudo antes de enviar!");
        return;
    }

    fetch("http://localhost:8080/chamados", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            nome: nome,
            departamento: departamento,
            problema: problema
            // status vem do backend automaticamente (ABERTO)
        })
    })
    .then(res => res.json())
    .then(data => {
        console.log("Chamado salvo:", data);
        alert("Chamado enviado com sucesso!");
        
        // limpa campos
        document.getElementById("nome").value = "";
        document.getElementById("departamento").value = "";
        document.getElementById("problema").value = "";
    })
    .catch(err => {
        console.log("Erro:", err);
        alert("Erro ao enviar chamado");
    });
}