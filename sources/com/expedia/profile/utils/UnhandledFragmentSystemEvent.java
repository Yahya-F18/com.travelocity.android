package com.expedia.profile.utils;

import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogLevel;
import com.expedia.bookings.utils.BranchConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UnhandledFragmentSystemEvent.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/profile/utils/UnhandledFragmentSystemEvent;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "pageName", "", "<init>", "(Ljava/lang/String;)V", "getPageName", "()Ljava/lang/String;", BranchConstants.BRANCH_EVENT_LEVEL, "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "getLevel", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class UnhandledFragmentSystemEvent implements SystemEvent {
    public static final int $stable = 0;

    @NotNull
    private final SystemEventLogLevel level;

    @NotNull
    private final String pageName;

    public UnhandledFragmentSystemEvent(@NotNull String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.pageName = pageName;
        this.level = SystemEventLogLevel.ERROR;
    }

    public static /* synthetic */ UnhandledFragmentSystemEvent copy$default(UnhandledFragmentSystemEvent unhandledFragmentSystemEvent, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = unhandledFragmentSystemEvent.pageName;
        }
        return unhandledFragmentSystemEvent.copy(str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getPageName() {
        return this.pageName;
    }

    @NotNull
    public final UnhandledFragmentSystemEvent copy(@NotNull String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        return new UnhandledFragmentSystemEvent(pageName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof UnhandledFragmentSystemEvent) && Intrinsics.m123810e(this.pageName, ((UnhandledFragmentSystemEvent) other).pageName);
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

    @NotNull
    public final String getPageName() {
        return this.pageName;
    }

    public int hashCode() {
        return this.pageName.hashCode();
    }

    @NotNull
    public String toString() {
        return "UnhandledFragmentSystemEvent(pageName=" + this.pageName + ")";
    }
}
