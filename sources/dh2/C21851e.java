package dh2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bh2.C6545c;
import bh2.C6547e;
import bh2.C6549g;
import bh2.C6552j;
import cd3.AbstractC7990d;
import ch2.C8200b;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.tokens.C18518c;
import dh2.C21851e;
import ge.EgdsGraphicText;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p497oy.ReviewSummaryHighlight;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import rf2.LodgingPropertyItem;
import za3.C87005e;

/* compiled from: MoreInfoAmenitiesDialog.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lrf2/m;", "item", "Lkotlin/Function0;", "", "onDismiss", "b", "(Lrf2/m;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dh2.e */
/* loaded from: classes19.dex */
public final class C21851e {

    /* compiled from: MoreInfoAmenitiesDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: dh2.e$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LodgingPropertyItem f75602d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f75603e;

        public a(LodgingPropertyItem lodgingPropertyItem, Function0<Unit> function0) {
            this.f75602d = lodgingPropertyItem;
            this.f75603e = function0;
        }

        /* renamed from: k */
        public static final Unit m64166k(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            return Unit.f159932a;
        }

        /* renamed from: m */
        public static final Unit m64167m(LodgingPropertyItem lodgingPropertyItem, InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            EgdsGraphicText egdsGraphicTextM33560a = C8200b.m33560a(lodgingPropertyItem);
            String text = egdsGraphicTextM33560a != null ? egdsGraphicTextM33560a.getText() : null;
            if (text == null) {
                text = "";
            }
            C77035t.m241632d0(clearAndSetSemantics, text);
            C77035t.m241666u0(clearAndSetSemantics, "HighlightHeadingContainer");
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m64168n(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: i */
        public final void m64169i(InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            int i16;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1981049996, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.dialogs.MoreInfoAmenitiesDialog.<anonymous> (MoreInfoAmenitiesDialog.kt:39)");
            }
            final LodgingPropertyItem lodgingPropertyItem = this.f75602d;
            final Function0<Unit> function0 = this.f75603e;
            Modifier.Companion companion = Modifier.INSTANCE;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            interfaceC3048a.mo12271u(613665194);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion4.m12453a()) {
                objMo12199O = new Function1() { // from class: dh2.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C21851e.a.m64166k((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(modifierM7573h, true, (Function1) objMo12199O);
            interfaceC3048a.mo12271u(613666983);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(lodgingPropertyItem);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion4.m12453a()) {
                objMo12199O2 = new Function1() { // from class: dh2.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C21851e.a.m64167m(lodgingPropertyItem, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM241497e, (Function1) objMo12199O2);
            InterfaceC3070c.c cVarM12806i = companion2.m12806i();
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7434o(c18518c.m48120B5(interfaceC3048a, i17)), cVarM12806i, interfaceC3048a, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM241495c);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Icon iconM33561b = C8200b.m33561b(lodgingPropertyItem);
            interfaceC3048a.mo12271u(833622750);
            if (iconM33561b != null) {
                C6549g.m28556b(iconM33561b, null, interfaceC3048a, 0, 1);
            }
            interfaceC3048a.mo12262r();
            EgdsGraphicText egdsGraphicTextM33560a = C8200b.m33560a(lodgingPropertyItem);
            interfaceC3048a.mo12271u(833624760);
            if (egdsGraphicTextM33560a != null) {
                C6547e.m28553b(egdsGraphicTextM33560a, null, interfaceC3048a, 0, 1);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48517z5(interfaceC3048a, i17)), interfaceC3048a, 0);
            ReviewSummaryHighlight reviewSummaryHighlightM33562c = C8200b.m33562c(lodgingPropertyItem);
            interfaceC3048a.mo12271u(613687192);
            if (reviewSummaryHighlightM33562c == null) {
                i15 = i17;
                i16 = 0;
            } else {
                i15 = i17;
                i16 = 0;
                C6545c.m28550b(reviewSummaryHighlightM33562c, C1998d1.m7352o(companion, 0.0f, c18518c.m48112A5(interfaceC3048a, i17), 0.0f, 0.0f, 13, null), interfaceC3048a, 0, 0);
            }
            interfaceC3048a.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48120B5(interfaceC3048a, i15)), interfaceC3048a, i16);
            interfaceC3048a.mo12271u(613694273);
            boolean zMo12268t = interfaceC3048a.mo12268t(function0);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O3 == companion4.m12453a()) {
                objMo12199O3 = new Function0() { // from class: dh2.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C21851e.a.m64168n(function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C6552j.m28560c(null, (Function0) objMo12199O3, interfaceC3048a, 0, 1);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m64169i(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public static final void m64161b(@NotNull final LodgingPropertyItem item, @NotNull Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1454865217);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(item) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function0 = onDismiss;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1454865217, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.dialogs.MoreInfoAmenitiesDialog (MoreInfoAmenitiesDialog.kt:34)");
            }
            function0 = onDismiss;
            C87005e.m273034b(new AbstractC7990d.c(false, C76975c.m241308e(-1981049996, true, new a(item, onDismiss), interfaceC3048aMo12172C, 54), 1, null), C3519q2.m15206a(Modifier.INSTANCE, "HighlightContentDialog"), false, function0, interfaceC3048aMo12172C, AbstractC7990d.c.f41033d | ((i15 << 6) & 7168), 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dh2.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21851e.m64162c(item, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m64162c(LodgingPropertyItem lodgingPropertyItem, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64161b(lodgingPropertyItem, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
