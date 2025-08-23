package g92;

import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import f92.C26619d;
import f92.ModuleErrorEvent;
import jm1.C37263p0;
import jm1.FailureSignalPayload;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74589u;
import vj0.InterfaceC77835d;

/* compiled from: ModuleNullDataMonitoring.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aK\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"", "moduleName", "type", "Lg92/a;", "moduleLevel", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "checkoutSessionId", "Ltz2/u;", "telemetryProvider", "Lvj0/d;", "signalProvider", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Lg92/a;Lmd0/xx1;Ljava/lang/String;Ltz2/u;Lvj0/d;)V", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: g92.h */
/* loaded from: classes19.dex */
public final class C29157h {
    /* renamed from: a */
    public static final void m86812a(@NotNull String moduleName, @NotNull String type, @NotNull EnumC29150a moduleLevel, @NotNull xx1 lineOfBusiness, String str, @NotNull InterfaceC74589u telemetryProvider, @NotNull InterfaceC77835d signalProvider) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(moduleLevel, "moduleLevel");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        C26619d.m78978c(C26619d.f97075a, telemetryProvider, new ModuleErrorEvent(moduleName, type, null, str == null ? "" : str, lineOfBusiness, null, C41063f.m123527n(), "null_data", 0, null, Constants.PERMISSION_REQUEST_CALENDAR, null), null, 4, null);
        signalProvider.publish(new C37263p0(moduleName, new FailureSignalPayload(null, C41063f.m123527n(), C29156g.m86811v(moduleLevel), 1, null)));
    }

    /* renamed from: b */
    public static /* synthetic */ void m86813b(String str, String str2, EnumC29150a enumC29150a, xx1 xx1Var, String str3, InterfaceC74589u interfaceC74589u, InterfaceC77835d interfaceC77835d, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = "default";
        }
        m86812a(str, str2, enumC29150a, xx1Var, str3, interfaceC74589u, interfaceC77835d);
    }
}
