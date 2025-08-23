package p617tb;

import android.webkit.CookieManager;
import com.google.gson.C19427e;
import com.google.gson.JsonSyntaxException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p668vb.AbstractC77524b;

/* renamed from: tb.b */
/* loaded from: classes12.dex */
public abstract class AbstractC72052b {
    /* renamed from: a */
    public static void m224855a(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String cookie = CookieManager.getInstance().getCookie(url);
        if (cookie != null) {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(cookie);
                AbstractC77524b.m243262b("mobile_sdk__device_cookies", new C19427e().m53917x(arrayList));
                AbstractC77524b.m243261a();
            } catch (Exception e14) {
                e14.printStackTrace();
            }
        }
    }

    /* renamed from: b */
    public static void m224856b(String hostURL) {
        Intrinsics.checkNotNullParameter(hostURL, "hostURL");
        try {
            String strM243261a = AbstractC77524b.m243261a();
            AbstractC77524b.m243261a();
            if (strM243261a != null) {
                List list = (List) new C19427e().m53907m(strM243261a, new C72051a().getType());
                CookieManager cookieManager = CookieManager.getInstance();
                cookieManager.setAcceptCookie(true);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    cookieManager.setCookie(hostURL, (String) it.next());
                    cookieManager.flush();
                }
            }
        } catch (JsonSyntaxException e14) {
            throw new RuntimeException(e14);
        }
    }
}
