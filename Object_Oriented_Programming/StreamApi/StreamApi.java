package Object_Oriented_Programming.StreamApi;

import java.util.ArrayList;
 
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class StreamApi {
    public void show(){
         List <Integer> nums = new ArrayList<>();
           nums.add(3);
           nums.add(30);
           nums.add(1);
           nums.add(4);
      // working on stream Api we can use Stream class


      Stream <Integer >s= nums.stream();
       Predicate <Integer> p = new Predicate<>(){ //  we can use lamda expression also  here
          public boolean test(Integer integer){
              if(integer%2==0)
              return true;
              return false;
          }
       };


      Consumer<Integer> con = new Consumer<Integer>() {
         public void accept(Integer integer){
            System.out.println(integer);
         }
      }; 

      Function <Integer,Integer> m = new Function<>() {
        public Integer apply(Integer integer){
              return integer*2;
        }
      };
    s.filter(p).map(m).forEach(con);
    // this is lamda expression of filter
 // lamda expression for Predicate interface

       Predicate <Integer> predicate = (i) -> i%2!=0; 

  // Consumer interface lamda expression

  Consumer<Integer> consumer = (i) -> System.out.println(i); 
          Stream <Integer >s1= nums.stream();
          s1.filter(predicate).forEach(consumer);

          // we can write use lamda expression of those interfaces directly into filter and map and foreach methods 

 Stream <Integer >s2= nums.stream();  // every stream can be used only onces

 s2.filter(i -> i%2!=0).map(value -> value*2).forEach((i) -> System.out.println(i));

 
    }
}
