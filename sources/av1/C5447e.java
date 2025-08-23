package av1;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import av1.C5447e;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.AbstractC9070a;
import db3.C21575f;
import defpackage.C7289c0;
import java.util.Iterator;
import ke.UiLinkAction;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lt1.C45269b;
import md0.uh1;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p307i2.C33519j;
import p607t1.C71326e;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import qr1.C62963h;
import re.CreditCardApplicationBenefitDetail;
import re.CreditCardDetailedComparison;
import re.CreditCardDetailedComparisonRow;
import re.CreditCardSpannableText;
import s72.C68031g;
import s72.C68032h;
import su1.C69808y0;
import su1.C69811z0;
import vu1.C78376g0;
import vu1.C78388m0;
import vu1.EnumC78360a;

/* compiled from: ComparisonTableDetailedComparison.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\b\u0010\t\u001a5\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\n2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a7\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a5\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00112\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lre/wn;", "data", "Lkotlin/Function1;", "Lke/s3;", "", "onLinkClick", "e", "(Landroidx/compose/ui/Modifier;Lre/wn;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lre/zn;", "g", "(Landroidx/compose/ui/Modifier;Lre/zn;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lre/zn$b;", "title", "k", "(Landroidx/compose/ui/Modifier;Lre/zn$b;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lre/zn$a;", "i", "(Landroidx/compose/ui/Modifier;Lre/zn$a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: av1.e */
/* loaded from: classes18.dex */
public final class C5447e {

    /* compiled from: ComparisonTableDetailedComparison.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: av1.e$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CreditCardDetailedComparisonRow.Comparison f29287d;

        /* renamed from: e */
        public final /* synthetic */ Function1<UiLinkAction, Unit> f29288e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(CreditCardDetailedComparisonRow.Comparison comparison, Function1<? super UiLinkAction, Unit> function1) {
            this.f29287d = comparison;
            this.f29288e = function1;
        }

