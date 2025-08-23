package com.expedia.bookings.data.flights;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RichContentRequestInfo.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/RichContentRequestInfo;", "", "<init>", "()V", "tpid", "", "getTpid", "()Ljava/lang/String;", "setTpid", "(Ljava/lang/String;)V", "eapid", "getEapid", "setEapid", "tuid", "", "getTuid", "()J", "setTuid", "(J)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class RichContentRequestInfo {

    @NotNull
    private String tpid = "";

    @NotNull
    private String eapid = "";
    private long tuid = -1;

    @NotNull
    public final String getEapid() {
        return this.eapid;
    }

    @NotNull
    public final String getTpid() {
        return this.tpid;
    }

    public final long getTuid() {
        return this.tuid;
    }

    public final void setEapid(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.eapid = str;
    }

    public final void setTpid(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tpid = str;
    }

    public final void setTuid(long j14) {
        this.tuid = j14;
    }
}
