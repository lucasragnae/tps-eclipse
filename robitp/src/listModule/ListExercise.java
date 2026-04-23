package listModule;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import application.Exercise;
//AGREGAR VALIDAR QUE INDICE ES NUMERO Y DECIRLE QUE ESTE ENTRE EL PRIMER INDICE Y EL ULTIMO POSIBLE
//AGREGAR REMMOVE ITERAR

public class ListExercise extends Exercise {
	
	private int currentPhase=0;
	private boolean firstTime=true;
	private List<String> list;

	public ListExercise(Scanner scnr) {
		super(scnr);
		// TODO Auto-generated constructor stub
		list= new ArrayList<>();
	}

	@Override
	protected void exerciseLogic() {
		// TODO Auto-generated method stub
		switch (currentPhase) 
		{
			case 0: 
				menuLogic();
				break;
			case 1:
				String userInput="y";
				while (userInput.equals("y"))
				{
					addLogic();
					System.out.println("\nDesea agregar otro valor?\ny (yes)\n Other key for no");
					userInput = scanner.nextLine();
				}
				currentPhase=0;
				break;
			case 2:
				removeByIndex();
				currentPhase=0;
				break;
			case 3:
				removeByRefLogic();
				currentPhase=0;
				break;
			case 4:
				clearLogic();
				currentPhase=0;
				break;
			default:
				System.out.println("\nInvalid input. Please try again");
				currentPhase=0;
		}
		
	}
	
	private void menuLogic()
	{
		if(firstTime)
		{
			System.out.println("\nWelcome to the List Exercise");
			firstTime=false;
		}
		else 
		{
			//mostrar todos los elementos de la lista separados por coma
			String fullList="";
			for (int i = 0; i < list.size(); i++) {
				
				fullList+=list.get(i);
				if(i<list.size()-1)
				{
					fullList+=", ";
				}
			}
			
			System.out.println("\nLista de elementos: "+fullList);
			//mostrar cantidad de elementos
			System.out.println("\nTotal de elementos: "+list.size());
			//mostrar si esta vacia
			System.out.println("\nLista vacia?: "+list.isEmpty());
		}
		
		System.out.println("\nChoose an option: " 
				
				+"\n1: Add element."
				+"\n2: Remove by index"
				+"\n3: Remove by reference."
				+"\n4: Clear list."
				+"\n5: Main menu."
				);
		
		
		String userInput= scanner.nextLine();
		switch (userInput) {
		case "1":
			currentPhase=1;
			break;
		case "2":
			currentPhase=2;
			break;
		case "3":
			currentPhase=3;
			break;
		case "4":
			currentPhase=4;
			break;
		case "5":
			currentPhase=0;
			break;
		
		default:
			System.out.println("\nInvalid input. Please try again");
		}
		firstTime=false;
	}
	
	private void addLogic()
	{
		//solicitar numero para agregar
		System.out.println("\nValor a agregar:");
		
		String userInput = scanner.nextLine();
		if(userInput.isEmpty()) 
		{
			System.out.println("\nOpcion incorrecta, no puede estar vacio");
		}
		else 
		{
			list.add(userInput);
		}
		
	}
	
	private void removeByIndex()
	{
		//pregunta si quiere eliminar directo o ver indices
		System.out.println("\nIngrese opcion:\n1-Borrar por indice\n2-Buscar indice por nombre");
		
		String userInput = scanner.nextLine();
		String valor;
		switch (userInput) {
		case "1": 
			System.out.println("\nIndique indice:");	
			valor= scanner.nextLine();
			list.remove(Integer.parseInt(valor));
			break;
		case "2": 
			System.out.println("\nIndique valor a buscar:");	
			valor = scanner.nextLine();
			int flag=0;
			for (String string : list) {
				if (string.equals(valor)) {
					System.out.println("\nID: "+flag);
					break;
				}
				else {
					System.out.println("\nNo existe ese valor en la lista");
				}
				flag+=1;
			}
			break;
		default:
			System.out.println("\nOpcion incorrecta");
		}
		
	}
	
	private void removeByRefLogic()
	{
		System.out.println("\nIndique valor a buscar que desea borrar:");	
		String valor = scanner.nextLine();
		int flag=0;
		if(list.contains(valor))
		{
			for (String string : list) {
				if (string.equals(valor)) {
					list.remove(flag);
					break;
				}
				flag+=1;
			}			
		}
		else {
			System.out.println("\nEl elemento no existe. Intente otro");
		}
	}
	
	private void clearLogic()
	{
		System.out.println("\nEstas seguro que queres borrar todo?\ny for yes\nOther key to cancel");	
		String valor = scanner.nextLine();
		if(valor.equals("y"))
		{
			list.clear();
		}
	}

}
