package src.br.com.patterns.creational.builder;

import src.br.com.patterns.creational.builder.example.Person;

/**
 * Teste para o padrão Builder.
 * <p>
 * Demonstra como construir objetos complexos de forma flexível e legível,
 * especialmente quando há diversos atributos opcionais. O padrão separa
 * a construção de um objeto da sua representação final.
 * </p>
 * <p>
 * Nesta implementação, apenas o campo <strong>name</strong> é obrigatório — os demais são opcionais
 * e podem ser definidos conforme necessário, sem sobrecarregar o construtor da classe.
 * </p>
 * <p>
 * Exemplo de uso real:
 *     <ul>
 *         <li>Construção de objetos com muitos parâmetros opcionais (ex: DTOs, entidades)</li>
 *         <li>Construção de consultas SQL ou filtros dinâmicos</li>
 *         <li>Construção de configurações para APIs ou bibliotecas (ex: HttpClient, Builders do Spring)</li>
 *         <li>Criação de documentos ou relatórios com partes opcionais (ex: cabeçalho, rodapé, corpo)</li>
 *         <li>Montagem de formulários dinâmicos ou interfaces de usuário configuráveis</li>
 *     </ul>
 * </p>
 */

public class BuilderTest {

    public static void main(String[] args) {

        Person person1 = new Person.Builder("João").build();

        Person person2 = new Person.Builder("Ana")
                .age(25)
                .email("ana@gmail.com")
                .build();

        Person person3 = new Person.Builder("Carlos")
                .age(40)
                .email("carlos@empresa.com")
                .phone("99999-0000")
                .address("Rua A, 123")
                .build();

        System.out.println(person1);
        System.out.println(person2);
        System.out.println(person3);

    }
}
