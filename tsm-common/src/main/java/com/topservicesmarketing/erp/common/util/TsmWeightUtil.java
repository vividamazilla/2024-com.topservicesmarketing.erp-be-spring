package com.topservicesmarketing.erp.common.util;

public class TsmWeightUtil {
    private static String mg[]={"毫克","公丝","mg"};
    private static String cg[]={"厘克","公毫","cg"};
    private static String dg[]={"分克","公厘","dg"};
    private static String g[]={"克","公分","g"};
    private static String dag[]={"十克","公钱","dag"};
    private  static String hg[]={"百克","公两","hg"};
    private  static String kg[]={"公斤","千克","kg"};
    private  static String q[]={"公担","q"};
    private  static String t[]={"吨","公吨","t"};
    private  static String[][] weightUtil={mg,cg,dg,g,dag,hg,kg,g,t};

    public static Double weightConversion(String str,String strTo){
        Integer indexStr=-1,indexStrTo=-1;
        indexStr=index(str.toLowerCase());
        indexStrTo=index(strTo.toLowerCase());
        if(indexStr<0 || indexStrTo<0) return -1.0;
        return Math.pow(10,indexStr-indexStrTo);
    }

    private static int index(String str){
        for (int i=0;i<weightUtil.length;i++){
            String[] st=weightUtil[i];
            for (int j=0;j<st.length;j++)
                if(st[j].equals(str)) return i;
        }
        return -1;
    }

}
