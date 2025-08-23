package com.expedia.util.migration;

import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogLevel;
import com.expedia.bookings.utils.BranchConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VrboHomeAwayBrandMigrationEvent.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/util/migration/VrboHomeAwayBrandMigrationEvent;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", BranchConstants.BRANCH_EVENT_LEVEL, "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "<init>", "(Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;)V", "getLevel", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class VrboHomeAwayBrandMigrationEvent implements SystemEvent {
    public static final int $stable = 0;

    @NotNull
    private final SystemEventLogLevel level;

    /* JADX WARN: Multi-variable type inference failed */
    public VrboHomeAwayBrandMigrationEvent() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ VrboHomeAwayBrandMigrationEvent copy$default(VrboHomeAwayBrandMigrationEvent vrboHomeAwayBrandMigrationEvent, SystemEventLogLevel systemEventLogLevel, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            systemEventLogLevel = vrboHomeAwayBrandMigrationEvent.level;
        }
        return vrboHomeAwayBrandMigrationEvent.copy(systemEventLogLevel);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final SystemEventLogLevel getLevel() {
        return this.level;
    }

    @NotNull
    public final VrboHomeAwayBrandMigrationEvent copy(@NotNull SystemEventLogLevel level) {
        Intrinsics.checkNotNullParameter(level, "level");
        return new VrboHomeAwayBrandMigrationEvent(level);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof VrboHomeAwayBrandMigrationEvent) && this.level == ((VrboHomeAwayBrandMigrationEvent) other).level;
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

    public int hashCode() {
        return this.level.hashCode();
    }

    @NotNull
    public String toString() {
        return "VrboHomeAwayBrandMigrationEvent(level=" + this.level + ")";
    }

    public VrboHomeAwayBrandMigrationEvent(@NotNull SystemEventLogLevel level) {
        Intrinsics.checkNotNullParameter(level, "level");
        this.level = level;
    }

    public /* synthetic */ VrboHomeAwayBrandMigrationEvent(SystemEventLogLevel systemEventLogLevel, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? SystemEventLogLevel.INFO : systemEventLogLevel);
    }
}
