package zw2;

import bd0.TripsUIMapItemsCard;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsFullScreenMapGroup.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001b\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001c\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0016\u0010\u001eR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001f\u001a\u0004\b\u0019\u0010 ¨\u0006!"}, m122960d2 = {"Lzw2/k;", "", "", "description", "heading", "imgUrl", "imgDescription", "Lbd0/j0$a;", "action", "Lke/l;", "closeAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbd0/j0$a;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "d", PhoneLaunchActivity.TAG, "e", "Lbd0/j0$a;", "()Lbd0/j0$a;", "Lke/l;", "()Lke/l;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zw2.k, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TripsDetailCard {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String description;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String heading;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String imgUrl;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String imgDescription;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final TripsUIMapItemsCard.Action action;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics closeAnalytics;

    public TripsDetailCard(String str, String str2, String str3, String str4, TripsUIMapItemsCard.Action action, ClientSideAnalytics clientSideAnalytics) {
        this.description = str;
        this.heading = str2;
        this.imgUrl = str3;
        this.imgDescription = str4;
        this.action = action;
        this.closeAnalytics = clientSideAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final TripsUIMapItemsCard.Action getAction() {
        return this.action;
    }

    /* renamed from: b, reason: from getter */
    public final ClientSideAnalytics getCloseAnalytics() {
        return this.closeAnalytics;
    }

    /* renamed from: c, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: d, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: e, reason: from getter */
    public final String getImgDescription() {
        return this.imgDescription;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsDetailCard)) {
            return false;
        }
        TripsDetailCard tripsDetailCard = (TripsDetailCard) other;
        return Intrinsics.m123810e(this.description, tripsDetailCard.description) && Intrinsics.m123810e(this.heading, tripsDetailCard.heading) && Intrinsics.m123810e(this.imgUrl, tripsDetailCard.imgUrl) && Intrinsics.m123810e(this.imgDescription, tripsDetailCard.imgDescription) && Intrinsics.m123810e(this.action, tripsDetailCard.action) && Intrinsics.m123810e(this.closeAnalytics, tripsDetailCard.closeAnalytics);
    }

    /* renamed from: f, reason: from getter */
    public final String getImgUrl() {
        return this.imgUrl;
    }

    public int hashCode() {
        String str = this.description;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.heading;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.imgUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.imgDescription;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        TripsUIMapItemsCard.Action action = this.action;
        int iHashCode5 = (iHashCode4 + (action == null ? 0 : action.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.closeAnalytics;
        return iHashCode5 + (clientSideAnalytics != null ? clientSideAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsDetailCard(description=" + this.description + ", heading=" + this.heading + ", imgUrl=" + this.imgUrl + ", imgDescription=" + this.imgDescription + ", action=" + this.action + ", closeAnalytics=" + this.closeAnalytics + ")";
    }
}
