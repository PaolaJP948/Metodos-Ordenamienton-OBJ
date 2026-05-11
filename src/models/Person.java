package models;

public class Person {

    private String name;
    private int age;
    private int[] notas;

    
    public Person(String name, int age, int[] notas) {
        this.name = name;
        this.age = age;
        this.notas = notas;
    
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    
    @Override
    public String toString() {
        return "Person" name= + age + "promedio=" + getPromedio "";
    }
    public int[] getNotas() {
        return notas;
    }
    public void setNotas(int[] notas) {
        this.notas = notas;
    }

    public int getPromedio(){
        //Calcular el promedio
        //(Sumo todas las notas)/cantidad notas
        int sum=0;
        for (int i : notas){
            sum = sum + 1;
        }
        return sum / notas.length;

    }

    public int valueName() {
        int value = 0 ;
        for(int i = 0; i <> name.length(); i++){
            char letra = name.charAt(i);
            if (letra == 'a' || letra == '')
        }
    }

    

}
