package p180dh;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBulletedList;
import ge.EgdsOrderedList;
import ge.EgdsUnorderedList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollapsibleImportantInfoContentFragment.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u0018\u0010(¨\u0006)"}, m122960d2 = {"Ldh/a;", "Lma/m0;", "", "__typename", "Lge/j1;", "egdsBulletedList", "Lge/a6;", "egdsOrderedList", "Lge/vb;", "egdsUnorderedList", "Ldh/j;", "importantInfoLineItemListFragment", "<init>", "(Ljava/lang/String;Lge/j1;Lge/a6;Lge/vb;Ldh/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lge/j1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lge/j1;", PhoneLaunchActivity.TAG, "Lge/a6;", "b", "()Lge/a6;", "g", "Lge/vb;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lge/vb;", "h", "Ldh/j;", "()Ldh/j;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dh.a, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class CollapsibleImportantInfoContentFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final EgdsBulletedList egdsBulletedList;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final EgdsOrderedList egdsOrderedList;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final EgdsUnorderedList egdsUnorderedList;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final ImportantInfoLineItemListFragment importantInfoLineItemListFragment;

    public CollapsibleImportantInfoContentFragment(@NotNull String __typename, EgdsBulletedList egdsBulletedList, EgdsOrderedList egdsOrderedList, EgdsUnorderedList egdsUnorderedList, ImportantInfoLineItemListFragment importantInfoLineItemListFragment) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.egdsBulletedList = egdsBulletedList;
        this.egdsOrderedList = egdsOrderedList;
        this.egdsUnorderedList = egdsUnorderedList;
        this.importantInfoLineItemListFragment = importantInfoLineItemListFragment;
    }

    /* renamed from: a, reason: from getter */
    public final EgdsBulletedList getEgdsBulletedList() {
        return this.egdsBulletedList;
    }

    /* renamed from: b, reason: from getter */
    public final EgdsOrderedList getEgdsOrderedList() {
        return this.egdsOrderedList;
    }

    /* renamed from: c, reason: from getter */
    public final EgdsUnorderedList getEgdsUnorderedList() {
        return this.egdsUnorderedList;
    }

    /* renamed from: d, reason: from getter */
    public final ImportantInfoLineItemListFragment getImportantInfoLineItemListFragment() {
        return this.importantInfoLineItemListFragment;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollapsibleImportantInfoContentFragment)) {
            return false;
        }
        CollapsibleImportantInfoContentFragment collapsibleImportantInfoContentFragment = (CollapsibleImportantInfoContentFragment) other;
        return Intrinsics.m123810e(this.__typename, collapsibleImportantInfoContentFragment.__typename) && Intrinsics.m123810e(this.egdsBulletedList, collapsibleImportantInfoContentFragment.egdsBulletedList) && Intrinsics.m123810e(this.egdsOrderedList, collapsibleImportantInfoContentFragment.egdsOrderedList) && Intrinsics.m123810e(this.egdsUnorderedList, collapsibleImportantInfoContentFragment.egdsUnorderedList) && Intrinsics.m123810e(this.importantInfoLineItemListFragment, collapsibleImportantInfoContentFragment.importantInfoLineItemListFragment);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        EgdsBulletedList egdsBulletedList = this.egdsBulletedList;
        int iHashCode2 = (iHashCode + (egdsBulletedList == null ? 0 : egdsBulletedList.hashCode())) * 31;
        EgdsOrderedList egdsOrderedList = this.egdsOrderedList;
        int iHashCode3 = (iHashCode2 + (egdsOrderedList == null ? 0 : egdsOrderedList.hashCode())) * 31;
        EgdsUnorderedList egdsUnorderedList = this.egdsUnorderedList;
        int iHashCode4 = (iHashCode3 + (egdsUnorderedList == null ? 0 : egdsUnorderedList.hashCode())) * 31;
        ImportantInfoLineItemListFragment importantInfoLineItemListFragment = this.importantInfoLineItemListFragment;
        return iHashCode4 + (importantInfoLineItemListFragment != null ? importantInfoLineItemListFragment.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CollapsibleImportantInfoContentFragment(__typename=" + this.__typename + ", egdsBulletedList=" + this.egdsBulletedList + ", egdsOrderedList=" + this.egdsOrderedList + ", egdsUnorderedList=" + this.egdsUnorderedList + ", importantInfoLineItemListFragment=" + this.importantInfoLineItemListFragment + ")";
    }
}
