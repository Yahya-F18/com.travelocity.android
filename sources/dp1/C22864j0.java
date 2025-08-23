package dp1;

import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import cp1.C20419a;
import dp1.C22864j0;
import kotlin.C20475j;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.xx1;
import p396l2.C42766o;
import p396l2.C42769r;
import p658v0.C76975c;
import p812zi.ProductPoliciesSection;
import re.EgdsStylizedTextFragment;
import tz2.InterfaceC74590v;
import za3.C87004d;
import za3.C87007g;

/* compiled from: ProductSummaryPoliciesSection.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a1\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\u001a7\u0010\u0012\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a%\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0015H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a5\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u0015H\u0003¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006#²\u0006\u000e\u0010!\u001a\u00020 8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\"\u001a\u00020 8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001b\u001a\u00020\u001a8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001c\u001a\u00020\u001a8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lzi/z;", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "checkoutSessionId", "Landroidx/compose/ui/Modifier;", "modifier", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "", "q", "(Lzi/z;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lmd0/xx1;Landroidx/compose/runtime/a;II)V", "Ltz2/v;", "tracking", "Lre/fu;", "stylizedText", "Lcq1/j;", "bottomSheetDialogHelper", "lineOfBusinessDomain", "H", "(Ltz2/v;Ljava/lang/String;Lre/fu;Lcq1/j;Lmd0/xx1;)V", "Lzi/z$a;", "Lkotlin/Function0;", "onCloseClick", "k", "(Lzi/z$a;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "details", "", "informationTextWidth", "informationTextHeight", "onCloseClickAction", "m", "(Lzi/z$a;IILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "showDialog", "isLargeScreenSize", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dp1.j0 */
/* loaded from: classes18.dex */
public final class C22864j0 {

