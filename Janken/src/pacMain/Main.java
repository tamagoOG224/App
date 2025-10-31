package pacMain;

import java.util.Random;
import java.util.Scanner;
import java.util.List;

public class Main 
{
    public static void main(String[] args) 
    {    	
    	//変数宣言
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();	//乱数使用の為
        int playerChoice = 0;			//プレイヤーの手
        int computerChoice = 0;			//敵の手
        int wins = 0; 					//現在連勝数
        int maxwins = 0; 				//最大連勝数
        
        //定数定義
        int goo = 0;					//グー
        int choki = 1;					//チョキ
        int par = 2;					//パー
        int resign = 3;					//降参

        
        List<String> handslist = List.of(goo +"：グー", choki+":チョキ", par+":パー" , resign+":降参");		//出せる手の一覧
        System.out.println("=== じゃんけんゲーム ===");	//タイトル表示

        //あんまやりたくないけど2重ループ
        while (true)
        {
        	while (true) 
        	{
        		try
        		{
        			System.out.println("手を選んでください：");
        			handslist.forEach(s -> System.out.println(s));	//出せる手の一覧全て表示
        			//System.out.println("0: " + hands[0] + " ," + "1: " + hands[1]+ ",2: " + hands[2]);
        			System.out.print("あなたの手（数字）を入力 → ");
        			playerChoice = Integer.parseInt(scanner.nextLine());
        			//正しい数値を入力しているなら次のステップへ
        			if (playerChoice >= 0 && playerChoice <= 3) break;
        			System.out.print("0〜3の数字を入力してください → ");
        		} 
        		//規定外の数値を入力した場合
        		catch (NumberFormatException e)
        		{
        			System.out.print("数字を入力してください → ");
        		}	
        	}
        	
        	//降参
        	if(playerChoice == resign)
        	{
        		//最大連勝数を表示して終了する
        		System.out.println("貴方の最大連勝数は: " + maxwins + "でした。お疲れさまでした！");
        		break;
        	}

        	//相手の手をランダムに選択(降参を出さないようにリストの数-1を範囲に設定すること)
        	computerChoice = random.nextInt(handslist.size()-1);

        	System.out.println("\nあなたの手: " + handslist.get(playerChoice));
        	System.out.println("コンピュータの手: " + handslist.get(computerChoice));
        	System.out.println("-----------------------------");

        	// 勝敗判定
        	//あいこ
        	if (playerChoice == computerChoice)
        	{
        		System.out.println("結果: あいこです！");
        	//勝ち
        	} else if ((playerChoice == goo && computerChoice == choki) ||
                   (playerChoice == choki && computerChoice == par) ||
                   (playerChoice == par && computerChoice == goo)) 
        	{
        		//連勝数更新処理
        		wins++;
        		System.out.println("結果: あなたの勝ちです！" + "現在連勝数:" + wins);
        		if(maxwins < wins)
        		{
        			maxwins = wins;
            		System.out.println("最大連勝数更新！" + maxwins);
        		}
        	//負け
        	} else {
        		System.out.println("結果: あなたの負けです！");
        		wins = 0;
        	}        
        }   
    	System.out.println("=============================");
    	scanner.close();
    }
}
