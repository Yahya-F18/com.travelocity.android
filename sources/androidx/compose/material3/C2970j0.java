package androidx.compose.material3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0013i;
import p002a0.InterfaceC0016l;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: Slider.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0018\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001d\u001a\u0004\b \u0010\u001f¨\u0006!"}, m122960d2 = {"Landroidx/compose/material3/j0;", "", "Landroidx/compose/material3/k0;", "state", "La0/l;", "startInteractionSource", "endInteractionSource", "<init>", "(Landroidx/compose/material3/k0;La0/l;La0/l;)V", "", "draggingStart", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)La0/l;", "", "eventX", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(F)I", "posX", "La0/i;", "interaction", "Lxv3/o0;", "scope", "", "b", "(ZFLa0/i;Lxv3/o0;)V", "Landroidx/compose/material3/k0;", "getState", "()Landroidx/compose/material3/k0;", "La0/l;", "getStartInteractionSource", "()La0/l;", "getEndInteractionSource", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.material3.j0 */
/* loaded from: classes.dex */
public final class C2970j0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C2973k0 state;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0016l startInteractionSource;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0016l endInteractionSource;

    /* compiled from: Slider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material3.RangeSliderLogic$captureThumb$1", m123675f = "Slider.kt", m123676l = {1739}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material3.j0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f17079d;

        /* renamed from: f */
        public final /* synthetic */ boolean f17081f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC0013i f17082g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z14, InterfaceC0013i interfaceC0013i, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f17081f = z14;
            this.f17082g = interfaceC0013i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C2970j0.this.new a(this.f17081f, this.f17082g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f17079d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC0016l interfaceC0016lM11889a = C2970j0.this.m11889a(this.f17081f);
                InterfaceC0013i interfaceC0013i = this.f17082g;
                this.f17079d = 1;
                if (interfaceC0016lM11889a.mo18b(interfaceC0013i, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C2970j0(@NotNull C2973k0 c2973k0, @NotNull InterfaceC0016l interfaceC0016l, @NotNull InterfaceC0016l interfaceC0016l2) {
        this.state = c2973k0;
        this.startInteractionSource = interfaceC0016l;
        this.endInteractionSource = interfaceC0016l2;
    }

    @NotNull
    /* renamed from: a */
    public final InterfaceC0016l m11889a(boolean draggingStart) {
        return draggingStart ? this.startInteractionSource : this.endInteractionSource;
    }

    /* renamed from: b */
    public final void m11890b(boolean draggingStart, float posX, @NotNull InterfaceC0013i interaction, @NotNull InterfaceC84103o0 scope) {
        C2973k0 c2973k0 = this.state;
        c2973k0.m11940x(draggingStart, posX - (draggingStart ? c2973k0.m11931o() : c2973k0.m11930n()));
        C84086k.m264625d(scope, null, null, new a(draggingStart, interaction, null), 3, null);
    }

    /* renamed from: c */
    public final int m11891c(float eventX) {
        return Float.compare(Math.abs(this.state.m11931o() - eventX), Math.abs(this.state.m11930n() - eventX));
    }
}
