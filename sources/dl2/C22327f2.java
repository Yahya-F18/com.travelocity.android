package dl2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p587rx.InlinePriceLineText;
import p587rx.PriceLineHeading;
import p587rx.PriceLineText;
import p587rx.PricePresentationLineItemMessage;

/* compiled from: PricePresentationLineItemMessage.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lrx/be;", "data", "Ldl2/v;", "style", "Landroidx/compose/ui/Modifier;", "modifier", "", "b", "(Lrx/be;Ldl2/v;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "pricing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dl2.f2 */
/* loaded from: classes2.dex */
public final class C22327f2 {
    /* renamed from: b */
    public static final void m65270b(@NotNull final PricePresentationLineItemMessage data, @NotNull final AbstractC22379v style, Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(style, "style");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-806085462);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(style) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier2 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-806085462, i16, -1, "com.eg.shareduicomponents.pricedetails.PricePresentationLineItemMessage (PricePresentationLineItemMessage.kt:14)");
            }
            PriceLineHeading priceLineHeading = data.getPriceLineHeading();
            interfaceC3048aMo12172C.mo12271u(-680450579);
            if (priceLineHeading == null) {
                modifier = modifier2;
            } else {
                C22354m1.m65358g(modifier2, priceLineHeading, style.getHeading(), interfaceC3048aMo12172C, (i16 >> 6) & 14, 0);
                modifier = modifier2;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            PriceLineText priceLineText = data.getPriceLineText();
            interfaceC3048aMo12172C.mo12271u(-680446860);
            if (priceLineText != null) {
                C22375t1.m65470j(priceLineText, style.getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String(), null, interfaceC3048aMo12172C, 0, 4);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            InlinePriceLineText inlinePriceLineText = data.getInlinePriceLineText();
            if (inlinePriceLineText != null) {
                C22340j.m65335b(inlinePriceLineText, style.getInline(), modifier, interfaceC3048aMo12172C, i16 & 896, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier3 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dl2.e2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22327f2.m65271c(data, style, modifier3, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m65271c(PricePresentationLineItemMessage pricePresentationLineItemMessage, AbstractC22379v abstractC22379v, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m65270b(pricePresentationLineItemMessage, abstractC22379v, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
