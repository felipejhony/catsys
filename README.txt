CatSys
Projeto desenvolvido com WildFly e Jakarta EE.

🚀 Como Executar em Desenvolvimento
Para rodar a aplicação localmente utilizando o plugin do WildFly (o Maven baixa o servidor automaticamente):

PowerShell
mvn wildfly:dev
🧪 Testes
Para executar os testes unitários/integração configurados via Maven:

PowerShell
mvn test
⚙️ Configurações Principais
Endpoints REST: Mapeados sob o caminho base configurado na classe de aplicação (/eps).

Banco de Dados: A unidade de persistência (catsysPersistenceUnit) está configurada em src/main/resources/META-INF/persistence.xml utilizando o banco padrão do Jakarta EE para desenvolvimento.
