package com.expedia.bookings.sharedui;

import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogLevel;
import com.expedia.bookings.utils.BranchConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SharedUITelemetryProvider.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/sharedui/SharedUIEvent;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "name", "", BranchConstants.BRANCH_EVENT_LEVEL, "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;)V", "getName", "()Ljava/lang/String;", "getLevel", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class SharedUIEvent implements SystemEvent {
    public static final int $stable = 0;

    @NotNull
    private final SystemEventLogLevel level;

    @NotNull
    private final String name;

    public SharedUIEvent(@NotNull String name, @NotNull SystemEventLogLevel level) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(level, "level");
        this.name = name;
        this.level = level;
    }

    public static /* synthetic */ SharedUIEvent copy$default(SharedUIEvent sharedUIEvent, String str, SystemEventLogLevel systemEventLogLevel, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sharedUIEvent.name;
        }
        if ((i14 & 2) != 0) {
            systemEventLogLevel = sharedUIEvent.level;
        }
        return sharedUIEvent.copy(str, systemEventLogLevel);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final SystemEventLogLevel getLevel() {
        return this.level;
    }

    @NotNull
    public final SharedUIEvent copy(@NotNull String name, @NotNull SystemEventLogLevel level) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(level, "level");
        return new SharedUIEvent(name, level);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedUIEvent)) {
            return false;
        }
        SharedUIEvent sharedUIEvent = (SharedUIEvent) other;
        return Intrinsics.m123810e(this.name, sharedUIEvent.name) && this.level == sharedUIEvent.level;
    }

    @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
    @NotNull
    public SystemEventLogLevel getLevel() {
        return this.level;
    }

    @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
    @NotNull
    public String getName() {
        return this.name;
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + this.level.hashCode();
    }

    @NotNull
    public String toString() {
        return "SharedUIEvent(name=" + this.name + ", level=" + this.level + ")";
    }
}
