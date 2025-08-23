package p768y8;

import androidx.annotation.NonNull;
import androidx.work.AbstractC4957v;
import androidx.work.InterfaceC4897d0;
import java.util.HashMap;
import java.util.Map;
import p731x8.WorkGenerationalId;

/* compiled from: WorkTimer.java */
/* renamed from: y8.f0 */
/* loaded from: classes12.dex */
public class C84957f0 {

    /* renamed from: e */
    public static final String f349898e = AbstractC4957v.m23600i("WorkTimer");

    /* renamed from: a */
    public final InterfaceC4897d0 f349899a;

    /* renamed from: b */
    public final Map<WorkGenerationalId, b> f349900b = new HashMap();

    /* renamed from: c */
    public final Map<WorkGenerationalId, a> f349901c = new HashMap();

    /* renamed from: d */
    public final Object f349902d = new Object();

    /* compiled from: WorkTimer.java */
    /* renamed from: y8.f0$a */
    public interface a {
        /* renamed from: a */
        void mo23490a(@NonNull WorkGenerationalId workGenerationalId);
    }

    /* compiled from: WorkTimer.java */
    /* renamed from: y8.f0$b */
    public static class b implements Runnable {

        /* renamed from: d */
        public final C84957f0 f349903d;

        /* renamed from: e */
        public final WorkGenerationalId f349904e;

        public b(@NonNull C84957f0 c84957f0, @NonNull WorkGenerationalId workGenerationalId) {
            this.f349903d = c84957f0;
            this.f349904e = workGenerationalId;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f349903d.f349902d) {
                try {
                    if (this.f349903d.f349900b.remove(this.f349904e) != null) {
                        a aVarRemove = this.f349903d.f349901c.remove(this.f349904e);
                        if (aVarRemove != null) {
                            aVarRemove.mo23490a(this.f349904e);
                        }
                    } else {
                        AbstractC4957v.m23598e().mo23601a("WrkTimerRunnable", String.format("Timer with %s is already marked as complete.", this.f349904e));
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    public C84957f0(@NonNull InterfaceC4897d0 interfaceC4897d0) {
        this.f349899a = interfaceC4897d0;
    }

    /* renamed from: a */
    public void m267212a(@NonNull WorkGenerationalId workGenerationalId, long j14, @NonNull a aVar) {
        synchronized (this.f349902d) {
            AbstractC4957v.m23598e().mo23601a(f349898e, "Starting timer for " + workGenerationalId);
            m267213b(workGenerationalId);
            b bVar = new b(this, workGenerationalId);
            this.f349900b.put(workGenerationalId, bVar);
            this.f349901c.put(workGenerationalId, aVar);
            this.f349899a.mo23367b(j14, bVar);
        }
    }

    /* renamed from: b */
    public void m267213b(@NonNull WorkGenerationalId workGenerationalId) {
        synchronized (this.f349902d) {
            try {
                if (this.f349900b.remove(workGenerationalId) != null) {
                    AbstractC4957v.m23598e().mo23601a(f349898e, "Stopping timer for " + workGenerationalId);
                    this.f349901c.remove(workGenerationalId);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
