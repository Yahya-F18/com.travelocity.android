package com.affirm.android;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import com.expedia.bookings.utils.Constants;
import java.util.Vector;

/* loaded from: classes12.dex */
public final class CookiesUtil {
    private CookiesUtil() {
    }

    private static void clearCookieByUrl(String str, CookieManager cookieManager, CookieSyncManager cookieSyncManager) {
        String host = Uri.parse(str).getHost();
        clearCookieByUrlInternal(str, cookieManager, cookieSyncManager);
        clearCookieByUrlInternal("http://." + host, cookieManager, cookieSyncManager);
        clearCookieByUrlInternal("https://." + host, cookieManager, cookieSyncManager);
    }

    private static void clearCookieByUrlInternal(String str, CookieManager cookieManager, CookieSyncManager cookieSyncManager) {
        Vector<String> cookieNamesByUrl = getCookieNamesByUrl(cookieManager.getCookie(str));
        if (cookieNamesByUrl == null || cookieNamesByUrl.isEmpty()) {
            return;
        }
        int size = cookieNamesByUrl.size();
        for (int i14 = 0; i14 < size; i14++) {
            cookieManager.setCookie(str, cookieNamesByUrl.get(i14) + "=-1");
        }
        cookieManager.flush();
    }

    public static void clearCookies(Context context) {
        CookieManager cookieManager = CookieManager.getInstance();
        CookieSyncManager cookieSyncManagerCreateInstance = CookieSyncManager.createInstance(context);
        clearCookieByUrl(Constants.HTTPS_PREFIX + AffirmPlugins.get().promoUrl(), cookieManager, cookieSyncManagerCreateInstance);
        clearCookieByUrl(Constants.HTTPS_PREFIX + AffirmPlugins.get().checkoutUrl(), cookieManager, cookieSyncManagerCreateInstance);
    }

    private static Vector<String> getCookieNamesByUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split(";");
        int length = strArrSplit.length;
        for (int i14 = 0; i14 < length; i14++) {
            strArrSplit[i14] = strArrSplit[i14].trim();
        }
        Vector<String> vector = new Vector<>();
        for (String str2 : strArrSplit) {
            if (!TextUtils.isEmpty(str2) && str2.contains("=")) {
                vector.add(str2.split("=")[0]);
            }
        }
        if (vector.isEmpty()) {
            return null;
        }
        return vector;
    }
}
