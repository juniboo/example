public class VariableTest {
    public static void main(String [] args){
        int count = 1;
        System.out.println("车到站点1时的人数为:" + count);
        count  = count + 2 - 1 ;
        System.out.println("车到站点2时的人数为:" + count);
        count = count + 2 - 1;
        System.out.println("车到站点3时的人数为:" + count);
        count= count - 1;
        System.out.println("车到站点4时的人数为:" + count);
        // 最后站点的人数是：
        count = count + 1;
        System.out.println("车到站点5时的人数为:" + count);
    }
}
