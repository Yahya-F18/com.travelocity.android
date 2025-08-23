package com.expedia.bookings.apollographql;

import com.expedia.bookings.apollographql.adapter.MerchandisingCampaignOffersQuery_ResponseAdapter;
import com.expedia.bookings.apollographql.adapter.MerchandisingCampaignOffersQuery_VariablesAdapter;
import com.expedia.bookings.apollographql.fragment.OfferDataFragment;
import com.expedia.bookings.apollographql.selections.MerchandisingCampaignOffersQuerySelections;
import com.expedia.bookings.apollographql.type.ContextInput;
import com.expedia.bookings.apollographql.type.Query;
import com.expedia.bookings.apollographql.type.RecommendedType;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: MerchandisingCampaignOffersQuery.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0086\b\u0018\u0000 32\b\u0012\u0004\u0012\u00020\u00020\u0001:\r456789:;<=>?3B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J \u0010!\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\u0005HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0018\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005HÆ\u0003¢\u0006\u0004\b#\u0010\"JF\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\u00052\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005HÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b&\u0010\u000eJ\u0010\u0010(\u001a\u00020'HÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010,\u001a\u00020\t2\b\u0010+\u001a\u0004\u0018\u00010*HÖ\u0003¢\u0006\u0004\b,\u0010-R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010.\u001a\u0004\b/\u0010 R'\u0010\b\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b\b\u00100\u001a\u0004\b1\u0010\"R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00058\u0006¢\u0006\f\n\u0004\b\n\u00100\u001a\u0004\b2\u0010\"¨\u0006@"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery;", "Lma/y0;", "Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Data;", "Lcom/expedia/bookings/apollographql/type/ContextInput;", "context", "Lma/w0;", "", "", "campaignIds", "", "includeDeals", "<init>", "(Lcom/expedia/bookings/apollographql/type/ContextInput;Lma/w0;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "component1", "()Lcom/expedia/bookings/apollographql/type/ContextInput;", "component2", "()Lma/w0;", "component3", "copy", "(Lcom/expedia/bookings/apollographql/type/ContextInput;Lma/w0;Lma/w0;)Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/type/ContextInput;", "getContext", "Lma/w0;", "getCampaignIds", "getIncludeDeals", "Companion", "Data", "CampaignRecommendations", "Campaign", "Description", "Offer", "OnDestinationOfferItem", "Image", "LodgingOffer", "OnHotelOfferItem", "Image1", "DiscountBadge", "LodgingOffer1", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class MerchandisingCampaignOffersQuery implements InterfaceC46510y0<Data> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String OPERATION_ID = "799e96d6a8b7508ac65694ed35da370a1eb1eb4bcf65df6047ba8f00db9ef7a2";

    @NotNull
    public static final String OPERATION_NAME = "MerchandisingCampaignOffers";

    @NotNull
    private final AbstractC46506w0<List<String>> campaignIds;

    @NotNull
    private final ContextInput context;

    @NotNull
    private final AbstractC46506w0<Boolean> includeDeals;

    /* compiled from: MerchandisingCampaignOffersQuery.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003JM\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Campaign;", "", "id", "", "headline", "description", "Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Description;", "termsAndConditions", "recommendedType", "Lcom/expedia/bookings/apollographql/type/RecommendedType;", "offers", "", "Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Offer;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Description;Ljava/lang/String;Lcom/expedia/bookings/apollographql/type/RecommendedType;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getHeadline", "getDescription", "()Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Description;", "getTermsAndConditions", "getRecommendedType", "()Lcom/expedia/bookings/apollographql/type/RecommendedType;", "getOffers", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Campaign {

        @NotNull
        private final Description description;

        @NotNull
        private final String headline;

        @NotNull
        private final String id;
        private final List<Offer> offers;

        @NotNull
        private final RecommendedType recommendedType;

        @NotNull
        private final String termsAndConditions;

        public Campaign(@NotNull String id4, @NotNull String headline, @NotNull Description description, @NotNull String termsAndConditions, @NotNull RecommendedType recommendedType, List<Offer> list) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(headline, "headline");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(termsAndConditions, "termsAndConditions");
            Intrinsics.checkNotNullParameter(recommendedType, "recommendedType");
            this.id = id4;
            this.headline = headline;
            this.description = description;
            this.termsAndConditions = termsAndConditions;
            this.recommendedType = recommendedType;
            this.offers = list;
        }

        public static /* synthetic */ Campaign copy$default(Campaign campaign, String str, String str2, Description description, String str3, RecommendedType recommendedType, List list, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = campaign.id;
            }
            if ((i14 & 2) != 0) {
                str2 = campaign.headline;
            }
            if ((i14 & 4) != 0) {
                description = campaign.description;
            }
            if ((i14 & 8) != 0) {
                str3 = campaign.termsAndConditions;
            }
            if ((i14 & 16) != 0) {
                recommendedType = campaign.recommendedType;
            }
            if ((i14 & 32) != 0) {
                list = campaign.offers;
            }
            RecommendedType recommendedType2 = recommendedType;
            List list2 = list;
            return campaign.copy(str, str2, description, str3, recommendedType2, list2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getHeadline() {
            return this.headline;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final Description getDescription() {
            return this.description;
        }

        @NotNull
        /* renamed from: component4, reason: from getter */
        public final String getTermsAndConditions() {
            return this.termsAndConditions;
        }

        @NotNull
        /* renamed from: component5, reason: from getter */
        public final RecommendedType getRecommendedType() {
            return this.recommendedType;
        }

        public final List<Offer> component6() {
            return this.offers;
        }

        @NotNull
        public final Campaign copy(@NotNull String id4, @NotNull String headline, @NotNull Description description, @NotNull String termsAndConditions, @NotNull RecommendedType recommendedType, List<Offer> offers) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(headline, "headline");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(termsAndConditions, "termsAndConditions");
            Intrinsics.checkNotNullParameter(recommendedType, "recommendedType");
            return new Campaign(id4, headline, description, termsAndConditions, recommendedType, offers);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Campaign)) {
                return false;
            }
            Campaign campaign = (Campaign) other;
            return Intrinsics.m123810e(this.id, campaign.id) && Intrinsics.m123810e(this.headline, campaign.headline) && Intrinsics.m123810e(this.description, campaign.description) && Intrinsics.m123810e(this.termsAndConditions, campaign.termsAndConditions) && this.recommendedType == campaign.recommendedType && Intrinsics.m123810e(this.offers, campaign.offers);
        }

        @NotNull
        public final Description getDescription() {
            return this.description;
        }

        @NotNull
        public final String getHeadline() {
            return this.headline;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        public final List<Offer> getOffers() {
            return this.offers;
        }

        @NotNull
        public final RecommendedType getRecommendedType() {
            return this.recommendedType;
        }

        @NotNull
        public final String getTermsAndConditions() {
            return this.termsAndConditions;
        }

        public int hashCode() {
            int iHashCode = ((((((((this.id.hashCode() * 31) + this.headline.hashCode()) * 31) + this.description.hashCode()) * 31) + this.termsAndConditions.hashCode()) * 31) + this.recommendedType.hashCode()) * 31;
            List<Offer> list = this.offers;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        @NotNull
        public String toString() {
            return "Campaign(id=" + this.id + ", headline=" + this.headline + ", description=" + this.description + ", termsAndConditions=" + this.termsAndConditions + ", recommendedType=" + this.recommendedType + ", offers=" + this.offers + ")";
        }
    }

    /* compiled from: MerchandisingCampaignOffersQuery.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$CampaignRecommendations;", "", "campaigns", "", "Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Campaign;", "<init>", "(Ljava/util/List;)V", "getCampaigns", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class CampaignRecommendations {

        @NotNull
        private final List<Campaign> campaigns;

        public CampaignRecommendations(@NotNull List<Campaign> campaigns) {
            Intrinsics.checkNotNullParameter(campaigns, "campaigns");
            this.campaigns = campaigns;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CampaignRecommendations copy$default(CampaignRecommendations campaignRecommendations, List list, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                list = campaignRecommendations.campaigns;
            }
            return campaignRecommendations.copy(list);
        }

        @NotNull
        public final List<Campaign> component1() {
            return this.campaigns;
        }

        @NotNull
        public final CampaignRecommendations copy(@NotNull List<Campaign> campaigns) {
            Intrinsics.checkNotNullParameter(campaigns, "campaigns");
            return new CampaignRecommendations(campaigns);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CampaignRecommendations) && Intrinsics.m123810e(this.campaigns, ((CampaignRecommendations) other).campaigns);
        }

        @NotNull
        public final List<Campaign> getCampaigns() {
            return this.campaigns;
        }

        public int hashCode() {
            return this.campaigns.hashCode();
        }

        @NotNull
        public String toString() {
            return "CampaignRecommendations(campaigns=" + this.campaigns + ")";
        }
    }

    /* compiled from: MerchandisingCampaignOffersQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Companion;", "", "<init>", "()V", "OPERATION_ID", "", "OPERATION_DOCUMENT", "getOPERATION_DOCUMENT", "()Ljava/lang/String;", "OPERATION_NAME", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getOPERATION_DOCUMENT() {
            return "query MerchandisingCampaignOffers($context: ContextInput!, $campaignIds: [String], $includeDeals: Boolean) { campaignRecommendations(context: $context, campaignIds: $campaignIds, includeDeals: $includeDeals) { campaigns { id headline description { long } termsAndConditions recommendedType offers { __typename ... on DestinationOfferItem { name image { url } dates lodgingOffer { __typename ...OfferDataFragment } } ... on HotelOfferItem { name image { url } discountBadge { text } lodgingOffer { __typename ...OfferDataFragment } starRating guestReviewRatingQualifierText guestReviewCount vipMessage dates location } } } } }  fragment OfferPriceFragment on OfferPrice { value qualifierText }  fragment DestinationActionLinkFragment on OfferActionLink { href text }  fragment OfferDataFragment on OfferData { price { __typename ...OfferPriceFragment } strikeThroughPrice { __typename ...OfferPriceFragment } actionLink { __typename ...DestinationActionLinkFragment } }";
        }

        private Companion() {
        }
    }

    /* compiled from: MerchandisingCampaignOffersQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Data;", "Lma/y0$a;", "Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$CampaignRecommendations;", "campaignRecommendations", "<init>", "(Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$CampaignRecommendations;)V", "component1", "()Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$CampaignRecommendations;", "copy", "(Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$CampaignRecommendations;)Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Data;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$CampaignRecommendations;", "getCampaignRecommendations", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Data implements InterfaceC46510y0.a {
        private final CampaignRecommendations campaignRecommendations;

        public Data(CampaignRecommendations campaignRecommendations) {
            this.campaignRecommendations = campaignRecommendations;
        }

        public static /* synthetic */ Data copy$default(Data data, CampaignRecommendations campaignRecommendations, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                campaignRecommendations = data.campaignRecommendations;
            }
            return data.copy(campaignRecommendations);
        }

        /* renamed from: component1, reason: from getter */
        public final CampaignRecommendations getCampaignRecommendations() {
            return this.campaignRecommendations;
        }

        @NotNull
        public final Data copy(CampaignRecommendations campaignRecommendations) {
            return new Data(campaignRecommendations);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.campaignRecommendations, ((Data) other).campaignRecommendations);
        }

        public final CampaignRecommendations getCampaignRecommendations() {
            return this.campaignRecommendations;
        }

        public int hashCode() {
            CampaignRecommendations campaignRecommendations = this.campaignRecommendations;
            if (campaignRecommendations == null) {
                return 0;
            }
            return campaignRecommendations.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(campaignRecommendations=" + this.campaignRecommendations + ")";
        }
    }

    /* compiled from: MerchandisingCampaignOffersQuery.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Description;", "", "long", "", "<init>", "(Ljava/lang/String;)V", "getLong", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Description {
        private final String long;

        public Description(String str) {
            this.long = str;
        }

        public static /* synthetic */ Description copy$default(Description description, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = description.long;
            }
            return description.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getLong() {
            return this.long;
        }

        @NotNull
        public final Description copy(String str) {
            return new Description(str);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Description) && Intrinsics.m123810e(this.long, ((Description) other).long);
        }

        public final String getLong() {
            return this.long;
        }

        public int hashCode() {
            String str = this.long;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "Description(long=" + this.long + ")";
        }
    }

    /* compiled from: MerchandisingCampaignOffersQuery.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$DiscountBadge;", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class DiscountBadge {
        private final String text;

        public DiscountBadge(String str) {
            this.text = str;
        }

        public static /* synthetic */ DiscountBadge copy$default(DiscountBadge discountBadge, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = discountBadge.text;
            }
            return discountBadge.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @NotNull
        public final DiscountBadge copy(String text) {
            return new DiscountBadge(text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DiscountBadge) && Intrinsics.m123810e(this.text, ((DiscountBadge) other).text);
        }

        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            String str = this.text;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "DiscountBadge(text=" + this.text + ")";
        }
    }

    /* compiled from: MerchandisingCampaignOffersQuery.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Image;", "", "url", "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Image {

        @NotNull
        private final String url;

        public Image(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
        }

        public static /* synthetic */ Image copy$default(Image image, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = image.url;
            }
            return image.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @NotNull
        public final Image copy(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new Image(url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Image) && Intrinsics.m123810e(this.url, ((Image) other).url);
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        @NotNull
        public String toString() {
            return "Image(url=" + this.url + ")";
        }
    }

    /* compiled from: MerchandisingCampaignOffersQuery.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Image1;", "", "url", "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Image1 {

        @NotNull
        private final String url;

        public Image1(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
        }

        public static /* synthetic */ Image1 copy$default(Image1 image1, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = image1.url;
            }
            return image1.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @NotNull
        public final Image1 copy(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new Image1(url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Image1) && Intrinsics.m123810e(this.url, ((Image1) other).url);
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        @NotNull
        public String toString() {
            return "Image1(url=" + this.url + ")";
        }
    }

    /* compiled from: MerchandisingCampaignOffersQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$LodgingOffer;", "", "__typename", "", "offerDataFragment", "Lcom/expedia/bookings/apollographql/fragment/OfferDataFragment;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/OfferDataFragment;)V", "get__typename", "()Ljava/lang/String;", "getOfferDataFragment", "()Lcom/expedia/bookings/apollographql/fragment/OfferDataFragment;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class LodgingOffer {

        @NotNull
        private final String __typename;

        @NotNull
        private final OfferDataFragment offerDataFragment;

        public LodgingOffer(@NotNull String __typename, @NotNull OfferDataFragment offerDataFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(offerDataFragment, "offerDataFragment");
            this.__typename = __typename;
            this.offerDataFragment = offerDataFragment;
        }

        public static /* synthetic */ LodgingOffer copy$default(LodgingOffer lodgingOffer, String str, OfferDataFragment offerDataFragment, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = lodgingOffer.__typename;
            }
            if ((i14 & 2) != 0) {
                offerDataFragment = lodgingOffer.offerDataFragment;
            }
            return lodgingOffer.copy(str, offerDataFragment);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final OfferDataFragment getOfferDataFragment() {
            return this.offerDataFragment;
        }

        @NotNull
        public final LodgingOffer copy(@NotNull String __typename, @NotNull OfferDataFragment offerDataFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(offerDataFragment, "offerDataFragment");
            return new LodgingOffer(__typename, offerDataFragment);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LodgingOffer)) {
                return false;
            }
            LodgingOffer lodgingOffer = (LodgingOffer) other;
            return Intrinsics.m123810e(this.__typename, lodgingOffer.__typename) && Intrinsics.m123810e(this.offerDataFragment, lodgingOffer.offerDataFragment);
        }

        @NotNull
        public final OfferDataFragment getOfferDataFragment() {
            return this.offerDataFragment;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.offerDataFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "LodgingOffer(__typename=" + this.__typename + ", offerDataFragment=" + this.offerDataFragment + ")";
        }
    }

    /* compiled from: MerchandisingCampaignOffersQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$LodgingOffer1;", "", "__typename", "", "offerDataFragment", "Lcom/expedia/bookings/apollographql/fragment/OfferDataFragment;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/OfferDataFragment;)V", "get__typename", "()Ljava/lang/String;", "getOfferDataFragment", "()Lcom/expedia/bookings/apollographql/fragment/OfferDataFragment;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class LodgingOffer1 {

        @NotNull
        private final String __typename;

        @NotNull
        private final OfferDataFragment offerDataFragment;

        public LodgingOffer1(@NotNull String __typename, @NotNull OfferDataFragment offerDataFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(offerDataFragment, "offerDataFragment");
            this.__typename = __typename;
            this.offerDataFragment = offerDataFragment;
        }

        public static /* synthetic */ LodgingOffer1 copy$default(LodgingOffer1 lodgingOffer1, String str, OfferDataFragment offerDataFragment, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = lodgingOffer1.__typename;
            }
            if ((i14 & 2) != 0) {
                offerDataFragment = lodgingOffer1.offerDataFragment;
            }
            return lodgingOffer1.copy(str, offerDataFragment);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final OfferDataFragment getOfferDataFragment() {
            return this.offerDataFragment;
        }

        @NotNull
        public final LodgingOffer1 copy(@NotNull String __typename, @NotNull OfferDataFragment offerDataFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(offerDataFragment, "offerDataFragment");
            return new LodgingOffer1(__typename, offerDataFragment);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LodgingOffer1)) {
                return false;
            }
            LodgingOffer1 lodgingOffer1 = (LodgingOffer1) other;
            return Intrinsics.m123810e(this.__typename, lodgingOffer1.__typename) && Intrinsics.m123810e(this.offerDataFragment, lodgingOffer1.offerDataFragment);
        }

        @NotNull
        public final OfferDataFragment getOfferDataFragment() {
            return this.offerDataFragment;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.offerDataFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "LodgingOffer1(__typename=" + this.__typename + ", offerDataFragment=" + this.offerDataFragment + ")";
        }
    }

    /* compiled from: MerchandisingCampaignOffersQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Offer;", "", "__typename", "", "onDestinationOfferItem", "Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$OnDestinationOfferItem;", "onHotelOfferItem", "Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$OnHotelOfferItem;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$OnDestinationOfferItem;Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$OnHotelOfferItem;)V", "get__typename", "()Ljava/lang/String;", "getOnDestinationOfferItem", "()Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$OnDestinationOfferItem;", "getOnHotelOfferItem", "()Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$OnHotelOfferItem;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Offer {

        @NotNull
        private final String __typename;
        private final OnDestinationOfferItem onDestinationOfferItem;
        private final OnHotelOfferItem onHotelOfferItem;

        public Offer(@NotNull String __typename, OnDestinationOfferItem onDestinationOfferItem, OnHotelOfferItem onHotelOfferItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onDestinationOfferItem = onDestinationOfferItem;
            this.onHotelOfferItem = onHotelOfferItem;
        }

        public static /* synthetic */ Offer copy$default(Offer offer, String str, OnDestinationOfferItem onDestinationOfferItem, OnHotelOfferItem onHotelOfferItem, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = offer.__typename;
            }
            if ((i14 & 2) != 0) {
                onDestinationOfferItem = offer.onDestinationOfferItem;
            }
            if ((i14 & 4) != 0) {
                onHotelOfferItem = offer.onHotelOfferItem;
            }
            return offer.copy(str, onDestinationOfferItem, onHotelOfferItem);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        /* renamed from: component2, reason: from getter */
        public final OnDestinationOfferItem getOnDestinationOfferItem() {
            return this.onDestinationOfferItem;
        }

        /* renamed from: component3, reason: from getter */
        public final OnHotelOfferItem getOnHotelOfferItem() {
            return this.onHotelOfferItem;
        }

        @NotNull
        public final Offer copy(@NotNull String __typename, OnDestinationOfferItem onDestinationOfferItem, OnHotelOfferItem onHotelOfferItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            return new Offer(__typename, onDestinationOfferItem, onHotelOfferItem);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Offer)) {
                return false;
            }
            Offer offer = (Offer) other;
            return Intrinsics.m123810e(this.__typename, offer.__typename) && Intrinsics.m123810e(this.onDestinationOfferItem, offer.onDestinationOfferItem) && Intrinsics.m123810e(this.onHotelOfferItem, offer.onHotelOfferItem);
        }

        public final OnDestinationOfferItem getOnDestinationOfferItem() {
            return this.onDestinationOfferItem;
        }

        public final OnHotelOfferItem getOnHotelOfferItem() {
            return this.onHotelOfferItem;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnDestinationOfferItem onDestinationOfferItem = this.onDestinationOfferItem;
            int iHashCode2 = (iHashCode + (onDestinationOfferItem == null ? 0 : onDestinationOfferItem.hashCode())) * 31;
            OnHotelOfferItem onHotelOfferItem = this.onHotelOfferItem;
            return iHashCode2 + (onHotelOfferItem != null ? onHotelOfferItem.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Offer(__typename=" + this.__typename + ", onDestinationOfferItem=" + this.onDestinationOfferItem + ", onHotelOfferItem=" + this.onHotelOfferItem + ")";
        }
    }

    /* compiled from: MerchandisingCampaignOffersQuery.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J5\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$OnDestinationOfferItem;", "", "name", "", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Image;", "dates", "lodgingOffer", "Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$LodgingOffer;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Image;Ljava/lang/String;Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$LodgingOffer;)V", "getName", "()Ljava/lang/String;", "getImage", "()Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Image;", "getDates", "getLodgingOffer", "()Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$LodgingOffer;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class OnDestinationOfferItem {
        private final String dates;

        @NotNull
        private final Image image;
        private final LodgingOffer lodgingOffer;

        @NotNull
        private final String name;

        public OnDestinationOfferItem(@NotNull String name, @NotNull Image image, String str, LodgingOffer lodgingOffer) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(image, "image");
            this.name = name;
            this.image = image;
            this.dates = str;
            this.lodgingOffer = lodgingOffer;
        }

        public static /* synthetic */ OnDestinationOfferItem copy$default(OnDestinationOfferItem onDestinationOfferItem, String str, Image image, String str2, LodgingOffer lodgingOffer, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = onDestinationOfferItem.name;
            }
            if ((i14 & 2) != 0) {
                image = onDestinationOfferItem.image;
            }
            if ((i14 & 4) != 0) {
                str2 = onDestinationOfferItem.dates;
            }
            if ((i14 & 8) != 0) {
                lodgingOffer = onDestinationOfferItem.lodgingOffer;
            }
            return onDestinationOfferItem.copy(str, image, str2, lodgingOffer);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final Image getImage() {
            return this.image;
        }

        /* renamed from: component3, reason: from getter */
        public final String getDates() {
            return this.dates;
        }

        /* renamed from: component4, reason: from getter */
        public final LodgingOffer getLodgingOffer() {
            return this.lodgingOffer;
        }

        @NotNull
        public final OnDestinationOfferItem copy(@NotNull String name, @NotNull Image image, String dates, LodgingOffer lodgingOffer) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(image, "image");
            return new OnDestinationOfferItem(name, image, dates, lodgingOffer);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnDestinationOfferItem)) {
                return false;
            }
            OnDestinationOfferItem onDestinationOfferItem = (OnDestinationOfferItem) other;
            return Intrinsics.m123810e(this.name, onDestinationOfferItem.name) && Intrinsics.m123810e(this.image, onDestinationOfferItem.image) && Intrinsics.m123810e(this.dates, onDestinationOfferItem.dates) && Intrinsics.m123810e(this.lodgingOffer, onDestinationOfferItem.lodgingOffer);
        }

        public final String getDates() {
            return this.dates;
        }

        @NotNull
        public final Image getImage() {
            return this.image;
        }

        public final LodgingOffer getLodgingOffer() {
            return this.lodgingOffer;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            int iHashCode = ((this.name.hashCode() * 31) + this.image.hashCode()) * 31;
            String str = this.dates;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            LodgingOffer lodgingOffer = this.lodgingOffer;
            return iHashCode2 + (lodgingOffer != null ? lodgingOffer.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnDestinationOfferItem(name=" + this.name + ", image=" + this.image + ", dates=" + this.dates + ", lodgingOffer=" + this.lodgingOffer + ")";
        }
    }

    /* compiled from: MerchandisingCampaignOffersQuery.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001cJ\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0082\u0001\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010.J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u000203HÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0014¨\u00065"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$OnHotelOfferItem;", "", "name", "", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Image1;", "discountBadge", "Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$DiscountBadge;", "lodgingOffer", "Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$LodgingOffer1;", "starRating", "", "guestReviewRatingQualifierText", "guestReviewCount", "vipMessage", "dates", "location", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Image1;Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$DiscountBadge;Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$LodgingOffer1;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getImage", "()Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Image1;", "getDiscountBadge", "()Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$DiscountBadge;", "getLodgingOffer", "()Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$LodgingOffer1;", "getStarRating", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getGuestReviewRatingQualifierText", "getGuestReviewCount", "getVipMessage", "getDates", "getLocation", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Image1;Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$DiscountBadge;Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$LodgingOffer1;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$OnHotelOfferItem;", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class OnHotelOfferItem {
        private final String dates;
        private final DiscountBadge discountBadge;
        private final String guestReviewCount;
        private final String guestReviewRatingQualifierText;

        @NotNull
        private final Image1 image;
        private final String location;
        private final LodgingOffer1 lodgingOffer;

        @NotNull
        private final String name;
        private final Double starRating;
        private final String vipMessage;

        public OnHotelOfferItem(@NotNull String name, @NotNull Image1 image, DiscountBadge discountBadge, LodgingOffer1 lodgingOffer1, Double d14, String str, String str2, String str3, String str4, String str5) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(image, "image");
            this.name = name;
            this.image = image;
            this.discountBadge = discountBadge;
            this.lodgingOffer = lodgingOffer1;
            this.starRating = d14;
            this.guestReviewRatingQualifierText = str;
            this.guestReviewCount = str2;
            this.vipMessage = str3;
            this.dates = str4;
            this.location = str5;
        }

        public static /* synthetic */ OnHotelOfferItem copy$default(OnHotelOfferItem onHotelOfferItem, String str, Image1 image1, DiscountBadge discountBadge, LodgingOffer1 lodgingOffer1, Double d14, String str2, String str3, String str4, String str5, String str6, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = onHotelOfferItem.name;
            }
            if ((i14 & 2) != 0) {
                image1 = onHotelOfferItem.image;
            }
            if ((i14 & 4) != 0) {
                discountBadge = onHotelOfferItem.discountBadge;
            }
            if ((i14 & 8) != 0) {
                lodgingOffer1 = onHotelOfferItem.lodgingOffer;
            }
            if ((i14 & 16) != 0) {
                d14 = onHotelOfferItem.starRating;
            }
            if ((i14 & 32) != 0) {
                str2 = onHotelOfferItem.guestReviewRatingQualifierText;
            }
            if ((i14 & 64) != 0) {
                str3 = onHotelOfferItem.guestReviewCount;
            }
            if ((i14 & 128) != 0) {
                str4 = onHotelOfferItem.vipMessage;
            }
            if ((i14 & 256) != 0) {
                str5 = onHotelOfferItem.dates;
            }
            if ((i14 & 512) != 0) {
                str6 = onHotelOfferItem.location;
            }
            String str7 = str5;
            String str8 = str6;
            String str9 = str3;
            String str10 = str4;
            Double d15 = d14;
            String str11 = str2;
            return onHotelOfferItem.copy(str, image1, discountBadge, lodgingOffer1, d15, str11, str9, str10, str7, str8);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* renamed from: component10, reason: from getter */
        public final String getLocation() {
            return this.location;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final Image1 getImage() {
            return this.image;
        }

        /* renamed from: component3, reason: from getter */
        public final DiscountBadge getDiscountBadge() {
            return this.discountBadge;
        }

        /* renamed from: component4, reason: from getter */
        public final LodgingOffer1 getLodgingOffer() {
            return this.lodgingOffer;
        }

        /* renamed from: component5, reason: from getter */
        public final Double getStarRating() {
            return this.starRating;
        }

        /* renamed from: component6, reason: from getter */
        public final String getGuestReviewRatingQualifierText() {
            return this.guestReviewRatingQualifierText;
        }

        /* renamed from: component7, reason: from getter */
        public final String getGuestReviewCount() {
            return this.guestReviewCount;
        }

        /* renamed from: component8, reason: from getter */
        public final String getVipMessage() {
            return this.vipMessage;
        }

        /* renamed from: component9, reason: from getter */
        public final String getDates() {
            return this.dates;
        }

        @NotNull
        public final OnHotelOfferItem copy(@NotNull String name, @NotNull Image1 image, DiscountBadge discountBadge, LodgingOffer1 lodgingOffer, Double starRating, String guestReviewRatingQualifierText, String guestReviewCount, String vipMessage, String dates, String location) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(image, "image");
            return new OnHotelOfferItem(name, image, discountBadge, lodgingOffer, starRating, guestReviewRatingQualifierText, guestReviewCount, vipMessage, dates, location);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnHotelOfferItem)) {
                return false;
            }
            OnHotelOfferItem onHotelOfferItem = (OnHotelOfferItem) other;
            return Intrinsics.m123810e(this.name, onHotelOfferItem.name) && Intrinsics.m123810e(this.image, onHotelOfferItem.image) && Intrinsics.m123810e(this.discountBadge, onHotelOfferItem.discountBadge) && Intrinsics.m123810e(this.lodgingOffer, onHotelOfferItem.lodgingOffer) && Intrinsics.m123810e(this.starRating, onHotelOfferItem.starRating) && Intrinsics.m123810e(this.guestReviewRatingQualifierText, onHotelOfferItem.guestReviewRatingQualifierText) && Intrinsics.m123810e(this.guestReviewCount, onHotelOfferItem.guestReviewCount) && Intrinsics.m123810e(this.vipMessage, onHotelOfferItem.vipMessage) && Intrinsics.m123810e(this.dates, onHotelOfferItem.dates) && Intrinsics.m123810e(this.location, onHotelOfferItem.location);
        }

        public final String getDates() {
            return this.dates;
        }

        public final DiscountBadge getDiscountBadge() {
            return this.discountBadge;
        }

        public final String getGuestReviewCount() {
            return this.guestReviewCount;
        }

        public final String getGuestReviewRatingQualifierText() {
            return this.guestReviewRatingQualifierText;
        }

        @NotNull
        public final Image1 getImage() {
            return this.image;
        }

        public final String getLocation() {
            return this.location;
        }

        public final LodgingOffer1 getLodgingOffer() {
            return this.lodgingOffer;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        public final Double getStarRating() {
            return this.starRating;
        }

        public final String getVipMessage() {
            return this.vipMessage;
        }

        public int hashCode() {
            int iHashCode = ((this.name.hashCode() * 31) + this.image.hashCode()) * 31;
            DiscountBadge discountBadge = this.discountBadge;
            int iHashCode2 = (iHashCode + (discountBadge == null ? 0 : discountBadge.hashCode())) * 31;
            LodgingOffer1 lodgingOffer1 = this.lodgingOffer;
            int iHashCode3 = (iHashCode2 + (lodgingOffer1 == null ? 0 : lodgingOffer1.hashCode())) * 31;
            Double d14 = this.starRating;
            int iHashCode4 = (iHashCode3 + (d14 == null ? 0 : d14.hashCode())) * 31;
            String str = this.guestReviewRatingQualifierText;
            int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.guestReviewCount;
            int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.vipMessage;
            int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.dates;
            int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.location;
            return iHashCode8 + (str5 != null ? str5.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnHotelOfferItem(name=" + this.name + ", image=" + this.image + ", discountBadge=" + this.discountBadge + ", lodgingOffer=" + this.lodgingOffer + ", starRating=" + this.starRating + ", guestReviewRatingQualifierText=" + this.guestReviewRatingQualifierText + ", guestReviewCount=" + this.guestReviewCount + ", vipMessage=" + this.vipMessage + ", dates=" + this.dates + ", location=" + this.location + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MerchandisingCampaignOffersQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<? extends List<String>> campaignIds, @NotNull AbstractC46506w0<Boolean> includeDeals) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(campaignIds, "campaignIds");
        Intrinsics.checkNotNullParameter(includeDeals, "includeDeals");
        this.context = context;
        this.campaignIds = campaignIds;
        this.includeDeals = includeDeals;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MerchandisingCampaignOffersQuery copy$default(MerchandisingCampaignOffersQuery merchandisingCampaignOffersQuery, ContextInput contextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            contextInput = merchandisingCampaignOffersQuery.context;
        }
        if ((i14 & 2) != 0) {
            abstractC46506w0 = merchandisingCampaignOffersQuery.campaignIds;
        }
        if ((i14 & 4) != 0) {
            abstractC46506w02 = merchandisingCampaignOffersQuery.includeDeals;
        }
        return merchandisingCampaignOffersQuery.copy(contextInput, abstractC46506w0, abstractC46506w02);
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(MerchandisingCampaignOffersQuery_ResponseAdapter.Data.INSTANCE, false, 1, null);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    public final AbstractC46506w0<List<String>> component2() {
        return this.campaignIds;
    }

    @NotNull
    public final AbstractC46506w0<Boolean> component3() {
        return this.includeDeals;
    }

    @NotNull
    public final MerchandisingCampaignOffersQuery copy(@NotNull ContextInput context, @NotNull AbstractC46506w0<? extends List<String>> campaignIds, @NotNull AbstractC46506w0<Boolean> includeDeals) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(campaignIds, "campaignIds");
        Intrinsics.checkNotNullParameter(includeDeals, "includeDeals");
        return new MerchandisingCampaignOffersQuery(context, campaignIds, includeDeals);
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String document() {
        return INSTANCE.getOPERATION_DOCUMENT();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MerchandisingCampaignOffersQuery)) {
            return false;
        }
        MerchandisingCampaignOffersQuery merchandisingCampaignOffersQuery = (MerchandisingCampaignOffersQuery) other;
        return Intrinsics.m123810e(this.context, merchandisingCampaignOffersQuery.context) && Intrinsics.m123810e(this.campaignIds, merchandisingCampaignOffersQuery.campaignIds) && Intrinsics.m123810e(this.includeDeals, merchandisingCampaignOffersQuery.includeDeals);
    }

    @NotNull
    public final AbstractC46506w0<List<String>> getCampaignIds() {
        return this.campaignIds;
    }

    @NotNull
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    public final AbstractC46506w0<Boolean> getIncludeDeals() {
        return this.includeDeals;
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.campaignIds.hashCode()) * 31) + this.includeDeals.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return OPERATION_ID;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return OPERATION_NAME;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", Query.INSTANCE.getType()).m146486e(MerchandisingCampaignOffersQuerySelections.INSTANCE.get__root()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        MerchandisingCampaignOffersQuery_VariablesAdapter.INSTANCE.serializeVariables(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "MerchandisingCampaignOffersQuery(context=" + this.context + ", campaignIds=" + this.campaignIds + ", includeDeals=" + this.includeDeals + ")";
    }

    public /* synthetic */ MerchandisingCampaignOffersQuery(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02);
    }
}
