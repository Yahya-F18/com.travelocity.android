package p390ku;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsurtechButtonFragment.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lku/y0;", "Lma/m0;", "", "__typename", "Lku/p5;", "insurtechPrimaryButtonFragment", "Lku/i7;", "insurtechSecondaryButtonFragment", "Lku/aa;", "insurtechTertiaryButtonFragment", "<init>", "(Ljava/lang/String;Lku/p5;Lku/i7;Lku/aa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lku/p5;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lku/p5;", PhoneLaunchActivity.TAG, "Lku/i7;", "b", "()Lku/i7;", "g", "Lku/aa;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lku/aa;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ku.y0, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class InsurtechButtonFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final InsurtechPrimaryButtonFragment insurtechPrimaryButtonFragment;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final InsurtechSecondaryButtonFragment insurtechSecondaryButtonFragment;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final InsurtechTertiaryButtonFragment insurtechTertiaryButtonFragment;

    public InsurtechButtonFragment(@NotNull String __typename, InsurtechPrimaryButtonFragment c42037p5, InsurtechSecondaryButtonFragment c41946i7, InsurtechTertiaryButtonFragment c41837aa) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.insurtechPrimaryButtonFragment = c42037p5;
        this.insurtechSecondaryButtonFragment = c41946i7;
        this.insurtechTertiaryButtonFragment = c41837aa;
    }

    /* renamed from: a, reason: from getter */
    public final InsurtechPrimaryButtonFragment getInsurtechPrimaryButtonFragment() {
        return this.insurtechPrimaryButtonFragment;
    }

    /* renamed from: b, reason: from getter */
    public final InsurtechSecondaryButtonFragment getInsurtechSecondaryButtonFragment() {
        return this.insurtechSecondaryButtonFragment;
    }

    /* renamed from: c, reason: from getter */
    public final InsurtechTertiaryButtonFragment getInsurtechTertiaryButtonFragment() {
        return this.insurtechTertiaryButtonFragment;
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
        if (!(other instanceof InsurtechButtonFragment)) {
            return false;
        }
        InsurtechButtonFragment insurtechButtonFragment = (InsurtechButtonFragment) other;
        return Intrinsics.m123810e(this.__typename, insurtechButtonFragment.__typename) && Intrinsics.m123810e(this.insurtechPrimaryButtonFragment, insurtechButtonFragment.insurtechPrimaryButtonFragment) && Intrinsics.m123810e(this.insurtechSecondaryButtonFragment, insurtechButtonFragment.insurtechSecondaryButtonFragment) && Intrinsics.m123810e(this.insurtechTertiaryButtonFragment, insurtechButtonFragment.insurtechTertiaryButtonFragment);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        InsurtechPrimaryButtonFragment c42037p5 = this.insurtechPrimaryButtonFragment;
        int iHashCode2 = (iHashCode + (c42037p5 == null ? 0 : c42037p5.hashCode())) * 31;
        InsurtechSecondaryButtonFragment c41946i7 = this.insurtechSecondaryButtonFragment;
        int iHashCode3 = (iHashCode2 + (c41946i7 == null ? 0 : c41946i7.hashCode())) * 31;
        InsurtechTertiaryButtonFragment c41837aa = this.insurtechTertiaryButtonFragment;
        return iHashCode3 + (c41837aa != null ? c41837aa.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "InsurtechButtonFragment(__typename=" + this.__typename + ", insurtechPrimaryButtonFragment=" + this.insurtechPrimaryButtonFragment + ", insurtechSecondaryButtonFragment=" + this.insurtechSecondaryButtonFragment + ", insurtechTertiaryButtonFragment=" + this.insurtechTertiaryButtonFragment + ")";
    }
}
