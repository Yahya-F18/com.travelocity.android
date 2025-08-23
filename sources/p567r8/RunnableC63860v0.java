package p567r8;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.AbstractC4947n;
import androidx.work.AbstractC4956u;
import androidx.work.AbstractC4957v;
import androidx.work.C4894c;
import androidx.work.C4902g;
import androidx.work.C4903g0;
import androidx.work.InterfaceC4892b;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import com.google.common.util.concurrent.InterfaceFutureC19207o;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import p011a9.InterfaceC0345b;
import p696w8.InterfaceC78976a;
import p731x8.C81815u;
import p731x8.C81818x;
import p731x8.InterfaceC81795b;
import p731x8.InterfaceC81816v;
import p731x8.WorkGenerationalId;
import p768y8.C84953d0;
import p768y8.C84955e0;
import p768y8.C84969r;
import p768y8.ExecutorC84976y;
import p768y8.RunnableC84951c0;
import p803z8.C86922c;

/* compiled from: WorkerWrapper.java */
/* renamed from: r8.v0 */
/* loaded from: classes12.dex */
public class RunnableC63860v0 implements Runnable {

    /* renamed from: v */
    public static final String f254639v = AbstractC4957v.m23600i("WorkerWrapper");

    /* renamed from: d */
    public Context f254640d;

    /* renamed from: e */
    public final String f254641e;

    /* renamed from: f */
    public WorkerParameters.C4889a f254642f;

    /* renamed from: g */
    public C81815u f254643g;

    /* renamed from: h */
    public AbstractC4956u f254644h;

    /* renamed from: i */
    public InterfaceC0345b f254645i;

    /* renamed from: k */
    public C4894c f254647k;

    /* renamed from: l */
    public InterfaceC4892b f254648l;

    /* renamed from: m */
    public InterfaceC78976a f254649m;

    /* renamed from: n */
    public WorkDatabase f254650n;

    /* renamed from: o */
    public InterfaceC81816v f254651o;

    /* renamed from: p */
    public InterfaceC81795b f254652p;

    /* renamed from: q */
    public List<String> f254653q;

    /* renamed from: r */
    public String f254654r;

    /* renamed from: j */
    @NonNull
    public AbstractC4956u.a f254646j = AbstractC4956u.a.m23592a();

    /* renamed from: s */
    @NonNull
    public C86922c<Boolean> f254655s = C86922c.m272766s();

    /* renamed from: t */
    @NonNull
    public final C86922c<AbstractC4956u.a> f254656t = C86922c.m272766s();

    /* renamed from: u */
    public volatile int f254657u = -256;

    /* compiled from: WorkerWrapper.java */
    /* renamed from: r8.v0$a */
    public class a implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ InterfaceFutureC19207o f254658d;

