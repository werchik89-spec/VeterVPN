// ByeDPI (ciadpi) - DPI bypass library
// Simplified version for Android integration

#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>
#include <sys/socket.h>
#include <netinet/in.h>
#include <arpa/inet.h>

#include "ciadpi.h"
#include "dpi.h"
#include "common.h"

static ciadpi_context_t g_ctx = {0};

int ciadpi_init(const char* options) {
    memset(&g_ctx, 0, sizeof(ciadpi_context_t));
    
    // Parse options (simplified)
    // Default strategy: -s1 -o1 -Ar -o1 -At -f-1 -r1+s -As
    g_ctx.strategy = DPI_STRATEGY_DEFAULT;
    g_ctx.enabled = 1;
    
    return 0;
}

void ciadpi_cleanup() {
    if (g_ctx.enabled) {
        // Cleanup resources
        g_ctx.enabled = 0;
    }
}

int ciadpi_process_packet(const unsigned char* data, int len, 
                          unsigned char* output, int output_len) {
    if (!g_ctx.enabled) {
        if (len <= output_len) {
            memcpy(output, data, len);
            return len;
        }
        return -1;
    }
    
    // Apply DPI bypass transformations
    return dpi_transform(data, len, output, output_len, g_ctx.strategy);
}

int ciadpi_set_strategy(int strategy) {
    g_ctx.strategy = strategy;
    return 0;
}

int ciadpi_get_strategy() {
    return g_ctx.strategy;
}
