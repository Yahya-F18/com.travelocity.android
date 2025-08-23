package zq2;

import android.annotation.SuppressLint;
import android.text.TextPaint;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2027m;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18434i;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexItemElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridElement;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;

/* compiled from: ButtonToggleGroupWithDynamicColumns.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a5\u0010\t\u001a\u00020\b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\t\u0010\n\u001a-\u0010\r\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001aA\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00122\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a%\u0010\u0016\u001a\u00020\u00152\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a!\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a!\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0003¢\u0006\u0004\b\u001d\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"", "Lzq2/a;", "items", "", "isStackedHorizontally", "", "threshold", "expanded", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;ZIZLandroidx/compose/runtime/a;I)V", LayoutGridElement.JSON_PROPERTY_COLUMNS, "rowIndex", "e", "(IILjava/util/List;Landroidx/compose/runtime/a;I)V", UrlParamsAndKeys.optionsParam, "Ll2/h;", LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH, "Lkotlin/Pair;", "l", "(Ljava/util/List;FZILandroidx/compose/runtime/a;I)Lkotlin/Pair;", "", "i", "(Ljava/util/List;ZLandroidx/compose/runtime/a;I)F", "Landroid/text/TextPaint;", "textPaint", "option", "k", "(Landroid/text/TextPaint;Lzq2/a;Landroidx/compose/runtime/a;I)F", "j", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zq2.d */
/* loaded from: classes2.dex */
public final class C88299d {

    /* compiled from: ButtonToggleGroupWithDynamicColumns.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: zq2.d$a */
    public static final class a implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f365409d;

        /* renamed from: e */
        public final /* synthetic */ int f365410e;

        /* renamed from: f */
        public final /* synthetic */ List<ButtonToggleData> f365411f;

        /* renamed from: g */
        public final /* synthetic */ boolean f365412g;

        public a(boolean z14, int i14, List<ButtonToggleData> list, boolean z15) {
            this.f365409d = z14;
            this.f365410e = i14;
            this.f365411f = list;
            this.f365412g = z15;
        }