        /* renamed from: a */
        public final void m25181a(InterfaceC3048a interfaceC3048a, int i14) {
            EnumC59867a enumC59867aM213507b;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2062067400, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.table.DetailedComparisonRowCell.<anonymous>.<anonymous> (ComparisonTableDetailedComparison.kt:156)");
            }
            CreditCardApplicationBenefitDetail creditCardApplicationBenefitDetail = this.f29287d.getCreditCardApplicationBenefitDetail();
            interfaceC3048a.mo12271u(-2093489182);
            if (creditCardApplicationBenefitDetail != null) {
                C78376g0.m246150C(null, creditCardApplicationBenefitDetail, EnumC78360a.f320979e, this.f29288e, null, interfaceC3048a, 384, 17);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            Icon icon = this.f29287d.getIcon();
            if (icon != null) {
                Integer numM195972m = C62963h.m195972m(icon.getToken(), "icon__", interfaceC3048a, 48, 0);
                interfaceC3048a.mo12271u(-2093478919);
                if (numM195972m != null) {
                    int iIntValue = numM195972m.intValue();
                    Modifier modifierM7569d = C2043r1.m7569d(Modifier.INSTANCE, 0.0f, 1, null);
                    AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(iIntValue, interfaceC3048a, 0);
                    uh1 size = icon.getSize();
                    if (size == null || (enumC59867aM213507b = C68031g.m213507b(size)) == null) {
                        enumC59867aM213507b = EnumC59867a.f237977h;
                    }
                    C18470y.m46501b(abstractC31158cM223049c, enumC59867aM213507b, modifierM7569d, icon.getDescription(), C68032h.m213511b(icon.getTheme()), interfaceC3048a, 384, 0);
                }
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m25181a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ComparisonTableDetailedComparison.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: av1.e$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CreditCardSpannableText f29289d;

        /* renamed from: e */
        public final /* synthetic */ Function1<UiLinkAction, Unit> f29290e;

        /* JADX WARN: Multi-variable type inference failed */
        public b(CreditCardSpannableText creditCardSpannableText, Function1<? super UiLinkAction, Unit> function1) {
            this.f29289d = creditCardSpannableText;
            this.f29290e = function1;
        }

        /* renamed from: i */
        public static final Unit m25184i(CreditCardSpannableText creditCardSpannableText, Function1 function1, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241667v(semantics);
            C77035t.m241634e0(semantics, C45269b.m142982b(creditCardSpannableText.m201510b(), function1));
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m25185k(Function1 function1, AbstractC9070a it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it instanceof AbstractC9070a.a) {
                function1.invoke(((AbstractC9070a.a) it).getLink());
            }
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m25186h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-145843248, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.table.DetailedComparisonRowTitle.<anonymous>.<anonymous>.<anonymous> (ComparisonTableDetailedComparison.kt:118)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "pillarPageComparisonTableRowTitle");
            interfaceC3048a.mo12271u(1489181521);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f29289d) | interfaceC3048a.mo12268t(this.f29290e);
            final CreditCardSpannableText creditCardSpannableText = this.f29289d;
            final Function1<UiLinkAction, Unit> function1 = this.f29290e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: av1.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C5447e.b.m25184i(creditCardSpannableText, function1, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null);
            C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
            AbstractC52073a.c cVar = new AbstractC52073a.c(EnumC52076d.f208150g, null, C33519j.INSTANCE.m99525a(), null, 10, null);
            CreditCardSpannableText creditCardSpannableText2 = this.f29289d;
            interfaceC3048a.mo12271u(1489196861);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f29290e);
            final Function1<UiLinkAction, Unit> function12 = this.f29290e;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: av1.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C5447e.b.m25185k(function12, (AbstractC9070a) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C69808y0.m217908j(modifierM241498f, creditCardSpannableText2, false, fVarM7421b, cVar, (Function1) objMo12199O2, interfaceC3048a, (AbstractC52073a.c.f208127f << 12) | 3072, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m25186h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: e */
    public static final void m25173e(Modifier modifier, @NotNull final CreditCardDetailedComparison data, @NotNull final Function1<? super UiLinkAction, Unit> onLinkClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1541988166);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onLinkClick) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1541988166, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.table.ComparisonTableDetailedComparison (ComparisonTableDetailedComparison.kt:50)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "pillarPageComparisonTable");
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
            interfaceC3048aMo12172C.mo12271u(214263043);
            Iterator<T> it = data.m203709a().iterator();
            while (it.hasNext()) {
                m25175g(null, ((CreditCardDetailedComparison.Detail) it.next()).getCreditCardDetailedComparisonRow(), onLinkClick, interfaceC3048aMo12172C, i16 & 896, 1);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: av1.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5447e.m25174f(modifier2, data, onLinkClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m25174f(Modifier modifier, CreditCardDetailedComparison creditCardDetailedComparison, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m25173e(modifier, creditCardDetailedComparison, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m25175g(Modifier modifier, CreditCardDetailedComparisonRow creditCardDetailedComparisonRow, final Function1<? super UiLinkAction, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        CreditCardDetailedComparisonRow creditCardDetailedComparisonRow2;
        Function1<? super UiLinkAction, Unit> function12;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1900782003);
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
            creditCardDetailedComparisonRow2 = creditCardDetailedComparisonRow;
        } else {
            creditCardDetailedComparisonRow2 = creditCardDetailedComparisonRow;
            if ((i14 & 48) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12203Q(creditCardDetailedComparisonRow2) ? 32 : 16;
            }
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
            function12 = function1;
        } else {
            function12 = function1;
            if ((i14 & 384) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 256 : 128;
            }
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1900782003, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.table.DetailedComparisonRow (ComparisonTableDetailedComparison.kt:70)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier3, "pillarPageComparisonTableRow");
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            int i18 = i16 & 896;
            m25179k(null, creditCardDetailedComparisonRow2.getTitle(), function12, interfaceC3048aMo12172C, i18, 1);
            Modifier modifierM7555a = C2042r0.m7555a(C2043r1.m7573h(C1882e.m6778d(Modifier.INSTANCE, C7289c0.m30708b(interfaceC3048aMo12172C, 0), null, 2, null), 0.0f, 1, null), EnumC2048t0.Max);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7555a);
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
            interfaceC3048aMo12172C.mo12271u(-902918195);
            int i19 = 0;
            for (Object obj : creditCardDetailedComparisonRow2.m204273a()) {
                int i24 = i19 + 1;
                if (i19 < 0) {
                    C41063f.m123537x();
                }
                m25177i(C78388m0.m246221m(InterfaceC2035o1.m7538e(c2038p1, Modifier.INSTANCE, 1.0f, false, 2, null), false, i19 != C41063f.m123529p(creditCardDetailedComparisonRow2.m204273a())), (CreditCardDetailedComparisonRow.Comparison) obj, function1, interfaceC3048aMo12172C, i18, 0);
                i19 = i24;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final CreditCardDetailedComparisonRow creditCardDetailedComparisonRow3 = creditCardDetailedComparisonRow2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: av1.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C5447e.m25176h(modifier3, creditCardDetailedComparisonRow3, function1, i14, i15, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m25176h(Modifier modifier, CreditCardDetailedComparisonRow creditCardDetailedComparisonRow, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m25175g(modifier, creditCardDetailedComparisonRow, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m25177i(Modifier modifier, final CreditCardDetailedComparisonRow.Comparison comparison, final Function1<? super UiLinkAction, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1980419226);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(comparison) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1980419226, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.table.DetailedComparisonRowCell (ComparisonTableDetailedComparison.kt:147)");
            }
            Modifier modifierM7348k = C1998d1.m7348k(C3519q2.m15206a(C2043r1.m7569d(modifier, 0.0f, 1, null), "pillarPageComparisonTableRowCell"), C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b));
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12810m(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C21575f.m63405d(C69811z0.m217926a(interfaceC3048aMo12172C, 0), C76975c.m241308e(-2062067400, true, new a(comparison, function1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: av1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5447e.m25178j(modifier2, comparison, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m25178j(Modifier modifier, CreditCardDetailedComparisonRow.Comparison comparison, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m25177i(modifier, comparison, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m25179k(Modifier modifier, final CreditCardDetailedComparisonRow.Title title, final Function1<? super UiLinkAction, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1272048831);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(title) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1272048831, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.table.DetailedComparisonRowTitle (ComparisonTableDetailedComparison.kt:108)");
            }
            CreditCardSpannableText creditCardSpannableText = title != null ? title.getCreditCardSpannableText() : null;
            if (creditCardSpannableText != null) {
                Modifier modifierM7348k = C1998d1.m7348k(C1882e.m6778d(C2043r1.m7573h(modifier, 0.0f, 1, null), C7289c0.m30707a(interfaceC3048aMo12172C, 0), null, 2, null), C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b));
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12802e(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2024l c2024l = C2024l.f10204a;
                C21575f.m63405d(C69811z0.m217926a(interfaceC3048aMo12172C, 0), C76975c.m241308e(-145843248, true, new b(creditCardSpannableText, function1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: av1.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5447e.m25180l(modifier2, title, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m25180l(Modifier modifier, CreditCardDetailedComparisonRow.Title title, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m25179k(modifier, title, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
