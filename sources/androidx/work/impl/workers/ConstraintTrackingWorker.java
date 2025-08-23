package androidx.work.impl.workers;

import android.content.Context;
import android.os.Build;
import androidx.work.AbstractC4956u;
import androidx.work.AbstractC4957v;
import androidx.work.WorkerParameters;
import androidx.work.impl.constraints.trackers.C4934m;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.google.common.util.concurrent.InterfaceFutureC19207o;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p040b9.C6235d;
import p567r8.C63848p0;
import p635u8.AbstractC75055b;
import p635u8.C75058e;
import p635u8.C75059f;
import p635u8.InterfaceC75057d;
import p731x8.C81815u;
import p731x8.InterfaceC81816v;
import p768y8.ExecutorC84976y;
import p803z8.C86922c;
import xv3.AbstractC84087k0;
import xv3.InterfaceC84046b2;

/* compiled from: ConstraintTrackingWorker.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR8\u0010$\u001a&\u0012\f\u0012\n !*\u0004\u0018\u00010\n0\n !*\u0012\u0012\f\u0012\n !*\u0004\u0018\u00010\n0\n\u0018\u00010 0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R(\u0010*\u001a\u0004\u0018\u00010\u00012\b\u0010%\u001a\u0004\u0018\u00010\u00018G@BX\u0086\u000e¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006+"}, m122960d2 = {"Landroidx/work/impl/workers/ConstraintTrackingWorker;", "Landroidx/work/u;", "Lu8/d;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Lcom/google/common/util/concurrent/o;", "Landroidx/work/u$a;", "startWork", "()Lcom/google/common/util/concurrent/o;", "", "onStopped", "()V", "Lx8/u;", "workSpec", "Lu8/b;", "state", "b", "(Lx8/u;Lu8/b;)V", "e", "d", "Landroidx/work/WorkerParameters;", "", "Ljava/lang/Object;", "lock", "", PhoneLaunchActivity.TAG, "Z", "areConstraintsUnmet", "Lz8/c;", "kotlin.jvm.PlatformType", "g", "Lz8/c;", "future", "<set-?>", "h", "Landroidx/work/u;", "getDelegate", "()Landroidx/work/u;", "delegate", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes12.dex */
public final class ConstraintTrackingWorker extends AbstractC4956u implements InterfaceC75057d {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final WorkerParameters workerParameters;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Object lock;

    /* renamed from: f, reason: from kotlin metadata */
    public volatile boolean areConstraintsUnmet;

    /* renamed from: g, reason: from kotlin metadata */
    public final C86922c<AbstractC4956u.a> future;