        /* renamed from: a */
        public final void m277876a(InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(BoxWithConstraints) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1834854226, i14, -1, "com.eg.shareduicomponents.sortandfilter.ButtonToggleGroupWithDynamicColumns.<anonymous> (ButtonToggleGroupWithDynamicColumns.kt:37)");
            }
            Pair pairM277875l = C88299d.m277875l(this.f365411f, BoxWithConstraints.mo7530f(), this.f365412g, this.f365409d ? Integer.MAX_VALUE : this.f365410e, interfaceC3048a, 0);
            int iIntValue = ((Number) pairM277875l.m122967a()).intValue();
            int iIntValue2 = ((Number) pairM277875l.m122968b()).intValue();
            Modifier modifierM7555a = C2042r0.m7555a(Modifier.INSTANCE, EnumC2048t0.Max);
            boolean z14 = this.f365409d;
            List<ButtonToggleData> list = this.f365411f;
            int i15 = this.f365410e;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7555a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a.mo12271u(1025710238);
            for (int i16 = 0; i16 < iIntValue; i16++) {
                Modifier modifierMo7547a = c2044s.mo7547a(C2043r1.m7569d(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, true);
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), true);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierMo7547a);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
                C2024l c2024l = C2024l.f10204a;
                C88299d.m277868e(iIntValue2, i16, z14 ? list : CollectionsKt.m123336i1(list, i15), interfaceC3048a, 0);
                interfaceC3048a.mo12244l();
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m277876a(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: c */
    public static final void m277866c(@NotNull final List<ButtonToggleData> items, final boolean z14, final int i14, final boolean z15, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(items, "items");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-174500776);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(items) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z15) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-174500776, i16, -1, "com.eg.shareduicomponents.sortandfilter.ButtonToggleGroupWithDynamicColumns (ButtonToggleGroupWithDynamicColumns.kt:35)");
            }
            C2027m.m7517a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), null, false, C76975c.m241308e(-1834854226, true, new a(z15, i14, items, z14), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 3078, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zq2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88299d.m277867d(items, z14, i14, z15, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m277867d(List list, boolean z14, int i14, boolean z15, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m277866c(list, z14, i14, z15, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    @SuppressLint({"UnrememberedMutableState"})
    /* renamed from: e */
    public static final void m277868e(final int i14, final int i15, final List<ButtonToggleData> list, InterfaceC3048a interfaceC3048a, final int i16) {
        int i17;
        int i18;
        int i19;
        int i24 = i14;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(148559952);
        if ((i16 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12283y(i24) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i15) ? 32 : 16;
        }
        if ((i16 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(list) ? 256 : 128;
        }
        if ((i17 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(148559952, i17, -1, "com.eg.shareduicomponents.sortandfilter.ButtonToggleRow (ButtonToggleGroupWithDynamicColumns.kt:65)");
            }
            Modifier modifierM7555a = C2042r0.m7555a(Modifier.INSTANCE, EnumC2048t0.Max);
            int i25 = 0;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7555a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(1427868449);
            int i26 = 0;
            while (i26 < i24) {
                int i27 = (i15 * i24) + i26;
                if (i27 < list.size()) {
                    interfaceC3048aMo12172C.mo12271u(1832628099);
                    Modifier modifierMo7511a = c2038p1.mo7511a(C2043r1.m7569d(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, true);
                    InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), true);
                    int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, i25);
                    InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierMo7511a);
                    InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
                    if (interfaceC3048aMo12172C.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048aMo12172C.mo12250n();
                    if (interfaceC3048aMo12172C.getInserting()) {
                        interfaceC3048aMo12172C.mo12213V(function0M14357a2);
                    } else {
                        interfaceC3048aMo12172C.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion2.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
                    if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                        interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                        interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
                    C2024l c2024l = C2024l.f10204a;
                    ButtonToggleData buttonToggleData = list.get(i27);
                    int i28 = i26;
                    String label = buttonToggleData.getLabel();
                    String subtext = buttonToggleData.getSubtext();
                    Integer icon = buttonToggleData.getIcon();
                    i18 = i28;
                    i19 = i25;
                    C18434i.m45982c(label, buttonToggleData.getStacked(), buttonToggleData.getSelectedState(), C1998d1.m7348k(buttonToggleData.getModifier(), C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), subtext, icon, null, buttonToggleData.getIsEnabled(), buttonToggleData.m277859d(), interfaceC3048aMo12172C, 0, 64);
                    interfaceC3048aMo12172C.mo12244l();
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    i18 = i26;
                    i19 = i25;
                    interfaceC3048aMo12172C.mo12271u(1833383941);
                    C2049t1.m7612a(c2038p1.mo7511a(Modifier.INSTANCE, 1.0f, true), interfaceC3048aMo12172C, i19);
                    interfaceC3048aMo12172C.mo12262r();
                }
                i26 = i18 + 1;
                i25 = i19;
                i24 = i14;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zq2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88299d.m277869f(i14, i15, list, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m277869f(int i14, int i15, List list, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m277868e(i14, i15, list, interfaceC3048a, C53512x1.m167679a(i16 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final float m277872i(List<ButtonToggleData> list, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        float fMax;
        interfaceC3048a.mo12271u(-980252136);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-980252136, i14, -1, "com.eg.shareduicomponents.sortandfilter.getMaxWidthCard (ButtonToggleGroupWithDynamicColumns.kt:116)");
        }
        TextPaint textPaint = new TextPaint();
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        float fMo6765w1 = interfaceC42755d.mo6765w1(c18518c.m48428o4(interfaceC3048a, i15));
        textPaint.setTextSize(interfaceC42755d.mo6765w1(c18518c.m48408m0(interfaceC3048a, i15)));
        interfaceC3048a.mo12271u(-199245241);
        for (ButtonToggleData buttonToggleData : list) {
            if (z14) {
                interfaceC3048a.mo12271u(934159639);
                fMax = Math.max(fMo6765w1, m277873j(textPaint, buttonToggleData, interfaceC3048a, 0));
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(934325241);
                fMax = Math.max(fMo6765w1, m277874k(textPaint, buttonToggleData, interfaceC3048a, 0));
                interfaceC3048a.mo12262r();
            }
            fMo6765w1 = fMax;
        }
        interfaceC3048a.mo12262r();
        float fMo6765w12 = fMo6765w1 + (2 * interfaceC42755d.mo6765w1(C18518c.f60317a.m48392k0(interfaceC3048a, C18518c.f60318b)));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fMo6765w12;
    }

    /* renamed from: j */
    public static final float m277873j(TextPaint textPaint, ButtonToggleData buttonToggleData, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1418785022);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1418785022, i14, -1, "com.eg.shareduicomponents.sortandfilter.getMaxWidthForHorizontallyStackedTile (ButtonToggleGroupWithDynamicColumns.kt:164)");
        }
        if (buttonToggleData != null) {
            buttonToggleData.getIcon();
        }
        interfaceC3048a.mo12271u(132602156);
        float fMo6765w1 = ((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6765w1(C18518c.f60317a.m48376i0(interfaceC3048a, C18518c.f60318b));
        interfaceC3048a.mo12262r();
        float fMeasureText = fMo6765w1 + 0.0f + textPaint.measureText(buttonToggleData != null ? buttonToggleData.getLabel() : null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fMeasureText;
    }

    /* renamed from: k */
    public static final float m277874k(TextPaint textPaint, ButtonToggleData buttonToggleData, InterfaceC3048a interfaceC3048a, int i14) {
        String subtext;
        interfaceC3048a.mo12271u(608715408);
        if (C3049b.m12463J()) {
            C3049b.m12472S(608715408, i14, -1, "com.eg.shareduicomponents.sortandfilter.getMaxWidthForVerticallyStackedTile (ButtonToggleGroupWithDynamicColumns.kt:146)");
        }
        Ref.FloatRef floatRef = new Ref.FloatRef();
        if (buttonToggleData != null) {
            buttonToggleData.getIcon();
        }
        interfaceC3048a.mo12271u(1211986651);
        float fFloatValue = Float.valueOf(((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6765w1(C18518c.f60317a.m48416n0(interfaceC3048a, C18518c.f60318b))).floatValue();
        interfaceC3048a.mo12262r();
        floatRef.f160325d = fFloatValue;
        floatRef.f160325d = Math.max(floatRef.f160325d, textPaint.measureText(buttonToggleData != null ? buttonToggleData.getLabel() : null));
        if (buttonToggleData != null && (subtext = buttonToggleData.getSubtext()) != null) {
            floatRef.f160325d = Math.max(floatRef.f160325d, textPaint.measureText(subtext));
        }
        float f14 = floatRef.f160325d;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return f14;
    }

    /* renamed from: l */
    public static final Pair<Integer, Integer> m277875l(List<ButtonToggleData> list, float f14, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        interfaceC3048a.mo12271u(-2076554328);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2076554328, i15, -1, "com.eg.shareduicomponents.sortandfilter.getRowColumnForButtonToggle (ButtonToggleGroupWithDynamicColumns.kt:101)");
        }
        Pair<Integer, Integer> pair = new Pair<>(Integer.valueOf((int) Math.ceil(Math.min(list.size(), i14) / r4)), Integer.valueOf(Math.max((int) Math.floor(((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6765w1(f14) / m277872i(list, z14, interfaceC3048a, ((i15 >> 3) & 112) | (i15 & 14))), 2)));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return pair;
    }
}
