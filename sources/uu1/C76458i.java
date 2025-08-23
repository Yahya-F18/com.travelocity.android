package uu1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21575f;
import java.util.Iterator;
import ke.UiLinkAction;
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
import md0.pa0;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p699wb.CreditCardBenefitsSectionQuery;
import su1.C69811z0;
import vu1.C78368c1;
import vu1.C78412y0;

/* compiled from: BenefitsSection.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a]\u0010\f\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\u00072\u0016\u0010\u000b\u001a\u0012\u0012\b\u0012\u00060\tj\u0002`\n\u0012\u0004\u0012\u00020\u00050\u0007H\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lwb/u$c;", "data", "Lkotlin/Function2;", "Lke/s3;", "Lmd0/pa0;", "", "onApplyClick", "Lkotlin/Function1;", "onLinkClick", "", "Lcom/eg/shareduicomponents/creditcard/presentation/composables/pillarpage/common/ReferrerId;", "onTrackEvent", "b", "(Lwb/u$c;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uu1.i */
/* loaded from: classes18.dex */
public final class C76458i {

    /* compiled from: BenefitsSection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uu1.i$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CreditCardBenefitsSectionQuery.Benefit f310121d;

        /* renamed from: e */
        public final /* synthetic */ Function2<UiLinkAction, pa0, Unit> f310122e;

        /* renamed from: f */
        public final /* synthetic */ Function1<UiLinkAction, Unit> f310123f;

        /* renamed from: g */
        public final /* synthetic */ Function1<String, Unit> f310124g;

        /* compiled from: BenefitsSection.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: uu1.i$a$a, reason: collision with other inner class name */
        public static final class C90197a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ CreditCardBenefitsSectionQuery.Benefit f310125d;

            /* renamed from: e */
            public final /* synthetic */ Function2<UiLinkAction, pa0, Unit> f310126e;

            /* renamed from: f */
            public final /* synthetic */ Function1<UiLinkAction, Unit> f310127f;

            /* renamed from: g */
            public final /* synthetic */ Function1<String, Unit> f310128g;

            /* JADX WARN: Multi-variable type inference failed */
            public C90197a(CreditCardBenefitsSectionQuery.Benefit benefit, Function2<? super UiLinkAction, ? super pa0, Unit> function2, Function1<? super UiLinkAction, Unit> function1, Function1<? super String, Unit> function12) {
                this.f310125d = benefit;
                this.f310126e = function2;
                this.f310127f = function1;
                this.f310128g = function12;
            }

            /* renamed from: a */
            public final void m239587a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1595636668, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.benefits.BenefitsSection.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BenefitsSection.kt:49)");
                }
                C76456g.m239574g(null, this.f310125d.getCreditCardApplicationBenefit(), this.f310126e, this.f310127f, this.f310128g, interfaceC3048a, 0, 1);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m239587a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(CreditCardBenefitsSectionQuery.Benefit benefit, Function2<? super UiLinkAction, ? super pa0, Unit> function2, Function1<? super UiLinkAction, Unit> function1, Function1<? super String, Unit> function12) {
            this.f310121d = benefit;
            this.f310122e = function2;
            this.f310123f = function1;
            this.f310124g = function12;
        }

        /* renamed from: a */
        public final void m239586a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-974009616, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.benefits.BenefitsSection.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BenefitsSection.kt:48)");
            }
            C21575f.m63405d(C69811z0.m217926a(interfaceC3048a, 0), C76975c.m241308e(1595636668, true, new C90197a(this.f310121d, this.f310122e, this.f310123f, this.f310124g), interfaceC3048a, 54), interfaceC3048a, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m239586a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public static final void m239584b(@NotNull final CreditCardBenefitsSectionQuery.CreditCardBenefitsSection data, @NotNull final Function2<? super UiLinkAction, ? super pa0, Unit> onApplyClick, @NotNull final Function1<? super UiLinkAction, Unit> onLinkClick, @NotNull final Function1<? super String, Unit> onTrackEvent, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onApplyClick, "onApplyClick");
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        Intrinsics.checkNotNullParameter(onTrackEvent, "onTrackEvent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1073529548);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onApplyClick) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onLinkClick) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onTrackEvent) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1073529548, i15, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.benefits.BenefitsSection (BenefitsSection.kt:28)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "pillarPageBenefitsSection");
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.b bVarM12804g = companion2.m12804g();
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7434o(c18518c.m48120B5(interfaceC3048aMo12172C, i16)), bVarM12804g, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C78368c1.m246132e(C1998d1.m7350m(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 2, null), data.getTitle().getCreditCardSpannableText(), interfaceC3048aMo12172C, 0, 0);
            Modifier modifierM7350m = C1998d1.m7350m(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7434o(c18518c.m48144E5(interfaceC3048aMo12172C, i16)), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7350m);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            interfaceC3048aMo12172C.mo12271u(372646218);
            Iterator<T> it = data.m249297a().iterator();
            while (it.hasNext()) {
                C78412y0.m246274b(C2043r1.m7561E(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null), C76975c.m241308e(-974009616, true, new a((CreditCardBenefitsSectionQuery.Benefit) it.next(), onApplyClick, onLinkClick, onTrackEvent), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 54, 0);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uu1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76458i.m239585c(data, onApplyClick, onLinkClick, onTrackEvent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m239585c(CreditCardBenefitsSectionQuery.CreditCardBenefitsSection creditCardBenefitsSection, Function2 function2, Function1 function1, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m239584b(creditCardBenefitsSection, function2, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
