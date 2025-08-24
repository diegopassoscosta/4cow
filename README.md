4cow
====

Exemplos simples de MVC em Java para estudos.

## Configuração do banco de dados

As credenciais de acesso são lidas das variáveis de ambiente e possuem valores padrão:

```
DB_HOST (default: localhost)
DB_PORT (default: 3306)
DB_USER (default: root)
DB_PASS (default: 123123)
```

## Compilação

Para garantir que o código compila, execute:

```
javac $(find ConexaoDB/src MVCCOnsole/src MVCJPanel/src -name "*.java")
```

As operações de banco de dados agora utilizam `PreparedStatement` para evitar SQL Injection.
