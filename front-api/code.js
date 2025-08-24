const button=document.getElementById("button")

button.addEventListener('click', async (event) => {
    event.preventDefault(); // Evita reload da página

    const userData = {
        name: document.getElementById('lnome').value,
        email: document.getElementById('lmail').value,
        password: document.getElementById('lsenha').value,
        confirmPassword:document.getElementById("lcsenha").value
    };

    try {
        const response = await fetch('http://localhost:8080/api', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(userData) // Passa os dados no corpo da request
        });

        const result = await response.json();

        if (!response.ok) {
            // Se status não for 2xx, exibe a mensagem de erro
            alert('Erro: ' + result.message);
        } else {
            alert('Usuário cadastrado com sucesso!');
        }
    } catch (error) {
        console.error('Erro na requisição:', error);
        alert('Erro de conexão com o servidor.');
    }
});