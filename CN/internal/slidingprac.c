#include <stdio.h>
#include <stdlib.h>
#include <stdbool.h>
#include <time.h>

#define TOTAL_PACKETS 10
#define WINDOW_SIZE 4
#define TIMEOUT 2

typedef struct
{
    int seq_num;
    bool acked;
    /* data */
} Packet;

void simulateSender()
{
    int base = 0;
    int next_seq_num = 0;
    int packets_acked = 0;
    time_t send_time[WINDOW_SIZE];
    Packet packets[TOTAL_PACKETS];

    for (int i = 0; i < TOTAL_PACKETS; i++)
    {
        packets[i].seq_num = i;
        packets[i].acked = false;
    }
    srand(time(NULL));
    while (packets_acked < TOTAL_PACKETS)
    {
        while (next_seq_num < base + WINDOW_SIZE && next_seq_num < TOTAL_PACKETS)
        {
            if (!packets[next_seq_num].acked)
            {
                printf("Sending packet %d\n", next_seq_num);
                send_time[next_seq_num % WINDOW_SIZE] = time(NULL);
            }
            next_seq_num++;
        }

        for (int i = base; i < next_seq_num && i < TOTAL_PACKETS; i++)
        {
            if (!packets[i].acked)
            {
                if (rand() % 100 < 70)
                {
                    printf("Received ACK: %d", i);
                    packets[i].acked = true;
                    packets_acked++;
                    if (i == base)
                    {
                        while (base < TOTAL_PACKETS && packets[base].acked)
                            base++;
                        printf("new base %d", base);
                    }
                }
                else
                {
                    printf("ACK LOST for %d", i);
                }
            }
        }
        for (int i = base; i < next_seq_num && i < TOTAL_PACKETS; i++)
            {
                if (!packets[i].acked && difftime(send_time[i%WINDOW_SIZE], time(NULL) > TIMEOUT))
                {
                    printf("Timeout for packet %d fo back to %d", i, base);
                    next_seq_num = base;
                    break;
                }
            }

            printf("Current window is %d-%d", base, base + WINDOW_SIZE - 1 < TOTAL_PACKETS ? base + WINDOW_SIZE - 1 : TOTAL_PACKETS - 1);
        }
        printf("COMPLETED");
    
}

int main()
{
    simulateSender();
    return -1;
}