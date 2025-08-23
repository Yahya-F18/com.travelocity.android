package cd2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingJoinListContainerInteractions.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ8\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001e\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lcd2/r1;", "", "", "actionId", "Lcd2/k;", "card", "", "showDisclaimer", "isMapCard", "<init>", "(Ljava/lang/String;Lcd2/k;ZZ)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lcd2/k;ZZ)Lcd2/r1;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lcd2/k;", "d", "()Lcd2/k;", "Z", "e", "()Z", PhoneLaunchActivity.TAG, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cd2.r1, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ShoppingJoinListActionsData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String actionId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final LodgingCardData card;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean showDisclaimer;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean isMapCard;

    public ShoppingJoinListActionsData(@NotNull String actionId, @NotNull LodgingCardData card, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        Intrinsics.checkNotNullParameter(card, "card");
        this.actionId = actionId;
        this.card = card;
        this.showDisclaimer = z14;
        this.isMapCard = z15;
    }

    /* renamed from: b */
    public static /* synthetic */ ShoppingJoinListActionsData m32685b(ShoppingJoinListActionsData shoppingJoinListActionsData, String str, LodgingCardData lodgingCardData, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = shoppingJoinListActionsData.actionId;
        }
        if ((i14 & 2) != 0) {
            lodgingCardData = shoppingJoinListActionsData.card;
        }
        if ((i14 & 4) != 0) {
            z14 = shoppingJoinListActionsData.showDisclaimer;
        }
        if ((i14 & 8) != 0) {
            z15 = shoppingJoinListActionsData.isMapCard;
        }
        return shoppingJoinListActionsData.m32686a(str, lodgingCardData, z14, z15);
    }

    @NotNull
    /* renamed from: a */
    public final ShoppingJoinListActionsData m32686a(@NotNull String actionId, @NotNull LodgingCardData card, boolean showDisclaimer, boolean isMapCard) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        Intrinsics.checkNotNullParameter(card, "card");
        return new ShoppingJoinListActionsData(actionId, card, showDisclaimer, isMapCard);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getActionId() {
        return this.actionId;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final LodgingCardData getCard() {
        return this.card;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getShowDisclaimer() {
        return this.showDisclaimer;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShoppingJoinListActionsData)) {
            return false;
        }
        ShoppingJoinListActionsData shoppingJoinListActionsData = (ShoppingJoinListActionsData) other;
        return Intrinsics.m123810e(this.actionId, shoppingJoinListActionsData.actionId) && Intrinsics.m123810e(this.card, shoppingJoinListActionsData.card) && this.showDisclaimer == shoppingJoinListActionsData.showDisclaimer && this.isMapCard == shoppingJoinListActionsData.isMapCard;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getIsMapCard() {
        return this.isMapCard;
    }

    public int hashCode() {
        return (((((this.actionId.hashCode() * 31) + this.card.hashCode()) * 31) + Boolean.hashCode(this.showDisclaimer)) * 31) + Boolean.hashCode(this.isMapCard);
    }

    @NotNull
    public String toString() {
        return "ShoppingJoinListActionsData(actionId=" + this.actionId + ", card=" + this.card + ", showDisclaimer=" + this.showDisclaimer + ", isMapCard=" + this.isMapCard + ")";
    }

    public /* synthetic */ ShoppingJoinListActionsData(String str, LodgingCardData lodgingCardData, boolean z14, boolean z15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, lodgingCardData, z14, (i14 & 8) != 0 ? false : z15);
    }
}
