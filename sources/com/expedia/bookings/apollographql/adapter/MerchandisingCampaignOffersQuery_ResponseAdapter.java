package com.expedia.bookings.apollographql.adapter;

import com.expedia.bookings.apollographql.MerchandisingCampaignOffersQuery;
import com.expedia.bookings.apollographql.fragment.OfferDataFragment;
import com.expedia.bookings.apollographql.fragment.OfferDataFragmentImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.type.RecommendedType;
import com.expedia.bookings.apollographql.type.adapter.RecommendedType_ResponseAdapter;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46487n;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: MerchandisingCampaignOffersQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001:\f\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/MerchandisingCampaignOffersQuery_ResponseAdapter;", "", "<init>", "()V", "Data", "CampaignRecommendations", "Campaign", "Description", "Offer", "OnDestinationOfferItem", "Image", "LodgingOffer", "OnHotelOfferItem", "Image1", "DiscountBadge", "LodgingOffer1", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class MerchandisingCampaignOffersQuery_ResponseAdapter {

    @NotNull
    public static final MerchandisingCampaignOffersQuery_ResponseAdapter INSTANCE = new MerchandisingCampaignOffersQuery_ResponseAdapter();

    /* compiled from: MerchandisingCampaignOffersQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/MerchandisingCampaignOffersQuery_ResponseAdapter$Campaign;", "Lma/a;", "Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Campaign;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Campaign;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Campaign;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Campaign implements InterfaceC46460a<MerchandisingCampaignOffersQuery.Campaign> {

        @NotNull
        public static final Campaign INSTANCE = new Campaign();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("id", "headline", "description", "termsAndConditions", "recommendedType", "offers");

        private Campaign() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public MerchandisingCampaignOffersQuery.Campaign fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            String strFromJson2 = null;
            MerchandisingCampaignOffersQuery.Description description = null;
            String strFromJson3 = null;
            RecommendedType recommendedTypeFromJson = null;
            List list = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 1) {
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 2) {
                    description = (MerchandisingCampaignOffersQuery.Description) C46463b.m146340d(Description.INSTANCE, false, 1, null).fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 3) {
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 4) {
                    recommendedTypeFromJson = RecommendedType_ResponseAdapter.INSTANCE.fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 5) {
                        break;
                    }
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(Offer.INSTANCE, true))).fromJson(reader, customScalarAdapters);
                }
            }
            if (strFromJson == null) {
                C46471f.m146418a(reader, "id");
                throw new KotlinNothingValueException();
            }
            if (strFromJson2 == null) {
                C46471f.m146418a(reader, "headline");
                throw new KotlinNothingValueException();
            }
            if (description == null) {
                C46471f.m146418a(reader, "description");
                throw new KotlinNothingValueException();
            }
            if (strFromJson3 == null) {
                C46471f.m146418a(reader, "termsAndConditions");
                throw new KotlinNothingValueException();
            }
            if (recommendedTypeFromJson != null) {
                return new MerchandisingCampaignOffersQuery.Campaign(strFromJson, strFromJson2, description, strFromJson3, recommendedTypeFromJson, list);
            }
            C46471f.m146418a(reader, "recommendedType");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull MerchandisingCampaignOffersQuery.Campaign value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("id");
            InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
            interfaceC46460a.toJson(writer, customScalarAdapters, value.getId());
            writer.mo193593r0("headline");
            interfaceC46460a.toJson(writer, customScalarAdapters, value.getHeadline());
            writer.mo193593r0("description");
            C46463b.m146340d(Description.INSTANCE, false, 1, null).toJson(writer, customScalarAdapters, value.getDescription());
            writer.mo193593r0("termsAndConditions");
            interfaceC46460a.toJson(writer, customScalarAdapters, value.getTermsAndConditions());
            writer.mo193593r0("recommendedType");
            RecommendedType_ResponseAdapter.INSTANCE.toJson(writer, customScalarAdapters, value.getRecommendedType());
            writer.mo193593r0("offers");
            C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(Offer.INSTANCE, true))).toJson(writer, customScalarAdapters, value.getOffers());
        }
    }

    /* compiled from: MerchandisingCampaignOffersQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/MerchandisingCampaignOffersQuery_ResponseAdapter$CampaignRecommendations;", "Lma/a;", "Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$CampaignRecommendations;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$CampaignRecommendations;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$CampaignRecommendations;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class CampaignRecommendations implements InterfaceC46460a<MerchandisingCampaignOffersQuery.CampaignRecommendations> {

        @NotNull
        public static final CampaignRecommendations INSTANCE = new CampaignRecommendations();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("campaigns");

        private CampaignRecommendations() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public MerchandisingCampaignOffersQuery.CampaignRecommendations fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            List listM146458a = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                listM146458a = C46463b.m146337a(C46463b.m146340d(Campaign.INSTANCE, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
            if (listM146458a != null) {
                return new MerchandisingCampaignOffersQuery.CampaignRecommendations(listM146458a);
            }
            C46471f.m146418a(reader, "campaigns");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull MerchandisingCampaignOffersQuery.CampaignRecommendations value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("campaigns");
            C46463b.m146337a(C46463b.m146340d(Campaign.INSTANCE, false, 1, null)).toJson(writer, customScalarAdapters, value.getCampaigns());
        }
    }

    /* compiled from: MerchandisingCampaignOffersQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/MerchandisingCampaignOffersQuery_ResponseAdapter$Data;", "Lma/a;", "Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Data;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Data;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Data;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Data implements InterfaceC46460a<MerchandisingCampaignOffersQuery.Data> {

        @NotNull
        public static final Data INSTANCE = new Data();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("campaignRecommendations");

        private Data() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public MerchandisingCampaignOffersQuery.Data fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            MerchandisingCampaignOffersQuery.CampaignRecommendations campaignRecommendations = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                campaignRecommendations = (MerchandisingCampaignOffersQuery.CampaignRecommendations) C46463b.m146338b(C46463b.m146340d(CampaignRecommendations.INSTANCE, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
            return new MerchandisingCampaignOffersQuery.Data(campaignRecommendations);
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull MerchandisingCampaignOffersQuery.Data value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("campaignRecommendations");
            C46463b.m146338b(C46463b.m146340d(CampaignRecommendations.INSTANCE, false, 1, null)).toJson(writer, customScalarAdapters, value.getCampaignRecommendations());
        }
    }

    /* compiled from: MerchandisingCampaignOffersQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/MerchandisingCampaignOffersQuery_ResponseAdapter$Description;", "Lma/a;", "Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Description;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Description;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Description;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Description implements InterfaceC46460a<MerchandisingCampaignOffersQuery.Description> {

        @NotNull
        public static final Description INSTANCE = new Description();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("long");

        private Description() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public MerchandisingCampaignOffersQuery.Description fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            }
            return new MerchandisingCampaignOffersQuery.Description(strFromJson);
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull MerchandisingCampaignOffersQuery.Description value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("long");
            C46463b.f186415i.toJson(writer, customScalarAdapters, value.getLong());
        }
    }

    /* compiled from: MerchandisingCampaignOffersQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/MerchandisingCampaignOffersQuery_ResponseAdapter$DiscountBadge;", "Lma/a;", "Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$DiscountBadge;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$DiscountBadge;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$DiscountBadge;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DiscountBadge implements InterfaceC46460a<MerchandisingCampaignOffersQuery.DiscountBadge> {

        @NotNull
        public static final DiscountBadge INSTANCE = new DiscountBadge();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e(TextNodeElement.JSON_PROPERTY_TEXT);

        private DiscountBadge() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public MerchandisingCampaignOffersQuery.DiscountBadge fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            }
            return new MerchandisingCampaignOffersQuery.DiscountBadge(strFromJson);
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull MerchandisingCampaignOffersQuery.DiscountBadge value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
            C46463b.f186415i.toJson(writer, customScalarAdapters, value.getText());
        }
    }

    /* compiled from: MerchandisingCampaignOffersQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/MerchandisingCampaignOffersQuery_ResponseAdapter$Image;", "Lma/a;", "Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Image;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Image;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Image;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Image implements InterfaceC46460a<MerchandisingCampaignOffersQuery.Image> {

        @NotNull
        public static final Image INSTANCE = new Image();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("url");

        private Image() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public MerchandisingCampaignOffersQuery.Image fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            if (strFromJson != null) {
                return new MerchandisingCampaignOffersQuery.Image(strFromJson);
            }
            C46471f.m146418a(reader, "url");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull MerchandisingCampaignOffersQuery.Image value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("url");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.getUrl());
        }
    }

    /* compiled from: MerchandisingCampaignOffersQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/MerchandisingCampaignOffersQuery_ResponseAdapter$Image1;", "Lma/a;", "Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Image1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Image1;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Image1;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Image1 implements InterfaceC46460a<MerchandisingCampaignOffersQuery.Image1> {

        @NotNull
        public static final Image1 INSTANCE = new Image1();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("url");

        private Image1() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public MerchandisingCampaignOffersQuery.Image1 fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            if (strFromJson != null) {
                return new MerchandisingCampaignOffersQuery.Image1(strFromJson);
            }
            C46471f.m146418a(reader, "url");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull MerchandisingCampaignOffersQuery.Image1 value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("url");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.getUrl());
        }
    }

    /* compiled from: MerchandisingCampaignOffersQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/MerchandisingCampaignOffersQuery_ResponseAdapter$LodgingOffer;", "Lma/a;", "Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$LodgingOffer;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$LodgingOffer;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$LodgingOffer;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class LodgingOffer implements InterfaceC46460a<MerchandisingCampaignOffersQuery.LodgingOffer> {

        @NotNull
        public static final LodgingOffer INSTANCE = new LodgingOffer();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private LodgingOffer() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public MerchandisingCampaignOffersQuery.LodgingOffer fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            reader.rewind();
            OfferDataFragment offerDataFragmentFromJson = OfferDataFragmentImpl_ResponseAdapter.OfferDataFragment.INSTANCE.fromJson(reader, customScalarAdapters);
            if (strFromJson != null) {
                return new MerchandisingCampaignOffersQuery.LodgingOffer(strFromJson, offerDataFragmentFromJson);
            }
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull MerchandisingCampaignOffersQuery.LodgingOffer value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            OfferDataFragmentImpl_ResponseAdapter.OfferDataFragment.INSTANCE.toJson(writer, customScalarAdapters, value.getOfferDataFragment());
        }
    }

    /* compiled from: MerchandisingCampaignOffersQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/MerchandisingCampaignOffersQuery_ResponseAdapter$LodgingOffer1;", "Lma/a;", "Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$LodgingOffer1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$LodgingOffer1;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$LodgingOffer1;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class LodgingOffer1 implements InterfaceC46460a<MerchandisingCampaignOffersQuery.LodgingOffer1> {

        @NotNull
        public static final LodgingOffer1 INSTANCE = new LodgingOffer1();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private LodgingOffer1() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public MerchandisingCampaignOffersQuery.LodgingOffer1 fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            reader.rewind();
            OfferDataFragment offerDataFragmentFromJson = OfferDataFragmentImpl_ResponseAdapter.OfferDataFragment.INSTANCE.fromJson(reader, customScalarAdapters);
            if (strFromJson != null) {
                return new MerchandisingCampaignOffersQuery.LodgingOffer1(strFromJson, offerDataFragmentFromJson);
            }
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull MerchandisingCampaignOffersQuery.LodgingOffer1 value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            OfferDataFragmentImpl_ResponseAdapter.OfferDataFragment.INSTANCE.toJson(writer, customScalarAdapters, value.getOfferDataFragment());
        }
    }

    /* compiled from: MerchandisingCampaignOffersQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/MerchandisingCampaignOffersQuery_ResponseAdapter$Offer;", "Lma/a;", "Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Offer;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Offer;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Offer;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Offer implements InterfaceC46460a<MerchandisingCampaignOffersQuery.Offer> {

        @NotNull
        public static final Offer INSTANCE = new Offer();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private Offer() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public MerchandisingCampaignOffersQuery.Offer fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            MerchandisingCampaignOffersQuery.OnDestinationOfferItem onDestinationOfferItemFromJson;
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            MerchandisingCampaignOffersQuery.OnHotelOfferItem onHotelOfferItemFromJson = null;
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            if (strFromJson == null) {
                throw new IllegalStateException("__typename was not found");
            }
            if (C46487n.m146445c(C46487n.m146453k("DestinationOfferItem"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                onDestinationOfferItemFromJson = OnDestinationOfferItem.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                onDestinationOfferItemFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k("HotelOfferItem"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                onHotelOfferItemFromJson = OnHotelOfferItem.INSTANCE.fromJson(reader, customScalarAdapters);
            }
            return new MerchandisingCampaignOffersQuery.Offer(strFromJson, onDestinationOfferItemFromJson, onHotelOfferItemFromJson);
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull MerchandisingCampaignOffersQuery.Offer value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            if (value.getOnDestinationOfferItem() != null) {
                OnDestinationOfferItem.INSTANCE.toJson(writer, customScalarAdapters, value.getOnDestinationOfferItem());
            }
            if (value.getOnHotelOfferItem() != null) {
                OnHotelOfferItem.INSTANCE.toJson(writer, customScalarAdapters, value.getOnHotelOfferItem());
            }
        }
    }

    /* compiled from: MerchandisingCampaignOffersQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/MerchandisingCampaignOffersQuery_ResponseAdapter$OnDestinationOfferItem;", "Lma/a;", "Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$OnDestinationOfferItem;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$OnDestinationOfferItem;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$OnDestinationOfferItem;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class OnDestinationOfferItem implements InterfaceC46460a<MerchandisingCampaignOffersQuery.OnDestinationOfferItem> {

        @NotNull
        public static final OnDestinationOfferItem INSTANCE = new OnDestinationOfferItem();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("name", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "dates", "lodgingOffer");

        private OnDestinationOfferItem() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public MerchandisingCampaignOffersQuery.OnDestinationOfferItem fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            MerchandisingCampaignOffersQuery.Image image = null;
            String strFromJson2 = null;
            MerchandisingCampaignOffersQuery.LodgingOffer lodgingOffer = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 1) {
                    image = (MerchandisingCampaignOffersQuery.Image) C46463b.m146340d(Image.INSTANCE, false, 1, null).fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 2) {
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 3) {
                        break;
                    }
                    lodgingOffer = (MerchandisingCampaignOffersQuery.LodgingOffer) C46463b.m146338b(C46463b.m146339c(LodgingOffer.INSTANCE, true)).fromJson(reader, customScalarAdapters);
                }
            }
            if (strFromJson == null) {
                C46471f.m146418a(reader, "name");
                throw new KotlinNothingValueException();
            }
            if (image != null) {
                return new MerchandisingCampaignOffersQuery.OnDestinationOfferItem(strFromJson, image, strFromJson2, lodgingOffer);
            }
            C46471f.m146418a(reader, ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull MerchandisingCampaignOffersQuery.OnDestinationOfferItem value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("name");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.getName());
            writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
            C46463b.m146340d(Image.INSTANCE, false, 1, null).toJson(writer, customScalarAdapters, value.getImage());
            writer.mo193593r0("dates");
            C46463b.f186415i.toJson(writer, customScalarAdapters, value.getDates());
            writer.mo193593r0("lodgingOffer");
            C46463b.m146338b(C46463b.m146339c(LodgingOffer.INSTANCE, true)).toJson(writer, customScalarAdapters, value.getLodgingOffer());
        }
    }

    /* compiled from: MerchandisingCampaignOffersQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/MerchandisingCampaignOffersQuery_ResponseAdapter$OnHotelOfferItem;", "Lma/a;", "Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$OnHotelOfferItem;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$OnHotelOfferItem;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$OnHotelOfferItem;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class OnHotelOfferItem implements InterfaceC46460a<MerchandisingCampaignOffersQuery.OnHotelOfferItem> {

        @NotNull
        public static final OnHotelOfferItem INSTANCE = new OnHotelOfferItem();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("name", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "discountBadge", "lodgingOffer", "starRating", "guestReviewRatingQualifierText", "guestReviewCount", "vipMessage", "dates", "location");

        private OnHotelOfferItem() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public MerchandisingCampaignOffersQuery.OnHotelOfferItem fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            MerchandisingCampaignOffersQuery.Image1 image1 = null;
            MerchandisingCampaignOffersQuery.DiscountBadge discountBadge = null;
            MerchandisingCampaignOffersQuery.LodgingOffer1 lodgingOffer1 = null;
            Double dFromJson = null;
            String strFromJson2 = null;
            String strFromJson3 = null;
            String strFromJson4 = null;
            String strFromJson5 = null;
            String strFromJson6 = null;
            while (true) {
                switch (reader.selectName(RESPONSE_NAMES)) {
                    case 0:
                        strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                        break;
                    case 1:
                        image1 = (MerchandisingCampaignOffersQuery.Image1) C46463b.m146340d(Image1.INSTANCE, false, 1, null).fromJson(reader, customScalarAdapters);
                        break;
                    case 2:
                        discountBadge = (MerchandisingCampaignOffersQuery.DiscountBadge) C46463b.m146338b(C46463b.m146340d(DiscountBadge.INSTANCE, false, 1, null)).fromJson(reader, customScalarAdapters);
                        break;
                    case 3:
                        lodgingOffer1 = (MerchandisingCampaignOffersQuery.LodgingOffer1) C46463b.m146338b(C46463b.m146339c(LodgingOffer1.INSTANCE, true)).fromJson(reader, customScalarAdapters);
                        break;
                    case 4:
                        dFromJson = C46463b.f186416j.fromJson(reader, customScalarAdapters);
                        break;
                    case 5:
                        strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                        break;
                    case 6:
                        strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                        break;
                    case 7:
                        strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                        break;
                    case 8:
                        strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                        break;
                    case 9:
                        strFromJson6 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                        break;
                    default:
                        if (strFromJson == null) {
                            C46471f.m146418a(reader, "name");
                            throw new KotlinNothingValueException();
                        }
                        if (image1 != null) {
                            return new MerchandisingCampaignOffersQuery.OnHotelOfferItem(strFromJson, image1, discountBadge, lodgingOffer1, dFromJson, strFromJson2, strFromJson3, strFromJson4, strFromJson5, strFromJson6);
                        }
                        C46471f.m146418a(reader, ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
                        throw new KotlinNothingValueException();
                }
            }
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull MerchandisingCampaignOffersQuery.OnHotelOfferItem value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("name");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.getName());
            writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
            C46463b.m146340d(Image1.INSTANCE, false, 1, null).toJson(writer, customScalarAdapters, value.getImage());
            writer.mo193593r0("discountBadge");
            C46463b.m146338b(C46463b.m146340d(DiscountBadge.INSTANCE, false, 1, null)).toJson(writer, customScalarAdapters, value.getDiscountBadge());
            writer.mo193593r0("lodgingOffer");
            C46463b.m146338b(C46463b.m146339c(LodgingOffer1.INSTANCE, true)).toJson(writer, customScalarAdapters, value.getLodgingOffer());
            writer.mo193593r0("starRating");
            C46463b.f186416j.toJson(writer, customScalarAdapters, value.getStarRating());
            writer.mo193593r0("guestReviewRatingQualifierText");
            C46496r0<String> c46496r0 = C46463b.f186415i;
            c46496r0.toJson(writer, customScalarAdapters, value.getGuestReviewRatingQualifierText());
            writer.mo193593r0("guestReviewCount");
            c46496r0.toJson(writer, customScalarAdapters, value.getGuestReviewCount());
            writer.mo193593r0("vipMessage");
            c46496r0.toJson(writer, customScalarAdapters, value.getVipMessage());
            writer.mo193593r0("dates");
            c46496r0.toJson(writer, customScalarAdapters, value.getDates());
            writer.mo193593r0("location");
            c46496r0.toJson(writer, customScalarAdapters, value.getLocation());
        }
    }

    private MerchandisingCampaignOffersQuery_ResponseAdapter() {
    }
}
