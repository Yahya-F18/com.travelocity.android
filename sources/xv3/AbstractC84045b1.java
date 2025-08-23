package xv3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cw3.C20882g;
import cw3.C20889j0;
import gw3.AbstractRunnableC30987h;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: DispatchedTask.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00060\u0002j\u0002`\u0003B\u0011\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH ¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\fH\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u0004\u0018\u00010\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c8 X \u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Lxv3/b1;", "T", "Lgw3/h;", "Lkotlinx/coroutines/SchedulerTask;", "", "resumeMode", "<init>", "(I)V", "", "h", "()Ljava/lang/Object;", "takenState", "", "cause", "", "b", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "state", PhoneLaunchActivity.TAG, "(Ljava/lang/Object;)Ljava/lang/Object;", "e", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "run", "()V", "exception", "g", "(Ljava/lang/Throwable;)V", "I", "Lkotlin/coroutines/Continuation;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkotlin/coroutines/Continuation;", "delegate", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xv3.b1 */
/* loaded from: classes11.dex */
public abstract class AbstractC84045b1<T> extends AbstractRunnableC30987h {

    /* renamed from: f, reason: from kotlin metadata */
    @JvmField
    public int resumeMode;

    public AbstractC84045b1(int i14) {
        this.resumeMode = i14;
    }

    @NotNull
    /* renamed from: c */
    public abstract Continuation<T> mo61066c();

    /* renamed from: e */
    public Throwable mo264428e(Object state) {
        C84049c0 c84049c0 = state instanceof C84049c0 ? (C84049c0) state : null;
        if (c84049c0 != null) {
            return c84049c0.cause;
        }
        return null;
    }

    /* renamed from: g */
    public final void m264430g(@NotNull Throwable exception) {
        C84095m0.m264670a(mo61066c().getContext(), new C84115r0("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", exception));
    }

    /* renamed from: h */
    public abstract Object mo61067h();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Continuation<T> continuationMo61066c = mo61066c();
            Intrinsics.m123813h(continuationMo61066c, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            C20882g c20882g = (C20882g) continuationMo61066c;
            Continuation<T> continuation = c20882g.continuation;
            Object obj = c20882g.countOrElement;
            CoroutineContext context = continuation.getContext();
            Object objM61099i = C20889j0.m61099i(context, obj);
            InterfaceC84046b2 interfaceC84046b2 = null;
            C84057d3<?> c84057d3M264619m = objM61099i != C20889j0.f71964a ? C84079i0.m264619m(continuation, context, objM61099i) : null;
            try {
                CoroutineContext context2 = continuation.getContext();
                Object objMo61067h = mo61067h();
                Throwable thMo264428e = mo264428e(objMo61067h);
                if (thMo264428e == null && C84050c1.m264454b(this.resumeMode)) {
                    interfaceC84046b2 = (InterfaceC84046b2) context2.get(InterfaceC84046b2.INSTANCE);
                }
                if (interfaceC84046b2 != null && !interfaceC84046b2.mo264413a()) {
                    CancellationException cancellationExceptionMo264432Z = interfaceC84046b2.mo264432Z();
                    mo264427b(objMo61067h, cancellationExceptionMo264432Z);
                    Result.Companion companion = Result.INSTANCE;
                    continuation.resumeWith(Result.m122974b(ResultKt.m122983a(cancellationExceptionMo264432Z)));
                } else if (thMo264428e != null) {
                    Result.Companion companion2 = Result.INSTANCE;
                    continuation.resumeWith(Result.m122974b(ResultKt.m122983a(thMo264428e)));
                } else {
                    Result.Companion companion3 = Result.INSTANCE;
                    continuation.resumeWith(Result.m122974b(mo264429f(objMo61067h)));
                }
                Unit unit = Unit.f159932a;
                if (c84057d3M264619m != null && !c84057d3M264619m.m264480b1()) {
                    return;
                }
                C20889j0.m61096f(context, objM61099i);
            } catch (Throwable th4) {
                if (c84057d3M264619m == null || c84057d3M264619m.m264480b1()) {
                    C20889j0.m61096f(context, objM61099i);
                }
                throw th4;
            }
        } catch (Throwable th5) {
            m264430g(th5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public <T> T mo264429f(Object state) {
        return state;
    }

    /* renamed from: b */
    public void mo264427b(Object takenState, @NotNull Throwable cause) {
    }
}
