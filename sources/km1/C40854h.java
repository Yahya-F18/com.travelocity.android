package km1;

import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.checkout.common.ModuleErrorEvent;
import jm1.C37256n;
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
@Metadata(m122959d1 = {"\u00000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aS\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"", "moduleName", "type", "Lkm1/a;", "moduleLevel", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "checkoutSessionId", "Ltz2/u;", "telemetryProvider", "Lvj0/d;", "signalProvider", "", "isBigBatchTnlEnabled", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Lkm1/a;Lmd0/xx1;Ljava/lang/String;Ltz2/u;Lvj0/d;Z)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: km1.h */
/* loaded from: classes18.dex */
public final class C40854h {
    /* renamed from: a */
    public static final void m122561a(@NotNull String moduleName, @NotNull String type, @NotNull EnumC40847a moduleLevel, @NotNull xx1 lineOfBusiness, String str, @NotNull InterfaceC74589u telemetryProvider, @NotNull InterfaceC77835d signalProvider, boolean z14) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(moduleLevel, "moduleLevel");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        C37256n.m111425c(C37256n.f143137a, telemetryProvider, new ModuleErrorEvent(moduleName, type, null, str == null ? "" : str, lineOfBusiness, null, C41063f.m123527n(), "null_data", 0, null, z14, Constants.PERMISSION_REQUEST_CALENDAR, null), null, 4, null);
        signalProvider.publish(new C37263p0(moduleName, new FailureSignalPayload(null, C41063f.m123527n(), C40853g.m122560v(moduleLevel), 1, null)));
    }

    /* renamed from: b */
    public static /* synthetic */ void m122562b(String str, String str2, EnumC40847a enumC40847a, xx1 xx1Var, String str3, InterfaceC74589u interfaceC74589u, InterfaceC77835d interfaceC77835d, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = "default";
        }
        m122561a(str, str2, enumC40847a, xx1Var, str3, interfaceC74589u, interfaceC77835d, z14);
    }
}
