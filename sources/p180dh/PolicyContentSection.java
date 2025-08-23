package p180dh;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBulletedList;
import ge.EgdsStandardLink;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PolicyContentSection.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Ldh/f0;", "Lma/m0;", "", "__typename", "Lge/j1;", "egdsBulletedList", "Lge/x7;", "egdsStandardLink", "Ldh/h0;", "policyExpandoList", "<init>", "(Ljava/lang/String;Lge/j1;Lge/x7;Ldh/h0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lge/j1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lge/j1;", PhoneLaunchActivity.TAG, "Lge/x7;", "b", "()Lge/x7;", "g", "Ldh/h0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ldh/h0;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dh.f0, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class PolicyContentSection implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final EgdsBulletedList egdsBulletedList;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final EgdsStandardLink egdsStandardLink;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final PolicyExpandoList policyExpandoList;

    public PolicyContentSection(@NotNull String __typename, EgdsBulletedList egdsBulletedList, EgdsStandardLink egdsStandardLink, PolicyExpandoList policyExpandoList) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.egdsBulletedList = egdsBulletedList;
        this.egdsStandardLink = egdsStandardLink;
        this.policyExpandoList = policyExpandoList;
    }

    /* renamed from: a, reason: from getter */
    public final EgdsBulletedList getEgdsBulletedList() {
        return this.egdsBulletedList;
    }

    /* renamed from: b, reason: from getter */
    public final EgdsStandardLink getEgdsStandardLink() {
        return this.egdsStandardLink;
    }

    /* renamed from: c, reason: from getter */
    public final PolicyExpandoList getPolicyExpandoList() {
        return this.policyExpandoList;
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
        if (!(other instanceof PolicyContentSection)) {
            return false;
        }
        PolicyContentSection policyContentSection = (PolicyContentSection) other;
        return Intrinsics.m123810e(this.__typename, policyContentSection.__typename) && Intrinsics.m123810e(this.egdsBulletedList, policyContentSection.egdsBulletedList) && Intrinsics.m123810e(this.egdsStandardLink, policyContentSection.egdsStandardLink) && Intrinsics.m123810e(this.policyExpandoList, policyContentSection.policyExpandoList);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        EgdsBulletedList egdsBulletedList = this.egdsBulletedList;
        int iHashCode2 = (iHashCode + (egdsBulletedList == null ? 0 : egdsBulletedList.hashCode())) * 31;
        EgdsStandardLink egdsStandardLink = this.egdsStandardLink;
        int iHashCode3 = (iHashCode2 + (egdsStandardLink == null ? 0 : egdsStandardLink.hashCode())) * 31;
        PolicyExpandoList policyExpandoList = this.policyExpandoList;
        return iHashCode3 + (policyExpandoList != null ? policyExpandoList.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PolicyContentSection(__typename=" + this.__typename + ", egdsBulletedList=" + this.egdsBulletedList + ", egdsStandardLink=" + this.egdsStandardLink + ", policyExpandoList=" + this.policyExpandoList + ")";
    }
}
