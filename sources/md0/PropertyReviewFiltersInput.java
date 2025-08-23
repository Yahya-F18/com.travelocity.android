package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyReviewFiltersInput.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b \b\u0086\b\u0018\u00002\u00020\u0001B¡\u0002\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u0002\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0002\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0002\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002\u0012\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\f0\u0002\u0012\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\f0\u0002\u0012\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\f0\u0002\u0012\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\f0\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b$\u0010#R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b%\u0010#R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b&\u0010#R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b'\u0010#R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\"\u001a\u0004\b(\u0010#R%\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\"\u001a\u0004\b)\u0010#R\u001f\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\"\u001a\u0004\b*\u0010#R\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00028\u0006¢\u0006\f\n\u0004\b+\u0010\"\u001a\u0004\b+\u0010#R\u001f\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00028\u0006¢\u0006\f\n\u0004\b,\u0010\"\u001a\u0004\b,\u0010#R%\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\f0\u00028\u0006¢\u0006\f\n\u0004\b-\u0010\"\u001a\u0004\b-\u0010#R%\u0010\u0015\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\f0\u00028\u0006¢\u0006\f\n\u0004\b.\u0010\"\u001a\u0004\b.\u0010#R%\u0010\u0016\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\f0\u00028\u0006¢\u0006\f\n\u0004\b/\u0010\"\u001a\u0004\b/\u0010#R%\u0010\u0017\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\f0\u00028\u0006¢\u0006\f\n\u0004\b0\u0010\"\u001a\u0004\b0\u0010#¨\u00061"}, m122960d2 = {"Lmd0/h23;", "", "Lma/w0;", "Lmd0/f23;", "category", "", "includeRatingsOnlyReviews", "includeRecentReviews", "", "language", C20314k.a.f69542n, "popularMention", "", "", "ratings", "Lmd0/q23;", "reviewType", "", "roomTypeId", "searchTerm", "sortRating", "travelCompanion", Constants.HOTEL_FILTER_TRAVELER_TYPE, "tripReason", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "n", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.h23, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class PropertyReviewFiltersInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<f23> category;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> includeRatingsOnlyReviews;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> includeRecentReviews;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> language;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> locale;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> popularMention;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<Double>> ratings;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<q23> reviewType;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Integer> roomTypeId;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> searchTerm;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<String>> sortRating;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<String>> travelCompanion;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<String>> travelerType;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<String>> tripReason;

    public PropertyReviewFiltersInput() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<f23> m150851a() {
        return this.category;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<Boolean> m150852b() {
        return this.includeRatingsOnlyReviews;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<Boolean> m150853c() {
        return this.includeRecentReviews;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m150854d() {
        return this.language;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<String> m150855e() {
        return this.locale;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyReviewFiltersInput)) {
            return false;
        }
        PropertyReviewFiltersInput propertyReviewFiltersInput = (PropertyReviewFiltersInput) other;
        return Intrinsics.m123810e(this.category, propertyReviewFiltersInput.category) && Intrinsics.m123810e(this.includeRatingsOnlyReviews, propertyReviewFiltersInput.includeRatingsOnlyReviews) && Intrinsics.m123810e(this.includeRecentReviews, propertyReviewFiltersInput.includeRecentReviews) && Intrinsics.m123810e(this.language, propertyReviewFiltersInput.language) && Intrinsics.m123810e(this.locale, propertyReviewFiltersInput.locale) && Intrinsics.m123810e(this.popularMention, propertyReviewFiltersInput.popularMention) && Intrinsics.m123810e(this.ratings, propertyReviewFiltersInput.ratings) && Intrinsics.m123810e(this.reviewType, propertyReviewFiltersInput.reviewType) && Intrinsics.m123810e(this.roomTypeId, propertyReviewFiltersInput.roomTypeId) && Intrinsics.m123810e(this.searchTerm, propertyReviewFiltersInput.searchTerm) && Intrinsics.m123810e(this.sortRating, propertyReviewFiltersInput.sortRating) && Intrinsics.m123810e(this.travelCompanion, propertyReviewFiltersInput.travelCompanion) && Intrinsics.m123810e(this.travelerType, propertyReviewFiltersInput.travelerType) && Intrinsics.m123810e(this.tripReason, propertyReviewFiltersInput.tripReason);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<String> m150856f() {
        return this.popularMention;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<List<Double>> m150857g() {
        return this.ratings;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<q23> m150858h() {
        return this.reviewType;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.category.hashCode() * 31) + this.includeRatingsOnlyReviews.hashCode()) * 31) + this.includeRecentReviews.hashCode()) * 31) + this.language.hashCode()) * 31) + this.locale.hashCode()) * 31) + this.popularMention.hashCode()) * 31) + this.ratings.hashCode()) * 31) + this.reviewType.hashCode()) * 31) + this.roomTypeId.hashCode()) * 31) + this.searchTerm.hashCode()) * 31) + this.sortRating.hashCode()) * 31) + this.travelCompanion.hashCode()) * 31) + this.travelerType.hashCode()) * 31) + this.tripReason.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC46506w0<Integer> m150859i() {
        return this.roomTypeId;
    }

    @NotNull
    /* renamed from: j */
    public final AbstractC46506w0<String> m150860j() {
        return this.searchTerm;
    }

    @NotNull
    /* renamed from: k */
    public final AbstractC46506w0<List<String>> m150861k() {
        return this.sortRating;
    }

    @NotNull
    /* renamed from: l */
    public final AbstractC46506w0<List<String>> m150862l() {
        return this.travelCompanion;
    }

    @NotNull
    /* renamed from: m */
    public final AbstractC46506w0<List<String>> m150863m() {
        return this.travelerType;
    }

    @NotNull
    /* renamed from: n */
    public final AbstractC46506w0<List<String>> m150864n() {
        return this.tripReason;
    }

    @NotNull
    public String toString() {
        return "PropertyReviewFiltersInput(category=" + this.category + ", includeRatingsOnlyReviews=" + this.includeRatingsOnlyReviews + ", includeRecentReviews=" + this.includeRecentReviews + ", language=" + this.language + ", locale=" + this.locale + ", popularMention=" + this.popularMention + ", ratings=" + this.ratings + ", reviewType=" + this.reviewType + ", roomTypeId=" + this.roomTypeId + ", searchTerm=" + this.searchTerm + ", sortRating=" + this.sortRating + ", travelCompanion=" + this.travelCompanion + ", travelerType=" + this.travelerType + ", tripReason=" + this.tripReason + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PropertyReviewFiltersInput(@NotNull AbstractC46506w0<? extends f23> category, @NotNull AbstractC46506w0<Boolean> includeRatingsOnlyReviews, @NotNull AbstractC46506w0<Boolean> includeRecentReviews, @NotNull AbstractC46506w0<String> language, @NotNull AbstractC46506w0<String> locale, @NotNull AbstractC46506w0<String> popularMention, @NotNull AbstractC46506w0<? extends List<Double>> ratings, @NotNull AbstractC46506w0<? extends q23> reviewType, @NotNull AbstractC46506w0<Integer> roomTypeId, @NotNull AbstractC46506w0<String> searchTerm, @NotNull AbstractC46506w0<? extends List<String>> sortRating, @NotNull AbstractC46506w0<? extends List<String>> travelCompanion, @NotNull AbstractC46506w0<? extends List<String>> travelerType, @NotNull AbstractC46506w0<? extends List<String>> tripReason) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(includeRatingsOnlyReviews, "includeRatingsOnlyReviews");
        Intrinsics.checkNotNullParameter(includeRecentReviews, "includeRecentReviews");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(popularMention, "popularMention");
        Intrinsics.checkNotNullParameter(ratings, "ratings");
        Intrinsics.checkNotNullParameter(reviewType, "reviewType");
        Intrinsics.checkNotNullParameter(roomTypeId, "roomTypeId");
        Intrinsics.checkNotNullParameter(searchTerm, "searchTerm");
        Intrinsics.checkNotNullParameter(sortRating, "sortRating");
        Intrinsics.checkNotNullParameter(travelCompanion, "travelCompanion");
        Intrinsics.checkNotNullParameter(travelerType, "travelerType");
        Intrinsics.checkNotNullParameter(tripReason, "tripReason");
        this.category = category;
        this.includeRatingsOnlyReviews = includeRatingsOnlyReviews;
        this.includeRecentReviews = includeRecentReviews;
        this.language = language;
        this.locale = locale;
        this.popularMention = popularMention;
        this.ratings = ratings;
        this.reviewType = reviewType;
        this.roomTypeId = roomTypeId;
        this.searchTerm = searchTerm;
        this.sortRating = sortRating;
        this.travelCompanion = travelCompanion;
        this.travelerType = travelerType;
        this.tripReason = tripReason;
    }

    public /* synthetic */ PropertyReviewFiltersInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, AbstractC46506w0 abstractC46506w09, AbstractC46506w0 abstractC46506w010, AbstractC46506w0 abstractC46506w011, AbstractC46506w0 abstractC46506w012, AbstractC46506w0 abstractC46506w013, AbstractC46506w0 abstractC46506w014, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w07, (i14 & 128) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w08, (i14 & 256) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w09, (i14 & 512) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w010, (i14 & 1024) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w011, (i14 & 2048) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w012, (i14 & 4096) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w013, (i14 & Segment.SIZE) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w014);
    }
}
