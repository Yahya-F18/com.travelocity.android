package p469o9;

import android.view.View;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p615t9.C71915m;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.C84128u1;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;
import xv3.InterfaceC84131v0;

/* compiled from: ViewTargetRequestManager.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0014\u0010\u0005J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0015\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, m122960d2 = {"Lo9/u;", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "Lxv3/v0;", "Lo9/j;", "job", "Lo9/s;", "b", "(Lxv3/v0;)Lo9/s;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "Lo9/t;", ReqResponseLog.KEY_REQUEST, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lo9/t;)V", Defaults.ABLY_VERSION_PARAM, "onViewAttachedToWindow", "onViewDetachedFromWindow", "d", "Landroid/view/View;", "e", "Lo9/s;", "currentDisposable", "Lxv3/b2;", PhoneLaunchActivity.TAG, "Lxv3/b2;", "pendingClear", "g", "Lo9/t;", "currentRequest", "", "h", "Z", "isRestart", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: o9.u */
/* loaded from: classes12.dex */
public final class ViewOnAttachStateChangeListenerC57190u implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final View view;

    /* renamed from: e, reason: from kotlin metadata */
    public C57188s currentDisposable;

    /* renamed from: f, reason: from kotlin metadata */
    public InterfaceC84046b2 pendingClear;

    /* renamed from: g, reason: from kotlin metadata */
    public C57189t currentRequest;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean isRestart;

    /* compiled from: ViewTargetRequestManager.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "coil.request.ViewTargetRequestManager$dispose$1", m123675f = "ViewTargetRequestManager.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: o9.u$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f226784d;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return ViewOnAttachStateChangeListenerC57190u.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f226784d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ViewOnAttachStateChangeListenerC57190u.this.m178317c(null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public ViewOnAttachStateChangeListenerC57190u(@NotNull View view) {
        this.view = view;
    }

    /* renamed from: a */
    public final synchronized void m178315a() {
        try {
            InterfaceC84046b2 interfaceC84046b2 = this.pendingClear;
            if (interfaceC84046b2 != null) {
                InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
            }
            this.pendingClear = C84086k.m264625d(C84128u1.f346822d, C84060e1.m264496c().mo270681K0(), null, new a(null), 2, null);
            this.currentDisposable = null;
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @NotNull
    /* renamed from: b */
    public final synchronized C57188s m178316b(@NotNull InterfaceC84131v0<? extends AbstractC57179j> job) {
        C57188s c57188s = this.currentDisposable;
        if (c57188s != null && C71915m.m224476r() && this.isRestart) {
            this.isRestart = false;
            c57188s.m178312a(job);
            return c57188s;
        }
        InterfaceC84046b2 interfaceC84046b2 = this.pendingClear;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        this.pendingClear = null;
        C57188s c57188s2 = new C57188s(this.view, job);
        this.currentDisposable = c57188s2;
        return c57188s2;
    }

    /* renamed from: c */
    public final void m178317c(C57189t request) {
        C57189t c57189t = this.currentRequest;
        if (c57189t != null) {
            c57189t.m178313a();
        }
        this.currentRequest = request;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(@NotNull View v14) {
        C57189t c57189t = this.currentRequest;
        if (c57189t == null) {
            return;
        }
        this.isRestart = true;
        c57189t.m178314b();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(@NotNull View v14) {
        C57189t c57189t = this.currentRequest;
        if (c57189t != null) {
            c57189t.m178313a();
        }
    }
}
