package l52;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsPriceLockup;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.cx0;
import org.jetbrains.annotations.NotNull;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p714wr.FarePricing;
import p813zj.FlightsPriceDisplayFragment;
import pz2.InterfaceC61717d;
import qi2.C62451l;
import qi2.EnumC62440a;
import rz2.C66903q;
import tz2.AbstractC74583o;
import u52.C74859i;
import w12.EnumC78671a;

/* compiled from: FarePricing.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lwr/e2;", "data", "Lmd0/cx0;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lwr/e2;Lmd0/cx0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l52.y0 */
/* loaded from: classes19.dex */
public final class C43064y0 {
    /* renamed from: c */
    public static final void m135795c(@NotNull final FarePricing data, @NotNull final cx0 state, Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-32846868);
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
            i16 |= interfaceC3048aMo12172C.mo12268t(state) ? 32 : 16;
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
            if (C3049b.m12463J()) {
                C3049b.m12472S(-32846868, i16, -1, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.flightsFareInformation.fareInformationCard.FarePricing (FarePricing.kt:21)");
            }
            InterfaceC61717d interfaceC61717dResolveExperimentAndLog = ((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M())).resolveExperimentAndLog(EnumC78671a.f322515f3.getId());
            if (data.m254036c().contains(state)) {
                if (interfaceC61717dResolveExperimentAndLog.isControl()) {
                    interfaceC3048aMo12172C.mo12271u(-52966522);
                    EgdsPriceLockup egdsPriceLockup = data.getPriceLockup().getEgdsPriceLockup();
                    EnumC62440a enumC62440a = EnumC62440a.f248804d;
                    Modifier modifierM15206a = C3519q2.m15206a(modifier, "FarePricingPriceLockup");
                    interfaceC3048aMo12172C.mo12271u(1660866740);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(data);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: l52.w0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C43064y0.m135796d(data, (InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C62451l.m194530r(egdsPriceLockup, FocusableKt.m6657c(C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), false, null, 3, null), enumC62440a, null, interfaceC3048aMo12172C, 384, 8);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-52525733);
                    FarePricing.PriceDisplay priceDisplay = data.getPriceDisplay();
                    FlightsPriceDisplayFragment flightsPriceDisplayFragment = priceDisplay != null ? priceDisplay.getFlightsPriceDisplayFragment() : null;
                    if (flightsPriceDisplayFragment != null) {
                        C74859i.m235141r(flightsPriceDisplayFragment, FocusableKt.m6657c(C3519q2.m15206a(modifier, "FarePricingPriceLockup"), false, null, 3, null), interfaceC3048aMo12172C, 0, 0);
                        Unit unit = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l52.x0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C43064y0.m135797e(data, state, modifier2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m135796d(FarePricing farePricing, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, farePricing.getPriceLockup().getEgdsPriceLockup().getAccessibilityPrice());
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m135797e(FarePricing farePricing, cx0 cx0Var, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m135795c(farePricing, cx0Var, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
