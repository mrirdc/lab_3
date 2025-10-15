import java.util.*;

public class Main{
    public static void main(String[] args){
        List<Integer> list = new ArrayList<Integer>();
        for(int i = 0; i < 10; i++){
            list.add(i);
        }

        Set<Integer> set = new HashSet<Integer>();
        for(int i = 0; i < 10; i++){
            set.add(list.get(i));
        }

        Map<Integer, String> map = new HashMap<Integer, String>();
        for(int i = 0; i < 10; i++){
            map.put(list.get(i), "Elementul "+ list.get(i));
        }

        System.out.println(map);
        System.out.println(set);
        System.out.println(list);

        List<Integer> fakeSet=new ArrayList<>(set.stream().toList());
        if(list.equals(fakeSet)){
            System.out.println("la fel");
        }
        else{
            System.out.println("nu e la fel");
        }

        List<Object> multe=new ArrayList<>();
        multe.add("EW");
        multe.add(2);
        multe.add(3.14);

        System.out.println(multe);

    }

}