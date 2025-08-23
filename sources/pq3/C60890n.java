package pq3;

import android.annotation.TargetApi;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.expedia.universalloginv2.navigation.ULScreensKt;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.ProxySelector;
import java.net.SocketException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* renamed from: pq3.n */
/* loaded from: classes11.dex */
public class C60890n implements InterfaceC60885i {
    @Override // pq3.InterfaceC60885i
    /* renamed from: a */
    public String mo55076a() {
        return "e94029";
    }

    @Override // pq3.InterfaceC60885i
    /* renamed from: b */
    public void mo55079b(Context context, C60886j c60886j) {
        BluetoothAdapter adapter;
        String str;
        WifiInfo connectionInfo;
        String macAddress = null;
        if (context.checkCallingOrSelfPermission(Build.VERSION.SDK_INT >= 31 ? "android.permission.BLUETOOTH_CONNECT" : "android.permission.BLUETOOTH") == 0) {
            try {
                adapter = ((BluetoothManager) context.getSystemService("bluetooth")).getAdapter();
            } catch (Throwable unused) {
            }
            String address = adapter != null ? adapter.getAddress() : null;
            c60886j.f242406a.put("BMACA", address);
        }
        if (context.checkCallingOrSelfPermission("android.permission.INTERNET") == 0) {
            try {
                String str2 = "{";
                String str3 = "";
                for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                    ArrayList<InetAddress> list = Collections.list(networkInterface.getInetAddresses());
                    if (list.size() > 0) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            if (!((InetAddress) it.next()).isLoopbackAddress()) {
                                String str4 = str2 + str3 + "\"" + networkInterface.getName() + "\":{\n\"ips\": [";
                                String str5 = "";
                                for (InetAddress inetAddress : list) {
                                    if (!inetAddress.isLoopbackAddress()) {
                                        str4 = str4 + str5 + "\"" + inetAddress.getHostAddress() + "\"";
                                        str5 = ",";
                                    }
                                }
                                str2 = str4 + "]}";
                                str3 = ", ";
                            }
                        }
                    }
                }
                str = str2 + "}";
            } catch (SocketException e14) {
                e14.printStackTrace();
                str = null;
            }
            c60886j.f242406a.put("NETS", str);
        }
        if (context.checkCallingOrSelfPermission("android.permission.ACCESS_WIFI_STATE") == 0) {
            try {
                WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
                if (wifiManager != null && wifiManager.isWifiEnabled() && (connectionInfo = wifiManager.getConnectionInfo()) != null) {
                    macAddress = connectionInfo.getMacAddress();
                }
            } catch (Throwable unused2) {
            }
            c60886j.f242406a.put("MACA", macAddress);
            if (context.checkCallingOrSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0) {
                try {
                    m190263d(c60886j, context);
                } catch (Exception unused3) {
                }
            }
        }
        c60886j.f242406a.put("APROXL", (("ftp " + m190262c("ftp://www.example.com/") + ";") + "http " + m190262c("http://www.example.com/") + ";") + "https " + m190262c("https://www.example.com/"));
        if (Build.VERSION.SDK_INT <= 29 && context.checkCallingOrSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(ULScreensKt.PHONE);
            String.valueOf(telephonyManager.getNetworkType());
            c60886j.f242406a.put("ANETTYPE", String.valueOf(telephonyManager.getNetworkType()));
        }
        if (context.checkCallingOrSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
            c60886j.f242406a.put("ADATANET", String.valueOf(((TelephonyManager) context.getSystemService(ULScreensKt.PHONE)).getDataNetworkType()));
        }
    }

    /* renamed from: c */
    public final String m190262c(String str) {
        try {
            return ProxySelector.getDefault().select(new URI(str)).toString();
        } catch (URISyntaxException unused) {
            return "";
        }
    }

    @TargetApi(27)
    /* renamed from: d */
    public final void m190263d(C60886j c60886j, Context context) {
        WifiInfo connectionInfo;
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        if (wifiManager == null || !wifiManager.isWifiEnabled()) {
            return;
        }
        if (context.checkCallingOrSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0 || context.checkCallingOrSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) {
            try {
                connectionInfo = wifiManager.getConnectionInfo();
            } catch (Exception unused) {
                connectionInfo = null;
            }
            if (connectionInfo != null) {
                String ssid = connectionInfo.getSSID();
                String bssid = connectionInfo.getBSSID();
                if (ssid != null && bssid != null && !ssid.equals("") && ssid.length() != 0 && !ssid.equals("<unknown ssid>") && !ssid.equals("0x")) {
                    try {
                        c60886j.f242406a.put("SSID", C60887k.m190260c(ssid.substring(1, ssid.length() - 1).getBytes()));
                    } catch (NullPointerException unused2) {
                    }
                }
                c60886j.f242406a.put("BSSID", bssid);
            }
        }
    }
}
