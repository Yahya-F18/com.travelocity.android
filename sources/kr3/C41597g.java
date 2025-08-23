package kr3;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kr3.C41592d0;
import lr3.InterfaceC45131a;
import lr3.InterfaceC45132b;

/* compiled from: ButtonMerchant.java */
/* renamed from: kr3.g */
/* loaded from: classes11.dex */
public final class C41597g {

    /* renamed from: a */
    public static Executor f165354a = new ExecutorC41613w();

    /* renamed from: b */
    public static InterfaceC41593e f165355b = new C41595f(f165354a);

    /* renamed from: c */
    public static InterfaceC45131a f165356c = C41601k.m131133b();

    /* renamed from: d */
    public static ExecutorService f165357d = Executors.newSingleThreadExecutor();

    /* compiled from: ButtonMerchant.java */
    /* renamed from: kr3.g$a */
    public interface a {
        /* renamed from: a */
        void m131115a(@NonNull String str);
    }

    /* renamed from: a */
    public static InterfaceC45131a m131108a() {
        return f165356c;
    }

    /* renamed from: b */
    public static void m131109b(@NonNull Context context, @NonNull String str) {
        f165355b.mo131095a(m131111d(context), str);
        ((C41601k) m131108a()).m131134a(m131111d(context));
    }

    /* renamed from: c */
    public static InterfaceC45132b m131110c() {
        return C41609s.m131176c();
    }

    /* renamed from: d */
    public static InterfaceC41599i m131111d(Context context) {
        InterfaceC41615y interfaceC41615yM131194g = C41616z.m131194g(context.getApplicationContext());
        InterfaceC41605o interfaceC41605oM131112e = m131112e(context);
        return C41600j.m131129k(C41591d.m131087f(C41604n.m131143e("https://mobileapi.usebutton.com", interfaceC41605oM131112e.getUserAgent(), interfaceC41615yM131194g)), interfaceC41605oM131112e, m131110c(), interfaceC41615yM131194g, f165357d);
    }

    /* renamed from: e */
    public static InterfaceC41605o m131112e(Context context) {
        return C41606p.m131150g(context.getApplicationContext());
    }

    /* renamed from: f */
    public static void m131113f(@NonNull Context context, @NonNull InterfaceC41586a0 interfaceC41586a0) {
        f165355b.mo131096b(m131111d(context), m131112e(context), C41609s.m131176c(), context.getPackageName(), interfaceC41586a0);
    }

    /* renamed from: g */
    public static void m131114g(@NonNull Context context, @NonNull Intent intent) {
        f165355b.mo131097c(new C41592d0(context, m131111d(context), new C41592d0.a()), m131111d(context), m131112e(context), m131110c(), intent);
    }
}
