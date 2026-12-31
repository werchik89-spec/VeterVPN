#ifndef COMMON_H
#define COMMON_H

#include <stddef.h>

#ifdef __cplusplus
extern "C" {
#endif

void* safe_malloc(size_t size);
void safe_free(void* ptr);

#ifdef __cplusplus
}
#endif

#endif // COMMON_H
