import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        List<String>box = Arrays.asList("Red","Yellow","Gray","Green","Purple");
//        List<Integer>intBox = Arrays.asList(1,2,3,4,5,6,8,7,9,10,11,12,13,0,40,90,60,59,60,49);
//
//        intBox.stream().filter(n->n>20).forEach(System.out::println);

//       box.stream().filter((c) -> c.length() > 4).toList().forEach(System.out::println);
//List<String> lists = Arrays.asList("Taleh","Togrul","Nergiz","Aytac","Aksin","Vusal","Ramazan","Aksin","Ramazan");
//lists.stream().filter(d->d.length()>5).distinct().map(d-> d.toUpperCase()).sorted().limit(1).toList().forEach(System.out::println);
//



//List<String>listOf =Arrays.asList("Rauf","Semaye","Kamil","Nergiz","Aydın","Aydın","Aydın","Firuza","Firuza","Firuza","Firuza");
//listOf.stream().filter(d->d.length()>=4).map(d->d.)
List<String> lists = Arrays.asList("Taleh","Togrul","Nergiz","Aytac","Aksin","Vusal","Ramazan","Aksin","Ramazan");


lists.stream().distinct().filter((e)->e>5).map(e->e.toUpperCase()).sorted().toList().forEach(System.out::println);
    }
}