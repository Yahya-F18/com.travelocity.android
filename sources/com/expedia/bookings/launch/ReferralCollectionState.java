package com.expedia.bookings.launch;

import bg.InlineNotification;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p353jl.SweepstakesBannerQuery;
import re.ReferAFriendTile;

/* compiled from: MergedStateFlowHolder.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J:\u0010\u0011\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010\u0010¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/launch/ReferralCollectionState;", "", "", "Lbg/a$j;", "referralSurfaceConfig", "Lre/cc0;", "referAFriendTile", "Ljl/c$d;", "sweepstakesBannerQueryData", "<init>", "(Ljava/util/List;Lre/cc0;Ljl/c$d;)V", "component1", "()Ljava/util/List;", "component2", "()Lre/cc0;", "component3", "()Ljl/c$d;", "copy", "(Ljava/util/List;Lre/cc0;Ljl/c$d;)Lcom/expedia/bookings/launch/ReferralCollectionState;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getReferralSurfaceConfig", "Lre/cc0;", "getReferAFriendTile", "Ljl/c$d;", "getSweepstakesBannerQueryData", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ReferralCollectionState {
    public static final int $stable = 8;
    private final ReferAFriendTile referAFriendTile;
    private final List<InlineNotification.SubBody> referralSurfaceConfig;
    private final SweepstakesBannerQuery.Data sweepstakesBannerQueryData;

    public ReferralCollectionState(List<InlineNotification.SubBody> list, ReferAFriendTile referAFriendTile, SweepstakesBannerQuery.Data data) {
        this.referralSurfaceConfig = list;
        this.referAFriendTile = referAFriendTile;
        this.sweepstakesBannerQueryData = data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReferralCollectionState copy$default(ReferralCollectionState referralCollectionState, List list, ReferAFriendTile referAFriendTile, SweepstakesBannerQuery.Data data, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = referralCollectionState.referralSurfaceConfig;
        }
        if ((i14 & 2) != 0) {
            referAFriendTile = referralCollectionState.referAFriendTile;
        }
        if ((i14 & 4) != 0) {
            data = referralCollectionState.sweepstakesBannerQueryData;
        }
        return referralCollectionState.copy(list, referAFriendTile, data);
    }

    public final List<InlineNotification.SubBody> component1() {
        return this.referralSurfaceConfig;
    }

    /* renamed from: component2, reason: from getter */
    public final ReferAFriendTile getReferAFriendTile() {
        return this.referAFriendTile;
    }

    /* renamed from: component3, reason: from getter */
    public final SweepstakesBannerQuery.Data getSweepstakesBannerQueryData() {
        return this.sweepstakesBannerQueryData;
    }

    @NotNull
    public final ReferralCollectionState copy(List<InlineNotification.SubBody> referralSurfaceConfig, ReferAFriendTile referAFriendTile, SweepstakesBannerQuery.Data sweepstakesBannerQueryData) {
        return new ReferralCollectionState(referralSurfaceConfig, referAFriendTile, sweepstakesBannerQueryData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReferralCollectionState)) {
            return false;
        }
        ReferralCollectionState referralCollectionState = (ReferralCollectionState) other;
        return Intrinsics.m123810e(this.referralSurfaceConfig, referralCollectionState.referralSurfaceConfig) && Intrinsics.m123810e(this.referAFriendTile, referralCollectionState.referAFriendTile) && Intrinsics.m123810e(this.sweepstakesBannerQueryData, referralCollectionState.sweepstakesBannerQueryData);
    }

    public final ReferAFriendTile getReferAFriendTile() {
        return this.referAFriendTile;
    }

    public final List<InlineNotification.SubBody> getReferralSurfaceConfig() {
        return this.referralSurfaceConfig;
    }

    public final SweepstakesBannerQuery.Data getSweepstakesBannerQueryData() {
        return this.sweepstakesBannerQueryData;
    }

    public int hashCode() {
        List<InlineNotification.SubBody> list = this.referralSurfaceConfig;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        ReferAFriendTile referAFriendTile = this.referAFriendTile;
        int iHashCode2 = (iHashCode + (referAFriendTile == null ? 0 : referAFriendTile.hashCode())) * 31;
        SweepstakesBannerQuery.Data data = this.sweepstakesBannerQueryData;
        return iHashCode2 + (data != null ? data.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ReferralCollectionState(referralSurfaceConfig=" + this.referralSurfaceConfig + ", referAFriendTile=" + this.referAFriendTile + ", sweepstakesBannerQueryData=" + this.sweepstakesBannerQueryData + ")";
    }
}
