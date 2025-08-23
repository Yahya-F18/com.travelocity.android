package com.expedia.bookings.deeplink;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeepLinkLoggerImpl.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J_\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\t2\b\u0010\r\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0002\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u000fH\u0002J&\u0010\u0017\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/DeepLinkLoggerImpl;", "Lcom/expedia/bookings/deeplink/DeepLinkLogger;", "systemEventLogger", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "<init>", "(Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "logDeepLink", "", "deeplinkDestinationName", "", "deeplinkUrl", "deeplinkPath", "deeplinkHost", "deeplinkRedirectedUrl", "deeplinkRedirectionDuration", "", "timedOut", "", "deeplinkInterceptor", "deferredDeeplink", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DZLjava/lang/Boolean;Ljava/lang/String;)V", "formatTimeDuration", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "logDeepLinkFailure", "deeplinkBundle", "errorMessage", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class DeepLinkLoggerImpl implements DeepLinkLogger {

    @NotNull
    private final SystemEventLogger systemEventLogger;

    public DeepLinkLoggerImpl(@NotNull SystemEventLogger systemEventLogger) {
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        this.systemEventLogger = systemEventLogger;
    }

    private final String formatTimeDuration(double duration) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
        String str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(duration)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // com.expedia.bookings.deeplink.DeepLinkLogger
    public void logDeepLink(@NotNull String deeplinkDestinationName, @NotNull String deeplinkUrl, String deeplinkPath, String deeplinkHost, String deeplinkRedirectedUrl, double deeplinkRedirectionDuration, boolean timedOut, Boolean deeplinkInterceptor, String deferredDeeplink) {
        String string;
        Intrinsics.checkNotNullParameter(deeplinkDestinationName, "deeplinkDestinationName");
        Intrinsics.checkNotNullParameter(deeplinkUrl, "deeplinkUrl");
        SystemEventLogger systemEventLogger = this.systemEventLogger;
        DeepLinkProcessedEvent deepLinkProcessedEvent = new DeepLinkProcessedEvent();
        Pair pairM122991a = TuplesKt.m122991a("deeplinkDestinationName", deeplinkDestinationName);
        Pair pairM122991a2 = TuplesKt.m122991a("deeplinkUrl", deeplinkUrl);
        if (deeplinkPath == null) {
            deeplinkPath = DevicePublicKeyStringDef.NONE;
        }
        Pair pairM122991a3 = TuplesKt.m122991a("deeplinkPath", deeplinkPath);
        if (deeplinkHost == null) {
            deeplinkHost = DevicePublicKeyStringDef.NONE;
        }
        Pair pairM122991a4 = TuplesKt.m122991a("deeplinkHost", deeplinkHost);
        if (deeplinkRedirectedUrl == null) {
            deeplinkRedirectedUrl = DevicePublicKeyStringDef.NONE;
        }
        Pair pairM122991a5 = TuplesKt.m122991a("deeplinkRedirectedUrl", deeplinkRedirectedUrl);
        Pair pairM122991a6 = TuplesKt.m122991a("deeplinkRedirectionDuration", formatTimeDuration(deeplinkRedirectionDuration));
        Pair pairM122991a7 = TuplesKt.m122991a("timedOut", String.valueOf(timedOut));
        if (deeplinkInterceptor == null || (string = deeplinkInterceptor.toString()) == null) {
            string = "";
        }
        Pair pairM122991a8 = TuplesKt.m122991a("deeplinkInterceptor", string);
        if (deferredDeeplink == null) {
            deferredDeeplink = "";
        }
        SystemEventLogger.DefaultImpls.log$default(systemEventLogger, deepLinkProcessedEvent, C41077t.m123594n(pairM122991a, pairM122991a2, pairM122991a3, pairM122991a4, pairM122991a5, pairM122991a6, pairM122991a7, pairM122991a8, TuplesKt.m122991a("deferredDeepLink", deferredDeeplink)), null, 4, null);
    }

    @Override // com.expedia.bookings.deeplink.DeepLinkLogger
    public void logDeepLinkFailure(String deeplinkUrl, String deeplinkBundle, String errorMessage) {
        SystemEventLogger systemEventLogger = this.systemEventLogger;
        DeepLinkFailureEvent deepLinkFailureEvent = new DeepLinkFailureEvent();
        if (deeplinkUrl == null) {
            deeplinkUrl = DevicePublicKeyStringDef.NONE;
        }
        Pair pairM122991a = TuplesKt.m122991a("deeplinkUrl", deeplinkUrl);
        if (deeplinkBundle == null) {
            deeplinkBundle = DevicePublicKeyStringDef.NONE;
        }
        Pair pairM122991a2 = TuplesKt.m122991a("deeplinkBundle", deeplinkBundle);
        if (errorMessage == null) {
            errorMessage = DevicePublicKeyStringDef.NONE;
        }
        SystemEventLogger.DefaultImpls.log$default(systemEventLogger, deepLinkFailureEvent, C41077t.m123594n(pairM122991a, pairM122991a2, TuplesKt.m122991a("errorMessage", errorMessage)), null, 4, null);
    }
}
