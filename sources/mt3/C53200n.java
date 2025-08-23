package mt3;

import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import ys3.C86095a;
import zs3.InterfaceC88525o;

/* compiled from: SchedulerPoolFactory.java */
/* renamed from: mt3.n */
/* loaded from: classes11.dex */
public final class C53200n {

    /* renamed from: a */
    public static final boolean f213349a = m166911b(true, "rx3.purge-enabled", true, true, new a());

    /* compiled from: SchedulerPoolFactory.java */
    /* renamed from: mt3.n$a */
    public static final class a implements InterfaceC88525o<String, String> {
        @Override // zs3.InterfaceC88525o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String apply(String str) {
            return System.getProperty(str);
        }
    }

    /* renamed from: a */
    public static ScheduledExecutorService m166910a(ThreadFactory threadFactory) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, threadFactory);
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(f213349a);
        return scheduledThreadPoolExecutor;
    }

    /* renamed from: b */
    public static boolean m166911b(boolean z14, String str, boolean z15, boolean z16, InterfaceC88525o<String, String> interfaceC88525o) {
        if (!z14) {
            return z16;
        }
        try {
            String strApply = interfaceC88525o.apply(str);
            return strApply == null ? z15 : InterfaceC20301b.a.f69438p.equals(strApply);
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            return z15;
        }
    }
}
