package array;

public class DuplicateElement_Present_or_Not {

	public static void main(String[] args) {
			// TODO Auto-generated method stub

			int a[]={2,50,2,1};
			
			if(isDupElePre(a)) {
		
				System.out.println("Present: "+dup);
			}else {
				System.out.println("Not Present: ");
			}
		} 
	static	int dup;
		public static boolean isDupElePre(int [] a) {
			
		 dup=a[0];
		
			for (int i = 0; i < a.length; i++) {
				
			    for (int j = i + 1; j < a.length; j++) {
			        if (a[i] == a[j]) {
			            return true;
			        }
			    }
			}
			
			
			return false;
		}
	}

	
	
	


