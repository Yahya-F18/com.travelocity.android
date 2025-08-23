package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.internal.components.network.http.exceptions.HttpException;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import io.ably.lib.http.HttpConstants;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public final class AFd1jSDK {
    private final int getRevenue;

    public AFd1jSDK(int i14) {
        this.getRevenue = i14;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[SYNTHETIC] */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String getMediationNetwork(java.net.HttpURLConnection r11) throws java.lang.Throwable {
        /*
            java.lang.String r1 = ""
            r2 = 0
            java.io.InputStream r11 = r11.getInputStream()     // Catch: java.lang.Throwable -> L8 java.lang.Exception -> Ld
            goto L2b
        L8:
            r0 = move-exception
            r11 = r0
            r0 = r2
            goto L6a
        Ld:
            r0 = move-exception
            r6 = r0
            java.io.InputStream r11 = r11.getErrorStream()     // Catch: java.lang.Throwable -> L8
            com.appsflyer.AFLogger r3 = com.appsflyer.AFLogger.INSTANCE     // Catch: java.lang.Throwable -> L8
            com.appsflyer.internal.AFg1cSDK r4 = com.appsflyer.internal.AFg1cSDK.HTTP_CLIENT     // Catch: java.lang.Throwable -> L8
            java.lang.String r0 = r6.getMessage()     // Catch: java.lang.Throwable -> L8
            if (r0 == 0) goto L23
            java.lang.String r0 = r6.getMessage()     // Catch: java.lang.Throwable -> L8
            r5 = r0
            goto L24
        L23:
            r5 = r1
        L24:
            r9 = 0
            r10 = 0
            r7 = 0
            r8 = 0
            r3.mo35007e(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L8
        L2b:
            if (r11 != 0) goto L2e
            return r1
        L2e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8
            r0.<init>()     // Catch: java.lang.Throwable -> L8
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L8
            java.nio.charset.Charset r3 = java.nio.charset.Charset.defaultCharset()     // Catch: java.lang.Throwable -> L8
            r1.<init>(r11, r3)     // Catch: java.lang.Throwable -> L8
            java.io.BufferedReader r11 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L66
            r11.<init>(r1)     // Catch: java.lang.Throwable -> L66
            r2 = 1
        L42:
            java.lang.String r3 = r11.readLine()     // Catch: java.lang.Throwable -> L50
            if (r3 == 0) goto L5b
            if (r2 != 0) goto L56
            r2 = 10
            r0.append(r2)     // Catch: java.lang.Throwable -> L50
            goto L56
        L50:
            r0 = move-exception
            r2 = r0
            r0 = r11
            r11 = r2
        L54:
            r2 = r1
            goto L6a
        L56:
            r0.append(r3)     // Catch: java.lang.Throwable -> L50
            r2 = 0
            goto L42
        L5b:
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L50
            r1.close()
            r11.close()
            return r0
        L66:
            r0 = move-exception
            r11 = r0
            r0 = r2
            goto L54
        L6a:
            if (r2 == 0) goto L6f
            r2.close()
        L6f:
            if (r0 == 0) goto L74
            r0.close()
        L74:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFd1jSDK.getMediationNetwork(java.net.HttpURLConnection):java.lang.String");
    }

    public final AFd1aSDK<String> getMonetizationNetwork(AFd1cSDK aFd1cSDK) throws IOException {
        Throwable th4;
        byte[] revenue;
        HttpURLConnection httpURLConnection;
        long jCurrentTimeMillis = System.currentTimeMillis();
        HttpURLConnection httpURLConnection2 = null;
        BufferedOutputStream bufferedOutputStream = null;
        try {
            revenue = aFd1cSDK.getRevenue();
            StringBuilder sb4 = new StringBuilder();
            sb4.append(aFd1cSDK.getRevenue);
            sb4.append(":");
            sb4.append(aFd1cSDK.getMonetizationNetwork);
            StringBuilder sb5 = new StringBuilder(sb4.toString());
            byte[] revenue2 = aFd1cSDK.getRevenue();
            if (aFd1cSDK.getCurrencyIso4217Code() && revenue2 != null) {
                String str = aFd1cSDK.AFAdRevenueData() ? "<encrypted>" : new String(revenue2, Charset.defaultCharset());
                sb5.append("\n payload: ");
                sb5.append(str);
            }
            for (Map.Entry<String, String> entry : aFd1cSDK.AFAdRevenueData.entrySet()) {
                sb5.append("\n ");
                sb5.append(entry.getKey());
                sb5.append(": ");
                sb5.append(entry.getValue());
            }
            StringBuilder sb6 = new StringBuilder("[");
            sb6.append(aFd1cSDK.hashCode());
            sb6.append("] ");
            sb6.append((Object) sb5);
            AFLogger.INSTANCE.m35063d(AFg1cSDK.HTTP_CLIENT, sb6.toString());
            httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(aFd1cSDK.getMonetizationNetwork).openConnection()));
        } catch (Throwable th5) {
            th4 = th5;
        }
        try {
            httpURLConnection.setRequestMethod(aFd1cSDK.getRevenue);
            if (aFd1cSDK.getMonetizationNetwork()) {
                httpURLConnection.setUseCaches(false);
            }
            if (!aFd1cSDK.component3()) {
                httpURLConnection.setInstanceFollowRedirects(false);
            }
            int i14 = this.getRevenue;
            int i15 = aFd1cSDK.component4;
            if (i15 != -1) {
                i14 = i15;
            }
            httpURLConnection.setConnectTimeout(i14);
            httpURLConnection.setReadTimeout(i14);
            httpURLConnection.addRequestProperty(HttpConstants.Headers.CONTENT_TYPE, aFd1cSDK.AFAdRevenueData() ? "application/octet-stream" : HttpConstants.ContentTypes.JSON);
            for (Map.Entry<String, String> entry2 : aFd1cSDK.AFAdRevenueData.entrySet()) {
                httpURLConnection.setRequestProperty(entry2.getKey(), entry2.getValue());
            }
            if (revenue != null) {
                httpURLConnection.setDoOutput(true);
                StringBuilder sb7 = new StringBuilder();
                sb7.append(revenue.length);
                httpURLConnection.setRequestProperty(HttpConstants.Headers.CONTENT_LENGTH, sb7.toString());
                try {
                    BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(httpURLConnection.getOutputStream());
                    try {
                        bufferedOutputStream2.write(revenue);
                        bufferedOutputStream2.close();
                    } catch (Throwable th6) {
                        th = th6;
                        bufferedOutputStream = bufferedOutputStream2;
                        if (bufferedOutputStream != null) {
                            bufferedOutputStream.close();
                        }
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
            }
            boolean z14 = httpURLConnection.getResponseCode() / 100 == 2;
            String mediationNetwork = aFd1cSDK.getMediationNetwork() ? getMediationNetwork(httpURLConnection) : "";
            AFd1hSDK aFd1hSDK = new AFd1hSDK(System.currentTimeMillis() - jCurrentTimeMillis);
            StringBuilder sb8 = new StringBuilder("response code:");
            sb8.append(httpURLConnection.getResponseCode());
            sb8.append(" ");
            sb8.append(httpURLConnection.getResponseMessage());
            sb8.append("\n body:");
            sb8.append(mediationNetwork);
            sb8.append("\n took ");
            sb8.append(aFd1hSDK.getRevenue);
            sb8.append("ms");
            String string = sb8.toString();
            AFLogger aFLogger = AFLogger.INSTANCE;
            AFg1cSDK aFg1cSDK = AFg1cSDK.HTTP_CLIENT;
            StringBuilder sb9 = new StringBuilder("[");
            sb9.append(aFd1cSDK.hashCode());
            sb9.append("] ");
            sb9.append(string);
            aFLogger.m35063d(aFg1cSDK, sb9.toString());
            HashMap map = new HashMap(httpURLConnection.getHeaderFields());
            map.remove(null);
            AFd1aSDK<String> aFd1aSDK = new AFd1aSDK<>(mediationNetwork, httpURLConnection.getResponseCode(), z14, map, aFd1hSDK);
            httpURLConnection.disconnect();
            return aFd1aSDK;
        } catch (Throwable th8) {
            th4 = th8;
            httpURLConnection2 = httpURLConnection;
            try {
                AFd1hSDK aFd1hSDK2 = new AFd1hSDK(System.currentTimeMillis() - jCurrentTimeMillis);
                StringBuilder sb10 = new StringBuilder("error: ");
                sb10.append(th4);
                sb10.append("\n took ");
                sb10.append(aFd1hSDK2.getRevenue);
                sb10.append("ms");
                String string2 = sb10.toString();
                AFLogger aFLogger2 = AFLogger.INSTANCE;
                AFg1cSDK aFg1cSDK2 = AFg1cSDK.HTTP_CLIENT;
                StringBuilder sb11 = new StringBuilder("[");
                sb11.append(aFd1cSDK.hashCode());
                sb11.append("] ");
                sb11.append(string2);
                aFLogger2.m35067e(aFg1cSDK2, sb11.toString(), th4, false, false, false);
                throw new HttpException(th4, aFd1hSDK2);
            } catch (Throwable th9) {
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                throw th9;
            }
        }
    }
}
