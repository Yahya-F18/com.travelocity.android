package com.expedia.p125lx.common;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXSearchCardParams.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/lx/common/LXSearchCardParams;", "", "gaiaId", "", "location", "start", "", "end", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJ)V", "getGaiaId", "()Ljava/lang/String;", "getLocation", "getStart", "()J", "getEnd", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class LXSearchCardParams {
    public static final int $stable = 0;
    private final long end;

    @NotNull
    private final String gaiaId;

    @NotNull
    private final String location;
    private final long start;

    public LXSearchCardParams(@NotNull String gaiaId, @NotNull String location, long j14, long j15) {
        Intrinsics.checkNotNullParameter(gaiaId, "gaiaId");
        Intrinsics.checkNotNullParameter(location, "location");
        this.gaiaId = gaiaId;
        this.location = location;
        this.start = j14;
        this.end = j15;
    }

    public static /* synthetic */ LXSearchCardParams copy$default(LXSearchCardParams lXSearchCardParams, String str, String str2, long j14, long j15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = lXSearchCardParams.gaiaId;
        }
        if ((i14 & 2) != 0) {
            str2 = lXSearchCardParams.location;
        }
        if ((i14 & 4) != 0) {
            j14 = lXSearchCardParams.start;
        }
        if ((i14 & 8) != 0) {
            j15 = lXSearchCardParams.end;
        }
        long j16 = j15;
        return lXSearchCardParams.copy(str, str2, j14, j16);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getGaiaId() {
        return this.gaiaId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    /* renamed from: component3, reason: from getter */
    public final long getStart() {
        return this.start;
    }

    /* renamed from: component4, reason: from getter */
    public final long getEnd() {
        return this.end;
    }

    @NotNull
    public final LXSearchCardParams copy(@NotNull String gaiaId, @NotNull String location, long start, long end) {
        Intrinsics.checkNotNullParameter(gaiaId, "gaiaId");
        Intrinsics.checkNotNullParameter(location, "location");
        return new LXSearchCardParams(gaiaId, location, start, end);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LXSearchCardParams)) {
            return false;
        }
        LXSearchCardParams lXSearchCardParams = (LXSearchCardParams) other;
        return Intrinsics.m123810e(this.gaiaId, lXSearchCardParams.gaiaId) && Intrinsics.m123810e(this.location, lXSearchCardParams.location) && this.start == lXSearchCardParams.start && this.end == lXSearchCardParams.end;
    }

    public final long getEnd() {
        return this.end;
    }

    @NotNull
    public final String getGaiaId() {
        return this.gaiaId;
    }

    @NotNull
    public final String getLocation() {
        return this.location;
    }

    public final long getStart() {
        return this.start;
    }

    public int hashCode() {
        return (((((this.gaiaId.hashCode() * 31) + this.location.hashCode()) * 31) + Long.hashCode(this.start)) * 31) + Long.hashCode(this.end);
    }

    @NotNull
    public String toString() {
        return "LXSearchCardParams(gaiaId=" + this.gaiaId + ", location=" + this.location + ", start=" + this.start + ", end=" + this.end + ")";
    }
}
