async function registerUser() {
  const name = document.getElementById('name').value;
  const email = document.getElementById('email').value;
  const password = document.getElementById('password').value;
  const msg = document.getElementById('msg');

  if (!name || !email || !password) {
    msg.innerText = "Preencha todos os campos!";
    return;
  }

  const user = {
    name,
    email,
    password
  };

  try {
    const response = await fetch("http://localhost:8081/cadastro", {
      method: "POST",
      headers: {
        "Content-Type": "application/json"
      },
      body: JSON.stringify(user)
    });

    if (response.ok) {
      msg.innerText = "Usuário cadastrado com sucesso!";
    } else {
      msg.innerText = "Erro ao cadastrar usuário.";
    }

  } catch (error) {
    msg.innerText = "Erro na requisição.";
  }
}
