package uq1;

import androidx.compose.p019ui.graphics.InterfaceC3247z0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.C41123b;
import kotlin.ranges.ClosedRange;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p659v1.C77037v;

/* compiled from: ZoomUtils.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\u0010\u001a\u00020\u000f*\u00020\f2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\"2\u0010\u0018\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00130\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\" \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00198\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\" \u0010!\u001a\b\u0012\u0004\u0012\u00020\u00000\u00198\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u001d\"\u001d\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\"8F¢\u0006\u0006\u001a\u0004\b#\u0010$\"$\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\"*\u00020&8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Ld1/g;", "Lkotlin/ranges/ClosedRange;", "", "horizontalRange", "verticalRange", "g", "(JLkotlin/ranges/ClosedRange;Lkotlin/ranges/ClosedRange;)J", "Luq1/k;", "zoomLevel", "currentZoom", "l", "(Luq1/k;F)Luq1/k;", "Landroidx/compose/ui/graphics/z0;", "Luq1/t;", "zoomState", "", "n", "(Landroidx/compose/ui/graphics/z0;Luq1/t;)V", "Lkotlin/Function3;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function3;", "i", "()Lkotlin/jvm/functions/Function3;", "DefaultEnabled", "Lv1/v;", "b", "Lv1/v;", "m", "()Lv1/v;", "ZoomLevelSemanticProperty", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "CenterOffsetSemanticProperty", "Lkotlin/Function1;", "j", "()Lkotlin/jvm/functions/Function1;", "DefaultOnDoubleTap", "Luq1/c;", "k", "(Luq1/c;)Lkotlin/jvm/functions/Function1;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uq1.b0 */
/* loaded from: classes18.dex */
public final class C76216b0 {

    /* renamed from: a */
    @NotNull
    public static final Function3<Float, C21061g, Float, Boolean> f309086a = new Function3() { // from class: uq1.y
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return Boolean.valueOf(C76216b0.m238737d(((Float) obj).floatValue(), (C21061g) obj2, ((Float) obj3).floatValue()));
        }
    };

    /* renamed from: b */
    @NotNull
    public static final C77037v<EnumC76225k> f309087b = new C77037v<>("ZoomLevel", null, 2, null);

    /* renamed from: c */
    @NotNull
    public static final C77037v<C21061g> f309088c = new C77037v<>("CenterOffset", null, 2, null);

    /* compiled from: ZoomUtils.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uq1.b0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f309089a;

        static {
            int[] iArr = new int[EnumC76225k.values().length];
            try {
                iArr[EnumC76225k.f309179d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC76225k.f309180e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC76225k.f309181f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f309089a = iArr;
        }
    }

    /* renamed from: d */
    public static final boolean m238737d(float f14, C21061g c21061g, float f15) {
        return true;
    }

    /* renamed from: e */
    public static final float m238738e(EnumC76225k zoomLevel) {
        Intrinsics.checkNotNullParameter(zoomLevel, "zoomLevel");
        int i14 = a.f309089a[zoomLevel.ordinal()];
        if (i14 == 1) {
            return 1.0f;
        }
        if (i14 == 2) {
            return 2.0f;
        }
        if (i14 == 3) {
            return 3.0f;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: f */
    public static final float m238739f(C76217c c76217c, EnumC76225k zoomLevel) {
        Intrinsics.checkNotNullParameter(zoomLevel, "zoomLevel");
        int i14 = a.f309089a[zoomLevel.ordinal()];
        if (i14 == 1) {
            return C41123b.m123973k(1.0f, c76217c.getZoomMin());
        }
        if (i14 == 2) {
            return C41123b.m123978p(3.0f, c76217c.getZoomMin(), c76217c.getZoomMax());
        }
        if (i14 == 3) {
            return C41123b.m123968f(5.0f, c76217c.getZoomMax());
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: g */
    public static final long m238740g(long j14, @NotNull ClosedRange<Float> horizontalRange, @NotNull ClosedRange<Float> verticalRange) {
        Intrinsics.checkNotNullParameter(horizontalRange, "horizontalRange");
        Intrinsics.checkNotNullParameter(verticalRange, "verticalRange");
        return C21062h.m61909a(((Number) C41123b.m123985w(Float.valueOf(C21061g.m61896m(j14)), horizontalRange)).floatValue(), ((Number) C41123b.m123985w(Float.valueOf(C21061g.m61897n(j14)), verticalRange)).floatValue());
    }

    @NotNull
    /* renamed from: h */
    public static final C77037v<C21061g> m238741h() {
        return f309088c;
    }

    @NotNull
    /* renamed from: i */
    public static final Function3<Float, C21061g, Float, Boolean> m238742i() {
        return f309086a;
    }

    @NotNull
    /* renamed from: j */
    public static final Function1<EnumC76225k, Float> m238743j() {
        return new Function1() { // from class: uq1.z
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Float.valueOf(C76216b0.m238738e((EnumC76225k) obj));
            }
        };
    }

    @NotNull
    /* renamed from: k */
    public static final Function1<EnumC76225k, Float> m238744k(@NotNull final C76217c c76217c) {
        Intrinsics.checkNotNullParameter(c76217c, "<this>");
        return new Function1() { // from class: uq1.a0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Float.valueOf(C76216b0.m238739f(c76217c, (EnumC76225k) obj));
            }
        };
    }

    @NotNull
    /* renamed from: l */
    public static final EnumC76225k m238745l(@NotNull EnumC76225k zoomLevel, float f14) {
        Intrinsics.checkNotNullParameter(zoomLevel, "zoomLevel");
        return ((double) f14) <= 1.0d ? a.f309089a[zoomLevel.ordinal()] == 1 ? EnumC76225k.f309180e : EnumC76225k.f309179d : EnumC76225k.f309179d;
    }

    @NotNull
    /* renamed from: m */
    public static final C77037v<EnumC76225k> m238746m() {
        return f309087b;
    }

    /* renamed from: n */
    public static final void m238747n(@NotNull InterfaceC3247z0 interfaceC3247z0, @NotNull C76234t zoomState) {
        Intrinsics.checkNotNullParameter(interfaceC3247z0, "<this>");
        Intrinsics.checkNotNullParameter(zoomState, "zoomState");
        float fM238833r = zoomState.m238833r();
        interfaceC3247z0.mo13171j(fM238833r);
        interfaceC3247z0.mo13174l(fM238833r);
        long jM238829n = zoomState.m238829n();
        float fM61896m = C21061g.m61896m(jM238829n);
        float fM61897n = C21061g.m61897n(jM238829n);
        interfaceC3247z0.mo13176m(fM61896m);
        interfaceC3247z0.mo13165e(fM61897n);
        interfaceC3247z0.mo13169i(zoomState.m238832q());
    }
}
