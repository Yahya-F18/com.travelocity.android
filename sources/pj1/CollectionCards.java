package pj1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesToggleCard;

/* compiled from: AffiliateAddorRemoveByCollectionViewModel.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ.\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0018\u001a\u0004\b\u001b\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lpj1/g;", "", "Lkc/dt;", "collectionCard", "", "currentCheckStatus", "initialCheckState", "<init>", "(Lkc/dt;ZZ)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkc/dt;ZZ)Lpj1/g;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lkc/dt;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkc/dt;", "b", "Z", "d", "()Z", "e", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pj1.g, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class CollectionCards {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AffiliatesToggleCard collectionCard;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean currentCheckStatus;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean initialCheckState;

    public CollectionCards(@NotNull AffiliatesToggleCard collectionCard, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(collectionCard, "collectionCard");
        this.collectionCard = collectionCard;
        this.currentCheckStatus = z14;
        this.initialCheckState = z15;
    }

    /* renamed from: b */
    public static /* synthetic */ CollectionCards m188266b(CollectionCards collectionCards, AffiliatesToggleCard affiliatesToggleCard, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            affiliatesToggleCard = collectionCards.collectionCard;
        }
        if ((i14 & 2) != 0) {
            z14 = collectionCards.currentCheckStatus;
        }
        if ((i14 & 4) != 0) {
            z15 = collectionCards.initialCheckState;
        }
        return collectionCards.m188267a(affiliatesToggleCard, z14, z15);
    }

    @NotNull
    /* renamed from: a */
    public final CollectionCards m188267a(@NotNull AffiliatesToggleCard collectionCard, boolean currentCheckStatus, boolean initialCheckState) {
        Intrinsics.checkNotNullParameter(collectionCard, "collectionCard");
        return new CollectionCards(collectionCard, currentCheckStatus, initialCheckState);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final AffiliatesToggleCard getCollectionCard() {
        return this.collectionCard;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getCurrentCheckStatus() {
        return this.currentCheckStatus;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getInitialCheckState() {
        return this.initialCheckState;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollectionCards)) {
            return false;
        }
        CollectionCards collectionCards = (CollectionCards) other;
        return Intrinsics.m123810e(this.collectionCard, collectionCards.collectionCard) && this.currentCheckStatus == collectionCards.currentCheckStatus && this.initialCheckState == collectionCards.initialCheckState;
    }

    public int hashCode() {
        return (((this.collectionCard.hashCode() * 31) + Boolean.hashCode(this.currentCheckStatus)) * 31) + Boolean.hashCode(this.initialCheckState);
    }

    @NotNull
    public String toString() {
        return "CollectionCards(collectionCard=" + this.collectionCard + ", currentCheckStatus=" + this.currentCheckStatus + ", initialCheckState=" + this.initialCheckState + ")";
    }
}
