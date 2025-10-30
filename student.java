package practice;

 class teacher {
	public static void teach(String brand) {
		System.out.println(brand);
	}
}
	 class person extends teacher {
		public static void  pers(String brand ,String model) {
			teacher.teach("honda");
			System.out.println(brand);
			System.out.println(model);
		}
	}
	public class student {
		static int m=225;
	public static void main(String[] args) {
		person.pers("tayota","camry");
		System.out.println(m);
		
		
		
		}
	}

