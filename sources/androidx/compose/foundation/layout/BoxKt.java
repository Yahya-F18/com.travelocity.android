package androidx.compose.foundation.layout;

import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.HashMap;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42770s;
import p396l2.EnumC42771t;

/* compiled from: Box.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a3\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004`\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001aC\u0010\u0018\u001a\u00020\u0017*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\"0\u0010\u001f\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001e\"0\u0010!\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001e\"\u0014\u0010$\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#\"\u001a\u0010'\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b%\u0010&\"\u001a\u0010+\u001a\u0004\u0018\u00010(*\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*\"\u0018\u0010.\u001a\u00020\u0000*\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006/"}, m122960d2 = {"", "propagateMinConstraints", "Ljava/util/HashMap;", "Landroidx/compose/ui/c;", "Landroidx/compose/ui/layout/k0;", "Lkotlin/collections/HashMap;", "d", "(Z)Ljava/util/HashMap;", "alignment", "h", "(Landroidx/compose/ui/c;Z)Landroidx/compose/ui/layout/k0;", "j", "(Landroidx/compose/ui/c;ZLandroidx/compose/runtime/a;I)Landroidx/compose/ui/layout/k0;", "Landroidx/compose/ui/layout/c1$a;", "Landroidx/compose/ui/layout/c1;", "placeable", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/t;", "layoutDirection", "", "boxWidth", "boxHeight", "", "i", "(Landroidx/compose/ui/layout/c1$a;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/j0;Ll2/t;IILandroidx/compose/ui/c;)V", "Landroidx/compose/ui/Modifier;", "modifier", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Ljava/util/HashMap;", "cache1", "b", "cache2", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/ui/layout/k0;", "DefaultBoxMeasurePolicy", "getEmptyBoxMeasurePolicy", "()Landroidx/compose/ui/layout/k0;", "EmptyBoxMeasurePolicy", "Landroidx/compose/foundation/layout/j;", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/layout/j0;)Landroidx/compose/foundation/layout/j;", "boxChildDataNode", "g", "(Landroidx/compose/ui/layout/j0;)Z", "matchesParentSize", "foundation-layout_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class BoxKt {

    /* renamed from: a */
    @NotNull
    public static final HashMap<InterfaceC3070c, InterfaceC3321k0> f9917a = m7203d(true);

    /* renamed from: b */
    @NotNull
    public static final HashMap<InterfaceC3070c, InterfaceC3321k0> f9918b = m7203d(false);

    /* renamed from: c */
    @NotNull
    public static final InterfaceC3321k0 f9919c = new BoxMeasurePolicy(InterfaceC3070c.INSTANCE.m12812o(), false);

    /* renamed from: d */
    @NotNull
    public static final InterfaceC3321k0 f9920d = new InterfaceC3321k0() { // from class: androidx.compose.foundation.layout.BoxKt$EmptyBoxMeasurePolicy$1
        @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
        @NotNull
        /* renamed from: c */
        public final InterfaceC3324l0 mo6306c(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull List<? extends InterfaceC3318j0> list, long j14) {
            return InterfaceC3327m0.m14130T0(interfaceC3327m0, C42753b.m134729n(j14), C42753b.m134728m(j14), null, C1968a.f9922d, 4, null);
        }

        /* compiled from: Box.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.layout.BoxKt$EmptyBoxMeasurePolicy$1$a */
        public static final class C1968a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

            /* renamed from: d */
            public static final C1968a f9922d = new C1968a();

            public C1968a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                m7210a(aVar);
                return Unit.f159932a;
            }

            /* renamed from: a */
            public final void m7210a(@NotNull AbstractC3298c1.a aVar) {
            }
        }
    };

    /* compiled from: Box.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.layout.BoxKt$a */
    public static final class C1969a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f9923d;

        /* renamed from: e */
        public final /* synthetic */ int f9924e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1969a(Modifier modifier, int i14) {
            super(2);
            this.f9923d = modifier;
            this.f9924e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            BoxKt.m7200a(this.f9923d, interfaceC3048a, C53512x1.m167679a(this.f9924e | 1));
        }
    }

    /* renamed from: a */
    public static final void m7200a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-211209833);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-211209833, i15, -1, "androidx.compose.foundation.layout.Box (Box.kt:236)");
            }
            InterfaceC3321k0 interfaceC3321k0 = f9920d;
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.mo12169B()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new C1969a(modifier, i14));
        }
    }

    /* renamed from: d */
    public static final HashMap<InterfaceC3070c, InterfaceC3321k0> m7203d(boolean z14) {
        HashMap<InterfaceC3070c, InterfaceC3321k0> map = new HashMap<>(9);
        InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
        m7204e(map, z14, companion.m12812o());
        m7204e(map, z14, companion.m12810m());
        m7204e(map, z14, companion.m12811n());
        m7204e(map, z14, companion.m12805h());
        m7204e(map, z14, companion.m12802e());
        m7204e(map, z14, companion.m12803f());
        m7204e(map, z14, companion.m12801d());
        m7204e(map, z14, companion.m12799b());
        m7204e(map, z14, companion.m12800c());
        return map;
    }

    /* renamed from: e */
    public static final void m7204e(HashMap<InterfaceC3070c, InterfaceC3321k0> map, boolean z14, InterfaceC3070c interfaceC3070c) {
        map.put(interfaceC3070c, new BoxMeasurePolicy(interfaceC3070c, z14));
    }

    /* renamed from: f */
    public static final C2018j m7205f(InterfaceC3318j0 interfaceC3318j0) {
        Object objMo14135a = interfaceC3318j0.getParentData();
        if (objMo14135a instanceof C2018j) {
            return (C2018j) objMo14135a;
        }
        return null;
    }

    /* renamed from: g */
    public static final boolean m7206g(InterfaceC3318j0 interfaceC3318j0) {
        C2018j c2018jM7205f = m7205f(interfaceC3318j0);
        if (c2018jM7205f != null) {
            return c2018jM7205f.getMatchParentSize();
        }
        return false;
    }

    @PublishedApi
    @NotNull
    /* renamed from: h */
    public static final InterfaceC3321k0 m7207h(@NotNull InterfaceC3070c interfaceC3070c, boolean z14) {
        InterfaceC3321k0 interfaceC3321k0 = (z14 ? f9917a : f9918b).get(interfaceC3070c);
        return interfaceC3321k0 == null ? new BoxMeasurePolicy(interfaceC3070c, z14) : interfaceC3321k0;
    }

    /* renamed from: i */
    public static final void m7208i(AbstractC3298c1.a aVar, AbstractC3298c1 abstractC3298c1, InterfaceC3318j0 interfaceC3318j0, EnumC42771t enumC42771t, int i14, int i15, InterfaceC3070c interfaceC3070c) {
        InterfaceC3070c interfaceC3070cM7495H1;
        C2018j c2018jM7205f = m7205f(interfaceC3318j0);
        AbstractC3298c1.a.m14005k(aVar, abstractC3298c1, ((c2018jM7205f == null || (interfaceC3070cM7495H1 = c2018jM7205f.getAlignment()) == null) ? interfaceC3070c : interfaceC3070cM7495H1).mo12797a(C42770s.m134851a(abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()), C42770s.m134851a(i14, i15), enumC42771t), 0.0f, 2, null);
    }

    @PublishedApi
    @NotNull
    /* renamed from: j */
    public static final InterfaceC3321k0 m7209j(@NotNull InterfaceC3070c interfaceC3070c, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3321k0 interfaceC3321k0;
        if (C3049b.m12463J()) {
            C3049b.m12472S(56522820, i14, -1, "androidx.compose.foundation.layout.rememberBoxMeasurePolicy (Box.kt:113)");
        }
        if (!Intrinsics.m123810e(interfaceC3070c, InterfaceC3070c.INSTANCE.m12812o()) || z14) {
            interfaceC3048a.mo12271u(-1710100211);
            boolean z15 = ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(interfaceC3070c)) || (i14 & 6) == 4) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12274v(z14)) || (i14 & 48) == 32);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new BoxMeasurePolicy(interfaceC3070c, z14);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3321k0 = (BoxMeasurePolicy) objMo12199O;
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-1710139705);
            interfaceC3048a.mo12262r();
            interfaceC3321k0 = f9919c;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC3321k0;
    }
}
