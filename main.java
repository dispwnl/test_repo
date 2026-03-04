public class HelloWorldTest {
    public static void main(String[] args) {
        System.out.println("--- Java 测试开始 ---");
        
        // 测试基础运算
        int a = 10;
        int b = 20;
        int sum = a + b;
        
        System.out.println("10 + 20 的结果是: " + sum);
        
        if (sum == 30) {
            System.out.println("状态: 运行正常 ✅");
        } else {
            System.out.println("状态: 出现异常 ❌");
        }
        
        System.out.println("--- 测试结束 ---");
    }
}