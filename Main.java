


public class Main {
    public static void main(Sting[] args) {
    Scanner sc = new Scanner(System.in);
    List<Pet> ListaPets = new ArrayList<Pet>();
    boolean controle = true;
    System.out.println("===========================");
    System.out.println("Seja bem vindo ao petshop");
    System.out.println("===========================");
    do  {
    System.out.println("1 - Cadastrar Pet");
    System.out.println("2 - Mostrar Pets cadastrados");
    System.out.println("3 - Encerrar o programa");
    System.out.println("===========================");
    }

    int escolha = sc.nextInt();


    if (escolha == 1) {
        cadastraPet(sc, ListaPets);
    } else if (escolha == 2) {
        mostrarPets(ListaPets);
    } else if (escolha == 3) {
        controle = false
    }

} while(controle);

private static void mostrarPets(List<Pet> ListaPets) {
    for (Pet pet : ListaPets) {
        System.out.println();
        System.out.println("====================");
        System.out.println(pet.nome);
        System.out.println(pet.idade);
        System.out.println("====================");

    }
}

private static void cadastraPet(Scanner sc, List<Pet> ListaPets) {

Pet pet = new Pet();
System.out.println("Digite o nome");
pet.nome = sc.next();
System.out.println("Digite a idade");
pet.idade = sc.next();
ListaPets.add(pet);

}

}







