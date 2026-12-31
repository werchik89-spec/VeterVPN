#ifndef CIADPI_H
#define CIADPI_H

#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct {
    int enabled;
    int strategy;
    void* internal;
} ciadpi_context_t;

// DPI strategies
#define DPI_STRATEGY_DEFAULT 0
#define DPI_STRATEGY_AGGRESSIVE 1
#define DPI_STRATEGY_STEALTH 2

int ciadpi_init(const char* options);
void ciadpi_cleanup(void);
int ciadpi_process_packet(const unsigned char* data, int len,
                          unsigned char* output, int output_len);
int ciadpi_set_strategy(int strategy);
int ciadpi_get_strategy(void);

#ifdef __cplusplus
}
#endif

#endif // CIADPI_H
