#include <stdio.h>
#include <stdlib.h>
#include <stdbool.h>
#include <time.h>

#define WINDOW_SIZE 4
#define TOTAL_PACKETS 10
#define TIMEOUT 2

typedef struct {
    int seq_num;
    bool acked;
} Packet;

void simulateSenderReceiver() {
    Packet packets[TOTAL_PACKETS];
    int base = 0;
    int next_seq_num = 0;
    int packets_acked = 0;
    time_t send_times[WINDOW_SIZE];
    
    // Initialize packets
    for (int i = 0; i < TOTAL_PACKETS; i++) {
        packets[i].seq_num = i;
        packets[i].acked = false;
    }
    
    printf("Starting Sliding Window Protocol with Go-Back-N\n");
    printf("Window Size: %d, Total Packets: %d\n\n", WINDOW_SIZE, TOTAL_PACKETS);
    
    srand(time(NULL)); // Seed for random number generation
    
    while (packets_acked < TOTAL_PACKETS) {
        // Send packets within the window
        while (next_seq_num < base + WINDOW_SIZE && next_seq_num < TOTAL_PACKETS) {
            if (!packets[next_seq_num].acked) {
                printf("Sending packet %d\n", next_seq_num);
                send_times[next_seq_num % WINDOW_SIZE] = time(NULL);
            }
            next_seq_num++;
        }
        
        // Simulate receiving ACKs (with possible loss)
        for (int i = base; i < next_seq_num && i < TOTAL_PACKETS; i++) {
            if (!packets[i].acked) {
                // Simulate ACK loss (30% chance)
                if (rand() % 100 < 70) { // 70% chance ACK arrives
                    printf("ACK received for packet %d\n", i);
                    packets[i].acked = true;
                    packets_acked++;
                    
                    // Move window forward if base is acked
                    if (i == base) {
                        while (base < TOTAL_PACKETS && packets[base].acked) {
                            base++;
                        }
                        printf("Window moved. New base: %d\n", base);
                    }
                } else {
                    printf("ACK for packet %d lost!\n", i);
                }
            }
        }
        
        // Check for timeouts (Go-Back-N)
        for (int i = base; i < next_seq_num && i < TOTAL_PACKETS; i++) {
            if (!packets[i].acked && difftime(time(NULL), 
            send_times[i % WINDOW_SIZE]) > TIMEOUT) {
                printf("Timeout for packet %d. Go back to %d\n", i, base);
                next_seq_num = base; // Go back to base
                break;
            }
        }
        
        printf("Current window: [%d-%d]\n\n", base, 
            (base + WINDOW_SIZE - 1) < TOTAL_PACKETS ? 
            (base + WINDOW_SIZE - 1) : TOTAL_PACKETS - 1);
    }
    
    printf("All packets successfully transmitted and acknowledged!\n");
}

int main() {
    simulateSenderReceiver();
    return 0;
}
