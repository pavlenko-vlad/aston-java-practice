package hw3;

interface Internet {
    void connect(String site);
}

class RealInternet implements Internet {
    public void connect(String site) {
        System.out.println("Прямое подключение к " + site);
    }
}

class ProxyInternet implements Internet {
    private RealInternet realInternet = new RealInternet();
    private static String[] banned = {"facebook.com", "youtube.com"};

    public void connect(String host) {
        if (isBlocked(host)) {
            System.out.println("DPI-Proxy: Обнаружен заблокированный ресурс. Маскируем запрос к " + host + "...");
            realInternet.connect("legit-site.com");
        } else {
            realInternet.connect(host);
        }
    }
    
    private boolean isBlocked(String host) {
        for (String b : banned) if (host.contains(b)) return true;
        return false;
    }
}

public class Proxy {
    public static void main(String[] args) {
        Internet net = new ProxyInternet();
        net.connect("google.com");
        net.connect("facebook.com");
    }
}
