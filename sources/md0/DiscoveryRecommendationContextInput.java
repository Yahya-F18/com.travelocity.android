package md0;

import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DiscoveryRecommendationContextInput.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0002\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0002¢\u0006\u0004\b\u0011\u0010\u0012J \u0001\u0010\u0013\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00022\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00022\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00022\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00022\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0002HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001fR\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\"\u0010\u001fR\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b#\u0010\u001fR\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b$\u0010\u001fR\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b%\u0010\u001fR\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001d\u001a\u0004\b&\u0010\u001fR\u001f\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001d\u001a\u0004\b'\u0010\u001f¨\u0006("}, m122960d2 = {"Lmd0/ri0;", "", "Lma/w0;", "Lmd0/rh0;", "destination", "", "displayedImageId", "Lmd0/fi0;", "lodging", "", "marketingChannelCode", "orderId", "Lmd0/xx1;", "outputLineOfBusiness", "pageId", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)Lmd0/ri0;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lma/w0;", "b", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.ri0, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class DiscoveryRecommendationContextInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<DiscoveryDestinationContextInput> destination;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> displayedImageId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<DiscoveryLodgingContextInput> lodging;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Integer> marketingChannelCode;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> orderId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<xx1> outputLineOfBusiness;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> pageId;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingContextInput> shoppingContext;

    public DiscoveryRecommendationContextInput() {
        this(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null);
    }

    /* renamed from: b */
    public static /* synthetic */ DiscoveryRecommendationContextInput m156790b(DiscoveryRecommendationContextInput discoveryRecommendationContextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC46506w0 = discoveryRecommendationContextInput.destination;
        }
        if ((i14 & 2) != 0) {
            abstractC46506w02 = discoveryRecommendationContextInput.displayedImageId;
        }
        if ((i14 & 4) != 0) {
            abstractC46506w03 = discoveryRecommendationContextInput.lodging;
        }
        if ((i14 & 8) != 0) {
            abstractC46506w04 = discoveryRecommendationContextInput.marketingChannelCode;
        }
        if ((i14 & 16) != 0) {
            abstractC46506w05 = discoveryRecommendationContextInput.orderId;
        }
        if ((i14 & 32) != 0) {
            abstractC46506w06 = discoveryRecommendationContextInput.outputLineOfBusiness;
        }
        if ((i14 & 64) != 0) {
            abstractC46506w07 = discoveryRecommendationContextInput.pageId;
        }
        if ((i14 & 128) != 0) {
            abstractC46506w08 = discoveryRecommendationContextInput.shoppingContext;
        }
        AbstractC46506w0 abstractC46506w09 = abstractC46506w07;
        AbstractC46506w0 abstractC46506w010 = abstractC46506w08;
        AbstractC46506w0 abstractC46506w011 = abstractC46506w05;
        AbstractC46506w0 abstractC46506w012 = abstractC46506w06;
        return discoveryRecommendationContextInput.m156791a(abstractC46506w0, abstractC46506w02, abstractC46506w03, abstractC46506w04, abstractC46506w011, abstractC46506w012, abstractC46506w09, abstractC46506w010);
    }

    @NotNull
    /* renamed from: a */
    public final DiscoveryRecommendationContextInput m156791a(@NotNull AbstractC46506w0<DiscoveryDestinationContextInput> destination, @NotNull AbstractC46506w0<String> displayedImageId, @NotNull AbstractC46506w0<DiscoveryLodgingContextInput> lodging, @NotNull AbstractC46506w0<Integer> marketingChannelCode, @NotNull AbstractC46506w0<String> orderId, @NotNull AbstractC46506w0<? extends xx1> outputLineOfBusiness, @NotNull AbstractC46506w0<String> pageId, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(displayedImageId, "displayedImageId");
        Intrinsics.checkNotNullParameter(lodging, "lodging");
        Intrinsics.checkNotNullParameter(marketingChannelCode, "marketingChannelCode");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(outputLineOfBusiness, "outputLineOfBusiness");
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        return new DiscoveryRecommendationContextInput(destination, displayedImageId, lodging, marketingChannelCode, orderId, outputLineOfBusiness, pageId, shoppingContext);
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<DiscoveryDestinationContextInput> m156792c() {
        return this.destination;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m156793d() {
        return this.displayedImageId;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<DiscoveryLodgingContextInput> m156794e() {
        return this.lodging;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiscoveryRecommendationContextInput)) {
            return false;
        }
        DiscoveryRecommendationContextInput discoveryRecommendationContextInput = (DiscoveryRecommendationContextInput) other;
        return Intrinsics.m123810e(this.destination, discoveryRecommendationContextInput.destination) && Intrinsics.m123810e(this.displayedImageId, discoveryRecommendationContextInput.displayedImageId) && Intrinsics.m123810e(this.lodging, discoveryRecommendationContextInput.lodging) && Intrinsics.m123810e(this.marketingChannelCode, discoveryRecommendationContextInput.marketingChannelCode) && Intrinsics.m123810e(this.orderId, discoveryRecommendationContextInput.orderId) && Intrinsics.m123810e(this.outputLineOfBusiness, discoveryRecommendationContextInput.outputLineOfBusiness) && Intrinsics.m123810e(this.pageId, discoveryRecommendationContextInput.pageId) && Intrinsics.m123810e(this.shoppingContext, discoveryRecommendationContextInput.shoppingContext);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<Integer> m156795f() {
        return this.marketingChannelCode;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<String> m156796g() {
        return this.orderId;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<xx1> m156797h() {
        return this.outputLineOfBusiness;
    }

    public int hashCode() {
        return (((((((((((((this.destination.hashCode() * 31) + this.displayedImageId.hashCode()) * 31) + this.lodging.hashCode()) * 31) + this.marketingChannelCode.hashCode()) * 31) + this.orderId.hashCode()) * 31) + this.outputLineOfBusiness.hashCode()) * 31) + this.pageId.hashCode()) * 31) + this.shoppingContext.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC46506w0<String> m156798i() {
        return this.pageId;
    }

    @NotNull
    /* renamed from: j */
    public final AbstractC46506w0<ShoppingContextInput> m156799j() {
        return this.shoppingContext;
    }

    @NotNull
    public String toString() {
        return "DiscoveryRecommendationContextInput(destination=" + this.destination + ", displayedImageId=" + this.displayedImageId + ", lodging=" + this.lodging + ", marketingChannelCode=" + this.marketingChannelCode + ", orderId=" + this.orderId + ", outputLineOfBusiness=" + this.outputLineOfBusiness + ", pageId=" + this.pageId + ", shoppingContext=" + this.shoppingContext + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DiscoveryRecommendationContextInput(@NotNull AbstractC46506w0<DiscoveryDestinationContextInput> destination, @NotNull AbstractC46506w0<String> displayedImageId, @NotNull AbstractC46506w0<DiscoveryLodgingContextInput> lodging, @NotNull AbstractC46506w0<Integer> marketingChannelCode, @NotNull AbstractC46506w0<String> orderId, @NotNull AbstractC46506w0<? extends xx1> outputLineOfBusiness, @NotNull AbstractC46506w0<String> pageId, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(displayedImageId, "displayedImageId");
        Intrinsics.checkNotNullParameter(lodging, "lodging");
        Intrinsics.checkNotNullParameter(marketingChannelCode, "marketingChannelCode");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(outputLineOfBusiness, "outputLineOfBusiness");
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        this.destination = destination;
        this.displayedImageId = displayedImageId;
        this.lodging = lodging;
        this.marketingChannelCode = marketingChannelCode;
        this.orderId = orderId;
        this.outputLineOfBusiness = outputLineOfBusiness;
        this.pageId = pageId;
        this.shoppingContext = shoppingContext;
    }

    public /* synthetic */ DiscoveryRecommendationContextInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w07, (i14 & 128) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w08);
    }
}
