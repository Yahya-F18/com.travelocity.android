package androidx.compose.foundation;

import androidx.compose.p019ui.Modifier;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p002a0.C0007c;
import p002a0.C0008d;
import p002a0.InterfaceC0013i;
import p002a0.InterfaceC0016l;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84070g1;
import xv3.InterfaceC84103o0;

/* compiled from: Focusable.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u0005J\u001b\u0010\u0010\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001c\u001a\u00020\t8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Landroidx/compose/foundation/c0;", "Landroidx/compose/ui/Modifier$a;", "La0/l;", "interactionSource", "<init>", "(La0/l;)V", "", "H1", "()V", "", "isFocused", "J1", "(Z)V", "K1", "La0/i;", "interaction", "I1", "(La0/l;La0/i;)V", "d", "La0/l;", "La0/c;", "e", "La0/c;", "focusedInteraction", PhoneLaunchActivity.TAG, "Z", "getShouldAutoInvalidate", "()Z", "shouldAutoInvalidate", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.c0 */
/* loaded from: classes.dex */
public final class C1872c0 extends Modifier.AbstractC3066a {

    /* renamed from: d, reason: from kotlin metadata */
    public InterfaceC0016l interactionSource;

    /* renamed from: e, reason: from kotlin metadata */
    public C0007c focusedInteraction;

    /* renamed from: f, reason: from kotlin metadata */
    public final boolean shouldAutoInvalidate;

    /* compiled from: Focusable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.FocusableInteractionNode$emitWithFallback$1", m123675f = "Focusable.kt", m123676l = {309}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.c0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9135d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0016l f9136e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC0013i f9137f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84070g1 f9138g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0016l interfaceC0016l, InterfaceC0013i interfaceC0013i, InterfaceC84070g1 interfaceC84070g1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f9136e = interfaceC0016l;
            this.f9137f = interfaceC0013i;
            this.f9138g = interfaceC84070g1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new a(this.f9136e, this.f9137f, this.f9138g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9135d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC0016l interfaceC0016l = this.f9136e;
                InterfaceC0013i interfaceC0013i = this.f9137f;
                this.f9135d = 1;
                if (interfaceC0016l.mo18b(interfaceC0013i, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            InterfaceC84070g1 interfaceC84070g1 = this.f9138g;
            if (interfaceC84070g1 != null) {
                interfaceC84070g1.dispose();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Focusable.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "it", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.c0$b */
    public static final class b extends Lambda implements Function1<Throwable, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC0016l f9139d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0013i f9140e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC0016l interfaceC0016l, InterfaceC0013i interfaceC0013i) {
            super(1);
            this.f9139d = interfaceC0016l;
            this.f9140e = interfaceC0013i;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4) {
            invoke2(th4);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th4) {
            this.f9139d.mo17a(this.f9140e);
        }
    }

    public C1872c0(InterfaceC0016l interfaceC0016l) {
        this.interactionSource = interfaceC0016l;
    }

    /* renamed from: H1 */
    private final void m6735H1() {
        C0007c c0007c;
        InterfaceC0016l interfaceC0016l = this.interactionSource;
        if (interfaceC0016l != null && (c0007c = this.focusedInteraction) != null) {
            interfaceC0016l.mo17a(new C0008d(c0007c));
        }
        this.focusedInteraction = null;
    }

    /* renamed from: I1 */
    public final void m6736I1(InterfaceC0016l interfaceC0016l, InterfaceC0013i interfaceC0013i) {
        if (!getIsAttached()) {
            interfaceC0016l.mo17a(interfaceC0013i);
        } else {
            InterfaceC84046b2 interfaceC84046b2 = (InterfaceC84046b2) getCoroutineScope().getCoroutineContext().get(InterfaceC84046b2.INSTANCE);
            C84086k.m264625d(getCoroutineScope(), null, null, new a(interfaceC0016l, interfaceC0013i, interfaceC84046b2 != null ? interfaceC84046b2.mo264438x(new b(interfaceC0016l, interfaceC0013i)) : null, null), 3, null);
        }
    }

    /* renamed from: J1 */
    public final void m6737J1(boolean isFocused) {
        InterfaceC0016l interfaceC0016l = this.interactionSource;
        if (interfaceC0016l != null) {
            if (!isFocused) {
                C0007c c0007c = this.focusedInteraction;
                if (c0007c != null) {
                    m6736I1(interfaceC0016l, new C0008d(c0007c));
                    this.focusedInteraction = null;
                    return;
                }
                return;
            }
            C0007c c0007c2 = this.focusedInteraction;
            if (c0007c2 != null) {
                m6736I1(interfaceC0016l, new C0008d(c0007c2));
                this.focusedInteraction = null;
            }
            C0007c c0007c3 = new C0007c();
            m6736I1(interfaceC0016l, c0007c3);
            this.focusedInteraction = c0007c3;
        }
    }

    /* renamed from: K1 */
    public final void m6738K1(InterfaceC0016l interactionSource) {
        if (Intrinsics.m123810e(this.interactionSource, interactionSource)) {
            return;
        }
        m6735H1();
        this.interactionSource = interactionSource;
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }
}
