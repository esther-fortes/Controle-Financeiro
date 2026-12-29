package menu;
import java.util.Scanner;
public class MenuFinanceiro {
   
   private Scanner scanner;

      public MenuFinanceiro(Scanner scanner) {
    this.scanner = scanner;
    }   

    public void menu(){

        int menu;

        do {
            
         System.out.print("------ MENU -------\n"+
				"1 - Adicionar ganho\n"+
				"2 - Adicionar gasto\n"+
				"3 - Adicionar uma nova despesa\n"+
                "4 - Definir uma nova meta\n"+
                "5 - Agendar um pagamento \n"+
                "6 - Meus dados \n"+
				"0 - Sair\n"+
                "-------------------\n"+
				"Escolha uma opção: ");

                menu = scanner.nextInt();

                switch (menu) {
                    case 1:
                        
                        break;
                
                    default:
                        break;
                }

        } while (menu != 0);
    }
}
