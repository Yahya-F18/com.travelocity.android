package wu1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.AbstractC9070a;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.C9098x;
import du1.EnumC23250a;
import ge.EgdsPlainText;
import ge.EgdsSpannableText;
import ke.UiLinkAction;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lt1.C45269b;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import re.CreditCardApplicationTextField;
import re.CreditCardSpannableText;
import su1.C69808y0;

/* compiled from: FAQExpandableTextContent.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a5\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lre/km;", "textField", "Lkotlin/Function1;", "Lke/s3;", "", "onLinkClick", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Lre/km;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wu1.o */
/* loaded from: classes18.dex */
public final class C80938o {
    /* renamed from: f */
    public static final void m256083f(Modifier modifier, @NotNull final CreditCardApplicationTextField textField, @NotNull final Function1<? super UiLinkAction, Unit> onLinkClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        boolean z14;
        Intrinsics.checkNotNullParameter(textField, "textField");
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1165858216);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(textField) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onLinkClick) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1165858216, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.faq.FAQExpandableTextContent (FAQExpandableTextContent.kt:22)");
            }
            String str = textField.get__typename();
            if (Intrinsics.m123810e(str, EnumC23250a.f81071e.getRawValue())) {
                interfaceC3048aMo12172C.mo12271u(-1023099138);
                EgdsPlainText egdsPlainText = textField.getEgdsPlainText();
                String text = egdsPlainText != null ? egdsPlainText.getText() : null;
                if (text != null) {
                    C18465v0.m46468a(text, new AbstractC52073a.d(EnumC52076d.f208148e, null, 0, null, 14, null), modifier4, 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.d.f208128f << 3) | ((i16 << 6) & 896), 56);
                }
                modifier3 = modifier4;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                modifier3 = modifier4;
                if (Intrinsics.m123810e(str, EnumC23250a.f81073g.getRawValue())) {
                    interfaceC3048aMo12172C.mo12271u(-1023086493);
                    final EgdsSpannableText egdsSpannableText = textField.getEgdsSpannableText();
                    if (egdsSpannableText != null) {
                        interfaceC3048aMo12172C.mo12271u(42434544);
                        int i18 = i16 & 896;
                        boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(egdsSpannableText) | (i18 == 256);
                        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function1() { // from class: wu1.j
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C80938o.m256087j(egdsSpannableText, onLinkClick, (InterfaceC77038w) obj);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        Modifier modifierM241498f = C77028m.m241498f(modifier3, false, (Function1) objMo12199O, 1, null);
                        AbstractC52073a.d dVar = new AbstractC52073a.d(EnumC52076d.f208148e, null, 0, null, 14, null);
                        interfaceC3048aMo12172C.mo12271u(42445012);
                        z14 = i18 == 256;
                        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                        if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new Function1() { // from class: wu1.k
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C80938o.m256088k(onLinkClick, (AbstractC9070a) obj);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C9098x.m35887w(egdsSpannableText, modifierM241498f, null, dVar, null, null, (Function1) objMo12199O2, interfaceC3048aMo12172C, AbstractC52073a.d.f208128f << 9, 52);
                        interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                } else if (Intrinsics.m123810e(str, EnumC23250a.f81074h.getRawValue())) {
                    interfaceC3048aMo12172C.mo12271u(-1023061585);
                    final CreditCardSpannableText creditCardSpannableText = textField.getCreditCardSpannableText();
                    if (creditCardSpannableText != null) {
                        interfaceC3048aMo12172C.mo12271u(42459824);
                        int i19 = i16 & 896;
                        boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(creditCardSpannableText) | (i19 == 256);
                        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O3 = new Function1() { // from class: wu1.l
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C80938o.m256084g(creditCardSpannableText, onLinkClick, (InterfaceC77038w) obj);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        Modifier modifierM241498f2 = C77028m.m241498f(modifier3, false, (Function1) objMo12199O3, 1, null);
                        AbstractC52073a.d dVar2 = new AbstractC52073a.d(EnumC52076d.f208148e, null, 0, null, 14, null);
                        interfaceC3048aMo12172C.mo12271u(42470292);
                        z14 = i19 == 256;
                        Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                        if (z14 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O4 = new Function1() { // from class: wu1.m
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C80938o.m256085h(onLinkClick, (AbstractC9070a) obj);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C69808y0.m217908j(modifierM241498f2, creditCardSpannableText, false, null, dVar2, (Function1) objMo12199O4, interfaceC3048aMo12172C, AbstractC52073a.d.f208128f << 12, 12);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-1649433462);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wu1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C80938o.m256086i(modifier3, textField, onLinkClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m256084g(CreditCardSpannableText creditCardSpannableText, Function1 function1, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241634e0(semantics, C45269b.m142982b(creditCardSpannableText.m201510b(), function1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m256085h(Function1 function1, AbstractC9070a action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof AbstractC9070a.a) {
            function1.invoke(((AbstractC9070a.a) action).getLink());
        }
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m256086i(Modifier modifier, CreditCardApplicationTextField creditCardApplicationTextField, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m256083f(modifier, creditCardApplicationTextField, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m256087j(EgdsSpannableText egdsSpannableText, Function1 function1, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241634e0(semantics, C45269b.m142982b(egdsSpannableText.m87961d(), function1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m256088k(Function1 function1, AbstractC9070a action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof AbstractC9070a.a) {
            function1.invoke(((AbstractC9070a.a) action).getLink());
        }
        return Unit.f159932a;
    }
}
