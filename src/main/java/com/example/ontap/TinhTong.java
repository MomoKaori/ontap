package com.example.ontap;

public class TinhTong {
    public static  int tinhTong(int soDau, int soCuoi){
        int sum=0;
        for (int i=soDau;i<=soCuoi;i++){
                sum+=i;
        }
        return sum;
    }
}
