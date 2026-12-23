package NewerProgram;

import java.util.Scanner;

public class Test {
	public static void main(String[] args) {
		double numberA,numberB,result;
		String option;

		result=0;

//		界面逻辑
		Scanner input =new Scanner(System.in);
		System.out.println("请输入A的值");
		numberA=input.nextDouble();
		System.out.println("请输入B的值");
		numberB=input.nextDouble();
//		获取回车
		input.nextLine();
		System.out.println("请输入运算符");
		option=input.nextLine();

//		业务逻辑
		switch (option){
			case "+":{
				result=numberA+numberB;
				break;
			}
			case "-":{
				result=numberA-numberB;
				break;
			}
		}
		System.out.println("结果为："+result);
//		关闭输入，释放相关资源
		input.close();
	}
}
