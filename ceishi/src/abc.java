import java.util.*;
public class abc {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("请输入你的名字：");
        String name=scanner.nextLine();
        if(name.equals("小明")){
            mingcuoti.tongji();
        } else if (name.equals("小红")) {
            hongcuoti.tongji();
        }else{
            System.out.println("错误");
        }
    }
}
class mingcuoti {
    public static void tongji(){
       Map<String,Integer> cuoti=new HashMap<>();
        cuoti.put("math",55);
        cuoti.put("English",20);
        cuoti.put("Chinese",10);
        cuoti.put("chemistry",30);
        int a=0;
        String d=null;
        Scanner scanner=new Scanner(System.in);
        for(int i=1;i<=4;i++){
        System.out.println("请输入科目：");
        String kemu= scanner.nextLine();
        scanner.nextLine();
        System.out.println("请输入错题数：");
        int c= scanner.nextInt();
        scanner.nextLine();
        for(String name: cuoti.keySet()){
            if(kemu.equals(name)){
                cuoti.put(name,cuoti.get(name)+c);
                break;
            }
        }
        }
        for(String name: cuoti.keySet()){
            int b=cuoti.get(name);
            if(a<b){
                a=b;
                d=name;
            }
        }
        System.out.println(d+":"+a);
    }
}
class hongcuoti{
    public static void tongji(){
        Map<String,Integer> cuoti=new HashMap<>();
        cuoti.put("math",0);
        cuoti.put("English",0);
        cuoti.put("Chinese",0);
        cuoti.put("chemistry",0);
        int a=0;
        String d=null;
        Scanner scanner=new Scanner(System.in);
        for(int i=1;i<=4;i++){
            System.out.println("请输入科目：");
            String kemu= scanner.nextLine();
            scanner.nextLine();
            System.out.println("请输入错题数：");
            int c= scanner.nextInt();
            scanner.nextLine();
            for(String name: cuoti.keySet()){
                if(kemu.equals(name)){
                    cuoti.put(name,cuoti.get(name)+c);
                    break;
                }
            }
        }
        for(String name: cuoti.keySet()){
            int b=cuoti.get(name);
            if(a<b){
                a=b;
                d=name;
            }
        }
        System.out.println(d+":"+a);
    }
}
