package com.expedia.bookings.crash;

import com.expedia.analytics.tracking.uisPrime.UUIDProvider;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.services.crash.CrashContext;
import com.expedia.bookings.services.crash.CrashError;
import com.expedia.bookings.services.crash.CrashEventHeader;
import com.expedia.bookings.services.crash.CrashReport;
import com.expedia.bookings.utils.DateTimeSource;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CrashReportGenerator.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/crash/CrashReportGenerator;", "", "uuidProvider", "Lcom/expedia/analytics/tracking/uisPrime/UUIDProvider;", "buildConfigProvider", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "dateTimeSource", "Lcom/expedia/bookings/utils/DateTimeSource;", "deviceUserAgentIdProvider", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "<init>", "(Lcom/expedia/analytics/tracking/uisPrime/UUIDProvider;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Lcom/expedia/bookings/utils/DateTimeSource;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;)V", "generateReport", "Lcom/expedia/bookings/services/crash/CrashReport;", "exception", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CrashReportGenerator {
    public static final int $stable = 8;

    @NotNull
    private final BuildConfigProvider buildConfigProvider;

    @NotNull
    private final DateTimeSource dateTimeSource;

    @NotNull
    private final DeviceUserAgentIdProvider deviceUserAgentIdProvider;

    @NotNull
    private final UUIDProvider uuidProvider;

    public CrashReportGenerator(@NotNull UUIDProvider uuidProvider, @NotNull BuildConfigProvider buildConfigProvider, @NotNull DateTimeSource dateTimeSource, @NotNull DeviceUserAgentIdProvider deviceUserAgentIdProvider) {
        Intrinsics.checkNotNullParameter(uuidProvider, "uuidProvider");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        Intrinsics.checkNotNullParameter(deviceUserAgentIdProvider, "deviceUserAgentIdProvider");
        this.uuidProvider = uuidProvider;
        this.buildConfigProvider = buildConfigProvider;
        this.dateTimeSource = dateTimeSource;
        this.deviceUserAgentIdProvider = deviceUserAgentIdProvider;
    }

    @NotNull
    public final CrashReport generateReport(@NotNull Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        CrashEventHeader crashEventHeader = new CrashEventHeader(this.uuidProvider.getUUID(), "crash_event", this.dateTimeSource.now().getMillis());
        String duaid = this.deviceUserAgentIdProvider.getDuaid();
        Locale locale = Locale.ROOT;
        String lowerCase = duaid.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String flavor = this.buildConfigProvider.getFlavor();
        String versionName = this.buildConfigProvider.getVersionName();
        String lowerCase2 = "Android".toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        CrashContext crashContext = new CrashContext(lowerCase, flavor, versionName, lowerCase2);
        long millis = this.dateTimeSource.now().getMillis();
        String message = exception.getMessage();
        if (message == null) {
            message = "";
        }
        return new CrashReport(crashEventHeader, crashContext, millis, new CrashError(message));
    }
}
