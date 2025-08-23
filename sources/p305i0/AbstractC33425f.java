package p305i0;

import androidx.compose.foundation.InterfaceC1966l0;
import androidx.compose.foundation.InterfaceC2256m0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.C53493s2;
import kotlin.C90423g0;
import kotlin.Deprecated;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0013i;
import p002a0.InterfaceC0014j;
import p002a0.InterfaceC0018n;
import p396l2.C42759h;
import xv3.InterfaceC84103o0;

/* compiled from: Ripple.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b!\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJF\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006H'ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001cR\u001a\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006 "}, m122960d2 = {"Li0/f;", "Landroidx/compose/foundation/l0;", "", "bounded", "Ll2/h;", "radius", "Ln0/d3;", "Landroidx/compose/ui/graphics/Color;", "color", "<init>", "(ZFLn0/d3;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "La0/j;", "interactionSource", "Landroidx/compose/foundation/m0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(La0/j;Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/m0;", "Li0/g;", "rippleAlpha", "Li0/m;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(La0/j;ZFLn0/d3;Ln0/d3;Landroidx/compose/runtime/a;I)Li0/m;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Z", "b", "F", "Ln0/d3;", "material-ripple_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: i0.f */
/* loaded from: classes.dex */
public abstract class AbstractC33425f implements InterfaceC1966l0 {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean bounded;

    /* renamed from: b, reason: from kotlin metadata */
    public final float radius;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3<Color> color;

    /* compiled from: Ripple.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material.ripple.Ripple$rememberUpdatedInstance$1$1", m123675f = "Ripple.kt", m123676l = {PhoneLaunchActivity.RequestCodeConstants.LOYALTY_HISTORY_REQUEST_CODE}, m123677m = "invokeSuspend")
    /* renamed from: i0.f$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f126093d;

        /* renamed from: e */
        public /* synthetic */ Object f126094e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC0014j f126095f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC33432m f126096g;

        /* compiled from: Ripple.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"La0/i;", "interaction", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(La0/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: i0.f$a$a, reason: collision with other inner class name */
        public static final class C89773a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ AbstractC33432m f126097d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC84103o0 f126098e;

            public C89773a(AbstractC33432m abstractC33432m, InterfaceC84103o0 interfaceC84103o0) {
                this.f126097d = abstractC33432m;
                this.f126098e = interfaceC84103o0;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(@NotNull InterfaceC0013i interfaceC0013i, @NotNull Continuation<? super Unit> continuation) {
                if (interfaceC0013i instanceof InterfaceC0018n.b) {
                    this.f126097d.mo99035c((InterfaceC0018n.b) interfaceC0013i, this.f126098e);
                } else if (interfaceC0013i instanceof InterfaceC0018n.c) {
                    this.f126097d.mo99036g(((InterfaceC0018n.c) interfaceC0013i).getPress());
                } else if (interfaceC0013i instanceof InterfaceC0018n.a) {
                    this.f126097d.mo99036g(((InterfaceC0018n.a) interfaceC0013i).getPress());
                } else {
                    this.f126097d.m99072h(interfaceC0013i, this.f126098e);
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0014j interfaceC0014j, AbstractC33432m abstractC33432m, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f126095f = interfaceC0014j;
            this.f126096g = abstractC33432m;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            a aVar = new a(this.f126095f, this.f126096g, continuation);
            aVar.f126094e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f126093d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f126094e;
                InterfaceC5604i<InterfaceC0013i> interfaceC5604iMo15c = this.f126095f.mo15c();
                C89773a c89773a = new C89773a(this.f126096g, interfaceC84103o0);
                this.f126093d = 1;
                if (interfaceC5604iMo15c.collect(c89773a, this) == objM68194g) {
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

    public /* synthetic */ AbstractC33425f(boolean z14, float f14, InterfaceC53426d3 interfaceC53426d3, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, f14, interfaceC53426d3);
    }

    @Override // androidx.compose.foundation.InterfaceC1966l0
    @Deprecated
    @NotNull
    /* renamed from: a */
    public final InterfaceC2256m0 mo7194a(@NotNull InterfaceC0014j interfaceC0014j, InterfaceC3048a interfaceC3048a, int i14) {
        long jMo11368a;
        interfaceC3048a.mo12271u(988743187);
        if (C3049b.m12463J()) {
            C3049b.m12472S(988743187, i14, -1, "androidx.compose.material.ripple.Ripple.rememberUpdatedInstance (Ripple.kt:196)");
        }
        InterfaceC33435p interfaceC33435p = (InterfaceC33435p) interfaceC3048a.mo12231e(C33436q.m99097d());
        if (this.color.getValue().getValue() != 16) {
            interfaceC3048a.mo12271u(-303571590);
            interfaceC3048a.mo12262r();
            jMo11368a = this.color.getValue().getValue();
        } else {
            interfaceC3048a.mo12271u(-303521246);
            jMo11368a = interfaceC33435p.mo11368a(interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        InterfaceC53426d3<Color> interfaceC53426d3M167631r = C53493s2.m167631r(Color.m13116j(jMo11368a), interfaceC3048a, 0);
        InterfaceC53426d3<RippleAlpha> interfaceC53426d3M167631r2 = C53493s2.m167631r(interfaceC33435p.mo11369b(interfaceC3048a, 0), interfaceC3048a, 0);
        int i15 = i14 & 14;
        AbstractC33432m abstractC33432mMo99047c = mo99047c(interfaceC0014j, this.bounded, this.radius, interfaceC53426d3M167631r, interfaceC53426d3M167631r2, interfaceC3048a, i15 | ((i14 << 12) & 458752));
        boolean zMo12203Q = interfaceC3048a.mo12203Q(abstractC33432mMo99047c) | (((i15 ^ 6) > 4 && interfaceC3048a.mo12268t(interfaceC0014j)) || (i14 & 6) == 4);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new a(interfaceC0014j, abstractC33432mMo99047c, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        C90423g0.m167426f(abstractC33432mMo99047c, interfaceC0014j, (Function2) objMo12199O, interfaceC3048a, (i14 << 3) & 112);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return abstractC33432mMo99047c;
    }

    @NotNull
    /* renamed from: c */
    public abstract AbstractC33432m mo99047c(@NotNull InterfaceC0014j interfaceC0014j, boolean z14, float f14, @NotNull InterfaceC53426d3<Color> interfaceC53426d3, @NotNull InterfaceC53426d3<RippleAlpha> interfaceC53426d32, InterfaceC3048a interfaceC3048a, int i14);

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AbstractC33425f)) {
            return false;
        }
        AbstractC33425f abstractC33425f = (AbstractC33425f) other;
        return this.bounded == abstractC33425f.bounded && C42759h.m134764r(this.radius, abstractC33425f.radius) && Intrinsics.m123810e(this.color, abstractC33425f.color);
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.bounded) * 31) + C42759h.m134765t(this.radius)) * 31) + this.color.hashCode();
    }

    public AbstractC33425f(boolean z14, float f14, InterfaceC53426d3<Color> interfaceC53426d3) {
        this.bounded = z14;
        this.radius = f14;
        this.color = interfaceC53426d3;
    }
}
