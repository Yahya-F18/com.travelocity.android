package qo1;

import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.checkout.common.ModuleErrorEvent;
import com.p063eg.shareduicomponents.checkout.common.ModuleUpdateFailureEvent;
import com.p063eg.shareduicomponents.checkout.common.RequiredDataMissingInQueryException;
import java.util.List;
import jm1.C37256n;
import jm1.C37263p0;
import jm1.C37281v0;
import jm1.EnumC37233h0;
import jm1.EnumC37258n1;
import jm1.FailureSignalPayload;
import jm1.UpdateSignalPayload;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74589u;
import uz2.EGError;
import vj0.InterfaceC77835d;

/* compiled from: PaymentSavedCardExceptionHandler.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\u001aY\u0010\u000f\u001a\u00020\u000e2\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001aE\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\n\u001a\u00020\t2\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u00012\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "", "checkoutSessionID", "Ltz2/u;", "telemetryProvider", "Lvj0/d;", "signalProvider", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "type", "moduleName", "bookingIdentifier", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Exception;Ljava/lang/String;Ltz2/u;Lvj0/d;Lmd0/xx1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ltz2/u;Ljava/lang/String;Lmd0/xx1;Ljava/lang/Exception;Lvj0/d;Ljava/lang/String;)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qo1.z0 */
/* loaded from: classes18.dex */
public final class C62774z0 {
    /* renamed from: a */
    public static final void m195545a(@NotNull Exception exception, String str, @NotNull InterfaceC74589u telemetryProvider, @NotNull InterfaceC77835d signalProvider, @NotNull xx1 lineOfBusiness, @NotNull String type, @NotNull String moduleName, @NotNull String bookingIdentifier) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(bookingIdentifier, "bookingIdentifier");
        if (exception instanceof RequiredDataMissingInQueryException) {
            m195547c(telemetryProvider, str, lineOfBusiness, exception, signalProvider, moduleName);
            return;
        }
        C37256n c37256n = C37256n.f143137a;
        String str2 = str == null ? "" : str;
        List listM123527n = C41063f.m123527n();
        String message = exception.getMessage();
        if (message == null) {
            message = "unknown_error";
        }
        c37256n.m111427b(telemetryProvider, new ModuleUpdateFailureEvent(moduleName, type, null, str2, lineOfBusiness, listM123527n, message, null, 132, null), exception);
        EnumC37258n1 enumC37258n1 = EnumC37258n1.f143140e;
        String message2 = exception.getMessage();
        signalProvider.publish(new C37281v0(moduleName, new UpdateSignalPayload(null, enumC37258n1, message2 == null ? "" : message2, exception, null, bookingIdentifier, 17, null)));
    }

    /* renamed from: b */
    public static /* synthetic */ void m195546b(Exception exc, String str, InterfaceC74589u interfaceC74589u, InterfaceC77835d interfaceC77835d, xx1 xx1Var, String str2, String str3, String str4, int i14, Object obj) {
        if ((i14 & 16) != 0) {
            xx1Var = xx1.f206408l;
        }
        xx1 xx1Var2 = xx1Var;
        if ((i14 & 32) != 0) {
            str2 = "PAYMENT_TYPE_SAVED_CARD";
        }
        m195545a(exc, str, interfaceC74589u, interfaceC77835d, xx1Var2, str2, str3, str4);
    }

    /* renamed from: c */
    public static final void m195547c(InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, Exception exc, InterfaceC77835d interfaceC77835d, String str2) {
        C37256n c37256n = C37256n.f143137a;
        String str3 = str == null ? "" : str;
        List listM123527n = C41063f.m123527n();
        String message = exc.getMessage();
        if (message == null) {
            message = "unknown_error";
        }
        c37256n.m111427b(interfaceC74589u, new ModuleErrorEvent(str2, "saved_cards", null, str3, xx1Var, null, listM123527n, message, 0, null, false, 1828, null), exc);
        EnumC37233h0 enumC37233h0 = EnumC37233h0.f143099e;
        String message2 = exc.getMessage();
        interfaceC77835d.publish(new C37263p0(str2, new FailureSignalPayload(exc, C41062e.m123518e(new EGError(message2 != null ? message2 : "", C41063f.m123527n(), C41077t.m123590j())), enumC37233h0)));
    }
}
