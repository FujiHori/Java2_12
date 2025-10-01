import java.util.Scanner;

public class JudgePass {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		Warning warning = new Warning();
		
		String correctPass = "1234abc";
		int chance = 3;
		
		while( chance > 0 ) {
			warning.showPassCaution();
			System.out.println("あと" + chance + "回入力が可能です。");
			System.out.println("パスワードを入力してください：");
			String input = scanner.nextLine();
			
			if(input.equals(correctPass)) {
				System.out.println("ログインに成功しました！");
				scanner.close();
				return;
			} else {
				warning.showFailPass();
				chance--;
			}
			
		}
		
		warning.showLoginRock();
		
		scanner.close();
	}

}
