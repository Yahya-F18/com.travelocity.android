package yv3;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84060e1;
import xv3.C84106p;
import xv3.InterfaceC84098n;

/* compiled from: HandlerDispatcher.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u001f\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\t\u001a\u00020\u0000*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u0010\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\f\u0010\r\u001a\u0010\u0010\u000e\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\u000e\u0010\r\u001a\u001d\u0010\u0012\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a%\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\"\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00038\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u0012\u0004\b\u001a\u0010\u001b\"\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Landroid/os/Handler;", "", "name", "Lyv3/e;", "g", "(Landroid/os/Handler;Ljava/lang/String;)Lyv3/e;", "Landroid/os/Looper;", "", "async", "d", "(Landroid/os/Looper;Z)Landroid/os/Handler;", "", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PhoneLaunchActivity.TAG, "Lxv3/n;", "cont", "", "j", "(Lxv3/n;)V", "Landroid/view/Choreographer;", "choreographer", "h", "(Landroid/view/Choreographer;Lxv3/n;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lyv3/e;", "getMain$annotations", "()V", "Main", "Landroid/view/Choreographer;", "kotlinx-coroutines-android"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yv3.g */
/* loaded from: classes11.dex */
public final class C86218g {

    /* renamed from: a */
    @JvmField
    public static final AbstractC86216e f355876a;
    private static volatile Choreographer choreographer;

    /* compiled from: Runnable.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: yv3.g$a */
    public static final class a implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC84098n f355877d;

        public a(InterfaceC84098n interfaceC84098n) {
            this.f355877d = interfaceC84098n;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C86218g.m270693j(this.f355877d);
        }
    }

    static {
        Object objM122974b;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM122974b = Result.m122974b(new C86215d(m270687d(Looper.getMainLooper(), true), null, 2, null));
        } catch (Throwable th4) {
            Result.Companion companion2 = Result.INSTANCE;
            objM122974b = Result.m122974b(ResultKt.m122983a(th4));
        }
        f355876a = (AbstractC86216e) (Result.m122979g(objM122974b) ? null : objM122974b);
    }

    @NotNull
    /* renamed from: d */
    public static final Handler m270687d(@NotNull Looper looper, boolean z14) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (!z14) {
            return new Handler(looper);
        }
        Object objInvoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
        Intrinsics.m123813h(objInvoke, "null cannot be cast to non-null type android.os.Handler");
        return (Handler) objInvoke;
    }

    /* renamed from: e */
    public static final Object m270688e(@NotNull Continuation<? super Long> continuation) {
        Choreographer choreographer2 = choreographer;
        if (choreographer2 == null) {
            return m270689f(continuation);
        }
        C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
        c84106p.m264689B();
        m270691h(choreographer2, c84106p);
        Object objM264711u = c84106p.m264711u();
        if (objM264711u == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM264711u;
    }

    /* renamed from: f */
    public static final Object m270689f(Continuation<? super Long> continuation) {
        C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
        c84106p.m264689B();
        if (Looper.myLooper() == Looper.getMainLooper()) {
            m270693j(c84106p);
        } else {
            C84060e1.m264496c().mo15152q0(c84106p.getF93709d(), new a(c84106p));
        }
        Object objM264711u = c84106p.m264711u();
        if (objM264711u == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM264711u;
    }

    @JvmOverloads
    @JvmName
    @NotNull
    /* renamed from: g */
    public static final AbstractC86216e m270690g(@NotNull Handler handler, String str) {
        return new C86215d(handler, str);
    }

    /* renamed from: h */
    public static final void m270691h(Choreographer choreographer2, final InterfaceC84098n<? super Long> interfaceC84098n) {
        choreographer2.postFrameCallback(new Choreographer.FrameCallback() { // from class: yv3.f
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j14) {
                C86218g.m270692i(interfaceC84098n, j14);
            }
        });
    }

    /* renamed from: i */
    public static final void m270692i(InterfaceC84098n interfaceC84098n, long j14) {
        interfaceC84098n.mo106815v(C84060e1.m264496c(), Long.valueOf(j14));
    }

    /* renamed from: j */
    public static final void m270693j(InterfaceC84098n<? super Long> interfaceC84098n) {
        Choreographer choreographer2 = choreographer;
        if (choreographer2 == null) {
            choreographer2 = Choreographer.getInstance();
            Intrinsics.m123812g(choreographer2);
            choreographer = choreographer2;
        }
        m270691h(choreographer2, interfaceC84098n);
    }
}
