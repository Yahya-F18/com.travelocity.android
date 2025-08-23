package kr3;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.TimeUnit;

/* compiled from: IdentifierForAdvertiserProvider.java */
/* renamed from: kr3.v */
/* loaded from: classes11.dex */
public class C41612v {

    /* renamed from: c */
    public static final long f165421c = TimeUnit.HOURS.toMillis(1);

    /* renamed from: a */
    public final Context f165422a;

    /* renamed from: b */
    public C41596f0<a> f165423b;

    /* compiled from: IdentifierForAdvertiserProvider.java */
    /* renamed from: kr3.v$a */
    public static class a {

        /* renamed from: a */
        public boolean f165424a;

        /* renamed from: b */
        public Method f165425b;

        /* renamed from: c */
        public Class<?> f165426c;

        public a() {
            try {
                int i14 = AdvertisingIdClient.f61265a;
                this.f165426c = AdvertisingIdClient.class;
                this.f165425b = AdvertisingIdClient.class.getDeclaredMethod("getAdvertisingIdInfo", Context.class);
                this.f165424a = true;
            } catch (Exception unused) {
                this.f165424a = false;
            }
        }

        /* renamed from: a */
        public final Object m131184a(Context context) throws IllegalAccessException, InvocationTargetException {
            return this.f165425b.invoke(this.f165426c, context);
        }

        /* renamed from: b */
        public String m131185b(Context context) {
            if (!this.f165424a) {
                return null;
            }
            try {
                Object objM131184a = m131184a(context);
                return (String) objM131184a.getClass().getMethod("getId", null).invoke(objM131184a, null);
            } catch (Exception unused) {
                return null;
            }
        }

        /* renamed from: c */
        public boolean m131186c(Context context) {
            if (!this.f165424a) {
                return false;
            }
            try {
                Object objM131184a = m131184a(context);
                return ((Boolean) objM131184a.getClass().getMethod("isLimitAdTrackingEnabled", null).invoke(objM131184a, null)).booleanValue();
            } catch (Exception unused) {
                return false;
            }
        }
    }

    public C41612v(Context context) {
        this.f165422a = context.getApplicationContext();
    }

    /* renamed from: c */
    public static boolean m131180c() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }

    /* renamed from: a */
    public final a m131181a() {
        C41596f0<a> c41596f0 = this.f165423b;
        if (c41596f0 == null || c41596f0.m131107b()) {
            this.f165423b = new C41596f0<>(new a(), f165421c);
        }
        return this.f165423b.m131106a();
    }

    /* renamed from: b */
    public String m131182b() {
        if (m131183d() || m131180c()) {
            return null;
        }
        return m131181a().m131185b(this.f165422a);
    }

    /* renamed from: d */
    public boolean m131183d() {
        return m131181a().m131186c(this.f165422a);
    }
}
