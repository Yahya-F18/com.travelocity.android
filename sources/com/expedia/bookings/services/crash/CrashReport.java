package com.expedia.bookings.services.crash;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: CrashReport.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J3\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/services/crash/CrashReport;", "", "eventHeader", "Lcom/expedia/bookings/services/crash/CrashEventHeader;", "context", "Lcom/expedia/bookings/services/crash/CrashContext;", "errorTimestamp", "", "crashError", "Lcom/expedia/bookings/services/crash/CrashError;", "<init>", "(Lcom/expedia/bookings/services/crash/CrashEventHeader;Lcom/expedia/bookings/services/crash/CrashContext;JLcom/expedia/bookings/services/crash/CrashError;)V", "getEventHeader", "()Lcom/expedia/bookings/services/crash/CrashEventHeader;", "getContext", "()Lcom/expedia/bookings/services/crash/CrashContext;", "getErrorTimestamp", "()J", "getCrashError", "()Lcom/expedia/bookings/services/crash/CrashError;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class CrashReport {

    @NotNull
    private final CrashContext context;

    @InterfaceC55851c("crash_error")
    private final CrashError crashError;

    @InterfaceC55851c("error_timestamp")
    private final long errorTimestamp;

    @InterfaceC55851c("event_header")
    @NotNull
    private final CrashEventHeader eventHeader;

    public CrashReport(@NotNull CrashEventHeader eventHeader, @NotNull CrashContext context, long j14, CrashError crashError) {
        Intrinsics.checkNotNullParameter(eventHeader, "eventHeader");
        Intrinsics.checkNotNullParameter(context, "context");
        this.eventHeader = eventHeader;
        this.context = context;
        this.errorTimestamp = j14;
        this.crashError = crashError;
    }

    public static /* synthetic */ CrashReport copy$default(CrashReport crashReport, CrashEventHeader crashEventHeader, CrashContext crashContext, long j14, CrashError crashError, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            crashEventHeader = crashReport.eventHeader;
        }
        if ((i14 & 2) != 0) {
            crashContext = crashReport.context;
        }
        if ((i14 & 4) != 0) {
            j14 = crashReport.errorTimestamp;
        }
        if ((i14 & 8) != 0) {
            crashError = crashReport.crashError;
        }
        CrashError crashError2 = crashError;
        return crashReport.copy(crashEventHeader, crashContext, j14, crashError2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final CrashEventHeader getEventHeader() {
        return this.eventHeader;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final CrashContext getContext() {
        return this.context;
    }

    /* renamed from: component3, reason: from getter */
    public final long getErrorTimestamp() {
        return this.errorTimestamp;
    }

    /* renamed from: component4, reason: from getter */
    public final CrashError getCrashError() {
        return this.crashError;
    }

    @NotNull
    public final CrashReport copy(@NotNull CrashEventHeader eventHeader, @NotNull CrashContext context, long errorTimestamp, CrashError crashError) {
        Intrinsics.checkNotNullParameter(eventHeader, "eventHeader");
        Intrinsics.checkNotNullParameter(context, "context");
        return new CrashReport(eventHeader, context, errorTimestamp, crashError);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CrashReport)) {
            return false;
        }
        CrashReport crashReport = (CrashReport) other;
        return Intrinsics.m123810e(this.eventHeader, crashReport.eventHeader) && Intrinsics.m123810e(this.context, crashReport.context) && this.errorTimestamp == crashReport.errorTimestamp && Intrinsics.m123810e(this.crashError, crashReport.crashError);
    }

    @NotNull
    public final CrashContext getContext() {
        return this.context;
    }

    public final CrashError getCrashError() {
        return this.crashError;
    }

    public final long getErrorTimestamp() {
        return this.errorTimestamp;
    }

    @NotNull
    public final CrashEventHeader getEventHeader() {
        return this.eventHeader;
    }

    public int hashCode() {
        int iHashCode = ((((this.eventHeader.hashCode() * 31) + this.context.hashCode()) * 31) + Long.hashCode(this.errorTimestamp)) * 31;
        CrashError crashError = this.crashError;
        return iHashCode + (crashError == null ? 0 : crashError.hashCode());
    }

    @NotNull
    public String toString() {
        return "CrashReport(eventHeader=" + this.eventHeader + ", context=" + this.context + ", errorTimestamp=" + this.errorTimestamp + ", crashError=" + this.crashError + ")";
    }
}
