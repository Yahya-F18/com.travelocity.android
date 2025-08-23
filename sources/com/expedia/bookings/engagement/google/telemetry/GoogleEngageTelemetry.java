package com.expedia.bookings.engagement.google.telemetry;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GoogleEngageTelemetry.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J:\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011J:\u0010\u0012\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/engagement/google/telemetry/GoogleEngageTelemetry;", "", "systemEventLogger", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "logEvent", "", "componentName", "", ProductTemplateFailureEventKeys.EVENT_TYPE, "Lcom/expedia/bookings/engagement/google/telemetry/GoogleEngageEventType;", "extraDetails", "", "error", "", "logFeatureFlaggedEvent", "Companion", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class GoogleEngageTelemetry {

    @Deprecated
    @NotNull
    public static final String COMPONENT_NAME = "component_name";

    @Deprecated
    @NotNull
    public static final String EVENT_TYPE = "event_type";

    @NotNull
    private final SystemEventLogger systemEventLogger;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: GoogleEngageTelemetry.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/engagement/google/telemetry/GoogleEngageTelemetry$Companion;", "", "<init>", "()V", "COMPONENT_NAME", "", "EVENT_TYPE", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public GoogleEngageTelemetry(@NotNull SystemEventLogger systemEventLogger, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.systemEventLogger = systemEventLogger;
        this.tnLEvaluator = tnLEvaluator;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void logEvent$default(GoogleEngageTelemetry googleEngageTelemetry, String str, GoogleEngageEventType googleEngageEventType, Map map, Throwable th4, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            map = null;
        }
        if ((i14 & 8) != 0) {
            th4 = null;
        }
        googleEngageTelemetry.logEvent(str, googleEngageEventType, map, th4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void logFeatureFlaggedEvent$default(GoogleEngageTelemetry googleEngageTelemetry, String str, GoogleEngageEventType googleEngageEventType, Map map, Throwable th4, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            map = null;
        }
        if ((i14 & 8) != 0) {
            th4 = null;
        }
        googleEngageTelemetry.logFeatureFlaggedEvent(str, googleEngageEventType, map, th4);
    }

    public final void logEvent(@NotNull String componentName, @NotNull GoogleEngageEventType eventType, Map<String, String> extraDetails, Throwable error) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Map<String, String> mapM123595o = C41077t.m123595o(TuplesKt.m122991a(COMPONENT_NAME, componentName), TuplesKt.m122991a(EVENT_TYPE, eventType.name()));
        if (extraDetails != null) {
            mapM123595o.putAll(extraDetails);
        }
        this.systemEventLogger.log(new GoogleEngageEvent(eventType.getSystemEventLogLevel()), mapM123595o, error);
    }

    public final void logFeatureFlaggedEvent(@NotNull String componentName, @NotNull GoogleEngageEventType eventType, Map<String, String> extraDetails, Throwable error) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (TnLEvaluator.DefaultImpls.isVariantTwo$default(this.tnLEvaluator, TnLMVTValue.ENGAGE_SDK_GOOGLE_PLAY_STORE_COLLECTIONS, false, 2, null)) {
            logEvent(componentName, eventType, extraDetails, error);
        }
    }
}
