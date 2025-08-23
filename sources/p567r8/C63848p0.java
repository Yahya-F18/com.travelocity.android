package p567r8;

import android.content.BroadcastReceiver;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.view.AbstractC4088e0;
import androidx.work.AbstractC4901f0;
import androidx.work.AbstractC4905h0;
import androidx.work.AbstractC4907i0;
import androidx.work.AbstractC4957v;
import androidx.work.C4893b0;
import androidx.work.C4894c;
import androidx.work.C4903g0;
import androidx.work.C4960y;
import androidx.work.EnumC4941j;
import androidx.work.EnumC4943k;
import androidx.work.InterfaceC4961z;
import androidx.work.impl.C4910a;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.constraints.trackers.C4934m;
import androidx.work.impl.utils.ForceStopRunnable;
import com.google.common.util.concurrent.InterfaceFutureC19207o;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import p011a9.InterfaceC0345b;
import p434n.InterfaceC53405a;
import p614t8.C71878c;
import p731x8.C81815u;
import p731x8.WorkGenerationalId;
import p768y8.AbstractRunnableC84948b;
import p768y8.AbstractRunnableC84974w;
import p768y8.C84965n;
import p768y8.C84970s;
import p768y8.RunnableC84975x;

/* compiled from: WorkManagerImpl.java */
/* renamed from: r8.p0 */
/* loaded from: classes12.dex */
public class C63848p0 extends AbstractC4905h0 {

    /* renamed from: k */
    public static final String f254580k = AbstractC4957v.m23600i("WorkManagerImpl");

    /* renamed from: l */
    public static C63848p0 f254581l = null;

    /* renamed from: m */
    public static C63848p0 f254582m = null;

    /* renamed from: n */
    public static final Object f254583n = new Object();

    /* renamed from: a */
    public Context f254584a;

    /* renamed from: b */
    public C4894c f254585b;

    /* renamed from: c */
    public WorkDatabase f254586c;

    /* renamed from: d */
    public InterfaceC0345b f254587d;

    /* renamed from: e */
    public List<InterfaceC63861w> f254588e;

    /* renamed from: f */
    public C63857u f254589f;

    /* renamed from: g */
    public C84970s f254590g;

    /* renamed from: h */
    public boolean f254591h = false;

    /* renamed from: i */
    public BroadcastReceiver.PendingResult f254592i;

    /* renamed from: j */
    public final C4934m f254593j;

    /* compiled from: WorkManagerImpl.java */
    /* renamed from: r8.p0$a */
    public class a implements InterfaceC53405a<List<C81815u.WorkInfoPojo>, C4903g0> {
        public a() {
        }

