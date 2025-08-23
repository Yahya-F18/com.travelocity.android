package m52;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import e52.C24064h;
import e52.C24082n;
import ge.EgdsStandardLink;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import qq1.C62915c0;

/* compiled from: FlightsSustainabilityLink.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a-\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lge/x7;", "data", "Le52/h;", "actionHandler", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lge/x7;Le52/h;Landroidx/compose/runtime/a;II)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m52.i */
/* loaded from: classes19.dex */
public final class C46320i {
    /* renamed from: c */
    public static final void m145960c(Modifier modifier, @NotNull final EgdsStandardLink data, C24064h c24064h, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        final C24064h c24064h2;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1981386614);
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
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(c24064h) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            c24064h2 = c24064h;
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier;
            final C24064h c24064h3 = i18 != 0 ? null : c24064h;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1981386614, i16, -1, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.flightsJourneyDetails.FlightsSustainabilityLink (FlightsSustainabilityLink.kt:15)");
            }
            int i19 = C18515R.color.link__default__icon__fill_color;
            interfaceC3048aMo12172C.mo12271u(348502906);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c24064h3) | interfaceC3048aMo12172C.mo12203Q(data);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: m52.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C46320i.m145961d(c24064h3, data);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C62915c0.m195844f(data, (Function0) objMo12199O, modifier3, 0.0f, Integer.valueOf(i19), interfaceC3048aMo12172C, ((i16 >> 3) & 14) | ((i16 << 6) & 896), 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
            c24064h2 = c24064h3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: m52.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C46320i.m145962e(modifier2, data, c24064h2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m145961d(C24064h c24064h, EgdsStandardLink egdsStandardLink) {
        if (c24064h != null) {
            c24064h.mo70884b(C24082n.f85037a.m70981j(egdsStandardLink.getLinkAction().getUiLinkAction()));
        }
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m145962e(Modifier modifier, EgdsStandardLink egdsStandardLink, C24064h c24064h, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m145960c(modifier, egdsStandardLink, c24064h, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
