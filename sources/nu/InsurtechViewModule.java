package nu;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p390ku.InsurtechNudgeRejectedCollapsedView;

/* compiled from: InsurtechViewModule.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lnu/p3;", "Lma/m0;", "", "__typename", "Lnu/b1;", "insurtechNudgeAcceptanceView", "Lnu/m1;", "insurtechNudgeRejectedView", "Lku/j4;", "insurtechNudgeRejectedCollapsedView", "<init>", "(Ljava/lang/String;Lnu/b1;Lnu/m1;Lku/j4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lnu/b1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lnu/b1;", PhoneLaunchActivity.TAG, "Lnu/m1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lnu/m1;", "g", "Lku/j4;", "b", "()Lku/j4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nu.p3, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class InsurtechViewModule implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final InsurtechNudgeAcceptanceView insurtechNudgeAcceptanceView;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final InsurtechNudgeRejectedView insurtechNudgeRejectedView;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final InsurtechNudgeRejectedCollapsedView insurtechNudgeRejectedCollapsedView;

    public InsurtechViewModule(@NotNull String __typename, InsurtechNudgeAcceptanceView insurtechNudgeAcceptanceView, InsurtechNudgeRejectedView insurtechNudgeRejectedView, InsurtechNudgeRejectedCollapsedView insurtechNudgeRejectedCollapsedView) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.insurtechNudgeAcceptanceView = insurtechNudgeAcceptanceView;
        this.insurtechNudgeRejectedView = insurtechNudgeRejectedView;
        this.insurtechNudgeRejectedCollapsedView = insurtechNudgeRejectedCollapsedView;
    }

    /* renamed from: a, reason: from getter */
    public final InsurtechNudgeAcceptanceView getInsurtechNudgeAcceptanceView() {
        return this.insurtechNudgeAcceptanceView;
    }

    /* renamed from: b, reason: from getter */
    public final InsurtechNudgeRejectedCollapsedView getInsurtechNudgeRejectedCollapsedView() {
        return this.insurtechNudgeRejectedCollapsedView;
    }

    /* renamed from: c, reason: from getter */
    public final InsurtechNudgeRejectedView getInsurtechNudgeRejectedView() {
        return this.insurtechNudgeRejectedView;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsurtechViewModule)) {
            return false;
        }
        InsurtechViewModule insurtechViewModule = (InsurtechViewModule) other;
        return Intrinsics.m123810e(this.__typename, insurtechViewModule.__typename) && Intrinsics.m123810e(this.insurtechNudgeAcceptanceView, insurtechViewModule.insurtechNudgeAcceptanceView) && Intrinsics.m123810e(this.insurtechNudgeRejectedView, insurtechViewModule.insurtechNudgeRejectedView) && Intrinsics.m123810e(this.insurtechNudgeRejectedCollapsedView, insurtechViewModule.insurtechNudgeRejectedCollapsedView);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        InsurtechNudgeAcceptanceView insurtechNudgeAcceptanceView = this.insurtechNudgeAcceptanceView;
        int iHashCode2 = (iHashCode + (insurtechNudgeAcceptanceView == null ? 0 : insurtechNudgeAcceptanceView.hashCode())) * 31;
        InsurtechNudgeRejectedView insurtechNudgeRejectedView = this.insurtechNudgeRejectedView;
        int iHashCode3 = (iHashCode2 + (insurtechNudgeRejectedView == null ? 0 : insurtechNudgeRejectedView.hashCode())) * 31;
        InsurtechNudgeRejectedCollapsedView insurtechNudgeRejectedCollapsedView = this.insurtechNudgeRejectedCollapsedView;
        return iHashCode3 + (insurtechNudgeRejectedCollapsedView != null ? insurtechNudgeRejectedCollapsedView.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "InsurtechViewModule(__typename=" + this.__typename + ", insurtechNudgeAcceptanceView=" + this.insurtechNudgeAcceptanceView + ", insurtechNudgeRejectedView=" + this.insurtechNudgeRejectedView + ", insurtechNudgeRejectedCollapsedView=" + this.insurtechNudgeRejectedCollapsedView + ")";
    }
}
