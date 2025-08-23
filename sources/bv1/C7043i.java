package bv1;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import ge.EgdsBadge;
import ke.Image;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.l60;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import p699wb.CreditCardAccountPlacementQuery;
import re.CreditCardSpannableText;
import su1.C69760i0;
import su1.C69772m0;
import su1.C69808y0;
import vb3.EnumC77608b;

/* compiled from: AccountPlacementContent.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a7\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\u001aW\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a)\u0010\u0019\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a7\u0010\u001c\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a)\u0010 \u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0003¢\u0006\u0004\b \u0010!\u001a!\u0010#\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\u0015H\u0003¢\u0006\u0004\b#\u0010$\u001a)\u0010'\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010&\u001a\u00020%2\u0006\u0010\u0012\u001a\u00020\u0010H\u0003¢\u0006\u0004\b'\u0010(\u001a<\u0010-\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0017\u0010,\u001a\u0013\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u00070)¢\u0006\u0002\b+H\u0003¢\u0006\u0004\b-\u0010.\u001a\u001b\u00100\u001a\u00020\u0010*\u00020\u00022\u0006\u0010/\u001a\u00020\u000bH\u0002¢\u0006\u0004\b0\u00101\"\u0018\u0010\u0011\u001a\u00020\u0010*\u00020\u00028CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b2\u00103\"\u0018\u0010\u000f\u001a\u00020\u000e*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00066"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lmd0/l60;", "variant", "Lwb/o$d;", "data", "Lkotlin/Function0;", "", "onLinkClick", "i", "(Landroidx/compose/ui/Modifier;Lmd0/l60;Lwb/o$d;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "", "shouldShowLink", "shouldShowCta", "Lmd3/a;", "headingTextStyle", "Ll2/h;", "horizontalSpacingDp", "imageHeightDp", "u", "(Landroidx/compose/ui/Modifier;Lwb/o$d;ZZLmd3/a;FFLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "", PillElement.JSON_PROPERTY_LABEL, "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "k", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;Landroidx/compose/runtime/a;II)V", "link", "m", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lre/lq;", "heading", "q", "(Landroidx/compose/ui/Modifier;Lre/lq;Lmd3/a;Landroidx/compose/runtime/a;II)V", "subHeading", "w", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "s", "(Landroidx/compose/ui/Modifier;Lke/c2;FLandroidx/compose/runtime/a;II)V", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/o1;", "Lkotlin/ExtensionFunctionType;", "content", "o", "(Landroidx/compose/ui/Modifier;FLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "isBadgeNull", "E", "(Lmd0/l60;Z)F", "D", "(Lmd0/l60;Landroidx/compose/runtime/a;I)F", "C", "(Lmd0/l60;)Lmd3/a;", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bv1.i */
/* loaded from: classes18.dex */
public final class C7043i {

    /* compiled from: AccountPlacementContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bv1.i$a */
    public static final class a implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f36827d;

        /* renamed from: e */
        public final /* synthetic */ Icon f36828e;

        public a(String str, Icon icon) {
            this.f36827d = str;
            this.f36828e = icon;
        }

