package Array;
import java.util.Arrays;
import java.util.Scanner;
public class PalindromeChecker {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the size of the array:");
		int n= sc.nextInt();
		
		int [] ar = new int[n];
		System.out.println("Enter "+ n +" " + "integers:");
		for(int i= 0; i<n; i++)
		{
		ar[i] = sc.nextInt();
		}
		System.out.println("Array entered:"+ Arrays.toString(ar));
	
		if(checkPalindrome(ar))
		{
			System.out.println("✅ The given array is palindromic array");
		}
		else
		{
			System.out.println(" ❌ The given array is  not palindromic array");	
		}
		sc.close();
	
		
	}
	 public static boolean checkPalindrome(int [] ar)
	 {
		 int i= 0;
		 int j= ar.length-1;
		 for(; i<j; i++,j--)
		 {
			 if(ar[i]!=ar[j])
			 {
				return false;
			 }
		 }
		 return true;
	 }

	}


