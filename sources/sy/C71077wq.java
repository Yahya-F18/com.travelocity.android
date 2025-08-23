package sy;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.ConnectionResult;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import sy.PropertyUnitCategorization;

/* compiled from: PropertyUnitCategorizationImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsy/wq;", "Lma/a;", "Lsy/np;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsy/np;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsy/np;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.wq */
/* loaded from: classes15.dex */
public final class C71077wq implements InterfaceC46460a<PropertyUnitCategorization> {

    /* renamed from: a */
    @NotNull
    public static final C71077wq f284892a = new C71077wq();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("id", "soldOut", "units", "includedPerks", "stickyBar", "listings", "categorizedListings", "legalBanner", "errorMessage", "offerLevelMessages", FlightsConstants.SHOPPING_CONTEXT, "offerFilters", "propertyHighlightSection", "singleUnitOffer", "singleUnitOfferDialog", "spaceDetails", "loyaltyDiscount", "lodgingOneKeyBurnSwitch", "listingsToggle", "experimentalOfferCategoriesSection", "clickstreamEvents", "tnlFields", "contents", "shoppingJoinListContainer", "allOffersInclude");

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x003b. Please report as an issue. */
    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertyUnitCategorization fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Boolean bool;
        Boolean bool2;
        String str;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        String strFromJson = null;
        List list = null;
        PropertyUnitCategorization.IncludedPerks includedPerks = null;
        PropertyUnitCategorization.StickyBar stickyBar = null;
        List list2 = null;
        List list3 = null;
        PropertyUnitCategorization.LegalBanner legalBanner = null;
        PropertyUnitCategorization.ErrorMessage errorMessage = null;
        List listFromJson = null;
        PropertyUnitCategorization.ShoppingContext shoppingContext = null;
        PropertyUnitCategorization.OfferFilters offerFilters = null;
        PropertyUnitCategorization.PropertyHighlightSection propertyHighlightSection = null;
        PropertyUnitCategorization.SingleUnitOffer singleUnitOffer = null;
        PropertyUnitCategorization.SingleUnitOfferDialog singleUnitOfferDialog = null;
        PropertyUnitCategorization.SpaceDetails spaceDetails = null;
        PropertyUnitCategorization.LoyaltyDiscount loyaltyDiscount = null;
        PropertyUnitCategorization.LodgingOneKeyBurnSwitch lodgingOneKeyBurnSwitch = null;
        PropertyUnitCategorization.ListingsToggle listingsToggle = null;
        PropertyUnitCategorization.ExperimentalOfferCategoriesSection experimentalOfferCategoriesSection = null;
        List listFromJson2 = null;
        List list4 = null;
        List list5 = null;
        PropertyUnitCategorization.ShoppingJoinListContainer shoppingJoinListContainer = null;
        PropertyUnitCategorization.AllOffersInclude allOffersInclude = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                case 1:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                case 2:
                    bool2 = boolFromJson;
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C70856qr.f284045a, true))).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool2;
                case 3:
                    bool2 = boolFromJson;
                    str = strFromJson;
                    includedPerks = (PropertyUnitCategorization.IncludedPerks) C46463b.m146338b(C46463b.m146340d(C70482gq.f282315a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    boolFromJson = bool2;
                case 4:
                    bool2 = boolFromJson;
                    str = strFromJson;
                    stickyBar = (PropertyUnitCategorization.StickyBar) C46463b.m146338b(C46463b.m146340d(C70409er.f282037a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    boolFromJson = bool2;
                case 5:
                    bool2 = boolFromJson;
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C70596jq.f282792a, true))).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool2;
                case 6:
                    bool2 = boolFromJson;
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C70817pp.f283910a, true))).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool2;
                case 7:
                    bool2 = boolFromJson;
                    str = strFromJson;
                    legalBanner = (PropertyUnitCategorization.LegalBanner) C46463b.m146338b(C46463b.m146340d(C70560iq.f282689a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    boolFromJson = bool2;
                case 8:
                    bool2 = boolFromJson;
                    str = strFromJson;
                    errorMessage = (PropertyUnitCategorization.ErrorMessage) C46463b.m146338b(C46463b.m146340d(C70928sp.f284393a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    boolFromJson = bool2;
                case 9:
                    bool2 = boolFromJson;
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C70818pq.f283912a, true)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool2;
                case 10:
                    bool2 = boolFromJson;
                    shoppingContext = (PropertyUnitCategorization.ShoppingContext) C46463b.m146338b(C46463b.m146339c(C71151yq.f285130a, true)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool2;
                case 11:
                    bool2 = boolFromJson;
                    offerFilters = (PropertyUnitCategorization.OfferFilters) C46463b.m146338b(C46463b.m146339c(C70781oq.f283753a, true)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool2;
                case 12:
                    bool2 = boolFromJson;
                    str = strFromJson;
                    propertyHighlightSection = (PropertyUnitCategorization.PropertyHighlightSection) C46463b.m146338b(C46463b.m146340d(C71003uq.f284635a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    boolFromJson = bool2;
                case 13:
                    bool2 = boolFromJson;
                    str = strFromJson;
                    singleUnitOffer = (PropertyUnitCategorization.SingleUnitOffer) C46463b.m146338b(C46463b.m146340d(C70261ar.f281465a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    boolFromJson = bool2;
                case 14:
                    bool2 = boolFromJson;
                    str = strFromJson;
                    singleUnitOfferDialog = (PropertyUnitCategorization.SingleUnitOfferDialog) C46463b.m146338b(C46463b.m146340d(C70299br.f281610a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    boolFromJson = bool2;
                case 15:
                    bool2 = boolFromJson;
                    str = strFromJson;
                    spaceDetails = (PropertyUnitCategorization.SpaceDetails) C46463b.m146338b(C46463b.m146340d(C70371dr.f281929a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    boolFromJson = bool2;
                case 16:
                    bool2 = boolFromJson;
                    str = strFromJson;
                    loyaltyDiscount = (PropertyUnitCategorization.LoyaltyDiscount) C46463b.m146338b(C46463b.m146340d(C70707mq.f283345a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    boolFromJson = bool2;
                case 17:
                    bool2 = boolFromJson;
                    str = strFromJson;
                    lodgingOneKeyBurnSwitch = (PropertyUnitCategorization.LodgingOneKeyBurnSwitch) C46463b.m146338b(C46463b.m146340d(C70670lq.f283145a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    boolFromJson = bool2;
                case 18:
                    bool2 = boolFromJson;
                    listingsToggle = (PropertyUnitCategorization.ListingsToggle) C46463b.m146338b(C46463b.m146339c(C70633kq.f283042a, true)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool2;
                case 19:
                    bool2 = boolFromJson;
                    experimentalOfferCategoriesSection = (PropertyUnitCategorization.ExperimentalOfferCategoriesSection) C46463b.m146338b(C46463b.m146339c(C70965tp.f284520a, true)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool2;
                case 20:
                    listFromJson2 = C46463b.m146337a(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                case 21:
                    str = strFromJson;
                    bool2 = boolFromJson;
                    list4 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C70708mr.f283347a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    boolFromJson = bool2;
                case 22:
                    bool = boolFromJson;
                    list5 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C70854qp.f284041a, true))).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
                case ConnectionResult.API_DISABLED /* 23 */:
                    bool = boolFromJson;
                    shoppingJoinListContainer = (PropertyUnitCategorization.ShoppingJoinListContainer) C46463b.m146338b(C46463b.m146339c(C71188zq.f285277a, true)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
                case 24:
                    bool = boolFromJson;
                    allOffersInclude = (PropertyUnitCategorization.AllOffersInclude) C46463b.m146338b(C46463b.m146339c(C70780op.f283751a, true)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
            }
            Boolean bool3 = boolFromJson;
            if (strFromJson == null) {
                C46471f.m146418a(reader, "id");
                throw new KotlinNothingValueException();
            }
            if (bool3 == null) {
                C46471f.m146418a(reader, "soldOut");
                throw new KotlinNothingValueException();
            }
            boolean zBooleanValue = bool3.booleanValue();
            if (listFromJson == null) {
                C46471f.m146418a(reader, "offerLevelMessages");
                throw new KotlinNothingValueException();
            }
            if (listFromJson2 != null) {
                return new PropertyUnitCategorization(strFromJson, zBooleanValue, list, includedPerks, stickyBar, list2, list3, legalBanner, errorMessage, listFromJson, shoppingContext, offerFilters, propertyHighlightSection, singleUnitOffer, singleUnitOfferDialog, spaceDetails, loyaltyDiscount, lodgingOneKeyBurnSwitch, listingsToggle, experimentalOfferCategoriesSection, listFromJson2, list4, list5, shoppingJoinListContainer, allOffersInclude);
            }
            C46471f.m146418a(reader, "clickstreamEvents");
            throw new KotlinNothingValueException();
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyUnitCategorization value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("id");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0("soldOut");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getSoldOut()));
        writer.mo193593r0("units");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C70856qr.f284045a, true))).toJson(writer, customScalarAdapters, value.m221112y());
        writer.mo193593r0("includedPerks");
        C46463b.m146338b(C46463b.m146340d(C70482gq.f282315a, false, 1, null)).toJson(writer, customScalarAdapters, value.getIncludedPerks());
        writer.mo193593r0("stickyBar");
        C46463b.m146338b(C46463b.m146340d(C70409er.f282037a, false, 1, null)).toJson(writer, customScalarAdapters, value.getStickyBar());
        writer.mo193593r0("listings");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C70596jq.f282792a, true))).toJson(writer, customScalarAdapters, value.m221097j());
        writer.mo193593r0("categorizedListings");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C70817pp.f283910a, true))).toJson(writer, customScalarAdapters, value.m221089b());
        writer.mo193593r0("legalBanner");
        C46463b.m146338b(C46463b.m146340d(C70560iq.f282689a, false, 1, null)).toJson(writer, customScalarAdapters, value.getLegalBanner());
        writer.mo193593r0("errorMessage");
        C46463b.m146338b(C46463b.m146340d(C70928sp.f284393a, false, 1, null)).toJson(writer, customScalarAdapters, value.getErrorMessage());
        writer.mo193593r0("offerLevelMessages");
        C46463b.m146337a(C46463b.m146339c(C70818pq.f283912a, true)).toJson(writer, customScalarAdapters, value.m221102o());
        writer.mo193593r0(FlightsConstants.SHOPPING_CONTEXT);
        C46463b.m146338b(C46463b.m146339c(C71151yq.f285130a, true)).toJson(writer, customScalarAdapters, value.getShoppingContext());
        writer.mo193593r0("offerFilters");
        C46463b.m146338b(C46463b.m146339c(C70781oq.f283753a, true)).toJson(writer, customScalarAdapters, value.getOfferFilters());
        writer.mo193593r0("propertyHighlightSection");
        C46463b.m146338b(C46463b.m146340d(C71003uq.f284635a, false, 1, null)).toJson(writer, customScalarAdapters, value.getPropertyHighlightSection());
        writer.mo193593r0("singleUnitOffer");
        C46463b.m146338b(C46463b.m146340d(C70261ar.f281465a, false, 1, null)).toJson(writer, customScalarAdapters, value.getSingleUnitOffer());
        writer.mo193593r0("singleUnitOfferDialog");
        C46463b.m146338b(C46463b.m146340d(C70299br.f281610a, false, 1, null)).toJson(writer, customScalarAdapters, value.getSingleUnitOfferDialog());
        writer.mo193593r0("spaceDetails");
        C46463b.m146338b(C46463b.m146340d(C70371dr.f281929a, false, 1, null)).toJson(writer, customScalarAdapters, value.getSpaceDetails());
        writer.mo193593r0("loyaltyDiscount");
        C46463b.m146338b(C46463b.m146340d(C70707mq.f283345a, false, 1, null)).toJson(writer, customScalarAdapters, value.getLoyaltyDiscount());
        writer.mo193593r0("lodgingOneKeyBurnSwitch");
        C46463b.m146338b(C46463b.m146340d(C70670lq.f283145a, false, 1, null)).toJson(writer, customScalarAdapters, value.getLodgingOneKeyBurnSwitch());
        writer.mo193593r0("listingsToggle");
        C46463b.m146338b(C46463b.m146339c(C70633kq.f283042a, true)).toJson(writer, customScalarAdapters, value.getListingsToggle());
        writer.mo193593r0("experimentalOfferCategoriesSection");
        C46463b.m146338b(C46463b.m146339c(C70965tp.f284520a, true)).toJson(writer, customScalarAdapters, value.getExperimentalOfferCategoriesSection());
        writer.mo193593r0("clickstreamEvents");
        C46463b.m146337a(interfaceC46460a).toJson(writer, customScalarAdapters, value.m221090c());
        writer.mo193593r0("tnlFields");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C70708mr.f283347a, false, 1, null))).toJson(writer, customScalarAdapters, value.m221111x());
        writer.mo193593r0("contents");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C70854qp.f284041a, true))).toJson(writer, customScalarAdapters, value.m221091d());
        writer.mo193593r0("shoppingJoinListContainer");
        C46463b.m146338b(C46463b.m146339c(C71188zq.f285277a, true)).toJson(writer, customScalarAdapters, value.getShoppingJoinListContainer());
        writer.mo193593r0("allOffersInclude");
        C46463b.m146338b(C46463b.m146339c(C70780op.f283751a, true)).toJson(writer, customScalarAdapters, value.getAllOffersInclude());
    }
}