        /* renamed from: a */
        public final void m30081a(InterfaceC2035o1 ContentRow, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(ContentRow, "$this$ContentRow");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(ContentRow) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1836457139, i15, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.placement.account.BottomContent.<anonymous> (AccountPlacementContent.kt:144)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18465v0.m46468a(this.f36827d, new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null), C3519q2.m15206a(FocusableKt.m6657c(InterfaceC2035o1.m7538e(ContentRow, companion, 1.0f, false, 2, null), false, null, 3, null), "accountPlacementBottomLabel"), 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 56);
            C69760i0.m217830c(C3519q2.m15206a(companion, "accountPlacementActionIcon"), this.f36828e, interfaceC3048a, 6, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
            m30081a(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AccountPlacementContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: bv1.i$b */
    public static final class b implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CreditCardAccountPlacementQuery.CreditCardAccountPlacement f36829d;

        /* renamed from: e */
        public final /* synthetic */ float f36830e;

        /* renamed from: f */
        public final /* synthetic */ boolean f36831f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC52073a f36832g;

        /* renamed from: h */
        public final /* synthetic */ boolean f36833h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f36834i;

        public b(CreditCardAccountPlacementQuery.CreditCardAccountPlacement creditCardAccountPlacement, float f14, boolean z14, AbstractC52073a abstractC52073a, boolean z15, Function0<Unit> function0) {
            this.f36829d = creditCardAccountPlacement;
            this.f36830e = f14;
            this.f36831f = z14;
            this.f36832g = abstractC52073a;
            this.f36833h = z15;
            this.f36834i = function0;
        }

        /* renamed from: a */
        public final void m30082a(InterfaceC2035o1 ContentRow, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Modifier.Companion companion;
            InterfaceC3048a interfaceC3048a2;
            int i16;
            EgdsBadge egdsBadge;
            Intrinsics.checkNotNullParameter(ContentRow, "$this$ContentRow");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(ContentRow) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1678492556, i15, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.placement.account.MainContent.<anonymous>.<anonymous> (AccountPlacementContent.kt:95)");
            }
            C7043i.m30073s(null, this.f36829d.getCardImage().getImage(), this.f36830e, interfaceC3048a, 0, 1);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(ContentRow, companion2, 1.0f, false, 2, null);
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48517z5(interfaceC3048a, i17));
            CreditCardAccountPlacementQuery.CreditCardAccountPlacement creditCardAccountPlacement = this.f36829d;
            AbstractC52073a abstractC52073a = this.f36832g;
            boolean z14 = this.f36833h;
            Function0<Unit> function0 = this.f36834i;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7538e);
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
            CreditCardAccountPlacementQuery.Badge badge = creditCardAccountPlacement.getBadge();
            C69772m0.m217853b(null, (badge == null || (egdsBadge = badge.getEgdsBadge()) == null) ? null : egdsBadge.getEgdsStandardBadge(), EnumC77608b.f316456j, interfaceC3048a, 384, 1);
            C7043i.m30071q(null, creditCardAccountPlacement.getStylizedHeading().getCreditCardSpannableText(), abstractC52073a, interfaceC3048a, AbstractC52073a.f208120e << 6, 1);
            C7043i.m30077w(null, creditCardAccountPlacement.getSubHeading(), interfaceC3048a, 0, 1);
            interfaceC3048a.mo12271u(666338928);
            if (!z14 || creditCardAccountPlacement.getBottomLinkText() == null) {
                companion = companion2;
                interfaceC3048a2 = interfaceC3048a;
                i16 = 6;
            } else {
                i16 = 6;
                Modifier modifierM7352o = C1998d1.m7352o(companion2, 0.0f, c18518c.m48112A5(interfaceC3048a, i17), 0.0f, 0.0f, 13, null);
                companion = companion2;
                C7043i.m30067m(modifierM7352o, creditCardAccountPlacement.getBottomLinkText(), creditCardAccountPlacement.getCtaIcon().getIcon(), function0, interfaceC3048a, 0, 0);
                interfaceC3048a2 = interfaceC3048a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (this.f36831f) {
                C69760i0.m217830c(C3519q2.m15206a(companion, "accountPlacementActionIcon"), this.f36829d.getCtaIcon().getIcon(), interfaceC3048a2, i16, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
            m30082a(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AccountPlacementContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bv1.i$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f36835a;

        static {
            int[] iArr = new int[l60.values().length];
            try {
                iArr[l60.f194842g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f36835a = iArr;
        }
    }

    /* renamed from: C */
    public static final AbstractC52073a m30052C(l60 l60Var) {
        return c.f36835a[l60Var.ordinal()] == 1 ? new AbstractC52073a.e(EnumC52076d.f208149f, null, 0, null, 14, null) : new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null);
    }

    @JvmName
    /* renamed from: D */
    public static final float m30053D(l60 l60Var, InterfaceC3048a interfaceC3048a, int i14) {
        float fM48120B5;
        interfaceC3048a.mo12271u(1032050837);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1032050837, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.placement.account.<get-horizontalSpacingDp> (AccountPlacementContent.kt:251)");
        }
        if (c.f36835a[l60Var.ordinal()] == 1) {
            interfaceC3048a.mo12271u(-1183916498);
            fM48120B5 = C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-1183915314);
            fM48120B5 = C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48120B5;
    }

    /* renamed from: E */
    public static final float m30054E(l60 l60Var, boolean z14) {
        l60 l60Var2 = l60.f194842g;
        return (l60Var == l60Var2 && z14) ? C42759h.m134762p(78) : (l60Var != l60Var2 || z14) ? C42759h.m134762p(60) : C42759h.m134762p(102);
    }

    /* renamed from: i */
    public static final void m30063i(Modifier modifier, @NotNull final l60 variant, @NotNull final CreditCardAccountPlacementQuery.CreditCardAccountPlacement data, @NotNull final Function0<Unit> onLinkClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        int i17;
        boolean z14;
        final Modifier modifier3;
        String bottomLabel;
        String bottomLabel2;
        String bottomLinkText;
        Intrinsics.checkNotNullParameter(variant, "variant");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1644389875);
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
            i16 |= interfaceC3048aMo12172C.mo12268t(variant) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onLinkClick) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i18 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1644389875, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.placement.account.AccountPlacementContent (AccountPlacementContent.kt:49)");
            }
            String bottomLabel3 = data.getBottomLabel();
            boolean z15 = (bottomLabel3 == null || StringsKt.m130339n0(bottomLabel3) || ((bottomLinkText = data.getBottomLinkText()) != null && !StringsKt.m130339n0(bottomLinkText))) ? false : true;
            String bottomLinkText2 = data.getBottomLinkText();
            boolean z16 = (bottomLinkText2 == null || StringsKt.m130339n0(bottomLinkText2) || ((bottomLabel2 = data.getBottomLabel()) != null && !StringsKt.m130339n0(bottomLabel2))) ? false : true;
            if (z15 || z16) {
                i17 = i16;
                z14 = false;
            } else {
                i17 = i16;
                z14 = true;
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier4, "accountPlacementContent");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            int i19 = i17;
            int i24 = i19 >> 3;
            m30075u(null, data, z16, z14, m30052C(variant), m30053D(variant, interfaceC3048aMo12172C, i24 & 14), m30054E(variant, data.getBadge() == null), onLinkClick, interfaceC3048aMo12172C, ((i19 << 12) & 29360128) | (i24 & 112) | (AbstractC52073a.f208120e << 12), 1);
            interfaceC3048aMo12172C.mo12271u(-650832917);
            if (z15 && (bottomLabel = data.getBottomLabel()) != null) {
                C18452r.m46347a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), interfaceC3048aMo12172C, 6);
                m30065k(null, bottomLabel, data.getCtaIcon().getIcon(), interfaceC3048aMo12172C, 0, 1);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: bv1.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7043i.m30064j(modifier3, variant, data, onLinkClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m30064j(Modifier modifier, l60 l60Var, CreditCardAccountPlacementQuery.CreditCardAccountPlacement creditCardAccountPlacement, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m30063i(modifier, l60Var, creditCardAccountPlacement, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m30065k(Modifier modifier, final String str, final Icon icon, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-640171557);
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
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(icon) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-640171557, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.placement.account.BottomContent (AccountPlacementContent.kt:140)");
            }
            m30069o(C3519q2.m15206a(modifier, "accountPlacementBottomContent"), 0.0f, C76975c.m241308e(1836457139, true, new a(str, icon), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 384, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: bv1.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7043i.m30066l(modifier2, str, icon, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m30066l(Modifier modifier, String str, Icon icon, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m30065k(modifier, str, icon, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m30067m(androidx.compose.p019ui.Modifier r21, final java.lang.String r22, com.bex.graphqlmodels.egds.fragment.Icon r23, final kotlin.jvm.functions.Function0<kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bv1.C7043i.m30067m(androidx.compose.ui.Modifier, java.lang.String, com.bex.graphqlmodels.egds.fragment.Icon, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m30068n(Modifier modifier, String str, Icon icon, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m30067m(modifier, str, icon, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0143  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m30069o(androidx.compose.p019ui.Modifier r8, float r9, final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r10, androidx.compose.runtime.InterfaceC3048a r11, final int r12, final int r13) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bv1.C7043i.m30069o(androidx.compose.ui.Modifier, float, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m30070p(Modifier modifier, float f14, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m30069o(modifier, f14, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m30071q(Modifier modifier, final CreditCardSpannableText creditCardSpannableText, final AbstractC52073a abstractC52073a, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1985611078);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(creditCardSpannableText) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC52073a) : interfaceC3048aMo12172C.mo12203Q(abstractC52073a) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1985611078, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.placement.account.Heading (AccountPlacementContent.kt:189)");
            }
            C69808y0.m217908j(C3519q2.m15206a(modifier3, "accountPlacementHeading"), creditCardSpannableText, false, null, abstractC52073a, null, interfaceC3048aMo12172C, (i16 & 112) | (AbstractC52073a.f208120e << 12) | (57344 & (i16 << 6)), 44);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: bv1.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7043i.m30072r(modifier2, creditCardSpannableText, abstractC52073a, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m30072r(Modifier modifier, CreditCardSpannableText creditCardSpannableText, AbstractC52073a abstractC52073a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m30071q(modifier, creditCardSpannableText, abstractC52073a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m30073s(androidx.compose.p019ui.Modifier r22, final ke.Image r23, final float r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bv1.C7043i.m30073s(androidx.compose.ui.Modifier, ke.c2, float, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m30074t(Modifier modifier, Image image, float f14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m30073s(modifier, image, f14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x010c  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m30075u(androidx.compose.p019ui.Modifier r17, final p699wb.CreditCardAccountPlacementQuery.CreditCardAccountPlacement r18, final boolean r19, final boolean r20, final md3.AbstractC52073a r21, final float r22, final float r23, final kotlin.jvm.functions.Function0<kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bv1.C7043i.m30075u(androidx.compose.ui.Modifier, wb.o$d, boolean, boolean, md3.a, float, float, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: v */
    public static final Unit m30076v(Modifier modifier, CreditCardAccountPlacementQuery.CreditCardAccountPlacement creditCardAccountPlacement, boolean z14, boolean z15, AbstractC52073a abstractC52073a, float f14, float f15, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m30075u(modifier, creditCardAccountPlacement, z14, z15, abstractC52073a, f14, f15, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m30077w(Modifier modifier, final String str, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1345076692);
        int i17 = i15 & 1;
        if (i17 != 0) {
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
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1345076692, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.placement.account.SubHeading (AccountPlacementContent.kt:201)");
            }
            C18465v0.m46468a(str, new AbstractC52073a.b(null, null, 0, null, 15, null), C3519q2.m15206a(FocusableKt.m6657c(modifier3, false, null, 3, null), "accountPlacementSubHeading"), 0, 0, null, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | (AbstractC52073a.b.f208126f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: bv1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7043i.m30078x(modifier3, str, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m30078x(Modifier modifier, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m30077w(modifier, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
