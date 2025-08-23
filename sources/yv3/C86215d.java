package yv3;

import android.os.Handler;
import android.os.Looper;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import xv3.C84056d2;
import xv3.C84060e1;
import xv3.C84101n2;
import xv3.InterfaceC84070g1;
import xv3.InterfaceC84098n;
import xv3.InterfaceC84139x0;

/* compiled from: HandlerDispatcher.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B#\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB\u001d\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00162\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u00112\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010!H\u0096\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J#\u0010(\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011H\u0002¢\u0006\u0004\b(\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010)R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u00102\u001a\u00020\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101¨\u00063"}, m122960d2 = {"Lyv3/d;", "Lyv3/e;", "Lxv3/x0;", "Landroid/os/Handler;", "handler", "", "name", "", "invokeImmediately", "<init>", "(Landroid/os/Handler;Ljava/lang/String;Z)V", "(Landroid/os/Handler;Ljava/lang/String;)V", "Lkotlin/coroutines/CoroutineContext;", "context", "w0", "(Lkotlin/coroutines/CoroutineContext;)Z", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "", "q0", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "", "timeMillis", "Lxv3/n;", "continuation", "e", "(JLxv3/n;)V", "Lxv3/g1;", "i0", "(JLjava/lang/Runnable;Lkotlin/coroutines/CoroutineContext;)Lxv3/g1;", "toString", "()Ljava/lang/String;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "V0", "Landroid/os/Handler;", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "g", "Z", "h", "Lyv3/d;", "W0", "()Lyv3/d;", "immediate", "kotlinx-coroutines-android"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yv3.d */
/* loaded from: classes11.dex */
public final class C86215d extends AbstractC86216e implements InterfaceC84139x0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Handler handler;

    /* renamed from: f, reason: from kotlin metadata */
    public final String name;

    /* renamed from: g, reason: from kotlin metadata */
    public final boolean invokeImmediately;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C86215d immediate;

    /* compiled from: Runnable.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: yv3.d$a */
    public static final class a implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC84098n f355873d;

        /* renamed from: e */
        public final /* synthetic */ C86215d f355874e;

        public a(InterfaceC84098n interfaceC84098n, C86215d c86215d) {
            this.f355873d = interfaceC84098n;
            this.f355874e = c86215d;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f355873d.mo106815v(this.f355874e, Unit.f159932a);
        }
    }

    public C86215d(Handler handler, String str, boolean z14) {
        super(null);
        this.handler = handler;
        this.name = str;
        this.invokeImmediately = z14;
        this.immediate = z14 ? this : new C86215d(handler, str, true);
    }

    /* renamed from: Z0 */
    public static final void m270679Z0(C86215d c86215d, Runnable runnable) {
        c86215d.handler.removeCallbacks(runnable);
    }

    /* renamed from: b1 */
    public static final Unit m270680b1(C86215d c86215d, Runnable runnable, Throwable th4) {
        c86215d.handler.removeCallbacks(runnable);
        return Unit.f159932a;
    }

    /* renamed from: V0 */
    public final void m270682V0(CoroutineContext context, Runnable block) {
        C84056d2.m264466c(context, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        C84060e1.m264495b().mo15152q0(context, block);
    }

    @Override // yv3.AbstractC86216e
    @NotNull
    /* renamed from: W0, reason: from getter and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public C86215d mo270681K0() {
        return this.immediate;
    }

    @Override // xv3.InterfaceC84139x0
    /* renamed from: e */
    public void mo61087e(long timeMillis, @NotNull InterfaceC84098n<? super Unit> continuation) {
        final a aVar = new a(continuation, this);
        if (this.handler.postDelayed(aVar, C41123b.m123975m(timeMillis, 4611686018427387903L))) {
            continuation.mo106807O(new Function1() { // from class: yv3.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C86215d.m270680b1(this.f355867d, aVar, (Throwable) obj);
                }
            });
        } else {
            m270682V0(continuation.getF93709d(), aVar);
        }
    }

    public boolean equals(Object other) {
        if (!(other instanceof C86215d)) {
            return false;
        }
        C86215d c86215d = (C86215d) other;
        return c86215d.handler == this.handler && c86215d.invokeImmediately == this.invokeImmediately;
    }

    public int hashCode() {
        return (this.invokeImmediately ? 1231 : 1237) ^ System.identityHashCode(this.handler);
    }

    @Override // yv3.AbstractC86216e, xv3.InterfaceC84139x0
    @NotNull
    /* renamed from: i0 */
    public InterfaceC84070g1 mo61088i0(long timeMillis, @NotNull final Runnable block, @NotNull CoroutineContext context) {
        if (this.handler.postDelayed(block, C41123b.m123975m(timeMillis, 4611686018427387903L))) {
            return new InterfaceC84070g1() { // from class: yv3.b
                @Override // xv3.InterfaceC84070g1
                public final void dispose() {
                    C86215d.m270679Z0(this.f355865d, block);
                }
            };
        }
        m270682V0(context, block);
        return C84101n2.f346793d;
    }

    @Override // xv3.AbstractC84087k0
    /* renamed from: q0 */
    public void mo15152q0(@NotNull CoroutineContext context, @NotNull Runnable block) {
        if (this.handler.post(block)) {
            return;
        }
        m270682V0(context, block);
    }

    @Override // xv3.AbstractC84089k2, xv3.AbstractC84087k0
    @NotNull
    /* renamed from: toString */
    public String getName() {
        String strM264644J0 = m264644J0();
        if (strM264644J0 == null) {
            strM264644J0 = this.name;
            if (strM264644J0 == null) {
                strM264644J0 = this.handler.toString();
            }
            if (this.invokeImmediately) {
                return strM264644J0 + ".immediate";
            }
        }
        return strM264644J0;
    }

    @Override // xv3.AbstractC84087k0
    /* renamed from: w0 */
    public boolean mo61167w0(@NotNull CoroutineContext context) {
        return (this.invokeImmediately && Intrinsics.m123810e(Looper.myLooper(), this.handler.getLooper())) ? false : true;
    }

    public /* synthetic */ C86215d(Handler handler, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(handler, (i14 & 2) != 0 ? null : str);
    }

    public C86215d(@NotNull Handler handler, String str) {
        this(handler, str, false);
    }
}
