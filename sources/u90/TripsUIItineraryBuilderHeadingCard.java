package u90;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUIItineraryBuilderHeadingCard.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lu90/h1;", "Lma/m0;", "", "__typename", "Lu90/l1;", "tripsUIItineraryBuilderPreferencesCard", "Lu90/y2;", "tripsUIItineraryBuilderRecommendationsCard", "Lu90/f3;", "tripsUIItineraryBuilderRecommendationsErrorCard", "<init>", "(Ljava/lang/String;Lu90/l1;Lu90/y2;Lu90/f3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lu90/l1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lu90/l1;", PhoneLaunchActivity.TAG, "Lu90/y2;", "b", "()Lu90/y2;", "g", "Lu90/f3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lu90/f3;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u90.h1, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIItineraryBuilderHeadingCard implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final TripsUIItineraryBuilderPreferencesCard tripsUIItineraryBuilderPreferencesCard;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final TripsUIItineraryBuilderRecommendationsCard tripsUIItineraryBuilderRecommendationsCard;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final TripsUIItineraryBuilderRecommendationsErrorCard tripsUIItineraryBuilderRecommendationsErrorCard;

    public TripsUIItineraryBuilderHeadingCard(@NotNull String __typename, TripsUIItineraryBuilderPreferencesCard tripsUIItineraryBuilderPreferencesCard, TripsUIItineraryBuilderRecommendationsCard tripsUIItineraryBuilderRecommendationsCard, TripsUIItineraryBuilderRecommendationsErrorCard tripsUIItineraryBuilderRecommendationsErrorCard) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.tripsUIItineraryBuilderPreferencesCard = tripsUIItineraryBuilderPreferencesCard;
        this.tripsUIItineraryBuilderRecommendationsCard = tripsUIItineraryBuilderRecommendationsCard;
        this.tripsUIItineraryBuilderRecommendationsErrorCard = tripsUIItineraryBuilderRecommendationsErrorCard;
    }

    /* renamed from: a, reason: from getter */
    public final TripsUIItineraryBuilderPreferencesCard getTripsUIItineraryBuilderPreferencesCard() {
        return this.tripsUIItineraryBuilderPreferencesCard;
    }

    /* renamed from: b, reason: from getter */
    public final TripsUIItineraryBuilderRecommendationsCard getTripsUIItineraryBuilderRecommendationsCard() {
        return this.tripsUIItineraryBuilderRecommendationsCard;
    }

    /* renamed from: c, reason: from getter */
    public final TripsUIItineraryBuilderRecommendationsErrorCard getTripsUIItineraryBuilderRecommendationsErrorCard() {
        return this.tripsUIItineraryBuilderRecommendationsErrorCard;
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
        if (!(other instanceof TripsUIItineraryBuilderHeadingCard)) {
            return false;
        }
        TripsUIItineraryBuilderHeadingCard tripsUIItineraryBuilderHeadingCard = (TripsUIItineraryBuilderHeadingCard) other;
        return Intrinsics.m123810e(this.__typename, tripsUIItineraryBuilderHeadingCard.__typename) && Intrinsics.m123810e(this.tripsUIItineraryBuilderPreferencesCard, tripsUIItineraryBuilderHeadingCard.tripsUIItineraryBuilderPreferencesCard) && Intrinsics.m123810e(this.tripsUIItineraryBuilderRecommendationsCard, tripsUIItineraryBuilderHeadingCard.tripsUIItineraryBuilderRecommendationsCard) && Intrinsics.m123810e(this.tripsUIItineraryBuilderRecommendationsErrorCard, tripsUIItineraryBuilderHeadingCard.tripsUIItineraryBuilderRecommendationsErrorCard);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        TripsUIItineraryBuilderPreferencesCard tripsUIItineraryBuilderPreferencesCard = this.tripsUIItineraryBuilderPreferencesCard;
        int iHashCode2 = (iHashCode + (tripsUIItineraryBuilderPreferencesCard == null ? 0 : tripsUIItineraryBuilderPreferencesCard.hashCode())) * 31;
        TripsUIItineraryBuilderRecommendationsCard tripsUIItineraryBuilderRecommendationsCard = this.tripsUIItineraryBuilderRecommendationsCard;
        int iHashCode3 = (iHashCode2 + (tripsUIItineraryBuilderRecommendationsCard == null ? 0 : tripsUIItineraryBuilderRecommendationsCard.hashCode())) * 31;
        TripsUIItineraryBuilderRecommendationsErrorCard tripsUIItineraryBuilderRecommendationsErrorCard = this.tripsUIItineraryBuilderRecommendationsErrorCard;
        return iHashCode3 + (tripsUIItineraryBuilderRecommendationsErrorCard != null ? tripsUIItineraryBuilderRecommendationsErrorCard.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsUIItineraryBuilderHeadingCard(__typename=" + this.__typename + ", tripsUIItineraryBuilderPreferencesCard=" + this.tripsUIItineraryBuilderPreferencesCard + ", tripsUIItineraryBuilderRecommendationsCard=" + this.tripsUIItineraryBuilderRecommendationsCard + ", tripsUIItineraryBuilderRecommendationsErrorCard=" + this.tripsUIItineraryBuilderRecommendationsErrorCard + ")";
    }
}
