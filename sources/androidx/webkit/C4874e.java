package androidx.webkit;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import p282h8.C31499b;
import p282h8.C31509l;
import p282h8.C31510m;
import p282h8.C31511n;
import p282h8.InterfaceC31512o;

/* compiled from: WebViewCompat.java */
/* renamed from: androidx.webkit.e */
/* loaded from: classes12.dex */
public class C4874e {

    /* renamed from: a */
    public static final Uri f26742a = Uri.parse("*");

    /* renamed from: b */
    public static final Uri f26743b = Uri.parse("");

    /* renamed from: a */
    public static WebViewProviderBoundaryInterface m23260a(WebView webView) {
        return m23263d().createWebView(webView);
    }

    /* renamed from: b */
    public static PackageInfo m23261b() {
        return C31499b.m93693a();
    }

    /* renamed from: c */
    public static PackageInfo m23262c(@NonNull Context context) {
        PackageInfo packageInfoM23261b = m23261b();
        return packageInfoM23261b != null ? packageInfoM23261b : m23264e(context);
    }

    /* renamed from: d */
    public static InterfaceC31512o m23263d() {
        return C31510m.m93707d();
    }

    @SuppressLint({"PrivateApi"})
    /* renamed from: e */
    public static PackageInfo m23264e(Context context) {
        try {
            String str = (String) Class.forName("android.webkit.WebViewUpdateService").getMethod("getCurrentWebViewPackageName", null).invoke(null, null);
            if (str == null) {
                return null;
            }
            return context.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException | ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: f */
    public static C31511n m23265f(WebView webView) {
        return new C31511n(m23260a(webView));
    }

    /* renamed from: g */
    public static boolean m23266g() {
        if (C31509l.f118114R.mo93692c()) {
            return m23263d().getStatics().isMultiProcessEnabled();
        }
        throw C31509l.m93701a();
    }

    /* renamed from: h */
    public static void m23267h(@NonNull WebView webView, @NonNull String str) {
        if (!C31509l.f118128c0.mo93692c()) {
            throw C31509l.m93701a();
        }
        m23265f(webView).m93709a(str);
    }
}
