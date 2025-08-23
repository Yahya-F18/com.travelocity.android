package j22;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import rz2.C66903q;
import tz2.InterfaceC74589u;
import yz2.EnumC86408b;
import yz2.SystemEvent;

/* compiled from: FlightDelayBenefitsEvent.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aA\u0010\b\u001a\u00020\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0001¢\u0006\u0004\b\b\u0010\t\u001a#\u0010\n\u001a\u00020\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001aG\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a+\u0010\u0010\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a+\u0010\u0012\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"", "flightRegistrationId", "orderId", "", GrowthMobileProviderImpl.MESSAGE, "", "throwable", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Throwable;Landroidx/compose/runtime/a;II)V", "e", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Ltz2/u;", "logger", "g", "(Ltz2/u;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Throwable;)V", "i", "(Ltz2/u;Ljava/lang/String;Ljava/lang/String;)V", "h", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: j22.r */
/* loaded from: classes19.dex */
public final class C36048r {
    /* renamed from: c */
    public static final void m107845c(final String str, final String str2, List<String> list, Throwable th4, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-191522877);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(list) ? 256 : 128;
        }
        int i18 = i15 & 8;
        if (i18 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(th4) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                list = null;
            }
            if (i18 != 0) {
                th4 = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-191522877, i16, -1, "com.eg.shareduicomponents.fdb.logFDBErrorEvent (FlightDelayBenefitsEvent.kt:14)");
            }
            ((InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T())).log(new SystemEvent("FLIGHT_DELAY_BENEFITS_QUERY_ERROR_GENERIC", EnumC86408b.f356602g), new FlightDelayBenefitsModuleEvent(str, str2, "FLIGHT_DELAY_BENEFITS_QUERY_ERROR_GENERIC", list), "FlightDelayBenefitsEvent", th4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final List<String> list2 = list;
        final Throwable th5 = th4;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: j22.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36048r.m107846d(str, str2, list2, th5, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m107846d(String str, String str2, List list, Throwable th4, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m107845c(str, str2, list, th4, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final void m107847e(final String str, final String str2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2143233042);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2143233042, i15, -1, "com.eg.shareduicomponents.fdb.logFDBSuccessEvent (FlightDelayBenefitsEvent.kt:32)");
            }
            InterfaceC74589u.a.m234665b((InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T()), new SystemEvent("FLIGHT_DELAY_BENEFITS_QUERY_SUCCESS", EnumC86408b.f356600e), new FlightDelayBenefitsModuleEvent(str, str2, "FLIGHT_DELAY_BENEFITS_QUERY_SUCCESS", C41062e.m123518e("Data received for flight delay benefits widget")), "FlightDelayBenefitsEvent", null, 8, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: j22.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36048r.m107848f(str, str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m107848f(String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m107847e(str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m107849g(@NotNull InterfaceC74589u logger, String str, String str2, List<String> list, Throwable th4) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        logger.log(new SystemEvent("REDEEM_ONE_KEY_CASH_MUTATION_ERROR", EnumC86408b.f356602g), new FlightDelayBenefitsModuleEvent(str, str2, "REDEEM_ONE_KEY_CASH_MUTATION_ERROR", list), "FlightDelayBenefitsEvent", th4);
    }

    /* renamed from: h */
    public static final void m107850h(@NotNull InterfaceC74589u logger, String str, String str2) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        InterfaceC74589u.a.m234665b(logger, new SystemEvent("REDEEM_ONE_KEY_CASH_MUTATION_FAILURE", EnumC86408b.f356602g), new FlightDelayBenefitsModuleEvent(str, str2, "REDEEM_ONE_KEY_CASH_MUTATION_FAILURE", C41062e.m123518e("Mutation returned success as false")), "FlightDelayBenefitsEvent", null, 8, null);
    }

    /* renamed from: i */
    public static final void m107851i(@NotNull InterfaceC74589u logger, String str, String str2) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        InterfaceC74589u.a.m234665b(logger, new SystemEvent("REDEEM_ONE_KEY_CASH_MUTATION_SUCCESS", EnumC86408b.f356600e), new FlightDelayBenefitsModuleEvent(str, str2, "REDEEM_ONE_KEY_CASH_MUTATION_SUCCESS", C41062e.m123518e("Data received for one key cash redemption")), "FlightDelayBenefitsEvent", null, 8, null);
    }
}
