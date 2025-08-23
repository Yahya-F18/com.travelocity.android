package sh;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import re.EgdsPlainTextFragment;
import re.EgdsStylizedTextFragment;

/* compiled from: LoyaltyEarnMessageSpannableTextTypes.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lsh/s;", "Lma/m0;", "", "__typename", "Lsh/c;", "egdsTextMenu", "Lre/qt;", "egdsPlainTextFragment", "Lre/fu;", "egdsStylizedTextFragment", "<init>", "(Ljava/lang/String;Lsh/c;Lre/qt;Lre/fu;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lsh/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lsh/c;", PhoneLaunchActivity.TAG, "Lre/qt;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lre/qt;", "g", "Lre/fu;", "b", "()Lre/fu;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sh.s, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class LoyaltyEarnMessageSpannableTextTypes implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final EgdsTextMenu egdsTextMenu;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final EgdsPlainTextFragment egdsPlainTextFragment;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final EgdsStylizedTextFragment egdsStylizedTextFragment;

    public LoyaltyEarnMessageSpannableTextTypes(@NotNull String __typename, EgdsTextMenu egdsTextMenu, EgdsPlainTextFragment egdsPlainTextFragment, EgdsStylizedTextFragment egdsStylizedTextFragment) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.egdsTextMenu = egdsTextMenu;
        this.egdsPlainTextFragment = egdsPlainTextFragment;
        this.egdsStylizedTextFragment = egdsStylizedTextFragment;
    }

    /* renamed from: a, reason: from getter */
    public final EgdsPlainTextFragment getEgdsPlainTextFragment() {
        return this.egdsPlainTextFragment;
    }

    /* renamed from: b, reason: from getter */
    public final EgdsStylizedTextFragment getEgdsStylizedTextFragment() {
        return this.egdsStylizedTextFragment;
    }

    /* renamed from: c, reason: from getter */
    public final EgdsTextMenu getEgdsTextMenu() {
        return this.egdsTextMenu;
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
        if (!(other instanceof LoyaltyEarnMessageSpannableTextTypes)) {
            return false;
        }
        LoyaltyEarnMessageSpannableTextTypes loyaltyEarnMessageSpannableTextTypes = (LoyaltyEarnMessageSpannableTextTypes) other;
        return Intrinsics.m123810e(this.__typename, loyaltyEarnMessageSpannableTextTypes.__typename) && Intrinsics.m123810e(this.egdsTextMenu, loyaltyEarnMessageSpannableTextTypes.egdsTextMenu) && Intrinsics.m123810e(this.egdsPlainTextFragment, loyaltyEarnMessageSpannableTextTypes.egdsPlainTextFragment) && Intrinsics.m123810e(this.egdsStylizedTextFragment, loyaltyEarnMessageSpannableTextTypes.egdsStylizedTextFragment);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        EgdsTextMenu egdsTextMenu = this.egdsTextMenu;
        int iHashCode2 = (iHashCode + (egdsTextMenu == null ? 0 : egdsTextMenu.hashCode())) * 31;
        EgdsPlainTextFragment egdsPlainTextFragment = this.egdsPlainTextFragment;
        int iHashCode3 = (iHashCode2 + (egdsPlainTextFragment == null ? 0 : egdsPlainTextFragment.hashCode())) * 31;
        EgdsStylizedTextFragment egdsStylizedTextFragment = this.egdsStylizedTextFragment;
        return iHashCode3 + (egdsStylizedTextFragment != null ? egdsStylizedTextFragment.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LoyaltyEarnMessageSpannableTextTypes(__typename=" + this.__typename + ", egdsTextMenu=" + this.egdsTextMenu + ", egdsPlainTextFragment=" + this.egdsPlainTextFragment + ", egdsStylizedTextFragment=" + this.egdsStylizedTextFragment + ")";
    }
}
