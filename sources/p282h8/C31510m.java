package p282h8;

import androidx.annotation.NonNull;
import ex3.C25966a;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* compiled from: WebViewGlueCommunicator.java */
/* renamed from: h8.m */
/* loaded from: classes12.dex */
public class C31510m {

    /* compiled from: WebViewGlueCommunicator.java */
    /* renamed from: h8.m$a */
    public static class a {

        /* renamed from: a */
        public static final C31514q f118159a = new C31514q(C31510m.m93707d().getWebkitToCompatConverter());
    }

    /* compiled from: WebViewGlueCommunicator.java */
    /* renamed from: h8.m$b */
    public static class b {

        /* renamed from: a */
        public static final InterfaceC31512o f118160a = C31510m.m93704a();
    }

    @NonNull
    /* renamed from: a */
    public static InterfaceC31512o m93704a() {
        try {
            return new C31513p((WebViewProviderFactoryBoundaryInterface) C25966a.m76927a(WebViewProviderFactoryBoundaryInterface.class, m93705b()));
        } catch (ClassNotFoundException unused) {
            return new C31504g();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e14) {
            throw new RuntimeException(e14);
        }
    }

    /* renamed from: b */
    public static InvocationHandler m93705b() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, m93708e()).getDeclaredMethod("createWebViewProviderFactory", null).invoke(null, null);
    }

    @NonNull
    /* renamed from: c */
    public static C31514q m93706c() {
        return a.f118159a;
    }

    @NonNull
    /* renamed from: d */
    public static InterfaceC31512o m93707d() {
        return b.f118160a;
    }

    @NonNull
    /* renamed from: e */
    public static ClassLoader m93708e() {
        return C31500c.m93694a();
    }
}
