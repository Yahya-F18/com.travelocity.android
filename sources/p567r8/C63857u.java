package p567r8;

import android.content.Context;
import android.os.PowerManager;
import androidx.annotation.NonNull;
import androidx.work.AbstractC4957v;
import androidx.work.C4894c;
import androidx.work.C4945l;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.C4940a;
import com.google.common.util.concurrent.InterfaceFutureC19207o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import p005a3.C0149a;
import p011a9.InterfaceC0345b;
import p567r8.RunnableC63860v0;
import p696w8.InterfaceC78976a;
import p731x8.C81815u;
import p731x8.WorkGenerationalId;
import p768y8.C84977z;

/* compiled from: Processor.java */
/* renamed from: r8.u */
/* loaded from: classes12.dex */
public class C63857u implements InterfaceC78976a {

    /* renamed from: l */
    public static final String f254624l = AbstractC4957v.m23600i("Processor");

    /* renamed from: b */
    public Context f254626b;

    /* renamed from: c */
    public C4894c f254627c;

    /* renamed from: d */
    public InterfaceC0345b f254628d;

    /* renamed from: e */
    public WorkDatabase f254629e;

    /* renamed from: g */
    public Map<String, RunnableC63860v0> f254631g = new HashMap();

    /* renamed from: f */
    public Map<String, RunnableC63860v0> f254630f = new HashMap();

    /* renamed from: i */
    public Set<String> f254633i = new HashSet();

    /* renamed from: j */
    public final List<InterfaceC63827f> f254634j = new ArrayList();

    /* renamed from: a */
    public PowerManager.WakeLock f254625a = null;

    /* renamed from: k */
    public final Object f254635k = new Object();

    /* renamed from: h */
    public Map<String, Set<C63818a0>> f254632h = new HashMap();

    public C63857u(@NonNull Context context, @NonNull C4894c c4894c, @NonNull InterfaceC0345b interfaceC0345b, @NonNull WorkDatabase workDatabase) {
        this.f254626b = context;
        this.f254627c = c4894c;
        this.f254628d = interfaceC0345b;
        this.f254629e = workDatabase;
    }

    /* renamed from: b */
    public static /* synthetic */ C81815u m198627b(C63857u c63857u, ArrayList arrayList, String str) {
        arrayList.addAll(c63857u.f254629e.mo23442g().mo259082d(str));
        return c63857u.f254629e.mo23441f().mo259184u(str);
    }

