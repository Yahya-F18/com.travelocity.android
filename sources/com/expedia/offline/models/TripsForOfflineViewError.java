package com.expedia.offline.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsForOfflineView.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/offline/models/TripsForOfflineViewError;", "", "error", "", "maxRetryCount", "", "<init>", "(Ljava/lang/String;I)V", "getError", "()Ljava/lang/String;", "getMaxRetryCount", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class TripsForOfflineViewError {
    public static final int $stable = 0;

    @NotNull
    private final String error;
    private final int maxRetryCount;

    public TripsForOfflineViewError(@NotNull String error, int i14) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.error = error;
        this.maxRetryCount = i14;
    }

    public static /* synthetic */ TripsForOfflineViewError copy$default(TripsForOfflineViewError tripsForOfflineViewError, String str, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = tripsForOfflineViewError.error;
        }
        if ((i15 & 2) != 0) {
            i14 = tripsForOfflineViewError.maxRetryCount;
        }
        return tripsForOfflineViewError.copy(str, i14);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* renamed from: component2, reason: from getter */
    public final int getMaxRetryCount() {
        return this.maxRetryCount;
    }

    @NotNull
    public final TripsForOfflineViewError copy(@NotNull String error, int maxRetryCount) {
        Intrinsics.checkNotNullParameter(error, "error");
        return new TripsForOfflineViewError(error, maxRetryCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsForOfflineViewError)) {
            return false;
        }
        TripsForOfflineViewError tripsForOfflineViewError = (TripsForOfflineViewError) other;
        return Intrinsics.m123810e(this.error, tripsForOfflineViewError.error) && this.maxRetryCount == tripsForOfflineViewError.maxRetryCount;
    }

    @NotNull
    public final String getError() {
        return this.error;
    }

    public final int getMaxRetryCount() {
        return this.maxRetryCount;
    }

    public int hashCode() {
        return (this.error.hashCode() * 31) + Integer.hashCode(this.maxRetryCount);
    }

    @NotNull
    public String toString() {
        return "TripsForOfflineViewError(error=" + this.error + ", maxRetryCount=" + this.maxRetryCount + ")";
    }
}
