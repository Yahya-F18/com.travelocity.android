package wk3;

import android.app.job.JobInfo;
import com.salesforce.marketingcloud.sfmcsdk.components.http.NetworkManager;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import mk3.EnumC52413f;
import wk3.C79999c;
import zk3.InterfaceC87970a;

/* compiled from: SchedulerConfig.java */
/* renamed from: wk3.f */
/* loaded from: classes10.dex */
public abstract class AbstractC80002f {

    /* compiled from: SchedulerConfig.java */
    /* renamed from: wk3.f$a */
    public static class a {

        /* renamed from: a */
        public InterfaceC87970a f330122a;

        /* renamed from: b */
        public Map<EnumC52413f, b> f330123b = new HashMap();

        /* renamed from: a */
        public a m252362a(EnumC52413f enumC52413f, b bVar) {
            this.f330123b.put(enumC52413f, bVar);
            return this;
        }

        /* renamed from: b */
        public AbstractC80002f m252363b() {
            if (this.f330122a == null) {
                throw new NullPointerException("missing required property: clock");
            }
            if (this.f330123b.keySet().size() < EnumC52413f.values().length) {
                throw new IllegalStateException("Not all priorities have been configured");
            }
            Map<EnumC52413f, b> map = this.f330123b;
            this.f330123b = new HashMap();
            return AbstractC80002f.m252355d(this.f330122a, map);
        }

        /* renamed from: c */
        public a m252364c(InterfaceC87970a interfaceC87970a) {
            this.f330122a = interfaceC87970a;
            return this;
        }
    }

    /* compiled from: SchedulerConfig.java */
    /* renamed from: wk3.f$b */
    public static abstract class b {

        /* compiled from: SchedulerConfig.java */
        /* renamed from: wk3.f$b$a */
        public static abstract class a {
            /* renamed from: a */
            public abstract b mo252346a();

            /* renamed from: b */
            public abstract a mo252347b(long j14);

            /* renamed from: c */
            public abstract a mo252348c(Set<c> set);

            /* renamed from: d */
            public abstract a mo252349d(long j14);
        }

        /* renamed from: a */
        public static a m252365a() {
            return new C79999c.b().mo252348c(Collections.EMPTY_SET);
        }

        /* renamed from: b */
        public abstract long mo252343b();

        /* renamed from: c */
        public abstract Set<c> mo252344c();

        /* renamed from: d */
        public abstract long mo252345d();
    }

    /* compiled from: SchedulerConfig.java */
    /* renamed from: wk3.f$c */
    public enum c {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    /* renamed from: b */
    public static a m252354b() {
        return new a();
    }

    /* renamed from: d */
    public static AbstractC80002f m252355d(InterfaceC87970a interfaceC87970a, Map<EnumC52413f, b> map) {
        return new C79998b(interfaceC87970a, map);
    }

    /* renamed from: f */
    public static AbstractC80002f m252356f(InterfaceC87970a interfaceC87970a) {
        return m252354b().m252362a(EnumC52413f.DEFAULT, b.m252365a().mo252347b(30000L).mo252349d(NetworkManager.MAX_SERVER_RETRY).mo252346a()).m252362a(EnumC52413f.HIGHEST, b.m252365a().mo252347b(1000L).mo252349d(NetworkManager.MAX_SERVER_RETRY).mo252346a()).m252362a(EnumC52413f.VERY_LOW, b.m252365a().mo252347b(NetworkManager.MAX_SERVER_RETRY).mo252349d(NetworkManager.MAX_SERVER_RETRY).mo252348c(m252357i(c.DEVICE_IDLE)).mo252346a()).m252364c(interfaceC87970a).m252363b();
    }

    /* renamed from: i */
    public static <T> Set<T> m252357i(T... tArr) {
        return Collections.unmodifiableSet(new HashSet(Arrays.asList(tArr)));
    }

    /* renamed from: a */
    public final long m252358a(int i14, long j14) {
        return (long) (Math.pow(3.0d, i14 - 1) * j14 * Math.max(1.0d, Math.log(10000.0d) / Math.log((j14 > 1 ? j14 : 2L) * r7)));
    }

    /* renamed from: c */
    public JobInfo.Builder m252359c(JobInfo.Builder builder, EnumC52413f enumC52413f, long j14, int i14) {
        builder.setMinimumLatency(m252360g(enumC52413f, j14, i14));
        m252361j(builder, mo252342h().get(enumC52413f).mo252344c());
        return builder;
    }

    /* renamed from: e */
    public abstract InterfaceC87970a mo252341e();

    /* renamed from: g */
    public long m252360g(EnumC52413f enumC52413f, long j14, int i14) {
        long jMo276702i = j14 - mo252341e().mo276702i();
        b bVar = mo252342h().get(enumC52413f);
        return Math.min(Math.max(m252358a(i14, bVar.mo252343b()), jMo276702i), bVar.mo252345d());
    }

    /* renamed from: h */
    public abstract Map<EnumC52413f, b> mo252342h();

    /* renamed from: j */
    public final void m252361j(JobInfo.Builder builder, Set<c> set) {
        if (set.contains(c.NETWORK_UNMETERED)) {
            builder.setRequiredNetworkType(2);
        } else {
            builder.setRequiredNetworkType(1);
        }
        if (set.contains(c.DEVICE_CHARGING)) {
            builder.setRequiresCharging(true);
        }
        if (set.contains(c.DEVICE_IDLE)) {
            builder.setRequiresDeviceIdle(true);
        }
    }
}
