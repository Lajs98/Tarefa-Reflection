/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ReflectionTabela;

/**
 *
 * @author 81015005
 */
public class App {
    public static void main(String[] args) {
        
        Tabela tabela = Cliente.class.getAnnotation(Tabela.class);

        if (tabela != null) {
            
            System.out.println("Nome da tabela: " + tabela.value());
        } else {
            System.out.println("Annotation @Tabela não encontrada.");
        }
    }
}
