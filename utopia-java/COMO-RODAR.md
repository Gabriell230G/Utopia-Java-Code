# 🛰️ UTOPIA — Como rodar (versão H2, sem Oracle)

Projeto Java que usa o banco **H2** - roda 100% local, **sem instalar
banco, sem servidor, sem login e sem internet**. As tabelas são criadas
pelo próprio código, e o banco é salvo automaticamente na pasta `data/`.

## ⚠️ PASSO ESSENCIAL: adicionar o driver H2 como biblioteca

O projeto usa o driver que está em `lib/h2-2.2.224.jar`. Para o IntelliJ
reconhecê-lo, é **obrigatório** fazer (uma única vez):

```
Botão direito em lib/h2-2.2.224.jar → Add as Library... → OK
```

> ⚠️ **Atenção:** apenas ter o arquivo na pasta `lib` NÃO é suficiente.
> Sem o "Add as Library", o programa mostra o erro
> "Driver H2 não encontrado" e não conecta ao banco.

> 💡 Se o `h2-2.2.224.jar` não estiver na pasta `lib`, baixe em:
> https://repo1.maven.org/maven2/com/h2database/h2/2.2.224/h2-2.2.224.jar
> e salve com o nome exato `h2-2.2.224.jar`.

## ▶️ Rodar
1. Abra a pasta `utopia-java` no IntelliJ (File → Open).
2. Faça o "Add as Library" do passo acima.
3. Botão direito em `Main.java` → **Run 'Main.main()'**.

## ✅ Saída esperada
```
🔌 Conectando ao banco de dados (H2)...
✅ Conexão estabelecida com sucesso!
🏗️ Tabelas verificadas/criadas com sucesso!
✅ Município inserido: Carapicuíba (1 linha)
...
✅ Banco populado com 13 municípios!
```
Da 2ª execução em diante: `ℹ️ Banco já populado — pulando inserção.`

## 🔄 Zerar o banco
Apague a pasta `data/` e rode novamente.

## 🧩 Conceitos demonstrados pelo menu
- Opção 1 → SELECT (listar todos)
- Opção 2 → SELECT por ID
- Opção 4 → INSERT (salva recomendações geradas)
- Opção 5 → consulta com GROUP BY (estatísticas)
- Opção 8 → UPDATE (atualizar score)