package ah2;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18435i0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import java.util.List;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.uh1;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import qr1.C62959d;
import qr1.C62963h;
import sy.PropertyDetailsReviewSummary;
import uz2.AbstractC76863d;
import xc3.EnumC82459c;
import za3.C87004d;

/* compiled from: PropertyDetailsReviewSummary.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a'\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a%\u0010\u000f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0001¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Luz2/d;", "Lsy/ui;", "state", "", "i", "(Landroidx/compose/ui/Modifier;Luz2/d;Landroidx/compose/runtime/a;II)V", "Lsy/ui$e;", "data", "h", "(Landroidx/compose/ui/Modifier;Lsy/ui$e;Landroidx/compose/runtime/a;II)V", "Ln0/i1;", "", "showState", "o", "(Lsy/ui$e;Ln0/i1;Landroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ah2.u2 */
/* loaded from: classes19.dex */
public final class C0982u2 {

    /* compiled from: PropertyDetailsReviewSummary.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ah2.u2$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertyDetailsReviewSummary.ReviewSummary f4850d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f4851e;

        public a(PropertyDetailsReviewSummary.ReviewSummary reviewSummary, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f4850d = reviewSummary;
            this.f4851e = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m3057a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1096058235, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.PropertyDetailsReviewSummary.<anonymous>.<anonymous>.<anonymous> (PropertyDetailsReviewSummary.kt:108)");
            }
            C0982u2.m3054o(this.f4850d, this.f4851e, interfaceC3048a, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m3057a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PropertyDetailsReviewSummary.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ah2.u2$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertyDetailsReviewSummary.ReviewSummary f4852d;

        public b(PropertyDetailsReviewSummary.ReviewSummary reviewSummary) {
            this.f4852d = reviewSummary;
        }

        /* renamed from: a */
        public final void m3058a(InterfaceC3048a interfaceC3048a, int i14) {
            PropertyDetailsReviewSummary.ReviewDisclaimerValue reviewDisclaimerValue;
            PropertyDetailsReviewSummary.ReviewDisclaimerValue reviewDisclaimerValue2;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(4112577, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.showBottomSheet.<anonymous> (PropertyDetailsReviewSummary.kt:134)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b));
            PropertyDetailsReviewSummary.ReviewSummary reviewSummary = this.f4852d;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            List<PropertyDetailsReviewSummary.ReviewDisclaimerValue> listM222154e = reviewSummary.m222154e();
            String text = null;
            String text2 = (listM222154e == null || (reviewDisclaimerValue2 = (PropertyDetailsReviewSummary.ReviewDisclaimerValue) CollectionsKt.m123365x0(listM222154e, 0)) == null) ? null : reviewDisclaimerValue2.getText();
            EGDSTypographyAttributes eGDSTypographyAttributes = new EGDSTypographyAttributes(text2 == null ? "" : text2, null, true, null, null, 0, 58, null);
            AbstractC52077e.p pVar = AbstractC52077e.p.f208300b;
            int i15 = EGDSTypographyAttributes.f58720g;
            int i16 = AbstractC52077e.p.f208309k;
            C18400a1.m45685a(null, eGDSTypographyAttributes, pVar, interfaceC3048a, (i16 << 6) | (i15 << 3), 1);
            List<PropertyDetailsReviewSummary.ReviewDisclaimerValue> listM222154e2 = reviewSummary.m222154e();
            if (listM222154e2 != null && (reviewDisclaimerValue = (PropertyDetailsReviewSummary.ReviewDisclaimerValue) CollectionsKt.m123365x0(listM222154e2, 1)) != null) {
                text = reviewDisclaimerValue.getText();
            }
            C18400a1.m45685a(null, new EGDSTypographyAttributes(text == null ? "" : text, null, true, null, null, 0, 58, null), pVar, interfaceC3048a, (i15 << 3) | (i16 << 6), 1);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m3058a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: h */
    public static final void m3047h(Modifier modifier, final PropertyDetailsReviewSummary.ReviewSummary reviewSummary, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        int i17;
        InterfaceC53449i1 interfaceC53449i1;
        PropertyDetailsReviewSummary.Icon icon;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1683477643);
        int i18 = i15 & 1;
        if (i18 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(reviewSummary) ? 32 : 16;
        }
        if ((i16 & 19) != 18 || !interfaceC3048aMo12172C.mo12229d()) {
            modifier3 = i18 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1683477643, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.PropertyDetailsReviewSummary (PropertyDetailsReviewSummary.kt:63)");
            }
            if (reviewSummary == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ah2.o2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C0982u2.m3050k(modifier3, reviewSummary, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            PropertyDetailsReviewSummary.OverallScoreWithDescriptionA11y overallScoreWithDescriptionA11y = reviewSummary.getOverallScoreWithDescriptionA11y();
            if (Intrinsics.m123810e(overallScoreWithDescriptionA11y != null ? overallScoreWithDescriptionA11y.getState() : null, "FAST_START")) {
                PropertyDetailsReviewSummary.OverallScoreWithDescriptionA11y overallScoreWithDescriptionA11y2 = reviewSummary.getOverallScoreWithDescriptionA11y();
                String state = overallScoreWithDescriptionA11y2 != null ? overallScoreWithDescriptionA11y2.getState() : null;
                if (state != null && state.length() != 0) {
                    C2008g c2008g = C2008g.f10113a;
                    C2008g.m mVarM7427h = c2008g.m7427h();
                    InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
                    InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion.m12808k(), interfaceC3048aMo12172C, 0);
                    int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier3);
                    InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                    C2044s c2044s = C2044s.f10280a;
                    PropertyDetailsReviewSummary.OverallScoreWithDescriptionA11y overallScoreWithDescriptionA11y3 = reviewSummary.getOverallScoreWithDescriptionA11y();
                    List<String> listM222146d = overallScoreWithDescriptionA11y3 != null ? overallScoreWithDescriptionA11y3.m222146d() : null;
                    interfaceC3048aMo12172C.mo12271u(-379661816);
                    if (listM222146d == null) {
                        i17 = 0;
                    } else {
                        String str = (String) CollectionsKt.firstOrNull(listM222146d);
                        if (str == null) {
                            str = "";
                        }
                        i17 = 0;
                        C18465v0.m46468a(str, new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
                        C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                        Unit unit = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C2008g.f fVarM7434o = c2008g.m7434o(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b));
                    InterfaceC3070c.c cVarM12806i = companion.m12806i();
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, cVarM12806i, interfaceC3048aMo12172C, 48);
                    int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, i17);
                    InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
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
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion2.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
                    if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                        interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                        interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
                    C2038p1 c2038p1 = C2038p1.f10238a;
                    PropertyDetailsReviewSummary.OverallScoreWithDescriptionA11y overallScoreWithDescriptionA11y4 = reviewSummary.getOverallScoreWithDescriptionA11y();
                    Icon icon2 = (overallScoreWithDescriptionA11y4 == null || (icon = overallScoreWithDescriptionA11y4.getIcon()) == null) ? null : icon.getIcon();
                    interfaceC3048aMo12172C.mo12271u(-1422018634);
                    if (icon2 != null) {
                        C62963h.m195963d(null, C62963h.m195969j(icon2, uh1.SMALL, null, 2, null), Integer.valueOf(C18515R.color.accent__3__500), null, "propertyDetailsReview", null, interfaceC3048aMo12172C, (C62959d.f251130g << 3) | 24576, 41);
                        Unit unit2 = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(-1422008255);
                    C20475j c20475j = new C20475j();
                    c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(-1422006735);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
                    if (objMo12199O == companion4.m12453a()) {
                        objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
                    interfaceC3048aMo12172C.mo12262r();
                    PropertyDetailsReviewSummary.OverallScoreWithDescriptionA11y overallScoreWithDescriptionA11y5 = reviewSummary.getOverallScoreWithDescriptionA11y();
                    String value = overallScoreWithDescriptionA11y5 != null ? overallScoreWithDescriptionA11y5.getValue() : null;
                    interfaceC3048aMo12172C.mo12271u(-1422003475);
                    if (value == null) {
                        interfaceC53449i1 = interfaceC53449i12;
                    } else {
                        EnumC82459c enumC82459c = EnumC82459c.f340386g;
                        interfaceC3048aMo12172C.mo12271u(-1544899128);
                        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                        if (objMo12199O2 == companion4.m12453a()) {
                            objMo12199O2 = new Function0() { // from class: ah2.q2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C0982u2.m3051l(interfaceC53449i12);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        String str2 = value;
                        interfaceC53449i1 = interfaceC53449i12;
                        C18435i0.m46004a(null, str2, null, null, enumC82459c, true, (Function0) objMo12199O2, interfaceC3048aMo12172C, 1794048, 13);
                        interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                        Unit unit3 = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(-1421992839);
                    if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
                        C20475j.m59705i(c20475j, new BottomSheetDialogData(null, C76975c.m241308e(-1096058235, true, new a(reviewSummary, interfaceC53449i1), interfaceC3048aMo12172C, 54), 0, 5, null), false, false, 6, null);
                    } else {
                        c20475j.m59708g();
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12244l();
                    interfaceC3048aMo12172C.mo12244l();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
            if (interfaceC53450i2Mo12181F2 != null) {
                interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: ah2.p2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C0982u2.m3053n(modifier3, reviewSummary, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        interfaceC3048aMo12172C.mo12256p();
        modifier3 = modifier2;
        InterfaceC53450i2 interfaceC53450i2Mo12181F3 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F3 != null) {
            interfaceC53450i2Mo12181F3.mo12535a(new Function2() { // from class: ah2.r2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C0982u2.m3052m(modifier3, reviewSummary, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final void m3048i(final Modifier modifier, @NotNull final AbstractC76863d<PropertyDetailsReviewSummary> state, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1835883028);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(state) : interfaceC3048aMo12172C.mo12203Q(state) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1835883028, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.PropertyDetailsReviewSummary (PropertyDetailsReviewSummary.kt:48)");
            }
            if (state instanceof AbstractC76863d.Success) {
                m3047h(modifier, ((PropertyDetailsReviewSummary) ((AbstractC76863d.Success) state).mo240752a()).getPropertyDetails().getReviewSummary(), interfaceC3048aMo12172C, i16 & 14, 0);
            } else if (!(state instanceof AbstractC76863d.Error) && !(state instanceof AbstractC76863d.Loading)) {
                throw new NoWhenBranchMatchedException();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ah2.n2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C0982u2.m3049j(modifier, state, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m3049j(Modifier modifier, AbstractC76863d abstractC76863d, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m3048i(modifier, abstractC76863d, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m3050k(Modifier modifier, PropertyDetailsReviewSummary.ReviewSummary reviewSummary, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m3047h(modifier, reviewSummary, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m3051l(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m3052m(Modifier modifier, PropertyDetailsReviewSummary.ReviewSummary reviewSummary, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m3047h(modifier, reviewSummary, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m3053n(Modifier modifier, PropertyDetailsReviewSummary.ReviewSummary reviewSummary, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m3047h(modifier, reviewSummary, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m3054o(@NotNull final PropertyDetailsReviewSummary.ReviewSummary data, @NotNull final InterfaceC53449i1<Boolean> showState, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(showState, "showState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-964571007);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(showState) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-964571007, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.showBottomSheet (PropertyDetailsReviewSummary.kt:124)");
            }
            EnumC2743g2 enumC2743g2 = EnumC2743g2.Expanded;
            C2738f2 c2738f2M10779j = C2733e2.m10779j(enumC2743g2, null, null, false, interfaceC3048aMo12172C, 6, 14);
            if (c2738f2M10779j.m10805e() == enumC2743g2) {
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Disclaimer Sheet");
                String strValueOf = String.valueOf(data.getReviewDisclaimerHeading());
                interfaceC3048aMo12172C.mo12271u(-1310188574);
                boolean z14 = (i16 & 112) == 32;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: ah2.s2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C0982u2.m3055p(showState);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C87004d.m273023d(new AbstractC7990d.e(strValueOf, (Function0) objMo12199O, null, null, null, null, false, C76975c.m241308e(4112577, true, new b(data), interfaceC3048aMo12172C, 54), 124, null), modifierM15206a, c2738f2M10779j, true, null, interfaceC3048aMo12172C, AbstractC7990d.e.f41035o | 3120 | (C2738f2.f14586e << 6), 16);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            } else {
                showState.setValue(Boolean.FALSE);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ah2.t2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C0982u2.m3056q(data, showState, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m3055p(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m3056q(PropertyDetailsReviewSummary.ReviewSummary reviewSummary, InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m3054o(reviewSummary, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
