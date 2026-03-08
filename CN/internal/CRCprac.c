#include<stdio.h>
#include<string.h>
#define N strlen(gen_poly)
char data[28];
char check_value[28];
char gen_poly[10];
int dataLength,i,j;

void XOR(){
    for( j=1;j<N;j++){
        check_value[j]=((check_value[j]==gen_poly[j])?'0':'1');
    }
}

void crc(){
    for(i = 0 ;i < N ; i++){
        check_value[i]=data[i];
    }
    do{
    if(check_value[0]=='1') XOR();
    for( j=0;j<N-1;j++){
        check_value[j]=check_value[j+1];
    }
    check_value[j]=data[i++];
    }while(i<=dataLength+N-1);
}

void receiver(){
    printf("receiver\n");
    scanf("%s",data);
    printf("received %s\n",data);
    crc();
    for(i=0;(i<N-1)&&(check_value[i]!='1');i++)
    if(i<N-1) printf("no");
    else printf("yes");
}

int main(){
    printf("Enter data to send:\n");
    scanf("%s",data);
    printf("enter gen\n");
    scanf("%s",gen_poly);
    dataLength=strlen(data);
    for(i=dataLength;i<dataLength+N-1;i++)
        data[i]='0';
    
    printf("Data padded with zeroes %s\n",data);
    crc();
    printf("crc: %s\n ",check_value);
    for(i=dataLength;i<dataLength+N-1;i++){
        data[i]=check_value[i-dataLength];
    }
    printf("Final data: %s\n",data);
    receiver();
    return -1;
}