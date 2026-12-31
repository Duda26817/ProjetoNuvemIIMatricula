# Sistema de Matrículas

## Descrição
Aplicação web desenvolvida como projeto acadêmico da disciplina de Computação em Nuvem II, com o objetivo de gerenciar matrículas de alunos em disciplinas.
O projeto explora conceitos de desenvolvimento backend, conteinerização, infraestrutura virtualizada, redes e implantação em ambiente de nuvem.

## Tecnologias utilizadas
Java 17
Spring Boot
Spring Data JPA
PostgreSQL
HTML, CSS e JavaScript
Nginx
Docker e Docker Compose
Ubuntu Server 24.04
KVM / libvirt
Render

## Como executar
A aplicação utiliza Docker Compose para orquestrar os serviços.
Configure as variáveis de ambiente necessárias para o banco de dados e execute:

docker compose up --build
Após a inicialização, o frontend estará disponível em:
http://localhost:3000
