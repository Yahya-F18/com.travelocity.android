package com.expedia.bookings.itin.common.tripassist;

import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogLevel;
import com.expedia.bookings.utils.BranchConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripAssistanceContentSeenRepo.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/itin/common/tripassist/TripAssistanceConsentRequestedEvent;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "<init>", "()V", BranchConstants.BRANCH_EVENT_LEVEL, "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "getLevel", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
final class TripAssistanceConsentRequestedEvent implements SystemEvent {

    @NotNull
    public static final TripAssistanceConsentRequestedEvent INSTANCE = new TripAssistanceConsentRequestedEvent();

    @NotNull
    private static final SystemEventLogLevel level = SystemEventLogLevel.INFO;

    private TripAssistanceConsentRequestedEvent() {
    }

    @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
    @NotNull
    public SystemEventLogLevel getLevel() {
        return level;
    }

    @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
    @NotNull
    public String getName() {
        return SystemEvent.DefaultImpls.getName(this);
    }
}
