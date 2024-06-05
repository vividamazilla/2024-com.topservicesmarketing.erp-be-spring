package com.topservicesmarketing.erp.common.util;

public class XORCryptoUtil {
	
	//["M",[["龍門第一城:City One Dragon",["第1座:Block 1",["1號機:Lift 1", "B3,B2,B1,G,1,2,3,5,10,11,12,13,14,15,16,17", "1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16", "103", "1577808000", ""]]]],[44,45]]
	//]$K$*]]$龋閆笪丆埈<Eor&Ihc&Btgaih$*]$笪7庡<Djiem&7$*]$7虙橙<Jo`r&7$*&$D5*D4*D7*A*7*4*5*3*76*77*74*75*72*73*70*71$*&$7*4*5*2*3*0*1*>*?*76*77*74*75*72*73*70$*&$765$*&$7311>6>666$*&$$[[[[*]22*23[[
		
	public static String doCrypto(String in,int key) {
		String out="";
		for (int j = 0; j < in.length(); j++) {
        	long i=Integer.toUnsignedLong((char)in.charAt(j));
 	       char e = (char)(key^(int)i);
        	
        	out+=e;
	}
		
		return out;
		
	}
	//加密
	public static String doEncoder(String in){
			String out=doCrypto(in, 6);
			return out;
			
		}
		//解密
		public static String doDecoder(String in){
			String out=doCrypto(in, 6);
			
			return out;
			
		}
	    public static void main(String[] args) {
	    	
	        String before = "[\"M\",[[\"龍門第一城:City One Dragon\",[\"第1座:Block 1\",[\"1號機:Lift 1\", \"B3,B2,B1,G,1,2,3,5,10,11,12,13,14,15,16,17\", \"1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16\", \"103\", \"1577808000\", \"\"]]]],[44,45]]";
	        String after = "]$K$*]]$龋閆笪丆埈<Eor&Ihc&Btgaih$*]$笪7庡<Djiem&7$*]$7虙橙<Jo`r&7$*&$D5*D4*D7*A*7*4*5*3*76*77*74*75*72*73*70*71$*&$7*4*5*2*3*0*1*>*?*76*77*74*75*72*73*70$*&$765$*&$7311>6>666$*&$$[[[[*]22*23[[";
	       String before1 = "]$T7$*&]]$G羢<G$*]$G+7栍<G+7B$*]$G+7+4梩<G+7+4R$*$0*1*>*?*76*7*4*5*2*3$*$0*3$*$46$*$弆姍旰闲$*$绕杙旰闲$*$vguuqitb$[*]$G+7+7梩<G+7+7R$*$0*1*>*?*76*7＊4＊5＊2＊3$*$0*3$*$46$*$弆姍旰闲$*$绕杙旰闲$*$vguuqitb$[[[[[";
	       String after1 = "";
	        String out=XORCryptoUtil.doEncoder(before);
	       String out1=XORCryptoUtil.doDecoder(before1);
	       
//	       System.out.println(out);
	       System.out.println(out1);

//	       System.out.println(out1.equals(before));
//	       System.out.println(out.equals(after));
	}
	
	
}
