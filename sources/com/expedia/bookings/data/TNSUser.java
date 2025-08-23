package com.expedia.bookings.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TNSRegisterUserDeviceRequestBody.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J5\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/data/TNSUser;", "", "siteid", "", "tuid", "expUserID", "guid", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSiteid", "()Ljava/lang/String;", "getTuid", "getExpUserID", "getGuid", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TNSUser {
    private final String expUserID;

    @NotNull
    private final String guid;

    @NotNull
    private final String siteid;
    private final String tuid;

    public TNSUser(@NotNull String siteid, String str, String str2, @NotNull String guid) {
        Intrinsics.checkNotNullParameter(siteid, "siteid");
        Intrinsics.checkNotNullParameter(guid, "guid");
        this.siteid = siteid;
        this.tuid = str;
        this.expUserID = str2;
        this.guid = guid;
    }

    public static /* synthetic */ TNSUser copy$default(TNSUser tNSUser, String str, String str2, String str3, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = tNSUser.siteid;
        }
        if ((i14 & 2) != 0) {
            str2 = tNSUser.tuid;
        }
        if ((i14 & 4) != 0) {
            str3 = tNSUser.expUserID;
        }
        if ((i14 & 8) != 0) {
            str4 = tNSUser.guid;
        }
        return tNSUser.copy(str, str2, str3, str4);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getSiteid() {
        return this.siteid;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTuid() {
        return this.tuid;
    }

    /* renamed from: component3, reason: from getter */
    public final String getExpUserID() {
        return this.expUserID;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getGuid() {
        return this.guid;
    }

    @NotNull
    public final TNSUser copy(@NotNull String siteid, String tuid, String expUserID, @NotNull String guid) {
        Intrinsics.checkNotNullParameter(siteid, "siteid");
        Intrinsics.checkNotNullParameter(guid, "guid");
        return new TNSUser(siteid, tuid, expUserID, guid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TNSUser)) {
            return false;
        }
        TNSUser tNSUser = (TNSUser) other;
        return Intrinsics.m123810e(this.siteid, tNSUser.siteid) && Intrinsics.m123810e(this.tuid, tNSUser.tuid) && Intrinsics.m123810e(this.expUserID, tNSUser.expUserID) && Intrinsics.m123810e(this.guid, tNSUser.guid);
    }

    public final String getExpUserID() {
        return this.expUserID;
    }

    @NotNull
    public final String getGuid() {
        return this.guid;
    }

    @NotNull
    public final String getSiteid() {
        return this.siteid;
    }

    public final String getTuid() {
        return this.tuid;
    }

    public int hashCode() {
        int iHashCode = this.siteid.hashCode() * 31;
        String str = this.tuid;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.expUserID;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.guid.hashCode();
    }

    @NotNull
    public String toString() {
        return "TNSUser(siteid=" + this.siteid + ", tuid=" + this.tuid + ", expUserID=" + this.expUserID + ", guid=" + this.guid + ")";
    }
}
