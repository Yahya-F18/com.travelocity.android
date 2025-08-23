package com.expedia.analytics.platformentry;

import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogLevel;
import com.expedia.bookings.utils.BranchConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PlatformEntrySystemEvent.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m122960d2 = {"Lcom/expedia/analytics/platformentry/PlatformEntrySystemEvent;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", BranchConstants.BRANCH_EVENT_LEVEL, "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "<init>", "(Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;)V", "getLevel", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "Companion", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class PlatformEntrySystemEvent implements SystemEvent {

    @NotNull
    public static final String DATA_INCOMING_URL = "incomingUrl";

    @NotNull
    public static final String DATA_PEV = "Platform Entry Deeplink Data";

    @NotNull
    public static final String DATA_RECEIVED = "PEV data received";

    @NotNull
    public static final String DATA_TARGET_URL = "targetUrl";

    @NotNull
    public static final String STEP_API_CALL_FAILED = "API call failed";

    @NotNull
    public static final String STEP_IN_USER_JOURNEY = "Step in user journey";

    @NotNull
    public static final String STEP_MANUAL_APP_OPEN = "Manual app open";

    @NotNull
    public static final String STEP_SETTING_INCOMING_URL = "setting incomingUrl";

    @NotNull
    public static final String STEP_SETTING_TARGET_URL = "setting targetUrl";

    @NotNull
    private final SystemEventLogLevel level;

    /* JADX WARN: Multi-variable type inference failed */
    public PlatformEntrySystemEvent() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
    @NotNull
    public SystemEventLogLevel getLevel() {
        return this.level;
    }

    @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
    @NotNull
    public String getName() {
        return SystemEvent.DefaultImpls.getName(this);
    }

    public PlatformEntrySystemEvent(@NotNull SystemEventLogLevel level) {
        Intrinsics.checkNotNullParameter(level, "level");
        this.level = level;
    }

    public /* synthetic */ PlatformEntrySystemEvent(SystemEventLogLevel systemEventLogLevel, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? SystemEventLogLevel.DEBUG : systemEventLogLevel);
    }
}