        @Override // p434n.InterfaceC53405a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4903g0 apply(List<C81815u.WorkInfoPojo> list) {
            if (list == null || list.size() <= 0) {
                return null;
            }
            return list.get(0).m259160e();
        }
    }

    /* compiled from: WorkManagerImpl.java */
    /* renamed from: r8.p0$b */
    public static class b {
        /* renamed from: a */
        public static boolean m198617a(Context context) {
            return context.isDeviceProtectedStorage();
        }
    }

    public C63848p0(@NonNull Context context, @NonNull C4894c c4894c, @NonNull InterfaceC0345b interfaceC0345b, @NonNull WorkDatabase workDatabase, @NonNull List<InterfaceC63861w> list, @NonNull C63857u c63857u, @NonNull C4934m c4934m) {
        Context applicationContext = context.getApplicationContext();
        if (b.m198617a(applicationContext)) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        AbstractC4957v.m23599h(new AbstractC4957v.a(c4894c.getMinimumLoggingLevel()));
        this.f254584a = applicationContext;
        this.f254587d = interfaceC0345b;
        this.f254586c = workDatabase;
        this.f254589f = c63857u;
        this.f254593j = c4934m;
        this.f254585b = c4894c;
        this.f254588e = list;
        this.f254590g = new C84970s(workDatabase);
        C63864z.m198675e(list, this.f254589f, interfaceC0345b.mo955d(), this.f254586c, c4894c);
        this.f254587d.m953b(new ForceStopRunnable(applicationContext, this));
    }

    /* renamed from: m */
    public static void m198598m(@NonNull Context context, @NonNull C4894c c4894c) {
        synchronized (f254583n) {
            try {
                C63848p0 c63848p0 = f254581l;
                if (c63848p0 != null && f254582m != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (c63848p0 == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (f254582m == null) {
                        f254582m = C4910a.m23459c(applicationContext, c4894c);
                    }
                    f254581l = f254582m;
                }
            } finally {
            }
        }
    }

    /* renamed from: n */
    public static boolean m198599n() {
        return m198600s() != null;
    }

    @Deprecated
    /* renamed from: s */
    public static C63848p0 m198600s() {
        synchronized (f254583n) {
            try {
                C63848p0 c63848p0 = f254581l;
                if (c63848p0 != null) {
                    return c63848p0;
                }
                return f254582m;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    /* renamed from: t */
    public static C63848p0 m198601t(@NonNull Context context) {
        C63848p0 c63848p0M198600s;
        synchronized (f254583n) {
            try {
                c63848p0M198600s = m198600s();
                if (c63848p0M198600s == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (!(applicationContext instanceof C4894c.c)) {
                        throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                    }
                    m198598m(applicationContext, ((C4894c.c) applicationContext).getWorkManagerConfiguration());
                    c63848p0M198600s = m198601t(applicationContext);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return c63848p0M198600s;
    }

    /* renamed from: A */
    public void m198602A() {
        synchronized (f254583n) {
            try {
                this.f254591h = true;
                BroadcastReceiver.PendingResult pendingResult = this.f254592i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.f254592i = null;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: B */
    public void m198603B() {
        C71878c.m224301b(m198608q());
        m198614y().mo23441f().mo259185v();
        C63864z.m198676f(m198609r(), m198614y(), m198612w());
    }

    /* renamed from: C */
    public void m198604C(@NonNull BroadcastReceiver.PendingResult pendingResult) {
        synchronized (f254583n) {
            try {
                BroadcastReceiver.PendingResult pendingResult2 = this.f254592i;
                if (pendingResult2 != null) {
                    pendingResult2.finish();
                }
                this.f254592i = pendingResult;
                if (this.f254591h) {
                    pendingResult.finish();
                    this.f254592i = null;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: D */
    public void m198605D(@NonNull WorkGenerationalId workGenerationalId) {
        this.f254587d.m953b(new RunnableC84975x(this.f254589f, new C63818a0(workGenerationalId), true));
    }

    @Override // androidx.work.AbstractC4905h0
    @NonNull
    /* renamed from: b */
    public AbstractC4901f0 mo23409b(@NonNull String str, @NonNull EnumC4943k enumC4943k, @NonNull List<C4960y> list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("beginUniqueWork needs at least one OneTimeWorkRequest.");
        }
        return new C63822c0(this, str, enumC4943k, list);
    }

    @Override // androidx.work.AbstractC4905h0
    @NonNull
    /* renamed from: c */
    public InterfaceC4961z mo23410c(@NonNull String str) {
        AbstractRunnableC84948b abstractRunnableC84948bM267194d = AbstractRunnableC84948b.m267194d(str, this);
        this.f254587d.m953b(abstractRunnableC84948bM267194d);
        return abstractRunnableC84948bM267194d.m267196e();
    }

    @Override // androidx.work.AbstractC4905h0
    @NonNull
    /* renamed from: d */
    public InterfaceC4961z mo23411d(@NonNull String str) {
        AbstractRunnableC84948b abstractRunnableC84948bM267193c = AbstractRunnableC84948b.m267193c(str, this, true);
        this.f254587d.m953b(abstractRunnableC84948bM267193c);
        return abstractRunnableC84948bM267193c.m267196e();
    }

    @Override // androidx.work.AbstractC4905h0
    @NonNull
    /* renamed from: f */
    public InterfaceC4961z mo23413f(@NonNull List<? extends AbstractC4907i0> list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        return new C63822c0(this, list).mo23383a();
    }

    @Override // androidx.work.AbstractC4905h0
    @NonNull
    /* renamed from: g */
    public InterfaceC4961z mo23414g(@NonNull String str, @NonNull EnumC4941j enumC4941j, @NonNull C4893b0 c4893b0) {
        return enumC4941j == EnumC4941j.UPDATE ? C63856t0.m198621c(this, str, c4893b0) : m198607p(str, enumC4941j, c4893b0).mo23383a();
    }

    @Override // androidx.work.AbstractC4905h0
    @NonNull
    /* renamed from: i */
    public InterfaceC4961z mo23416i(@NonNull String str, @NonNull EnumC4943k enumC4943k, @NonNull List<C4960y> list) {
        return new C63822c0(this, str, enumC4943k, list).mo23383a();
    }

    @Override // androidx.work.AbstractC4905h0
    @NonNull
    /* renamed from: k */
    public AbstractC4088e0<C4903g0> mo23417k(@NonNull UUID uuid) {
        return C84965n.m267228a(this.f254586c.mo23441f().mo259178o(Collections.singletonList(uuid.toString())), new a(), this.f254587d);
    }

    @Override // androidx.work.AbstractC4905h0
    @NonNull
    /* renamed from: l */
    public InterfaceFutureC19207o<List<C4903g0>> mo23418l(@NonNull String str) {
        AbstractRunnableC84974w<List<C4903g0>> abstractRunnableC84974wM267245a = AbstractRunnableC84974w.m267245a(this, str);
        this.f254587d.mo955d().execute(abstractRunnableC84974wM267245a);
        return abstractRunnableC84974wM267245a.m267246b();
    }

    @NonNull
    /* renamed from: o */
    public InterfaceC4961z m198606o(@NonNull UUID uuid) {
        AbstractRunnableC84948b abstractRunnableC84948bM267192b = AbstractRunnableC84948b.m267192b(uuid, this);
        this.f254587d.m953b(abstractRunnableC84948bM267192b);
        return abstractRunnableC84948bM267192b.m267196e();
    }

    @NonNull
    /* renamed from: p */
    public C63822c0 m198607p(@NonNull String str, @NonNull EnumC4941j enumC4941j, @NonNull C4893b0 c4893b0) {
        return new C63822c0(this, str, enumC4941j == EnumC4941j.KEEP ? EnumC4943k.KEEP : EnumC4943k.REPLACE, Collections.singletonList(c4893b0));
    }

    @NonNull
    /* renamed from: q */
    public Context m198608q() {
        return this.f254584a;
    }

    @NonNull
    /* renamed from: r */
    public C4894c m198609r() {
        return this.f254585b;
    }

    @NonNull
    /* renamed from: u */
    public C84970s m198610u() {
        return this.f254590g;
    }

    @NonNull
    /* renamed from: v */
    public C63857u m198611v() {
        return this.f254589f;
    }

    @NonNull
    /* renamed from: w */
    public List<InterfaceC63861w> m198612w() {
        return this.f254588e;
    }

    @NonNull
    /* renamed from: x */
    public C4934m m198613x() {
        return this.f254593j;
    }

    @NonNull
    /* renamed from: y */
    public WorkDatabase m198614y() {
        return this.f254586c;
    }

    @NonNull
    /* renamed from: z */
    public InterfaceC0345b m198615z() {
        return this.f254587d;
    }
}
