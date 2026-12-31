cmake_minimum_required(VERSION 3.18.1)
project("vetervpn")

set(CMAKE_CXX_STANDARD 17)

# Add ciadpi source
add_library(ciadpi SHARED
    ciadpi/ciadpi.c
    ciadpi/dpi.c
    ciadpi/dpi.h
    ciadpi/common.c
    ciadpi/common.h
)

# Add tun2socks source
add_library(tun2socks SHARED
    tun2socks/tun2socks.c
)

# Link libraries
target_link_libraries(ciadpi log)
target_link_libraries(tun2socks log)
