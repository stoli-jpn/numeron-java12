package nume3;

public class Main {
	public static void main(String[] args) {
		/*
		 * ぬめろん3ケタバージョンだよ
		 * 重複しないランダムの3つの数字をつくる
		 * ユーザーからの数値の入力を受け付け、桁ごとに分解してランダム数と比べる
		 * 桁と数があってたらHIT、数だけあってたらBLOW
		 * 10回当たらなかったらゲームオーバーにする
		 * 想定外の入力が4回あったらゲームオーバーにする
		 * 想定外の入力は、当たらなかった回数に含まれないようにする
		 * 
		 */
		
		//gameover回までに当たらなかったらゲームオーバー
		int gameover = 10;
		//penalty回言うこと聞かなかったらゲームオーバー
		int penalty = 4;
		
		
		//ランダムで重複しない3つの数字を生成
		int a1 = new java.util.Random().nextInt(10);
		int a2 = new java.util.Random().nextInt(10);
		while (a2 == a1) {
			a2 = new java.util.Random().nextInt(10);
		}
		int a3 = new java.util.Random().nextInt(10);
		while ((a3 == a1) || (a3 == a2)) {
			a3 = new java.util.Random().nextInt(10);
		}
		
		
		//答えとなる数列を生成
		String as1 = String.valueOf(a1);
		String as2 = String.valueOf(a2);
		String as3 = String.valueOf(a3);
		int ans = Integer.parseInt(as1+as2+as3);
		
		//デバッグ用答え表示
		//System.out.println(as1 + as2 + as3);
		
		//ゲーム開始時の案内表示
		System.out.print("ぬめろんだよ\n3文字の数列を当ててね" + "\n" + gameover + "回以内に当てられるかな？\n被らない3つの数列を入れてね");
		
		
		//4字以上,重複 の場合のゲームオーバーフラグ
		int j = 0;
		
		//for文開始
		for (int i = 0; i < gameover ; i++) {
			if (j == penalty) {
				System.out.print("\nもう知らない！");
				break;
			}
			
		//入力受付、それぞれの桁を分解
			System.out.print("\n＞");
			int guess = new java.util.Scanner(System.in).nextInt();
			int g3 = (guess % 10);
			int g2 = ((guess % 100) - g3) / 10;
			int g1 = ((guess % 1000) - g2) / 100;
			
		//4文字以上,重複判定、全体回数増減なし、ゲームオーバー判定あり
			if (guess > 999) {
				System.out.print("数字が多いよ");
				j++;
				i--;
				continue;
			}
			
			if (g1 == g2 || g1 == g3 || g2 == g3) {
				System.out.print("被ってるよ");
				j++;
				i--;
				continue;
			}
			
			
		//認識した数値の表示
			String gs1 = String.valueOf(g1);
			String gs2 = String.valueOf(g2);
			String gs3 = String.valueOf(g3);
			//System.out.println(gs1+gs2+gs3);
			
			
		//HITとBROWの判定と表示
			int h = 0;
			int b = 0;
			if (g1 == a1) {h++;}
			else if (g1 == a2 || g1 == a3 ) {b++;}
			if (g2 == a2) {h++;}
			else if (g2 == a1 || g2 == a3) {b++;}
			if (g3 == a3) {h++;}
			else if (g3 == a1 || g3 == a2) {b++;}
			if (h > 0) {
				System.out.print(h + "HIT！");
			}if (b > 0) {
				System.out.print(b + "BLOW！");
			}if (h == 0 && b == 0) {
				System.out.print("そういうときもある");
			}
			
		//正解判定と表示
			if (guess == ans) {
				System.out.print("\nおめおめのおめ！");
				break;
			}else if (i == gameover - 1) {
				System.out.print("\nざんねん！");
				break;
		
			}else {
				continue;
			}
		}
		
		//ゲームオーバーと答え合わせ
		System.out.print("\n正解は" + as1 + as2 + as3 + "でした！");
		
	}
}
