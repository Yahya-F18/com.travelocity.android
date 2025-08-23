package su1;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import re.CreditCardConsentAndCta;
import re.CreditCardCtaButton;
import xb3.EnumC82438h;

/* compiled from: ConsentAndCta.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001ag\u0010\u000e\u001a\u00020\u0007*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u00052\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a_\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00032\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Landroidx/compose/foundation/lazy/x;", "Landroidx/compose/ui/Modifier;", "modifier", "Lre/in;", "data", "Lkotlin/Function1;", "Lre/mn$a;", "", "onPrimaryButtonClicked", "onTertiaryButtonClicked", "", "isPrimaryButtonEnabled", "Lxb3/h;", "buttonsSize", "d", "(Landroidx/compose/foundation/lazy/x;Landroidx/compose/ui/Modifier;Lre/in;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLxb3/h;)V", "consentAndCta", "b", "(Landroidx/compose/ui/Modifier;Lre/in;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLxb3/h;Landroidx/compose/runtime/a;II)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: su1.a0 */
/* loaded from: classes18.dex */
public final class C69728a0 {

    /* compiled from: ConsentAndCta.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: su1.a0$a */
    public static final class a implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CreditCardConsentAndCta f279384d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f279385e;

        /* renamed from: f */
        public final /* synthetic */ Function1<CreditCardCtaButton.Action, Unit> f279386f;

        /* renamed from: g */
        public final /* synthetic */ Function1<CreditCardCtaButton.Action, Unit> f279387g;

        /* renamed from: h */
        public final /* synthetic */ boolean f279388h;

        /* renamed from: i */
        public final /* synthetic */ EnumC82438h f279389i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(CreditCardConsentAndCta creditCardConsentAndCta, Modifier modifier, Function1<? super CreditCardCtaButton.Action, Unit> function1, Function1<? super CreditCardCtaButton.Action, Unit> function12, boolean z14, EnumC82438h enumC82438h) {
            this.f279384d = creditCardConsentAndCta;
            this.f279385e = modifier;
            this.f279386f = function1;
            this.f279387g = function12;
            this.f279388h = z14;
            this.f279389i = enumC82438h;
        }

        /* renamed from: a */
        public final void m217712a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-131475529, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.common.consentCta.<anonymous> (ConsentAndCta.kt:27)");
            }
            CreditCardConsentAndCta creditCardConsentAndCta = this.f279384d;
            if (creditCardConsentAndCta != null) {
                Modifier modifier = this.f279385e;
                Function1<CreditCardCtaButton.Action, Unit> function1 = this.f279386f;
                Function1<CreditCardCtaButton.Action, Unit> function12 = this.f279387g;
                boolean z14 = this.f279388h;
                EnumC82438h enumC82438h = this.f279389i;
                Modifier.Companion companion = Modifier.INSTANCE;
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                Modifier modifierMo7508d = C2024l.f10204a.mo7508d(modifier, companion2.m12799b());
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                C69728a0.m217708b(C1998d1.m7352o(modifierMo7508d, 0.0f, c18518c.m48152F5(interfaceC3048a, i15), 0.0f, c18518c.m48152F5(interfaceC3048a, i15), 5, null), creditCardConsentAndCta, function1, function12, z14, enumC82438h, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m217712a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01bb A[LOOP:0: B:101:0x01b5->B:103:0x01bb, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0184  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m217708b(androidx.compose.p019ui.Modifier r18, @org.jetbrains.annotations.NotNull final re.CreditCardConsentAndCta r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super re.CreditCardCtaButton.Action, kotlin.Unit> r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super re.CreditCardCtaButton.Action, kotlin.Unit> r21, final boolean r22, xb3.EnumC82438h r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: su1.C69728a0.m217708b(androidx.compose.ui.Modifier, re.in, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, boolean, xb3.h, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m217709c(Modifier modifier, CreditCardConsentAndCta creditCardConsentAndCta, Function1 function1, Function1 function12, boolean z14, EnumC82438h enumC82438h, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m217708b(modifier, creditCardConsentAndCta, function1, function12, z14, enumC82438h, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: d */
    public static final void m217710d(@NotNull InterfaceC2252x interfaceC2252x, @NotNull Modifier modifier, CreditCardConsentAndCta creditCardConsentAndCta, @NotNull Function1<? super CreditCardCtaButton.Action, Unit> onPrimaryButtonClicked, @NotNull Function1<? super CreditCardCtaButton.Action, Unit> onTertiaryButtonClicked, boolean z14, @NotNull EnumC82438h buttonsSize) {
        Intrinsics.checkNotNullParameter(interfaceC2252x, "<this>");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(onPrimaryButtonClicked, "onPrimaryButtonClicked");
        Intrinsics.checkNotNullParameter(onTertiaryButtonClicked, "onTertiaryButtonClicked");
        Intrinsics.checkNotNullParameter(buttonsSize, "buttonsSize");
        InterfaceC2252x.m8447f(interfaceC2252x, null, null, C76975c.m241306c(-131475529, true, new a(creditCardConsentAndCta, modifier, onPrimaryButtonClicked, onTertiaryButtonClicked, z14, buttonsSize)), 3, null);
    }

    /* renamed from: e */
    public static /* synthetic */ void m217711e(InterfaceC2252x interfaceC2252x, Modifier modifier, CreditCardConsentAndCta creditCardConsentAndCta, Function1 function1, Function1 function12, boolean z14, EnumC82438h enumC82438h, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            modifier = Modifier.INSTANCE;
        }
        if ((i14 & 16) != 0) {
            z14 = true;
        }
        if ((i14 & 32) != 0) {
            enumC82438h = EnumC82438h.f340254h;
        }
        m217710d(interfaceC2252x, modifier, creditCardConsentAndCta, function1, function12, z14, enumC82438h);
    }
}