    /* renamed from: h, reason: from kotlin metadata */
    public AbstractC4956u delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker(@NotNull Context appContext, @NotNull WorkerParameters workerParameters) {
        super(appContext, workerParameters);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerParameters, "workerParameters");
        this.workerParameters = workerParameters;
        this.lock = new Object();
        this.future = C86922c.m272766s();
    }

    /* renamed from: f */
    public static final void m23576f(InterfaceC84046b2 job) {
        Intrinsics.checkNotNullParameter(job, "$job");
        job.mo264434d(null);
    }

    /* renamed from: g */
    public static final void m23577g(ConstraintTrackingWorker this$0, InterfaceFutureC19207o innerFuture) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(innerFuture, "$innerFuture");
        synchronized (this$0.lock) {
            try {
                if (this$0.areConstraintsUnmet) {
                    C86922c<AbstractC4956u.a> future = this$0.future;
                    Intrinsics.checkNotNullExpressionValue(future, "future");
                    C6235d.m27466e(future);
                } else {
                    this$0.future.mo272757q(innerFuture);
                }
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: h */
    public static final void m23578h(ConstraintTrackingWorker this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m23579e();
    }

    @Override // p635u8.InterfaceC75057d
    /* renamed from: b */
    public void mo23491b(@NotNull C81815u workSpec, @NotNull AbstractC75055b state) {
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        Intrinsics.checkNotNullParameter(state, "state");
        AbstractC4957v.m23598e().mo23601a(C6235d.f32456a, "Constraints changed for " + workSpec);
        if (state instanceof AbstractC75055b.ConstraintsNotMet) {
            synchronized (this.lock) {
                this.areConstraintsUnmet = true;
                Unit unit = Unit.f159932a;
            }
        }
    }

    /* renamed from: e */
    public final void m23579e() {
        if (this.future.isCancelled()) {
            return;
        }
        String strM23394j = getInputData().m23394j("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
        AbstractC4957v abstractC4957vM23598e = AbstractC4957v.m23598e();
        Intrinsics.checkNotNullExpressionValue(abstractC4957vM23598e, "get()");
        if (strM23394j == null || strM23394j.length() == 0) {
            abstractC4957vM23598e.mo23603c(C6235d.f32456a, "No worker to delegate to.");
            C86922c<AbstractC4956u.a> future = this.future;
            Intrinsics.checkNotNullExpressionValue(future, "future");
            C6235d.m27465d(future);
            return;
        }
        AbstractC4956u abstractC4956uCreateWorkerWithDefaultFallback = getWorkerFactory().createWorkerWithDefaultFallback(getApplicationContext(), strM23394j, this.workerParameters);
        this.delegate = abstractC4956uCreateWorkerWithDefaultFallback;
        if (abstractC4956uCreateWorkerWithDefaultFallback == null) {
            abstractC4957vM23598e.mo23601a(C6235d.f32456a, "No worker to delegate to.");
            C86922c<AbstractC4956u.a> future2 = this.future;
            Intrinsics.checkNotNullExpressionValue(future2, "future");
            C6235d.m27465d(future2);
            return;
        }
        C63848p0 c63848p0M198601t = C63848p0.m198601t(getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(c63848p0M198601t, "getInstance(applicationContext)");
        InterfaceC81816v interfaceC81816vMo23441f = c63848p0M198601t.m198614y().mo23441f();
        String string = getId().toString();
        Intrinsics.checkNotNullExpressionValue(string, "id.toString()");
        C81815u c81815uMo259184u = interfaceC81816vMo23441f.mo259184u(string);
        if (c81815uMo259184u == null) {
            C86922c<AbstractC4956u.a> future3 = this.future;
            Intrinsics.checkNotNullExpressionValue(future3, "future");
            C6235d.m27465d(future3);
            return;
        }
        C4934m c4934mM198613x = c63848p0M198601t.m198613x();
        Intrinsics.checkNotNullExpressionValue(c4934mM198613x, "workManagerImpl.trackers");
        C75058e c75058e = new C75058e(c4934mM198613x);
        AbstractC84087k0 abstractC84087k0Mo952a = c63848p0M198601t.m198615z().mo952a();
        Intrinsics.checkNotNullExpressionValue(abstractC84087k0Mo952a, "workManagerImpl.workTask…r.taskCoroutineDispatcher");
        final InterfaceC84046b2 interfaceC84046b2M235302b = C75059f.m235302b(c75058e, c81815uMo259184u, abstractC84087k0Mo952a, this);
        this.future.addListener(new Runnable() { // from class: b9.b
            @Override // java.lang.Runnable
            public final void run() {
                ConstraintTrackingWorker.m23576f(interfaceC84046b2M235302b);
            }
        }, new ExecutorC84976y());
        if (!c75058e.m235297a(c81815uMo259184u)) {
            abstractC4957vM23598e.mo23601a(C6235d.f32456a, "Constraints not met for delegate " + strM23394j + ". Requesting retry.");
            C86922c<AbstractC4956u.a> future4 = this.future;
            Intrinsics.checkNotNullExpressionValue(future4, "future");
            C6235d.m27466e(future4);
            return;
        }
        abstractC4957vM23598e.mo23601a(C6235d.f32456a, "Constraints met for delegate " + strM23394j);
        try {
            AbstractC4956u abstractC4956u = this.delegate;
            Intrinsics.m123812g(abstractC4956u);
            final InterfaceFutureC19207o<AbstractC4956u.a> interfaceFutureC19207oStartWork = abstractC4956u.startWork();
            Intrinsics.checkNotNullExpressionValue(interfaceFutureC19207oStartWork, "delegate!!.startWork()");
            interfaceFutureC19207oStartWork.addListener(new Runnable() { // from class: b9.c
                @Override // java.lang.Runnable
                public final void run() {
                    ConstraintTrackingWorker.m23577g(this.f32454d, interfaceFutureC19207oStartWork);
                }
            }, getBackgroundExecutor());
        } catch (Throwable th4) {
            abstractC4957vM23598e.mo23602b(C6235d.f32456a, "Delegated worker " + strM23394j + " threw exception in startWork.", th4);
            synchronized (this.lock) {
                try {
                    if (!this.areConstraintsUnmet) {
                        C86922c<AbstractC4956u.a> future5 = this.future;
                        Intrinsics.checkNotNullExpressionValue(future5, "future");
                        C6235d.m27465d(future5);
                    } else {
                        abstractC4957vM23598e.mo23601a(C6235d.f32456a, "Constraints were unmet, Retrying.");
                        C86922c<AbstractC4956u.a> future6 = this.future;
                        Intrinsics.checkNotNullExpressionValue(future6, "future");
                        C6235d.m27466e(future6);
                    }
                } catch (Throwable th5) {
                    throw th5;
                }
            }
        }
    }

    @Override // androidx.work.AbstractC4956u
    public void onStopped() {
        super.onStopped();
        AbstractC4956u abstractC4956u = this.delegate;
        if (abstractC4956u == null || abstractC4956u.isStopped()) {
            return;
        }
        abstractC4956u.stop(Build.VERSION.SDK_INT >= 31 ? getStopReason() : 0);
    }

    @Override // androidx.work.AbstractC4956u
    @NotNull
    public InterfaceFutureC19207o<AbstractC4956u.a> startWork() {
        getBackgroundExecutor().execute(new Runnable() { // from class: b9.a
            @Override // java.lang.Runnable
            public final void run() {
                ConstraintTrackingWorker.m23578h(this.f32452d);
            }
        });
        C86922c<AbstractC4956u.a> future = this.future;
        Intrinsics.checkNotNullExpressionValue(future, "future");
        return future;
    }
}
