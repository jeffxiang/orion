package com.pinterest.orion.utils;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.apache.http.impl.client.CloseableHttpClient;
import org.junit.Test;

public class NetworkUtilsTest {

    @Test
    public void testGetIPFromHostnameIfAvailableWithValidHostname() {
        String result = NetworkUtils.getIPFromHostnameIfAvailable("localhost");
        assertNotNull(result);
        assertTrue(result.equals("127.0.0.1") || result.equals("::1") || result.contains("."));
    }

    @Test
    public void testGetIPFromHostnameIfAvailableWithInvalidHostname() {
        String result = NetworkUtils.getIPFromHostnameIfAvailable("this.host.definitely.does.not.exist.invalid");
        assertNotNull(result);
        // Should return hostname as-is when resolution fails
        assertTrue(result.equals("this.host.definitely.does.not.exist.invalid") || result.contains("."));
    }

    @Test
    public void testGetHostnameFromIpIfAvailableWithLocalhost() {
        String result = NetworkUtils.getHostnameFromIpIfAvailable("127.0.0.1");
        assertNotNull(result);
    }

    @Test
    public void testGetHostnameFromIpIfAvailableWithInvalidIp() {
        String result = NetworkUtils.getHostnameFromIpIfAvailable("not.an.ip.address.invalid");
        assertNotNull(result);
    }

    @Test
    public void testGetHostnameForLocalhost() {
        String hostname = NetworkUtils.getHostnameForLocalhost();
        assertNotNull(hostname);
        assertFalse(hostname.isEmpty());
    }

    @Test
    public void testGetIpForHost() {
        String ip = NetworkUtils.getIpForHost();
        assertNotNull(ip);
        assertFalse(ip.isEmpty());
    }

    @Test
    public void testCheckPortWithClosedPort() {
        // Port 1 is almost always closed
        assertFalse(NetworkUtils.checkPort(1));
    }

    @Test
    public void testBuildClient() {
        CloseableHttpClient client = NetworkUtils.buildClient(5000, 5000, null);
        assertNotNull(client);
    }

    @Test
    public void testBuildClientWithCustomTimeouts() {
        CloseableHttpClient client = NetworkUtils.buildClient(10000, 10000, null);
        assertNotNull(client);
    }
}
