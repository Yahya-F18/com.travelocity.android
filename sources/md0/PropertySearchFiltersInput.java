package md0;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertySearchFiltersInput.kt */
@Metadata(m122959d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b)\b\u0086\b\u0018\u00002\u00020\u0001BÓ\u0004\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00030\u0002\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00030\u0002\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0002\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00030\u0002\u0012\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00030\u0002\u0012\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00030\u0002\u0012\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0002\u0012\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0002\u0012\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0002\u0012\u0016\b\u0002\u0010\u001c\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0002\u0012\u0016\b\u0002\u0010\u001f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u0002\u0012\u0016\b\u0002\u0010\"\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u0002\u0012\u0016\b\u0002\u0010&\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020%\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0\u0002\u0012\u0016\b\u0002\u0010*\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020)\u0018\u00010\u00030\u0002\u0012\u0016\b\u0002\u0010,\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020+\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0002\u0012\u0016\b\u0002\u0010/\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020.\u0018\u00010\u00030\u0002\u0012\u0016\b\u0002\u00101\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000200\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u0002¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b5\u00106J\u0010\u00107\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b7\u00108J\u001a\u0010:\u001a\u00020#2\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b:\u0010;R%\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b<\u0010>R%\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b?\u0010=\u001a\u0004\b?\u0010>R%\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b@\u0010=\u001a\u0004\b@\u0010>R%\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\bA\u0010=\u001a\u0004\bA\u0010>R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00028\u0006¢\u0006\f\n\u0004\bB\u0010=\u001a\u0004\bB\u0010>R%\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\bC\u0010=\u001a\u0004\bC\u0010>R%\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\bD\u0010=\u001a\u0004\bD\u0010>R%\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\bE\u0010=\u001a\u0004\bE\u0010>R%\u0010\u0015\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\bF\u0010=\u001a\u0004\bF\u0010>R\u001f\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00028\u0006¢\u0006\f\n\u0004\bG\u0010=\u001a\u0004\bG\u0010>R%\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\bH\u0010=\u001a\u0004\bH\u0010>R\u001f\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00028\u0006¢\u0006\f\n\u0004\bI\u0010=\u001a\u0004\bI\u0010>R\u001f\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00028\u0006¢\u0006\f\n\u0004\bJ\u0010=\u001a\u0004\bJ\u0010>R%\u0010\u001c\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\bK\u0010=\u001a\u0004\bK\u0010>R\u001f\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00028\u0006¢\u0006\f\n\u0004\bL\u0010=\u001a\u0004\bL\u0010>R%\u0010\u001f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\bM\u0010=\u001a\u0004\bM\u0010>R\u001f\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u00028\u0006¢\u0006\f\n\u0004\bN\u0010=\u001a\u0004\bN\u0010>R%\u0010\"\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\bO\u0010=\u001a\u0004\bO\u0010>R\u001f\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u00028\u0006¢\u0006\f\n\u0004\bP\u0010=\u001a\u0004\bP\u0010>R%\u0010&\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020%\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\bQ\u0010=\u001a\u0004\bQ\u0010>R\u001f\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0\u00028\u0006¢\u0006\f\n\u0004\bR\u0010=\u001a\u0004\bR\u0010>R%\u0010*\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020)\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\bS\u0010=\u001a\u0004\bS\u0010>R%\u0010,\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020+\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\bT\u0010=\u001a\u0004\bT\u0010>R\u001f\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00028\u0006¢\u0006\f\n\u0004\bU\u0010=\u001a\u0004\bU\u0010>R%\u0010/\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020.\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\bV\u0010=\u001a\u0004\bV\u0010>R%\u00101\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000200\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\bW\u0010=\u001a\u0004\bW\u0010>R\u001f\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u00028\u0006¢\u0006\f\n\u0004\bX\u0010=\u001a\u0004\bX\u0010>¨\u0006Y"}, m122960d2 = {"Lmd0/x23;", "", "Lma/w0;", "", "Lmd0/r03;", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lmd0/ck;", "agencyBusinessModels", "Lmd0/s03;", Constants.HOTEL_FILTER_AMENITIES_KEY, "", Constants.HOTEL_FILTER_BEDROOM, "", Constants.HOTEL_FILTER_CHAIN, "Lmd0/r00;", "cleaningAndSafetyPractices", "Lmd0/b20;", "commissionTiers", "Lmd0/sc0;", Constants.COMMSCENTER_EXPLORE_DEALS_ENDPOINT, "Lmd0/y82;", Constants.HOTEL_FILTER_MEAL_PLAN_KEY, PlaceTypes.NEIGHBORHOOD, "Lmd0/tq2;", Constants.HOTEL_FILTER_PAYMENT_TYPE_KEY, "poi", "Lmd0/lv2;", AppsFlyerConstants.PRICE, "priceBuckets", "propertyName", "Lmd0/j33;", "propertyStyles", "Lmd0/v53;", "reviewScore", "rewards", "", "showAvailableOnly", "", "starList", "Lmd0/lm3;", "stars", "Lmd0/sm3;", "stayTypes", "Lmd0/bn3;", "structureTypes", "theme", "Lmd0/gp3;", Constants.HOTEL_FILTER_TRAVELER_TYPE, "Lmd0/wy4;", "unmappedFilters", "vipOnly", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "z", "A", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.x23, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class PropertySearchFiltersInput {

    /* renamed from: A, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> vipOnly;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<r03>> accessibility;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<EnumC47198ck>> agencyBusinessModels;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<s03>> amenities;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<Integer>> bedroomFilter;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> chain;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<r00>> cleaningAndSafetyPractices;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<b20>> commissionTiers;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<sc0>> deals;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<y82>> mealPlan;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> neighborhood;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<tq2>> paymentType;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> poi;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PriceRangeInput> price;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<Integer>> priceBuckets;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> propertyName;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<j33>> propertyStyles;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ReviewScoreRangeInput> reviewScore;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<String>> rewards;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> showAvailableOnly;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<Double>> starList;

    /* renamed from: u, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<StarRangeInput> stars;

    /* renamed from: v, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<sm3>> stayTypes;

    /* renamed from: w, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<bn3>> structureTypes;

    /* renamed from: x, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> theme;

    /* renamed from: y, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<gp3>> travelerType;

    /* renamed from: z, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<UnmappedFilterInput>> unmappedFilters;

    public PropertySearchFiltersInput() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 134217727, null);
    }

    @NotNull
    /* renamed from: A */
    public final AbstractC46506w0<Boolean> m162051A() {
        return this.vipOnly;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<List<r03>> m162052a() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<List<EnumC47198ck>> m162053b() {
        return this.agencyBusinessModels;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<List<s03>> m162054c() {
        return this.amenities;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<List<Integer>> m162055d() {
        return this.bedroomFilter;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<String> m162056e() {
        return this.chain;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertySearchFiltersInput)) {
            return false;
        }
        PropertySearchFiltersInput propertySearchFiltersInput = (PropertySearchFiltersInput) other;
        return Intrinsics.m123810e(this.accessibility, propertySearchFiltersInput.accessibility) && Intrinsics.m123810e(this.agencyBusinessModels, propertySearchFiltersInput.agencyBusinessModels) && Intrinsics.m123810e(this.amenities, propertySearchFiltersInput.amenities) && Intrinsics.m123810e(this.bedroomFilter, propertySearchFiltersInput.bedroomFilter) && Intrinsics.m123810e(this.chain, propertySearchFiltersInput.chain) && Intrinsics.m123810e(this.cleaningAndSafetyPractices, propertySearchFiltersInput.cleaningAndSafetyPractices) && Intrinsics.m123810e(this.commissionTiers, propertySearchFiltersInput.commissionTiers) && Intrinsics.m123810e(this.deals, propertySearchFiltersInput.deals) && Intrinsics.m123810e(this.mealPlan, propertySearchFiltersInput.mealPlan) && Intrinsics.m123810e(this.neighborhood, propertySearchFiltersInput.neighborhood) && Intrinsics.m123810e(this.paymentType, propertySearchFiltersInput.paymentType) && Intrinsics.m123810e(this.poi, propertySearchFiltersInput.poi) && Intrinsics.m123810e(this.price, propertySearchFiltersInput.price) && Intrinsics.m123810e(this.priceBuckets, propertySearchFiltersInput.priceBuckets) && Intrinsics.m123810e(this.propertyName, propertySearchFiltersInput.propertyName) && Intrinsics.m123810e(this.propertyStyles, propertySearchFiltersInput.propertyStyles) && Intrinsics.m123810e(this.reviewScore, propertySearchFiltersInput.reviewScore) && Intrinsics.m123810e(this.rewards, propertySearchFiltersInput.rewards) && Intrinsics.m123810e(this.showAvailableOnly, propertySearchFiltersInput.showAvailableOnly) && Intrinsics.m123810e(this.starList, propertySearchFiltersInput.starList) && Intrinsics.m123810e(this.stars, propertySearchFiltersInput.stars) && Intrinsics.m123810e(this.stayTypes, propertySearchFiltersInput.stayTypes) && Intrinsics.m123810e(this.structureTypes, propertySearchFiltersInput.structureTypes) && Intrinsics.m123810e(this.theme, propertySearchFiltersInput.theme) && Intrinsics.m123810e(this.travelerType, propertySearchFiltersInput.travelerType) && Intrinsics.m123810e(this.unmappedFilters, propertySearchFiltersInput.unmappedFilters) && Intrinsics.m123810e(this.vipOnly, propertySearchFiltersInput.vipOnly);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<List<r00>> m162057f() {
        return this.cleaningAndSafetyPractices;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<List<b20>> m162058g() {
        return this.commissionTiers;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<List<sc0>> m162059h() {
        return this.deals;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((this.accessibility.hashCode() * 31) + this.agencyBusinessModels.hashCode()) * 31) + this.amenities.hashCode()) * 31) + this.bedroomFilter.hashCode()) * 31) + this.chain.hashCode()) * 31) + this.cleaningAndSafetyPractices.hashCode()) * 31) + this.commissionTiers.hashCode()) * 31) + this.deals.hashCode()) * 31) + this.mealPlan.hashCode()) * 31) + this.neighborhood.hashCode()) * 31) + this.paymentType.hashCode()) * 31) + this.poi.hashCode()) * 31) + this.price.hashCode()) * 31) + this.priceBuckets.hashCode()) * 31) + this.propertyName.hashCode()) * 31) + this.propertyStyles.hashCode()) * 31) + this.reviewScore.hashCode()) * 31) + this.rewards.hashCode()) * 31) + this.showAvailableOnly.hashCode()) * 31) + this.starList.hashCode()) * 31) + this.stars.hashCode()) * 31) + this.stayTypes.hashCode()) * 31) + this.structureTypes.hashCode()) * 31) + this.theme.hashCode()) * 31) + this.travelerType.hashCode()) * 31) + this.unmappedFilters.hashCode()) * 31) + this.vipOnly.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC46506w0<List<y82>> m162060i() {
        return this.mealPlan;
    }

    @NotNull
    /* renamed from: j */
    public final AbstractC46506w0<String> m162061j() {
        return this.neighborhood;
    }

    @NotNull
    /* renamed from: k */
    public final AbstractC46506w0<List<tq2>> m162062k() {
        return this.paymentType;
    }

    @NotNull
    /* renamed from: l */
    public final AbstractC46506w0<String> m162063l() {
        return this.poi;
    }

    @NotNull
    /* renamed from: m */
    public final AbstractC46506w0<PriceRangeInput> m162064m() {
        return this.price;
    }

    @NotNull
    /* renamed from: n */
    public final AbstractC46506w0<List<Integer>> m162065n() {
        return this.priceBuckets;
    }

    @NotNull
    /* renamed from: o */
    public final AbstractC46506w0<String> m162066o() {
        return this.propertyName;
    }

    @NotNull
    /* renamed from: p */
    public final AbstractC46506w0<List<j33>> m162067p() {
        return this.propertyStyles;
    }

    @NotNull
    /* renamed from: q */
    public final AbstractC46506w0<ReviewScoreRangeInput> m162068q() {
        return this.reviewScore;
    }

    @NotNull
    /* renamed from: r */
    public final AbstractC46506w0<List<String>> m162069r() {
        return this.rewards;
    }

    @NotNull
    /* renamed from: s */
    public final AbstractC46506w0<Boolean> m162070s() {
        return this.showAvailableOnly;
    }

    @NotNull
    /* renamed from: t */
    public final AbstractC46506w0<List<Double>> m162071t() {
        return this.starList;
    }

    @NotNull
    public String toString() {
        return "PropertySearchFiltersInput(accessibility=" + this.accessibility + ", agencyBusinessModels=" + this.agencyBusinessModels + ", amenities=" + this.amenities + ", bedroomFilter=" + this.bedroomFilter + ", chain=" + this.chain + ", cleaningAndSafetyPractices=" + this.cleaningAndSafetyPractices + ", commissionTiers=" + this.commissionTiers + ", deals=" + this.deals + ", mealPlan=" + this.mealPlan + ", neighborhood=" + this.neighborhood + ", paymentType=" + this.paymentType + ", poi=" + this.poi + ", price=" + this.price + ", priceBuckets=" + this.priceBuckets + ", propertyName=" + this.propertyName + ", propertyStyles=" + this.propertyStyles + ", reviewScore=" + this.reviewScore + ", rewards=" + this.rewards + ", showAvailableOnly=" + this.showAvailableOnly + ", starList=" + this.starList + ", stars=" + this.stars + ", stayTypes=" + this.stayTypes + ", structureTypes=" + this.structureTypes + ", theme=" + this.theme + ", travelerType=" + this.travelerType + ", unmappedFilters=" + this.unmappedFilters + ", vipOnly=" + this.vipOnly + ")";
    }

    @NotNull
    /* renamed from: u */
    public final AbstractC46506w0<StarRangeInput> m162072u() {
        return this.stars;
    }

    @NotNull
    /* renamed from: v */
    public final AbstractC46506w0<List<sm3>> m162073v() {
        return this.stayTypes;
    }

    @NotNull
    /* renamed from: w */
    public final AbstractC46506w0<List<bn3>> m162074w() {
        return this.structureTypes;
    }

    @NotNull
    /* renamed from: x */
    public final AbstractC46506w0<String> m162075x() {
        return this.theme;
    }

    @NotNull
    /* renamed from: y */
    public final AbstractC46506w0<List<gp3>> m162076y() {
        return this.travelerType;
    }

    @NotNull
    /* renamed from: z */
    public final AbstractC46506w0<List<UnmappedFilterInput>> m162077z() {
        return this.unmappedFilters;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PropertySearchFiltersInput(@NotNull AbstractC46506w0<? extends List<? extends r03>> accessibility, @NotNull AbstractC46506w0<? extends List<? extends EnumC47198ck>> agencyBusinessModels, @NotNull AbstractC46506w0<? extends List<? extends s03>> amenities, @NotNull AbstractC46506w0<? extends List<Integer>> bedroomFilter, @NotNull AbstractC46506w0<String> chain, @NotNull AbstractC46506w0<? extends List<? extends r00>> cleaningAndSafetyPractices, @NotNull AbstractC46506w0<? extends List<? extends b20>> commissionTiers, @NotNull AbstractC46506w0<? extends List<? extends sc0>> deals, @NotNull AbstractC46506w0<? extends List<? extends y82>> mealPlan, @NotNull AbstractC46506w0<String> neighborhood, @NotNull AbstractC46506w0<? extends List<? extends tq2>> paymentType, @NotNull AbstractC46506w0<String> poi, @NotNull AbstractC46506w0<PriceRangeInput> price, @NotNull AbstractC46506w0<? extends List<Integer>> priceBuckets, @NotNull AbstractC46506w0<String> propertyName, @NotNull AbstractC46506w0<? extends List<? extends j33>> propertyStyles, @NotNull AbstractC46506w0<ReviewScoreRangeInput> reviewScore, @NotNull AbstractC46506w0<? extends List<String>> rewards, @NotNull AbstractC46506w0<Boolean> showAvailableOnly, @NotNull AbstractC46506w0<? extends List<Double>> starList, @NotNull AbstractC46506w0<StarRangeInput> stars, @NotNull AbstractC46506w0<? extends List<? extends sm3>> stayTypes, @NotNull AbstractC46506w0<? extends List<? extends bn3>> structureTypes, @NotNull AbstractC46506w0<String> theme, @NotNull AbstractC46506w0<? extends List<? extends gp3>> travelerType, @NotNull AbstractC46506w0<? extends List<UnmappedFilterInput>> unmappedFilters, @NotNull AbstractC46506w0<Boolean> vipOnly) {
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        Intrinsics.checkNotNullParameter(agencyBusinessModels, "agencyBusinessModels");
        Intrinsics.checkNotNullParameter(amenities, "amenities");
        Intrinsics.checkNotNullParameter(bedroomFilter, "bedroomFilter");
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(cleaningAndSafetyPractices, "cleaningAndSafetyPractices");
        Intrinsics.checkNotNullParameter(commissionTiers, "commissionTiers");
        Intrinsics.checkNotNullParameter(deals, "deals");
        Intrinsics.checkNotNullParameter(mealPlan, "mealPlan");
        Intrinsics.checkNotNullParameter(neighborhood, "neighborhood");
        Intrinsics.checkNotNullParameter(paymentType, "paymentType");
        Intrinsics.checkNotNullParameter(poi, "poi");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(priceBuckets, "priceBuckets");
        Intrinsics.checkNotNullParameter(propertyName, "propertyName");
        Intrinsics.checkNotNullParameter(propertyStyles, "propertyStyles");
        Intrinsics.checkNotNullParameter(reviewScore, "reviewScore");
        Intrinsics.checkNotNullParameter(rewards, "rewards");
        Intrinsics.checkNotNullParameter(showAvailableOnly, "showAvailableOnly");
        Intrinsics.checkNotNullParameter(starList, "starList");
        Intrinsics.checkNotNullParameter(stars, "stars");
        Intrinsics.checkNotNullParameter(stayTypes, "stayTypes");
        Intrinsics.checkNotNullParameter(structureTypes, "structureTypes");
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(travelerType, "travelerType");
        Intrinsics.checkNotNullParameter(unmappedFilters, "unmappedFilters");
        Intrinsics.checkNotNullParameter(vipOnly, "vipOnly");
        this.accessibility = accessibility;
        this.agencyBusinessModels = agencyBusinessModels;
        this.amenities = amenities;
        this.bedroomFilter = bedroomFilter;
        this.chain = chain;
        this.cleaningAndSafetyPractices = cleaningAndSafetyPractices;
        this.commissionTiers = commissionTiers;
        this.deals = deals;
        this.mealPlan = mealPlan;
        this.neighborhood = neighborhood;
        this.paymentType = paymentType;
        this.poi = poi;
        this.price = price;
        this.priceBuckets = priceBuckets;
        this.propertyName = propertyName;
        this.propertyStyles = propertyStyles;
        this.reviewScore = reviewScore;
        this.rewards = rewards;
        this.showAvailableOnly = showAvailableOnly;
        this.starList = starList;
        this.stars = stars;
        this.stayTypes = stayTypes;
        this.structureTypes = structureTypes;
        this.theme = theme;
        this.travelerType = travelerType;
        this.unmappedFilters = unmappedFilters;
        this.vipOnly = vipOnly;
    }

    public /* synthetic */ PropertySearchFiltersInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, AbstractC46506w0 abstractC46506w09, AbstractC46506w0 abstractC46506w010, AbstractC46506w0 abstractC46506w011, AbstractC46506w0 abstractC46506w012, AbstractC46506w0 abstractC46506w013, AbstractC46506w0 abstractC46506w014, AbstractC46506w0 abstractC46506w015, AbstractC46506w0 abstractC46506w016, AbstractC46506w0 abstractC46506w017, AbstractC46506w0 abstractC46506w018, AbstractC46506w0 abstractC46506w019, AbstractC46506w0 abstractC46506w020, AbstractC46506w0 abstractC46506w021, AbstractC46506w0 abstractC46506w022, AbstractC46506w0 abstractC46506w023, AbstractC46506w0 abstractC46506w024, AbstractC46506w0 abstractC46506w025, AbstractC46506w0 abstractC46506w026, AbstractC46506w0 abstractC46506w027, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w07, (i14 & 128) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w08, (i14 & 256) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w09, (i14 & 512) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w010, (i14 & 1024) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w011, (i14 & 2048) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w012, (i14 & 4096) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w013, (i14 & Segment.SIZE) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w014, (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w015, (i14 & 32768) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w016, (i14 & 65536) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w017, (i14 & 131072) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w018, (i14 & 262144) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w019, (i14 & 524288) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w020, (i14 & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w021, (i14 & 2097152) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w022, (i14 & 4194304) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w023, (i14 & 8388608) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w024, (i14 & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w025, (i14 & 33554432) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w026, (i14 & 67108864) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w027);
    }
}
