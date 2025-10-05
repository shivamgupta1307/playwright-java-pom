package OOPScon;


 interface MyInter
 {
	 void connect();
	 void disconnect();
 }
 class OracleDB implements MyInter
 {
	 public void connect()
	 
	
	 {
		 System.out.println("Connecting to oracle Database");
		 
	 }
 	 
	 public void disconnect() 
	 
	
	 {
		 System.out.println("Disconnected from Oracle"); 
	 }
 }
	 
 
 class SybaseDB implements MyInter
 {
	 public void connect() 
	
	 {
		 System.out.println("Connecting to sybase Database");
		 
	 }
	 
	 public void disconnect() {
	
	 {
		 System.out.println("DisConnecting from  Sybase");
	 }
 }
 
	 
class InterfaceData
 {

		public static void main(String args[])
		{
			MyInter Mi= MyInter();
				
					Mi.connect();
					Mi.disconnect();
		}

		private static MyInter MyInter() {
			// TODO Auto-generated method stub
			return null;
		}

		
 }	}

	
 