    /* renamed from: c */
    public static /* synthetic */ void m198628c(C63857u c63857u, WorkGenerationalId workGenerationalId, boolean z14) {
        synchronized (c63857u.f254635k) {
            try {
                Iterator<InterfaceC63827f> it = c63857u.f254634j.iterator();
                while (it.hasNext()) {
                    it.next().mo23478e(workGenerationalId, z14);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static /* synthetic */ void m198629d(C63857u c63857u, InterfaceFutureC19207o interfaceFutureC19207o, RunnableC63860v0 runnableC63860v0) {
        boolean zBooleanValue;
        c63857u.getClass();
        try {
            zBooleanValue = ((Boolean) interfaceFutureC19207o.get()).booleanValue();
        } catch (InterruptedException | ExecutionException unused) {
            zBooleanValue = true;
        }
        c63857u.m198638l(runnableC63860v0, zBooleanValue);
    }

    /* renamed from: i */
    public static boolean m198630i(@NonNull String str, RunnableC63860v0 runnableC63860v0, int i14) {
        if (runnableC63860v0 == null) {
            AbstractC4957v.m23598e().mo23601a(f254624l, "WorkerWrapper could not be found for " + str);
            return false;
        }
        runnableC63860v0.m198653g(i14);
        AbstractC4957v.m23598e().mo23601a(f254624l, "WorkerWrapper interrupted for " + str);
        return true;
    }

    @Override // p696w8.InterfaceC78976a
    /* renamed from: a */
    public void mo198631a(@NonNull String str, @NonNull C4945l c4945l) {
        synchronized (this.f254635k) {
            try {
                AbstractC4957v.m23598e().mo23605f(f254624l, "Moving WorkSpec (" + str + ") to the foreground");
                RunnableC63860v0 runnableC63860v0Remove = this.f254631g.remove(str);
                if (runnableC63860v0Remove != null) {
                    if (this.f254625a == null) {
                        PowerManager.WakeLock wakeLockM267250b = C84977z.m267250b(this.f254626b, "ProcessorForegroundLck");
                        this.f254625a = wakeLockM267250b;
                        wakeLockM267250b.acquire();
                    }
                    this.f254630f.put(str, runnableC63860v0Remove);
                    C0149a.startForegroundService(this.f254626b, C4940a.m23555f(this.f254626b, runnableC63860v0Remove.m198650d(), c4945l));
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: e */
    public void m198632e(@NonNull InterfaceC63827f interfaceC63827f) {
        synchronized (this.f254635k) {
            this.f254634j.add(interfaceC63827f);
        }
    }

    /* renamed from: f */
    public final RunnableC63860v0 m198633f(@NonNull String str) {
        RunnableC63860v0 runnableC63860v0Remove = this.f254630f.remove(str);
        boolean z14 = runnableC63860v0Remove != null;
        if (!z14) {
            runnableC63860v0Remove = this.f254631g.remove(str);
        }
        this.f254632h.remove(str);
        if (z14) {
            m198644r();
        }
        return runnableC63860v0Remove;
    }

    /* renamed from: g */
    public C81815u m198634g(@NonNull String str) {
        synchronized (this.f254635k) {
            try {
                RunnableC63860v0 runnableC63860v0M198635h = m198635h(str);
                if (runnableC63860v0M198635h == null) {
                    return null;
                }
                return runnableC63860v0M198635h.m198651e();
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: h */
    public final RunnableC63860v0 m198635h(@NonNull String str) {
        RunnableC63860v0 runnableC63860v0 = this.f254630f.get(str);
        return runnableC63860v0 == null ? this.f254631g.get(str) : runnableC63860v0;
    }

    /* renamed from: j */
    public boolean m198636j(@NonNull String str) {
        boolean zContains;
        synchronized (this.f254635k) {
            zContains = this.f254633i.contains(str);
        }
        return zContains;
    }

    /* renamed from: k */
    public boolean m198637k(@NonNull String str) {
        boolean z14;
        synchronized (this.f254635k) {
            z14 = m198635h(str) != null;
        }
        return z14;
    }

    /* renamed from: l */
    public final void m198638l(@NonNull RunnableC63860v0 runnableC63860v0, boolean z14) {
        synchronized (this.f254635k) {
            try {
                WorkGenerationalId workGenerationalIdM198650d = runnableC63860v0.m198650d();
                String workSpecId = workGenerationalIdM198650d.getWorkSpecId();
                if (m198635h(workSpecId) == runnableC63860v0) {
                    m198633f(workSpecId);
                }
                AbstractC4957v.m23598e().mo23601a(f254624l, getClass().getSimpleName() + " " + workSpecId + " executed; reschedule = " + z14);
                Iterator<InterfaceC63827f> it = this.f254634j.iterator();
                while (it.hasNext()) {
                    it.next().mo23478e(workGenerationalIdM198650d, z14);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: m */
    public void m198639m(@NonNull InterfaceC63827f interfaceC63827f) {
        synchronized (this.f254635k) {
            this.f254634j.remove(interfaceC63827f);
        }
    }

    /* renamed from: n */
    public final void m198640n(@NonNull final WorkGenerationalId workGenerationalId, final boolean z14) {
        this.f254628d.mo954c().execute(new Runnable() { // from class: r8.t
            @Override // java.lang.Runnable
            public final void run() {
                C63857u.m198628c(this.f254616d, workGenerationalId, z14);
            }
        });
    }

    /* renamed from: o */
    public boolean m198641o(@NonNull C63818a0 c63818a0) {
        return m198642p(c63818a0, null);
    }

    /* renamed from: p */
    public boolean m198642p(@NonNull C63818a0 c63818a0, WorkerParameters.C4889a c4889a) {
        WorkGenerationalId id4 = c63818a0.getId();
        final String workSpecId = id4.getWorkSpecId();
        final ArrayList arrayList = new ArrayList();
        C81815u c81815u = (C81815u) this.f254629e.runInTransaction(new Callable() { // from class: r8.r
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C63857u.m198627b(this.f254598d, arrayList, workSpecId);
            }
        });
        if (c81815u == null) {
            AbstractC4957v.m23598e().mo23608k(f254624l, "Didn't find WorkSpec for id " + id4);
            m198640n(id4, false);
            return false;
        }
        synchronized (this.f254635k) {
            try {
                if (m198637k(workSpecId)) {
                    Set<C63818a0> set = this.f254632h.get(workSpecId);
                    if (set.iterator().next().getId().getGeneration() == id4.getGeneration()) {
                        set.add(c63818a0);
                        AbstractC4957v.m23598e().mo23601a(f254624l, "Work " + id4 + " is already enqueued for processing");
                    } else {
                        m198640n(id4, false);
                    }
                    return false;
                }
                if (c81815u.getGeneration() != id4.getGeneration()) {
                    m198640n(id4, false);
                    return false;
                }
                final RunnableC63860v0 runnableC63860v0M198666b = new RunnableC63860v0.c(this.f254626b, this.f254627c, this.f254628d, this, this.f254629e, c81815u, arrayList).m198667c(c4889a).m198666b();
                final InterfaceFutureC19207o<Boolean> interfaceFutureC19207oM198649c = runnableC63860v0M198666b.m198649c();
                interfaceFutureC19207oM198649c.addListener(new Runnable() { // from class: r8.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        C63857u.m198629d(this.f254606d, interfaceFutureC19207oM198649c, runnableC63860v0M198666b);
                    }
                }, this.f254628d.mo954c());
                this.f254631g.put(workSpecId, runnableC63860v0M198666b);
                HashSet hashSet = new HashSet();
                hashSet.add(c63818a0);
                this.f254632h.put(workSpecId, hashSet);
                this.f254628d.mo955d().execute(runnableC63860v0M198666b);
                AbstractC4957v.m23598e().mo23601a(f254624l, getClass().getSimpleName() + ": processing " + id4);
                return true;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: q */
    public boolean m198643q(@NonNull String str, int i14) {
        RunnableC63860v0 runnableC63860v0M198633f;
        synchronized (this.f254635k) {
            AbstractC4957v.m23598e().mo23601a(f254624l, "Processor cancelling " + str);
            this.f254633i.add(str);
            runnableC63860v0M198633f = m198633f(str);
        }
        return m198630i(str, runnableC63860v0M198633f, i14);
    }

    /* renamed from: r */
    public final void m198644r() {
        synchronized (this.f254635k) {
            try {
                if (this.f254630f.isEmpty()) {
                    try {
                        this.f254626b.startService(C4940a.m23556g(this.f254626b));
                    } catch (Throwable th4) {
                        AbstractC4957v.m23598e().mo23604d(f254624l, "Unable to stop foreground service", th4);
                    }
                    PowerManager.WakeLock wakeLock = this.f254625a;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.f254625a = null;
                    }
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    /* renamed from: s */
    public boolean m198645s(@NonNull C63818a0 c63818a0, int i14) {
        RunnableC63860v0 runnableC63860v0M198633f;
        String workSpecId = c63818a0.getId().getWorkSpecId();
        synchronized (this.f254635k) {
            runnableC63860v0M198633f = m198633f(workSpecId);
        }
        return m198630i(workSpecId, runnableC63860v0M198633f, i14);
    }

    /* renamed from: t */
    public boolean m198646t(@NonNull C63818a0 c63818a0, int i14) {
        String workSpecId = c63818a0.getId().getWorkSpecId();
        synchronized (this.f254635k) {
            try {
                if (this.f254630f.get(workSpecId) == null) {
                    Set<C63818a0> set = this.f254632h.get(workSpecId);
                    if (set != null && set.contains(c63818a0)) {
                        return m198630i(workSpecId, m198633f(workSpecId), i14);
                    }
                    return false;
                }
                AbstractC4957v.m23598e().mo23601a(f254624l, "Ignored stopWork. WorkerWrapper " + workSpecId + " is in foreground");
                return false;
            } finally {
            }
        }
    }
}
