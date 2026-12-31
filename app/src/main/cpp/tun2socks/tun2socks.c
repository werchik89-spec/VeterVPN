// tun2socks - Route TUN interface to SOCKS5 proxy
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>
#include <sys/socket.h>
#include <netinet/in.h>
#include <arpa/inet.h>
#include <linux/if.h>
#include <linux/if_tun.h>
#include <fcntl.h>
#include <sys/ioctl.h>

static int tun_fd = -1;
static int socks_fd = -1;

int tun_create(char* dev) {
    struct ifreq ifr;
    int fd, err;
    
    if ((fd = open("/dev/net/tun", O_RDWR)) < 0) {
        return -1;
    }
    
    memset(&ifr, 0, sizeof(ifr));
    ifr.ifr_flags = IFF_TUN | IFF_NO_PI;
    
    if ((err = ioctl(fd, TUNSETIFF, (void*)&ifr)) < 0) {
        close(fd);
        return err;
    }
    
    strcpy(dev, ifr.ifr_name);
    tun_fd = fd;
    return fd;
}

int tun_read(unsigned char* buf, int len) {
    if (tun_fd < 0) return -1;
    return read(tun_fd, buf, len);
}

int tun_write(const unsigned char* buf, int len) {
    if (tun_fd < 0) return -1;
    return write(tun_fd, buf, len);
}

void tun_close() {
    if (tun_fd >= 0) {
        close(tun_fd);
        tun_fd = -1;
    }
}

int socks_connect(const char* host, int port) {
    struct sockaddr_in addr;
    int fd;
    
    fd = socket(AF_INET, SOCK_STREAM, 0);
    if (fd < 0) return -1;
    
    addr.sin_family = AF_INET;
    addr.sin_port = htons(port);
    inet_pton(AF_INET, host, &addr.sin_addr);
    
    if (connect(fd, (struct sockaddr*)&addr, sizeof(addr)) < 0) {
        close(fd);
        return -1;
    }
    
    socks_fd = fd;
    return fd;
}

void socks_close() {
    if (socks_fd >= 0) {
        close(socks_fd);
        socks_fd = -1;
    }
}