        public a(InterfaceFutureC19207o interfaceFutureC19207o) {
            this.f254658d = interfaceFutureC19207o;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (RunnableC63860v0.this.f254656t.isCancelled()) {
                return;
            }
            try {
                this.f254658d.get();
                AbstractC4957v.m23598e().mo23601a(RunnableC63860v0.f254639v, "Starting work for " + RunnableC63860v0.this.f254643g.workerClassName);
                RunnableC63860v0 runnableC63860v0 = RunnableC63860v0.this;
                runnableC63860v0.f254656t.mo272757q(runnableC63860v0.f254644h.startWork());
            } catch (Throwable th4) {
                RunnableC63860v0.this.f254656t.mo272756p(th4);
            }
        }
    }

    /* compiled from: WorkerWrapper.java */
    /* renamed from: r8.v0$b */
    public class b implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ String f254660d;

        public b(String str) {
            this.f254660d = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    AbstractC4956u.a aVar = RunnableC63860v0.this.f254656t.get();
                    if (aVar == null) {
                        AbstractC4957v.m23598e().mo23603c(RunnableC63860v0.f254639v, RunnableC63860v0.this.f254643g.workerClassName + " returned a null result. Treating it as a failure.");
                    } else {
                        AbstractC4957v.m23598e().mo23601a(RunnableC63860v0.f254639v, RunnableC63860v0.this.f254643g.workerClassName + " returned a " + aVar + TypeaheadConstants.DOT_VALUE);
                        RunnableC63860v0.this.f254646j = aVar;
                    }
                    RunnableC63860v0.this.m198655i();
                } catch (InterruptedException | ExecutionException e14) {
                    AbstractC4957v.m23598e().mo23604d(RunnableC63860v0.f254639v, this.f254660d + " failed because it threw an exception/error", e14);
                    RunnableC63860v0.this.m198655i();
                } catch (CancellationException e15) {
                    AbstractC4957v.m23598e().mo23606g(RunnableC63860v0.f254639v, this.f254660d + " was cancelled", e15);
                    RunnableC63860v0.this.m198655i();
                }
            } catch (Throwable th4) {
                RunnableC63860v0.this.m198655i();
                throw th4;
            }
        }
    }

    /* compiled from: WorkerWrapper.java */
    /* renamed from: r8.v0$c */
    public static class c {

        /* renamed from: a */
        @NonNull
        public Context f254662a;

        /* renamed from: b */
        public AbstractC4956u f254663b;

        /* renamed from: c */
        @NonNull
        public InterfaceC78976a f254664c;

        /* renamed from: d */
        @NonNull
        public InterfaceC0345b f254665d;

        /* renamed from: e */
        @NonNull
        public C4894c f254666e;

        /* renamed from: f */
        @NonNull
        public WorkDatabase f254667f;

        /* renamed from: g */
        @NonNull
        public C81815u f254668g;

        /* renamed from: h */
        public final List<String> f254669h;

        /* renamed from: i */
        @NonNull
        public WorkerParameters.C4889a f254670i = new WorkerParameters.C4889a();

        @SuppressLint({"LambdaLast"})
        public c(@NonNull Context context, @NonNull C4894c c4894c, @NonNull InterfaceC0345b interfaceC0345b, @NonNull InterfaceC78976a interfaceC78976a, @NonNull WorkDatabase workDatabase, @NonNull C81815u c81815u, @NonNull List<String> list) {
            this.f254662a = context.getApplicationContext();
            this.f254665d = interfaceC0345b;
            this.f254664c = interfaceC78976a;
            this.f254666e = c4894c;
            this.f254667f = workDatabase;
            this.f254668g = c81815u;
            this.f254669h = list;
        }

        @NonNull
        /* renamed from: b */
        public RunnableC63860v0 m198666b() {
            return new RunnableC63860v0(this);
        }

        @NonNull
        /* renamed from: c */
        public c m198667c(WorkerParameters.C4889a c4889a) {
            if (c4889a != null) {
                this.f254670i = c4889a;
            }
            return this;
        }
    }

    public RunnableC63860v0(@NonNull c cVar) {
        this.f254640d = cVar.f254662a;
        this.f254645i = cVar.f254665d;
        this.f254649m = cVar.f254664c;
        C81815u c81815u = cVar.f254668g;
        this.f254643g = c81815u;
        this.f254641e = c81815u.id;
        this.f254642f = cVar.f254670i;
        this.f254644h = cVar.f254663b;
        C4894c c4894c = cVar.f254666e;
        this.f254647k = c4894c;
        this.f254648l = c4894c.getClock();
        WorkDatabase workDatabase = cVar.f254667f;
        this.f254650n = workDatabase;
        this.f254651o = workDatabase.mo23441f();
        this.f254652p = this.f254650n.mo23436a();
        this.f254653q = cVar.f254669h;
    }

    /* renamed from: a */
    public static /* synthetic */ void m198647a(RunnableC63860v0 runnableC63860v0, InterfaceFutureC19207o interfaceFutureC19207o) {
        if (runnableC63860v0.f254656t.isCancelled()) {
            interfaceFutureC19207o.cancel(true);
        }
    }

    /* renamed from: b */
    public final String m198648b(List<String> list) {
        StringBuilder sb4 = new StringBuilder("Work [ id=");
        sb4.append(this.f254641e);
        sb4.append(", tags={ ");
        boolean z14 = true;
        for (String str : list) {
            if (z14) {
                z14 = false;
            } else {
                sb4.append(", ");
            }
            sb4.append(str);
        }
        sb4.append(" } ]");
        return sb4.toString();
    }

    @NonNull
    /* renamed from: c */
    public InterfaceFutureC19207o<Boolean> m198649c() {
        return this.f254655s;
    }

    @NonNull
    /* renamed from: d */
    public WorkGenerationalId m198650d() {
        return C81818x.m259199a(this.f254643g);
    }

    @NonNull
    /* renamed from: e */
    public C81815u m198651e() {
        return this.f254643g;
    }

    /* renamed from: f */
    public final void m198652f(AbstractC4956u.a aVar) {
        if (aVar instanceof AbstractC4956u.a.c) {
            AbstractC4957v.m23598e().mo23605f(f254639v, "Worker result SUCCESS for " + this.f254654r);
            if (this.f254643g.m259149m()) {
                m198657k();
                return;
            } else {
                m198662p();
                return;
            }
        }
        if (aVar instanceof AbstractC4956u.a.b) {
            AbstractC4957v.m23598e().mo23605f(f254639v, "Worker result RETRY for " + this.f254654r);
            m198656j();
            return;
        }
        AbstractC4957v.m23598e().mo23605f(f254639v, "Worker result FAILURE for " + this.f254654r);
        if (this.f254643g.m259149m()) {
            m198657k();
        } else {
            m198661o();
        }
    }

    /* renamed from: g */
    public void m198653g(int i14) {
        this.f254657u = i14;
        m198663q();
        this.f254656t.cancel(true);
        if (this.f254644h != null && this.f254656t.isCancelled()) {
            this.f254644h.stop(i14);
            return;
        }
        AbstractC4957v.m23598e().mo23601a(f254639v, "WorkSpec " + this.f254643g + " is already done. Not interrupting.");
    }

    /* renamed from: h */
    public final void m198654h(String str) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            if (this.f254651o.mo259166c(str2) != C4903g0.c.CANCELLED) {
                this.f254651o.mo259172i(C4903g0.c.FAILED, str2);
            }
            linkedList.addAll(this.f254652p.mo259085a(str2));
        }
    }

    /* renamed from: i */
    public void m198655i() {
        if (m198663q()) {
            return;
        }
        this.f254650n.beginTransaction();
        try {
            C4903g0.c cVarMo259166c = this.f254651o.mo259166c(this.f254641e);
            this.f254650n.mo23440e().delete(this.f254641e);
            if (cVarMo259166c == null) {
                m198658l(false);
            } else if (cVarMo259166c == C4903g0.c.RUNNING) {
                m198652f(this.f254646j);
            } else if (!cVarMo259166c.m23404b()) {
                this.f254657u = -512;
                m198656j();
            }
            this.f254650n.setTransactionSuccessful();
            this.f254650n.endTransaction();
        } catch (Throwable th4) {
            this.f254650n.endTransaction();
            throw th4;
        }
    }

    /* renamed from: j */
    public final void m198656j() {
        this.f254650n.beginTransaction();
        try {
            this.f254651o.mo259172i(C4903g0.c.ENQUEUED, this.f254641e);
            this.f254651o.mo259173j(this.f254641e, this.f254648l.currentTimeMillis());
            this.f254651o.mo259180q(this.f254641e, this.f254643g.getNextScheduleTimeOverrideGeneration());
            this.f254651o.mo259186w(this.f254641e, -1L);
            this.f254650n.setTransactionSuccessful();
        } finally {
            this.f254650n.endTransaction();
            m198658l(true);
        }
    }

    /* renamed from: k */
    public final void m198657k() {
        this.f254650n.beginTransaction();
        try {
            this.f254651o.mo259173j(this.f254641e, this.f254648l.currentTimeMillis());
            this.f254651o.mo259172i(C4903g0.c.ENQUEUED, this.f254641e);
            this.f254651o.mo259176m(this.f254641e);
            this.f254651o.mo259180q(this.f254641e, this.f254643g.getNextScheduleTimeOverrideGeneration());
            this.f254651o.mo259181r(this.f254641e);
            this.f254651o.mo259186w(this.f254641e, -1L);
            this.f254650n.setTransactionSuccessful();
        } finally {
            this.f254650n.endTransaction();
            m198658l(false);
        }
    }

    /* renamed from: l */
    public final void m198658l(boolean z14) {
        this.f254650n.beginTransaction();
        try {
            if (!this.f254650n.mo23441f().mo259174k()) {
                C84969r.m267236c(this.f254640d, RescheduleReceiver.class, false);
            }
            if (z14) {
                this.f254651o.mo259172i(C4903g0.c.ENQUEUED, this.f254641e);
                this.f254651o.mo259164a(this.f254641e, this.f254657u);
                this.f254651o.mo259186w(this.f254641e, -1L);
            }
            this.f254650n.setTransactionSuccessful();
            this.f254650n.endTransaction();
            this.f254655s.mo272755o(Boolean.valueOf(z14));
        } catch (Throwable th4) {
            this.f254650n.endTransaction();
            throw th4;
        }
    }

    /* renamed from: m */
    public final void m198659m() {
        C4903g0.c cVarMo259166c = this.f254651o.mo259166c(this.f254641e);
        if (cVarMo259166c == C4903g0.c.RUNNING) {
            AbstractC4957v.m23598e().mo23601a(f254639v, "Status for " + this.f254641e + " is RUNNING; not doing any work and rescheduling for later execution");
            m198658l(true);
            return;
        }
        AbstractC4957v.m23598e().mo23601a(f254639v, "Status for " + this.f254641e + " is " + cVarMo259166c + " ; not doing any work");
        m198658l(false);
    }

    /* renamed from: n */
    public final void m198660n() {
        C4902g c4902gMo23308a;
        if (m198663q()) {
            return;
        }
        this.f254650n.beginTransaction();
        try {
            C81815u c81815u = this.f254643g;
            if (c81815u.state != C4903g0.c.ENQUEUED) {
                m198659m();
                this.f254650n.setTransactionSuccessful();
                AbstractC4957v.m23598e().mo23601a(f254639v, this.f254643g.workerClassName + " is not in ENQUEUED state. Nothing more to do");
                return;
            }
            if ((c81815u.m259149m() || this.f254643g.m259148l()) && this.f254648l.currentTimeMillis() < this.f254643g.m259140c()) {
                AbstractC4957v.m23598e().mo23601a(f254639v, String.format("Delaying execution for %s because it is being executed before schedule.", this.f254643g.workerClassName));
                m198658l(true);
                this.f254650n.setTransactionSuccessful();
                return;
            }
            this.f254650n.setTransactionSuccessful();
            this.f254650n.endTransaction();
            if (this.f254643g.m259149m()) {
                c4902gMo23308a = this.f254643g.input;
            } else {
                AbstractC4947n abstractC4947nM23587b = this.f254647k.getInputMergerFactory().m23587b(this.f254643g.inputMergerClassName);
                if (abstractC4947nM23587b == null) {
                    AbstractC4957v.m23598e().mo23603c(f254639v, "Could not create Input Merger " + this.f254643g.inputMergerClassName);
                    m198661o();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.f254643g.input);
                arrayList.addAll(this.f254651o.mo259169f(this.f254641e));
                c4902gMo23308a = abstractC4947nM23587b.mo23308a(arrayList);
            }
            C4902g c4902g = c4902gMo23308a;
            UUID uuidFromString = UUID.fromString(this.f254641e);
            List<String> list = this.f254653q;
            WorkerParameters.C4889a c4889a = this.f254642f;
            C81815u c81815u2 = this.f254643g;
            WorkerParameters workerParameters = new WorkerParameters(uuidFromString, c4902g, list, c4889a, c81815u2.runAttemptCount, c81815u2.getGeneration(), this.f254647k.getExecutor(), this.f254645i, this.f254647k.getWorkerFactory(), new C84955e0(this.f254650n, this.f254645i), new C84953d0(this.f254650n, this.f254649m, this.f254645i));
            if (this.f254644h == null) {
                this.f254644h = this.f254647k.getWorkerFactory().createWorkerWithDefaultFallback(this.f254640d, this.f254643g.workerClassName, workerParameters);
            }
            AbstractC4956u abstractC4956u = this.f254644h;
            if (abstractC4956u == null) {
                AbstractC4957v.m23598e().mo23603c(f254639v, "Could not create Worker " + this.f254643g.workerClassName);
                m198661o();
                return;
            }
            if (abstractC4956u.isUsed()) {
                AbstractC4957v.m23598e().mo23603c(f254639v, "Received an already-used Worker " + this.f254643g.workerClassName + "; Worker Factory should return new instances");
                m198661o();
                return;
            }
            this.f254644h.setUsed();
            if (!m198664r()) {
                m198659m();
                return;
            }
            if (m198663q()) {
                return;
            }
            RunnableC84951c0 runnableC84951c0 = new RunnableC84951c0(this.f254640d, this.f254643g, this.f254644h, workerParameters.m23315b(), this.f254645i);
            this.f254645i.mo954c().execute(runnableC84951c0);
            final InterfaceFutureC19207o<Void> interfaceFutureC19207oM267202b = runnableC84951c0.m267202b();
            this.f254656t.addListener(new Runnable() { // from class: r8.u0
                @Override // java.lang.Runnable
                public final void run() {
                    RunnableC63860v0.m198647a(this.f254636d, interfaceFutureC19207oM267202b);
                }
            }, new ExecutorC84976y());
            interfaceFutureC19207oM267202b.addListener(new a(interfaceFutureC19207oM267202b), this.f254645i.mo954c());
            this.f254656t.addListener(new b(this.f254654r), this.f254645i.mo955d());
        } finally {
            this.f254650n.endTransaction();
        }
    }

    /* renamed from: o */
    public void m198661o() {
        this.f254650n.beginTransaction();
        try {
            m198654h(this.f254641e);
            C4902g c4902gM23596e = ((AbstractC4956u.a.C89278a) this.f254646j).m23596e();
            this.f254651o.mo259180q(this.f254641e, this.f254643g.getNextScheduleTimeOverrideGeneration());
            this.f254651o.mo259189z(this.f254641e, c4902gM23596e);
            this.f254650n.setTransactionSuccessful();
        } finally {
            this.f254650n.endTransaction();
            m198658l(false);
        }
    }

    /* renamed from: p */
    public final void m198662p() {
        this.f254650n.beginTransaction();
        try {
            this.f254651o.mo259172i(C4903g0.c.SUCCEEDED, this.f254641e);
            this.f254651o.mo259189z(this.f254641e, ((AbstractC4956u.a.c) this.f254646j).m23597e());
            long jCurrentTimeMillis = this.f254648l.currentTimeMillis();
            for (String str : this.f254652p.mo259085a(this.f254641e)) {
                if (this.f254651o.mo259166c(str) == C4903g0.c.BLOCKED && this.f254652p.mo259086b(str)) {
                    AbstractC4957v.m23598e().mo23605f(f254639v, "Setting status to enqueued for " + str);
                    this.f254651o.mo259172i(C4903g0.c.ENQUEUED, str);
                    this.f254651o.mo259173j(str, jCurrentTimeMillis);
                }
            }
            this.f254650n.setTransactionSuccessful();
            this.f254650n.endTransaction();
            m198658l(false);
        } catch (Throwable th4) {
            this.f254650n.endTransaction();
            m198658l(false);
            throw th4;
        }
    }

    /* renamed from: q */
    public final boolean m198663q() {
        if (this.f254657u == -256) {
            return false;
        }
        AbstractC4957v.m23598e().mo23601a(f254639v, "Work interrupted for " + this.f254654r);
        if (this.f254651o.mo259166c(this.f254641e) == null) {
            m198658l(false);
        } else {
            m198658l(!r0.m23404b());
        }
        return true;
    }

    /* renamed from: r */
    public final boolean m198664r() {
        boolean z14;
        this.f254650n.beginTransaction();
        try {
            if (this.f254651o.mo259166c(this.f254641e) == C4903g0.c.ENQUEUED) {
                this.f254651o.mo259172i(C4903g0.c.RUNNING, this.f254641e);
                this.f254651o.mo259163C(this.f254641e);
                this.f254651o.mo259164a(this.f254641e, -256);
                z14 = true;
            } else {
                z14 = false;
            }
            this.f254650n.setTransactionSuccessful();
            this.f254650n.endTransaction();
            return z14;
        } catch (Throwable th4) {
            this.f254650n.endTransaction();
            throw th4;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f254654r = m198648b(this.f254653q);
        m198660n();
    }
}
