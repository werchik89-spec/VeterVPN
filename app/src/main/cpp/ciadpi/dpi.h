#ifndef DPI_H
#define DPI_H

#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

#define DPI_STRATEGY_DEFAULT 0
#define DPI_STRATEGY_AGGRESSIVE 1
#define DPI_STRATEGY_STEALTH 2

int dpi_transform(const unsigned char* input, int input_len,
                  unsigned char* output, int output_len, int strategy);
int dpi_apply_default(unsigned char* data, int len);
int dpi_apply_aggressive(unsigned char* data, int len);
int dpi_apply_stealth(unsigned char* data, int len);

#ifdef __cplusplus
}
#endif

#endif // DPI_H