    /* compiled from: ProductSummaryPoliciesSection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dp1.j0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProductPoliciesSection.Details f79170d;

        public a(ProductPoliciesSection.Details details) {
            this.f79170d = details;
        }

        /* JADX WARN: Removed duplicated region for block: B:35:0x00a7  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m66964a(androidx.compose.runtime.InterfaceC3048a r13, int r14) {
            /*
                r12 = this;
                r0 = r14 & 3
                r1 = 2
                if (r0 != r1) goto L10
                boolean r0 = r13.mo12229d()
                if (r0 != 0) goto Lc
                goto L10
            Lc:
                r13.mo12256p()
                return
            L10:
                boolean r0 = androidx.compose.runtime.C3049b.m12463J()
                if (r0 == 0) goto L1f
                r0 = -1
                java.lang.String r2 = "com.eg.shareduicomponents.checkout.productSummary.presentation.ui.common.ProductPoliciesBottomSheet.<anonymous> (ProductSummaryPoliciesSection.kt:197)"
                r3 = -1792224413(0xffffffff952cd363, float:-3.4901878E-26)
                androidx.compose.runtime.C3049b.m12472S(r3, r14, r0, r2)
            L1f:
                zi.z$a r12 = r12.f79170d
                zx.j r12 = r12.getProductTextInfoSection()
                zx.j$c r12 = r12.getMessage()
                if (r12 != 0) goto L2d
                goto Lab
            L2d:
                zx.e r12 = r12.getPopUpMessage()
                java.util.List r12 = r12.m279226b()
                r14 = 0
                if (r12 == 0) goto L3f
                java.lang.Object r12 = kotlin.collections.CollectionsKt.firstOrNull(r12)
                zx.e$b r12 = (p825zx.PopUpMessage.Content) r12
                goto L40
            L3f:
                r12 = r14
            L40:
                r0 = 75784108(0x4845fac, float:3.112091E-36)
                r13.mo12271u(r0)
                if (r12 == 0) goto La7
                ge.p6 r0 = r12.getEgdsPlainText()
                if (r0 == 0) goto L53
                java.lang.String r0 = r0.getText()
                goto L54
            L53:
                r0 = r14
            L54:
                if (r0 == 0) goto La7
                int r0 = r0.length()
                if (r0 != 0) goto L5d
                goto La7
            L5d:
                androidx.compose.ui.Modifier$Companion r2 = androidx.compose.p019ui.Modifier.INSTANCE
                com.expediagroup.egds.tokens.c r0 = com.expediagroup.egds.tokens.C18518c.f60317a
                int r9 = com.expediagroup.egds.tokens.C18518c.f60318b
                float r6 = r0.m48144E5(r13, r9)
                r7 = 7
                r8 = 0
                r3 = 0
                r4 = 0
                r5 = 0
                androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.C1998d1.m7352o(r2, r3, r4, r5, r6, r7, r8)
                float r0 = r0.m48247R4(r13, r9)
                androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.C1998d1.m7350m(r2, r0, r3, r1, r14)
                java.lang.String r1 = "ProductSummaryPoliciesSectionPolicyDetails"
                androidx.compose.ui.Modifier r4 = androidx.compose.p019ui.platform.C3519q2.m15206a(r0, r1)
                ge.p6 r12 = r12.getEgdsPlainText()
                if (r12 == 0) goto L88
                java.lang.String r14 = r12.getText()
            L88:
                if (r14 != 0) goto L8c
                java.lang.String r14 = ""
            L8c:
                r2 = r14
                md3.a$c r3 = new md3.a$c
                r10 = 15
                r11 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r5 = r3
                r5.<init>(r6, r7, r8, r9, r10, r11)
                int r12 = md3.AbstractC52073a.c.f208127f
                int r9 = r12 << 3
                r10 = 56
                r5 = 0
                r6 = 0
                r8 = r13
                com.expediagroup.egds.components.core.composables.C18465v0.m46468a(r2, r3, r4, r5, r6, r7, r8, r9, r10)
                goto La8
            La7:
                r8 = r13
            La8:
                r8.mo12262r()
            Lab:
                boolean r12 = androidx.compose.runtime.C3049b.m12463J()
                if (r12 == 0) goto Lb4
                androidx.compose.runtime.C3049b.m12471R()
            Lb4:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: dp1.C22864j0.a.m66964a(androidx.compose.runtime.a, int):void");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m66964a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductSummaryPoliciesSection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dp1.j0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProductPoliciesSection.Details f79171d;

        public b(ProductPoliciesSection.Details details) {
            this.f79171d = details;
        }

        /* JADX WARN: Removed duplicated region for block: B:35:0x00a7  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m66965a(androidx.compose.runtime.InterfaceC3048a r13, int r14) {
            /*
                r12 = this;
                r0 = r14 & 3
                r1 = 2
                if (r0 != r1) goto L10
                boolean r0 = r13.mo12229d()
                if (r0 != 0) goto Lc
                goto L10
            Lc:
                r13.mo12256p()
                return
            L10:
                boolean r0 = androidx.compose.runtime.C3049b.m12463J()
                if (r0 == 0) goto L1f
                r0 = -1
                java.lang.String r2 = "com.eg.shareduicomponents.checkout.productSummary.presentation.ui.common.ProductPoliciesTabletPopOver.<anonymous> (ProductSummaryPoliciesSection.kt:229)"
                r3 = 1751691216(0x6868afd0, float:4.3953288E24)
                androidx.compose.runtime.C3049b.m12472S(r3, r14, r0, r2)
            L1f:
                zi.z$a r12 = r12.f79171d
                zx.j r12 = r12.getProductTextInfoSection()
                zx.j$c r12 = r12.getMessage()
                if (r12 != 0) goto L2d
                goto Lab
            L2d:
                zx.e r12 = r12.getPopUpMessage()
                java.util.List r12 = r12.m279226b()
                r14 = 0
                if (r12 == 0) goto L3f
                java.lang.Object r12 = kotlin.collections.CollectionsKt.firstOrNull(r12)
                zx.e$b r12 = (p825zx.PopUpMessage.Content) r12
                goto L40
            L3f:
                r12 = r14
            L40:
                r0 = 148776851(0x8de2793, float:1.3370443E-33)
                r13.mo12271u(r0)
                if (r12 == 0) goto La7
                ge.p6 r0 = r12.getEgdsPlainText()
                if (r0 == 0) goto L53
                java.lang.String r0 = r0.getText()
                goto L54
            L53:
                r0 = r14
            L54:
                if (r0 == 0) goto La7
                int r0 = r0.length()
                if (r0 != 0) goto L5d
                goto La7
            L5d:
                androidx.compose.ui.Modifier$Companion r2 = androidx.compose.p019ui.Modifier.INSTANCE
                com.expediagroup.egds.tokens.c r0 = com.expediagroup.egds.tokens.C18518c.f60317a
                int r9 = com.expediagroup.egds.tokens.C18518c.f60318b
                float r6 = r0.m48144E5(r13, r9)
                r7 = 7
                r8 = 0
                r3 = 0
                r4 = 0
                r5 = 0
                androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.C1998d1.m7352o(r2, r3, r4, r5, r6, r7, r8)
                float r0 = r0.m48247R4(r13, r9)
                androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.C1998d1.m7350m(r2, r0, r3, r1, r14)
                java.lang.String r1 = "ProductSummaryPoliciesSectionPolicyDetails"
                androidx.compose.ui.Modifier r4 = androidx.compose.p019ui.platform.C3519q2.m15206a(r0, r1)
                ge.p6 r12 = r12.getEgdsPlainText()
                if (r12 == 0) goto L88
                java.lang.String r14 = r12.getText()
            L88:
                if (r14 != 0) goto L8c
                java.lang.String r14 = ""
            L8c:
                r2 = r14
                md3.a$c r3 = new md3.a$c
                r10 = 15
                r11 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r5 = r3
                r5.<init>(r6, r7, r8, r9, r10, r11)
                int r12 = md3.AbstractC52073a.c.f208127f
                int r9 = r12 << 3
                r10 = 56
                r5 = 0
                r6 = 0
                r8 = r13
                com.expediagroup.egds.components.core.composables.C18465v0.m46468a(r2, r3, r4, r5, r6, r7, r8, r9, r10)
                goto La8
            La7:
                r8 = r13
            La8:
                r8.mo12262r()
            Lab:
                boolean r12 = androidx.compose.runtime.C3049b.m12463J()
                if (r12 == 0) goto Lb4
                androidx.compose.runtime.C3049b.m12471R()
            Lb4:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: dp1.C22864j0.b.m66965a(androidx.compose.runtime.a, int):void");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m66965a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductSummaryPoliciesSection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: dp1.j0$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProductPoliciesSection.Details f79172d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f79173e;

        /* renamed from: f */
        public final /* synthetic */ String f79174f;

