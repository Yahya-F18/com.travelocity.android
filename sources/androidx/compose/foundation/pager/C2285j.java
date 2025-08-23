package androidx.compose.foundation.pager;

import androidx.compose.animation.C1851z0;
import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.foundation.gestures.InterfaceC1936r0;
import androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import kotlin.C76914j;
import kotlin.C76945q2;
import kotlin.InterfaceC76910i;
import kotlin.InterfaceC76970z;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p794z.C86416g;
import p794z.C86418i;

/* compiled from: Pager.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\b\b\u0003\u0010\r\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/foundation/pager/j;", "", "<init>", "()V", "Landroidx/compose/foundation/pager/PagerState;", "state", "Landroidx/compose/foundation/pager/y;", "pagerSnapDistance", "Lv/z;", "", "decayAnimationSpec", "Lv/i;", "snapAnimationSpec", "snapPositionalThreshold", "Landroidx/compose/foundation/gestures/r0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/foundation/pager/y;Lv/z;Lv/i;FLandroidx/compose/runtime/a;II)Landroidx/compose/foundation/gestures/r0;", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "Landroidx/compose/ui/input/nestedscroll/a;", "b", "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/foundation/gestures/c0;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/input/nestedscroll/a;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.pager.j */
/* loaded from: classes.dex */
public final class C2285j {

    /* renamed from: a */
    @NotNull
    public static final C2285j f11490a = new C2285j();

    /* renamed from: b */
    public static final int f11491b = 0;

    /* compiled from: Pager.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0005\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "flingVelocity", "lowerBound", "upperBound", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FFF)Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.pager.j$a */
    public static final class a extends Lambda implements Function3<Float, Float, Float, Float> {

        /* renamed from: d */
        public final /* synthetic */ PagerState f11492d;

        /* renamed from: e */
        public final /* synthetic */ EnumC42771t f11493e;

        /* renamed from: f */
        public final /* synthetic */ float f11494f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(PagerState pagerState, EnumC42771t enumC42771t, float f14) {
            super(3);
            this.f11492d = pagerState;
            this.f11493e = enumC42771t;
            this.f11494f = f14;
        }

        @NotNull
        /* renamed from: a */
        public final Float m8564a(float f14, float f15, float f16) {
            return Float.valueOf(C86416g.m271174d(this.f11492d, this.f11493e, this.f11494f, f14, f15, f16));
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Float invoke(Float f14, Float f15, Float f16) {
            return m8564a(f14.floatValue(), f15.floatValue(), f16.floatValue());
        }
    }

    @NotNull
    /* renamed from: a */
    public final InterfaceC1936r0 m8562a(@NotNull PagerState pagerState, InterfaceC2300y interfaceC2300y, InterfaceC76970z<Float> interfaceC76970z, InterfaceC76910i<Float> interfaceC76910i, float f14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        boolean z14 = true;
        if ((i15 & 2) != 0) {
            interfaceC2300y = InterfaceC2300y.INSTANCE.m8617a(1);
        }
        if ((i15 & 4) != 0) {
            interfaceC76970z = C1851z0.m6638b(interfaceC3048a, 0);
        }
        if ((i15 & 8) != 0) {
            interfaceC76910i = C76914j.m240972l(0.0f, 400.0f, Float.valueOf(C76945q2.m241074b(IntCompanionObject.f160316a)), 1, null);
        }
        if ((i15 & 16) != 0) {
            f14 = 0.5f;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1559769181, i14, -1, "androidx.compose.foundation.pager.PagerDefaults.flingBehavior (Pager.kt:301)");
        }
        if (0.0f > f14 || f14 > 1.0f) {
            throw new IllegalArgumentException(("snapPositionalThreshold should be a number between 0 and 1. You've specified " + f14).toString());
        }
        Object obj = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        EnumC42771t enumC42771t = (EnumC42771t) interfaceC3048a.mo12231e(C3448c1.m14932m());
        boolean zMo12268t = ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(pagerState)) || (i14 & 6) == 4) | interfaceC3048a.mo12268t(interfaceC76970z) | interfaceC3048a.mo12268t(interfaceC76910i);
        if ((((i14 & 112) ^ 48) <= 32 || !interfaceC3048a.mo12268t(interfaceC2300y)) && (i14 & 48) != 32) {
            z14 = false;
        }
        boolean zMo12268t2 = interfaceC3048a.mo12268t(obj) | zMo12268t | z14 | interfaceC3048a.mo12268t(enumC42771t);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t2 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C86418i.m271206o(C86416g.m271171a(pagerState, interfaceC2300y, new a(pagerState, enumC42771t, f14)), interfaceC76970z, interfaceC76910i);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC1936r0 interfaceC1936r0 = (InterfaceC1936r0) objMo12199O;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC1936r0;
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC3261a m8563b(@NotNull PagerState pagerState, @NotNull EnumC1906c0 enumC1906c0, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(877583120, i14, -1, "androidx.compose.foundation.pager.PagerDefaults.pageNestedScrollConnection (Pager.kt:350)");
        }
        boolean z14 = ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(pagerState)) || (i14 & 6) == 4) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(enumC1906c0)) || (i14 & 48) == 32);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new C2274a(pagerState, enumC1906c0);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        C2274a c2274a = (C2274a) objMo12199O;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c2274a;
    }
}
