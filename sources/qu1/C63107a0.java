package qu1;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import cu1.InterfaceC20687a;
import ge.EgdsButton;
import gt1.RemoteValidationData;
import ju1.FormModuleInputState;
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
import md3.AbstractC52073a;
import md3.EnumC52075c;
import p607t1.C71326e;
import p658v0.C76975c;
import pc3.EnumC59869c;
import qr1.C62963h;
import re.CreditCardApplicationFormModuleInput;
import re.CreditCardCtaButton;
import re.CreditCardInputLink;
import re.CreditCardSheetContent;
import s72.C68031g;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;

/* compiled from: FormModuleInput.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u007f\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u001c\u0010\b\u001a\u0018\u0012\b\u0012\u00060\u0005j\u0002`\u0006\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\u00042\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\t2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00070\tH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0014\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a7\u0010\u0019\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\tH\u0003¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lju1/f;", "field", "Lkotlin/Function2;", "", "Lcom/eg/shareduicomponents/creditcard/models/typealiases/applicationform/EgdsElementId;", "", "onFieldValueChange", "Lkotlin/Function1;", "Lre/iq;", "onInfoLinkClick", "Lcu1/a;", "onAction", "Lgt1/a;", "onRemoteInputFieldValidation", "g", "(Landroidx/compose/ui/Modifier;Lju1/f;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lre/vl$a;", "infoBox", "k", "(Landroidx/compose/ui/Modifier;Lre/vl$a;Landroidx/compose/runtime/a;II)V", "Lre/vl$c;", "link", "onClick", "m", "(Landroidx/compose/ui/Modifier;Lre/vl$c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qu1.a0 */
/* loaded from: classes18.dex */
public final class C63107a0 {

    /* compiled from: FormModuleInput.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: qu1.a0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CreditCardApplicationFormModuleInput.InfoBox f251751d;

        public a(CreditCardApplicationFormModuleInput.InfoBox infoBox) {
            this.f251751d = infoBox;
        }

        /* renamed from: a */
        public final void m196393a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2013711201, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.applicationform.InfoBox.<anonymous>.<anonymous> (FormModuleInput.kt:77)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48143E4(interfaceC3048a, C18518c.f60318b));
            CreditCardApplicationFormModuleInput.InfoBox infoBox = this.f251751d;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Icon icon = infoBox.getCreditCardInfoBox().getIcon().getIcon();
            Integer numM195972m = C62963h.m195972m(icon.getToken(), "icon__", interfaceC3048a, 48, 0);
            interfaceC3048a.mo12271u(-527974526);
            if (numM195972m != null) {
                int iIntValue = numM195972m.intValue();
                C18470y.m46501b(C71326e.m223049c(iIntValue, interfaceC3048a, 0), C68031g.m213507b(icon.getSize()), C3519q2.m15206a(companion, "formInfoBoxIcon"), icon.getDescription(), EnumC59869c.f237998i, interfaceC3048a, 24960, 0);
            }
            interfaceC3048a.mo12262r();
            C18465v0.m46468a(infoBox.getCreditCardInfoBox().getText(), new AbstractC52073a.c(null, EnumC52075c.f208143n, 0, null, 13, null), C3519q2.m15206a(companion, "formInfoBoxText"), 0, 0, null, interfaceC3048a, (AbstractC52073a.c.f208127f << 3) | 384, 56);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m196393a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x016b  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m196384g(androidx.compose.p019ui.Modifier r17, @org.jetbrains.annotations.NotNull final ju1.FormModuleInputState r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.String, kotlin.Unit> r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super re.CreditCardSheetContent, kotlin.Unit> r20, kotlin.jvm.functions.Function1<? super cu1.InterfaceC20687a, kotlin.Unit> r21, kotlin.jvm.functions.Function1<? super gt1.RemoteValidationData, kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 521
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qu1.C63107a0.m196384g(androidx.compose.ui.Modifier, ju1.f, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m196385h(InterfaceC20687a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m196386i(RemoteValidationData remoteValidationData) {
        Intrinsics.checkNotNullParameter(remoteValidationData, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m196387j(Modifier modifier, FormModuleInputState formModuleInputState, Function2 function2, Function1 function1, Function1 function12, Function1 function13, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m196384g(modifier, formModuleInputState, function2, function1, function12, function13, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m196388k(Modifier modifier, final CreditCardApplicationFormModuleInput.InfoBox infoBox, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        final Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1481680152);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(infoBox) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1481680152, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.applicationform.InfoBox (FormModuleInput.kt:69)");
            }
            if (infoBox != null) {
                C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(true, null, C76975c.m241308e(2013711201, true, new a(infoBox), interfaceC3048aMo12172C, 54), 2, null), EnumC68177b.f272714f, null, null, EnumC68178c.f272727d, false, false, 108, null), C3519q2.m15206a(modifier3, "formInfoBox"), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qu1.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63107a0.m196389l(modifier2, infoBox, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m196389l(Modifier modifier, CreditCardApplicationFormModuleInput.InfoBox infoBox, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m196388k(modifier, infoBox, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m196390m(Modifier modifier, final CreditCardApplicationFormModuleInput.Link link, final Function1<? super CreditCardSheetContent, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        CreditCardInputLink creditCardInputLink;
        CreditCardInputLink.Button button;
        CreditCardCtaButton creditCardCtaButton;
        CreditCardCtaButton.Button button2;
        EgdsButton egdsButton;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1846331441);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(link) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1846331441, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.applicationform.InfoLink (FormModuleInput.kt:108)");
            }
            String primary = (link == null || (creditCardInputLink = link.getCreditCardInputLink()) == null || (button = creditCardInputLink.getButton()) == null || (creditCardCtaButton = button.getCreditCardCtaButton()) == null || (button2 = creditCardCtaButton.getButton()) == null || (egdsButton = button2.getEgdsButton()) == null) ? null : egdsButton.getPrimary();
            if (primary != null) {
                Modifier modifierM15206a = C3519q2.m15206a(modifier3, "formModuleLink");
                AbstractC72106j.c cVar = new AbstractC72106j.c(primary, EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null);
                interfaceC3048aMo12172C.mo12271u(1842196905);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(link) | ((i16 & 896) == 256);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: qu1.y
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C63107a0.m196391n(link, function1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18409b0.m45711a(cVar, modifierM15206a, (Function0) objMo12199O, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 8);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qu1.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63107a0.m196392o(modifier3, link, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m196391n(CreditCardApplicationFormModuleInput.Link link, Function1 function1) {
        CreditCardSheetContent creditCardSheetContent;
        CreditCardInputLink.Content content = link.getCreditCardInputLink().getContent();
        if (content != null && (creditCardSheetContent = content.getCreditCardSheetContent()) != null) {
            function1.invoke(creditCardSheetContent);
        }
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m196392o(Modifier modifier, CreditCardApplicationFormModuleInput.Link link, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m196390m(modifier, link, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