        /* renamed from: g */
        public final /* synthetic */ EgdsStylizedTextFragment f79175g;

        /* renamed from: h */
        public final /* synthetic */ C20475j f79176h;

        /* renamed from: i */
        public final /* synthetic */ xx1 f79177i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f79178j;

        public c(ProductPoliciesSection.Details details, InterfaceC74590v interfaceC74590v, String str, EgdsStylizedTextFragment egdsStylizedTextFragment, C20475j c20475j, xx1 xx1Var, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f79172d = details;
            this.f79173e = interfaceC74590v;
            this.f79174f = str;
            this.f79175g = egdsStylizedTextFragment;
            this.f79176h = c20475j;
            this.f79177i = xx1Var;
            this.f79178j = interfaceC53449i1;
        }

        /* renamed from: h */
        public static final Unit m66967h(InterfaceC74590v interfaceC74590v, String str, EgdsStylizedTextFragment egdsStylizedTextFragment, C20475j c20475j, xx1 xx1Var, InterfaceC53449i1 interfaceC53449i1) {
            C22864j0.m66937H(interfaceC74590v, str, egdsStylizedTextFragment, c20475j, xx1Var);
            C22864j0.m66963z(interfaceC53449i1, false);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m66968g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-840076847, i14, -1, "com.eg.shareduicomponents.checkout.productSummary.presentation.ui.common.ProductSummaryPoliciesSection.<anonymous>.<anonymous>.<anonymous> (ProductSummaryPoliciesSection.kt:124)");
            }
            ProductPoliciesSection.Details details = this.f79172d;
            interfaceC3048a.mo12271u(651834017);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f79173e) | interfaceC3048a.mo12268t(this.f79174f) | interfaceC3048a.mo12203Q(this.f79175g) | interfaceC3048a.mo12203Q(this.f79176h) | interfaceC3048a.mo12268t(this.f79177i);
            final InterfaceC74590v interfaceC74590v = this.f79173e;
            final String str = this.f79174f;
            final EgdsStylizedTextFragment egdsStylizedTextFragment = this.f79175g;
            final C20475j c20475j = this.f79176h;
            final xx1 xx1Var = this.f79177i;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f79178j;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Function0 function0 = new Function0() { // from class: dp1.k0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C22864j0.c.m66967h(interfaceC74590v, str, egdsStylizedTextFragment, c20475j, xx1Var, interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(function0);
                objMo12199O = function0;
            }
            interfaceC3048a.mo12262r();
            C22864j0.m66948k(details, (Function0) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m66968g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final boolean m66930A(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: B */
    public static final int m66931B(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: C */
    public static final void m66932C(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: D */
    public static final Unit m66933D(ProductPoliciesSection productPoliciesSection, String str, Modifier modifier, xx1 xx1Var, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m66954q(productPoliciesSection, str, modifier, xx1Var, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m66937H(InterfaceC74590v interfaceC74590v, String str, EgdsStylizedTextFragment egdsStylizedTextFragment, C20475j c20475j, xx1 xx1Var) {
        InterfaceC74590v.a.m234671e(interfaceC74590v, C20419a.f70158a.m59351c(str, egdsStylizedTextFragment.getText(), xx1Var), xx1Var.name(), null, 4, null);
        c20475j.m59708g();
    }

    /* renamed from: k */
    public static final void m66948k(final ProductPoliciesSection.Details details, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1606319143);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(details) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1606319143, i15, -1, "com.eg.shareduicomponents.checkout.productSummary.presentation.ui.common.ProductPoliciesBottomSheet (ProductSummaryPoliciesSection.kt:187)");
            }
            EnumC2743g2 enumC2743g2 = EnumC2743g2.Expanded;
            C2738f2 c2738f2M10779j = C2733e2.m10779j(enumC2743g2, null, null, false, interfaceC3048aMo12172C, 6, 14);
            if (c2738f2M10779j.m10805e() == enumC2743g2) {
                C87004d.m273023d(new AbstractC7990d.b(null, null, false, C76975c.m241308e(-1792224413, true, new a(details), interfaceC3048aMo12172C, 54), 3, null), C3519q2.m15206a(Modifier.INSTANCE, "ProductSummaryPoliciesSectionBottomSheet"), c2738f2M10779j, false, null, interfaceC3048aMo12172C, AbstractC7990d.b.f41029f | 48 | (C2738f2.f14586e << 6), 24);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            } else {
                function0.invoke();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dp1.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22864j0.m66949l(details, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m66949l(ProductPoliciesSection.Details details, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m66948k(details, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m66950m(final ProductPoliciesSection.Details details, int i14, final int i15, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i16) {
        int i17;
        int i18;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1939128184);
        if ((i16 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12203Q(details) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 48) == 0) {
            i18 = i14;
            i17 |= interfaceC3048aMo12172C.mo12283y(i18) ? 32 : 16;
        } else {
            i18 = i14;
        }
        if ((i16 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i15) ? 256 : 128;
        }
        if ((i16 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i17 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1939128184, i17, -1, "com.eg.shareduicomponents.checkout.productSummary.presentation.ui.common.ProductPoliciesTabletPopOver (ProductSummaryPoliciesSection.kt:225)");
            }
            interfaceC3048aMo12172C.mo12271u(-196642611);
            int i19 = i17 & 7168;
            boolean z14 = i19 == 2048;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: dp1.f0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C22864j0.m66951n(function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            AbstractC7990d.a aVar = new AbstractC7990d.a((Function0) objMo12199O, null, false, C76975c.m241308e(1751691216, true, new b(details), interfaceC3048aMo12172C, 54), 6, null);
            float fM48436p4 = C18518c.f60317a.m48436p4(interfaceC3048aMo12172C, C18518c.f60318b);
            long jM134819a = C42766o.m134819a(i14, i15);
            interfaceC3048aMo12172C.mo12271u(-196640371);
            boolean z15 = i19 == 2048;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: dp1.g0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C22864j0.m66952o(function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C87007g.m273062c(aVar, (Function0) objMo12199O2, null, jM134819a, null, 0.0f, fM48436p4, interfaceC3048aMo12172C, AbstractC7990d.a.f41025f, 52);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final int i24 = i18;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dp1.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22864j0.m66953p(details, i24, i15, function0, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m66951n(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m66952o(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m66953p(ProductPoliciesSection.Details details, int i14, int i15, Function0 function0, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m66950m(details, i14, i15, function0, interfaceC3048a, C53512x1.m167679a(i16 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:168:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:174:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b1  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m66954q(@org.jetbrains.annotations.NotNull final p812zi.ProductPoliciesSection r30, @org.jetbrains.annotations.NotNull final java.lang.String r31, androidx.compose.p019ui.Modifier r32, @org.jetbrains.annotations.NotNull final md0.xx1 r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 1125
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dp1.C22864j0.m66954q(zi.z, java.lang.String, androidx.compose.ui.Modifier, md0.xx1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: r */
    public static final int m66955r(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: s */
    public static final void m66956s(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: t */
    public static final boolean m66957t(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: u */
    public static final Unit m66958u(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m66932C(interfaceC53434f1, C42769r.m134846g(it.mo14052b()));
        m66956s(interfaceC53434f12, C42769r.m134845f(it.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m66959v(xx1 xx1Var, String str, EgdsStylizedTextFragment egdsStylizedTextFragment, InterfaceC74590v interfaceC74590v) {
        InterfaceC74590v.a.m234671e(interfaceC74590v, C20419a.f70158a.m59352d(str, egdsStylizedTextFragment.getText(), xx1Var), xx1Var.name(), null, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m66960w(xx1 xx1Var, String str, EgdsStylizedTextFragment egdsStylizedTextFragment, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1) {
        InterfaceC74590v.a.m234671e(interfaceC74590v, C20419a.f70158a.m59353e(str, egdsStylizedTextFragment.getText(), xx1Var), xx1Var.name(), null, 4, null);
        m66963z(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m66961x(InterfaceC74590v interfaceC74590v, String str, EgdsStylizedTextFragment egdsStylizedTextFragment, C20475j c20475j, xx1 xx1Var, InterfaceC53449i1 interfaceC53449i1) {
        m66937H(interfaceC74590v, str, egdsStylizedTextFragment, c20475j, xx1Var);
        m66963z(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m66962y(InterfaceC74590v interfaceC74590v, String str, EgdsStylizedTextFragment egdsStylizedTextFragment, C20475j c20475j, xx1 xx1Var, InterfaceC53449i1 interfaceC53449i1) {
        m66937H(interfaceC74590v, str, egdsStylizedTextFragment, c20475j, xx1Var);
        m66963z(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m66963z(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }
}
