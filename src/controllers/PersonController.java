package controllers;
//practica de ordenar un 
import models.Person;

public class PersonController{

    //Metodo que oredena un arreglo de persona
    //por su Edad (age, con metodo insercion
    public void sortPersonByAge(Person[] personas){
        for (int i = 1; i< personas.length; i++){
            Person aux = personas[i];
            int j = i -1;

            while(j>=0 && personas[j].getName().compareTo(aux.getName()) ){
                personas[j+1] = personas[j];
                j--;
            }

            personas[j + 1] = aux;

        }
    }

    //metodo ordena las personas segun el
    //preomedio de sus notas con seleccion 

    public void sortPersonByAvrNotas(Person[] personas){
        for (int i = 0; i< personas.length; i++){
            int index = i;

            for (int j = i+1; j< personas.length; j++){
                //Comparacion para actualizar el indice(index)
                if(personas[j].getAge() <personas[index].getAge()){
                    index = j;
                }
            }
        }

    }
}
