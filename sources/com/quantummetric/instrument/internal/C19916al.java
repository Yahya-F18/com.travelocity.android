package com.quantummetric.instrument.internal;

import android.webkit.WebView;
import com.quantummetric.instrument.internal.C20044t;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* renamed from: com.quantummetric.instrument.internal.al */
/* loaded from: classes11.dex */
public final class C19916al {

    /* renamed from: com.quantummetric.instrument.internal.al$a */
    public interface a {
        /* renamed from: a */
        void mo56300a(WebView webView);
    }

    /* renamed from: a */
    private static Object m56294a(final Object obj, final WebView webView, final a aVar) {
        try {
            Class<?> cls = Class.forName("android.webkit.WebViewProvider");
            if (!cls.isAssignableFrom(obj.getClass())) {
                return obj;
            }
            return Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: com.quantummetric.instrument.internal.b0
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj2, Method method, Object[] objArr) {
                    return C19916al.m56295a(obj, webView, aVar, obj2, method, objArr);
                }
            });
        } catch (Throwable unused) {
            return obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ Object m56295a(Object obj, WebView webView, a aVar, Object obj2, Method method, Object[] objArr) throws Throwable {
        Object objInvoke = method.invoke(obj, objArr);
        if (method.getName().equals("init")) {
            try {
                Field declaredField = WebView.class.getDeclaredField("mProvider");
                declaredField.setAccessible(true);
                declaredField.set(webView, obj);
                declaredField.setAccessible(false);
            } catch (Exception unused) {
            }
            aVar.mo56300a(webView);
        }
        return objInvoke;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ Object m56296a(Object obj, a aVar, Object obj2, Method method, Object[] objArr) throws Throwable {
        Object objInvoke = method.invoke(obj, objArr);
        if (!method.getName().equals("createWebView") || objInvoke == null) {
            return objInvoke;
        }
        Object obj3 = objArr[0];
        return obj3 instanceof WebView ? m56294a(objInvoke, (WebView) obj3, aVar) : objInvoke;
    }

    /* renamed from: a */
    public static void m56297a(final C20044t.AnonymousClass3 anonymousClass3) {
        try {
            Class<?> cls = Class.forName("android.webkit.WebViewFactory");
            Method declaredMethod = cls.getDeclaredMethod("getProvider", null);
            declaredMethod.setAccessible(true);
            final Object objInvoke = declaredMethod.invoke(null, null);
            if (objInvoke == null) {
                return;
            }
            InvocationHandler invocationHandler = new InvocationHandler() { // from class: com.quantummetric.instrument.internal.c0
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) {
                    return C19916al.m56296a(objInvoke, anonymousClass3, obj, method, objArr);
                }
            };
            Class<?> cls2 = Class.forName("android.webkit.WebViewFactoryProvider");
            Object objNewProxyInstance = Proxy.newProxyInstance(cls2.getClassLoader(), new Class[]{cls2}, invocationHandler);
            Field declaredField = cls.getDeclaredField("sProviderInstance");
            declaredField.setAccessible(true);
            declaredField.set("sProviderInstance", objNewProxyInstance);
        } catch (Throwable unused) {
        }
    }
}
