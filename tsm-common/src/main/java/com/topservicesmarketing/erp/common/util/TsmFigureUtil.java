package com.topservicesmarketing.erp.common.util;

import java.math.BigDecimal;

public class TsmFigureUtil {
    /**
     *
     * @param p periodic payment/ present value
     * @param r rate of return
     * @param n number of periods
     * @return
     */
    public static BigDecimal PV(double p, double r, int n){
        if(r == 0)
            return new BigDecimal(p * n);
        if (n == 0)
            return  new BigDecimal(0);
//        fv = p*((1-(1+r)^n)/r)
//        pv = fv * (1/(1+r)^n)
//        return new BigDecimal(p*((1-rr)/r)).multiply(new BigDecimal(1/rr));
//        Pv=（C/r) * [ 1-1/ (1+r)^t ]
//        double pv1 = pmt/rate*(1-1/Math.pow(1+rate, nper));
//        Pv=（C/r) * [ 1-1/ (1+r)^t ] (1+r)
//        double pv2 = pmt/rate*(1-1/Math.pow(1+rate, nper))*(1+rate);
//        FV=（C/r) * [ 1/ (1+r)^t - 1 ]
//        FV=（C/r) * [ (1+r)^t - 1 ] (1+r)
         double rr = Math.pow(1 + r, n);
         return new BigDecimal(p/r).multiply(new BigDecimal(1-1/rr)).multiply(new BigDecimal(1+r)).abs();
    }

    /**
     * 计算月供
     * @param rate 年利率 年利率除以12就是月利率
     * @param term 贷款期数，单位月
     * @param financeAmount  贷款金额
     * @return
     */
    private double PMT(double rate,double term,double financeAmount)
    {
        double v = (1+(rate/12));
        double t = (-(term/12)*12);
        double result=(financeAmount*(rate/12))/(1-Math.pow(v,t));
        return result;
    }
}
