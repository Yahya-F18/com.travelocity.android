package p628u1;

import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import androidx.compose.p019ui.graphics.C3217r1;
import androidx.compose.p019ui.semantics.ScrollAxisRange;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import du3.C23268a;
import java.util.function.Consumer;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p396l2.C42767p;
import p461o1.C56809a;
import p659v1.C77029n;
import p659v1.C77032q;
import xv3.C84086k;
import xv3.C84097m2;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: ComposeScrollCaptureCallback.android.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001!B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J5\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u000f2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ \u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, m122960d2 = {"Lu1/c;", "Landroid/view/ScrollCaptureCallback;", "Lv1/n;", "node", "Ll2/p;", "viewportBoundsInWindow", "Lxv3/o0;", "coroutineScope", "Lu1/c$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lv1/n;Ll2/p;Lxv3/o0;Lu1/c$a;)V", "Landroid/os/CancellationSignal;", "signal", "Ljava/util/function/Consumer;", "Landroid/graphics/Rect;", "onReady", "", "onScrollCaptureSearch", "(Landroid/os/CancellationSignal;Ljava/util/function/Consumer;)V", "Landroid/view/ScrollCaptureSession;", "session", "Ljava/lang/Runnable;", "onScrollCaptureStart", "(Landroid/view/ScrollCaptureSession;Landroid/os/CancellationSignal;Ljava/lang/Runnable;)V", "captureArea", "onComplete", "onScrollCaptureImageRequest", "(Landroid/view/ScrollCaptureSession;Landroid/os/CancellationSignal;Landroid/graphics/Rect;Ljava/util/function/Consumer;)V", "onScrollCaptureEnd", "(Ljava/lang/Runnable;)V", "e", "(Landroid/view/ScrollCaptureSession;Ll2/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv1/n;", "b", "Ll2/p;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lu1/c$a;", "d", "Lxv3/o0;", "Lu1/g;", "Lu1/g;", "scrollTracker", "", PhoneLaunchActivity.TAG, "I", "requestCount", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: u1.c */
/* loaded from: classes.dex */
public final class ScrollCaptureCallbackC74632c implements ScrollCaptureCallback {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C77029n node;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C42767p viewportBoundsInWindow;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final a listener;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 coroutineScope;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C74636g scrollTracker;

    /* renamed from: f, reason: from kotlin metadata */
    public int requestCount;

    /* compiled from: ComposeScrollCaptureCallback.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, m122960d2 = {"Lu1/c$a;", "", "", "b", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: u1.c$a */
    public interface a {
        /* renamed from: a */
        void mo234752a();

        /* renamed from: b */
        void mo234753b();
    }

    /* compiled from: ComposeScrollCaptureCallback.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureEnd$1", m123675f = "ComposeScrollCaptureCallback.android.kt", m123676l = {190}, m123677m = "invokeSuspend")
    /* renamed from: u1.c$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f301759d;

        /* renamed from: f */
        public final /* synthetic */ Runnable f301761f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Runnable runnable, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f301761f = runnable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return ScrollCaptureCallbackC74632c.this.new b(this.f301761f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f301759d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C74636g c74636g = ScrollCaptureCallbackC74632c.this.scrollTracker;
                this.f301759d = 1;
                if (c74636g.m234766g(0.0f, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            ScrollCaptureCallbackC74632c.this.listener.mo234752a();
            this.f301761f.run();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ComposeScrollCaptureCallback.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureImageRequest$1", m123675f = "ComposeScrollCaptureCallback.android.kt", m123676l = {116}, m123677m = "invokeSuspend")
    /* renamed from: u1.c$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f301762d;

        /* renamed from: f */
        public final /* synthetic */ ScrollCaptureSession f301764f;

        /* renamed from: g */
        public final /* synthetic */ Rect f301765g;

        /* renamed from: h */
        public final /* synthetic */ Consumer<Rect> f301766h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ScrollCaptureSession scrollCaptureSession, Rect rect, Consumer<Rect> consumer, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f301764f = scrollCaptureSession;
            this.f301765g = rect;
            this.f301766h = consumer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return ScrollCaptureCallbackC74632c.this.new c(this.f301764f, this.f301765g, this.f301766h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f301762d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                ScrollCaptureCallbackC74632c scrollCaptureCallbackC74632c = ScrollCaptureCallbackC74632c.this;
                ScrollCaptureSession scrollCaptureSession = this.f301764f;
                C42767p c42767pM13554d = C3217r1.m13554d(this.f301765g);
                this.f301762d = 1;
                obj = scrollCaptureCallbackC74632c.m234751e(scrollCaptureSession, c42767pM13554d, this);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            this.f301766h.accept(C3217r1.m13552b((C42767p) obj));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ComposeScrollCaptureCallback.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback", m123675f = "ComposeScrollCaptureCallback.android.kt", m123676l = {129, 132}, m123677m = "onScrollCaptureImageRequest")
    /* renamed from: u1.c$d */
    public static final class d extends ContinuationImpl {

        /* renamed from: d */
        public Object f301767d;

        /* renamed from: e */
        public Object f301768e;

        /* renamed from: f */
        public Object f301769f;

        /* renamed from: g */
        public int f301770g;

        /* renamed from: h */
        public int f301771h;

        /* renamed from: i */
        public /* synthetic */ Object f301772i;

        /* renamed from: k */
        public int f301774k;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f301772i = obj;
            this.f301774k |= Integer.MIN_VALUE;
            return ScrollCaptureCallbackC74632c.this.m234751e(null, null, this);
        }
    }

    /* compiled from: ComposeScrollCaptureCallback.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0007\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@"}, m122960d2 = {"<anonymous>", "", "delta"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$scrollTracker$1", m123675f = "ComposeScrollCaptureCallback.android.kt", m123676l = {85}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: u1.c$f */
    public static final class f extends SuspendLambda implements Function2<Float, Continuation<? super Float>, Object> {

        /* renamed from: d */
        public boolean f301776d;

        /* renamed from: e */
        public int f301777e;

        /* renamed from: f */
        public /* synthetic */ float f301778f;

        public f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            f fVar = ScrollCaptureCallbackC74632c.this.new f(continuation);
            fVar.f301778f = ((Number) obj).floatValue();
            return fVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Float f14, Continuation<? super Float> continuation) {
            return m234755m(f14.floatValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            boolean z14;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f301777e;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                float f14 = this.f301778f;
                Function2<C21061g, Continuation<? super C21061g>, Object> function2M234782c = C74642m.m234782c(ScrollCaptureCallbackC74632c.this.node);
                if (function2M234782c == null) {
                    C56809a.m177184c("Required value was null.");
                    throw new KotlinNothingValueException();
                }
                boolean reverseScrolling = ((ScrollAxisRange) ScrollCaptureCallbackC74632c.this.node.getUnmergedConfig().m241484p(C77032q.f312889a.m241550I())).getReverseScrolling();
                if (reverseScrolling) {
                    f14 = -f14;
                }
                C21061g c21061gM61887d = C21061g.m61887d(C21062h.m61909a(0.0f, f14));
                this.f301776d = reverseScrolling;
                this.f301777e = 1;
                obj = function2M234782c.invoke(c21061gM61887d, this);
                if (obj == objM68194g) {
                    return objM68194g;
                }
                z14 = reverseScrolling;
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z14 = this.f301776d;
                ResultKt.m122984b(obj);
            }
            long packedValue = ((C21061g) obj).getPackedValue();
            return Boxing.m123671c(z14 ? -C21061g.m61897n(packedValue) : C21061g.m61897n(packedValue));
        }

        /* renamed from: m */
        public final Object m234755m(float f14, Continuation<? super Float> continuation) {
            return ((f) create(Float.valueOf(f14), continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public ScrollCaptureCallbackC74632c(@NotNull C77029n c77029n, @NotNull C42767p c42767p, @NotNull InterfaceC84103o0 interfaceC84103o0, @NotNull a aVar) {
        this.node = c77029n;
        this.viewportBoundsInWindow = c42767p;
        this.listener = aVar;
        this.coroutineScope = C84107p0.m264721h(interfaceC84103o0, C74635f.f301782d);
        this.scrollTracker = new C74636g(c42767p.m134828f(), new f(null));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m234751e(android.view.ScrollCaptureSession r8, p396l2.C42767p r9, kotlin.coroutines.Continuation<? super p396l2.C42767p> r10) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p628u1.ScrollCaptureCallbackC74632c.m234751e(android.view.ScrollCaptureSession, l2.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void onScrollCaptureEnd(@NotNull Runnable onReady) {
        C84086k.m264625d(this.coroutineScope, C84097m2.f346790d, null, new b(onReady, null), 2, null);
    }

    public void onScrollCaptureImageRequest(@NotNull ScrollCaptureSession session, @NotNull CancellationSignal signal, @NotNull Rect captureArea, @NotNull Consumer<Rect> onComplete) {
        C74634e.m234758c(this.coroutineScope, signal, new c(session, captureArea, onComplete, null));
    }

    public void onScrollCaptureSearch(@NotNull CancellationSignal signal, @NotNull Consumer<Rect> onReady) {
        onReady.accept(C3217r1.m13552b(this.viewportBoundsInWindow));
    }

    public void onScrollCaptureStart(@NotNull ScrollCaptureSession session, @NotNull CancellationSignal signal, @NotNull Runnable onReady) {
        this.scrollTracker.m234763d();
        this.requestCount = 0;
        this.listener.mo234753b();
        onReady.run();
    }

    /* compiled from: ComposeScrollCaptureCallback.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: u1.c$e */
    public static final class e extends Lambda implements Function1<Long, Unit> {

        /* renamed from: d */
        public static final e f301775d = new e();

        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Long l14) {
            m234754a(l14.longValue());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m234754a(long j14) {
        }
    }
}
