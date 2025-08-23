package com.expedia.bookings.data.hotels;

import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import com.expedia.tempGraphQLDataConverters.HotelGraphQLMapper;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.CheckoutOptionInput;
import md0.ContextInput;
import md0.GroundTransfersNaturalKeyInput;
import md0.MoneyInput;
import md0.OfferTokenInput;
import md0.PropertyNaturalKeyInput;
import md0.j00;
import org.jetbrains.annotations.NotNull;
import p348jg.AndroidPropertyCheckoutPrepareCheckoutMutation;
import p813zj.Money;
import sy.LodgingPrepareCheckoutAction;
import sy.Offer;

/* compiled from: GraphQLHotelCreateTripParams.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001B}\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001e\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002H\u0002¢\u0006\u0004\b!\u0010\u0018J'\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u00022\u0006\u0010\"\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00052\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u0015\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b,\u0010-J\u0016\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b0\u00101J\u0016\u00102\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002HÆ\u0003¢\u0006\u0004\b2\u0010/J\u0018\u00103\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b3\u0010/J\u0012\u00104\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b4\u00105J\u0012\u00106\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b6\u00107J\u0012\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b8\u00101J\u0012\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b9\u00101J\u0010\u0010:\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b:\u0010;J\u0018\u0010<\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b<\u0010/J\u0098\u0001\u0010=\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b=\u0010>J\u0010\u0010?\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b?\u00101J\u0010\u0010A\u001a\u00020@HÖ\u0001¢\u0006\u0004\bA\u0010BJ\u001a\u0010E\u001a\u00020\u00112\b\u0010D\u001a\u0004\u0018\u00010CHÖ\u0003¢\u0006\u0004\bE\u0010FR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010G\u001a\u0004\bH\u0010/R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010I\u001a\u0004\bJ\u00101R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010G\u001a\u0004\bK\u0010/R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010G\u001a\u0004\bL\u0010/R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010M\u001a\u0004\bN\u00105R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010O\u001a\u0004\bP\u00107R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010I\u001a\u0004\bQ\u00101R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010I\u001a\u0004\bR\u00101R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010S\u001a\u0004\bT\u0010;R\u001f\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010G\u001a\u0004\bU\u0010/¨\u0006V"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/GraphQLHotelCreateTripParams;", "Lcom/expedia/bookings/data/hotels/IHotelCreateTripParams;", "", "Lsy/ca$u;", "propertyNaturalKeys", "", Constants.HOTEL_FILTER_HOTEL_NAME, "Lsy/b8$f;", "offerTokens", "Lsy/b8$d;", "checkoutOptions", "Lsy/b8$g;", "totalPrice", "", "totalPriceAmount", "currencyCode", "fencingAttributes", "", ShoppingDeeplinkValues.PARAMS_SHOP_WITH_POINTS, "groundTransfersOfferToken", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lsy/b8$g;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;)V", "Lmd0/ng2;", "createOfferTokenInput", "(Ljava/util/List;)Ljava/util/List;", "Lmd0/uc2;", "createMoneyInputWithBackendData", "(Lsy/b8$g;)Lmd0/uc2;", "amount", "currency", "createMoneyInputWithClientSideData", "(Ljava/lang/Double;Ljava/lang/String;)Lmd0/uc2;", "Lmd0/i00;", "createCheckoutOptionsWithBackendData", "swpApplied", "createCheckoutOptionsWithClientSideData", "(ZLjava/lang/String;)Ljava/util/List;", "Lmd0/t13;", Element.JSON_PROPERTY_KEY, "overwriteInventoryTypeIfNeeded", "(Lmd0/t13;)Ljava/lang/String;", "Lmd0/u40;", "contextInput", "Ljg/a;", "toCreateTripMutation", "(Lmd0/u40;)Ljg/a;", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "()Lsy/b8$g;", "component6", "()Ljava/lang/Double;", "component7", "component8", "component9", "()Z", "component10", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lsy/b8$g;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;)Lcom/expedia/bookings/data/hotels/GraphQLHotelCreateTripParams;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getPropertyNaturalKeys", "Ljava/lang/String;", "getHotelName", "getOfferTokens", "getCheckoutOptions", "Lsy/b8$g;", "getTotalPrice", "Ljava/lang/Double;", "getTotalPriceAmount", "getCurrencyCode", "getFencingAttributes", "Z", "getShopWithPoints", "getGroundTransfersOfferToken", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final /* data */ class GraphQLHotelCreateTripParams implements IHotelCreateTripParams {
    private final List<LodgingPrepareCheckoutAction.CheckoutOption> checkoutOptions;
    private final String currencyCode;
    private final String fencingAttributes;
    private final List<String> groundTransfersOfferToken;

    @NotNull
    private final String hotelName;

    @NotNull
    private final List<LodgingPrepareCheckoutAction.OfferToken> offerTokens;

    @NotNull
    private final List<Offer.PropertyNaturalKey> propertyNaturalKeys;
    private final boolean shopWithPoints;
    private final LodgingPrepareCheckoutAction.TotalPrice totalPrice;
    private final Double totalPriceAmount;

    public GraphQLHotelCreateTripParams(@NotNull List<Offer.PropertyNaturalKey> propertyNaturalKeys, @NotNull String hotelName, @NotNull List<LodgingPrepareCheckoutAction.OfferToken> offerTokens, List<LodgingPrepareCheckoutAction.CheckoutOption> list, LodgingPrepareCheckoutAction.TotalPrice totalPrice, Double d14, String str, String str2, boolean z14, List<String> list2) {
        Intrinsics.checkNotNullParameter(propertyNaturalKeys, "propertyNaturalKeys");
        Intrinsics.checkNotNullParameter(hotelName, "hotelName");
        Intrinsics.checkNotNullParameter(offerTokens, "offerTokens");
        this.propertyNaturalKeys = propertyNaturalKeys;
        this.hotelName = hotelName;
        this.offerTokens = offerTokens;
        this.checkoutOptions = list;
        this.totalPrice = totalPrice;
        this.totalPriceAmount = d14;
        this.currencyCode = str;
        this.fencingAttributes = str2;
        this.shopWithPoints = z14;
        this.groundTransfersOfferToken = list2;
    }

    public static /* synthetic */ GraphQLHotelCreateTripParams copy$default(GraphQLHotelCreateTripParams graphQLHotelCreateTripParams, List list, String str, List list2, List list3, LodgingPrepareCheckoutAction.TotalPrice totalPrice, Double d14, String str2, String str3, boolean z14, List list4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = graphQLHotelCreateTripParams.propertyNaturalKeys;
        }
        if ((i14 & 2) != 0) {
            str = graphQLHotelCreateTripParams.hotelName;
        }
        if ((i14 & 4) != 0) {
            list2 = graphQLHotelCreateTripParams.offerTokens;
        }
        if ((i14 & 8) != 0) {
            list3 = graphQLHotelCreateTripParams.checkoutOptions;
        }
        if ((i14 & 16) != 0) {
            totalPrice = graphQLHotelCreateTripParams.totalPrice;
        }
        if ((i14 & 32) != 0) {
            d14 = graphQLHotelCreateTripParams.totalPriceAmount;
        }
        if ((i14 & 64) != 0) {
            str2 = graphQLHotelCreateTripParams.currencyCode;
        }
        if ((i14 & 128) != 0) {
            str3 = graphQLHotelCreateTripParams.fencingAttributes;
        }
        if ((i14 & 256) != 0) {
            z14 = graphQLHotelCreateTripParams.shopWithPoints;
        }
        if ((i14 & 512) != 0) {
            list4 = graphQLHotelCreateTripParams.groundTransfersOfferToken;
        }
        boolean z15 = z14;
        List list5 = list4;
        String str4 = str2;
        String str5 = str3;
        LodgingPrepareCheckoutAction.TotalPrice totalPrice2 = totalPrice;
        Double d15 = d14;
        return graphQLHotelCreateTripParams.copy(list, str, list2, list3, totalPrice2, d15, str4, str5, z15, list5);
    }

    private final List<CheckoutOptionInput> createCheckoutOptionsWithBackendData(List<LodgingPrepareCheckoutAction.CheckoutOption> checkoutOptions) {
        j00 j00Var;
        List<LodgingPrepareCheckoutAction.CheckoutOption> list = checkoutOptions;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (LodgingPrepareCheckoutAction.CheckoutOption checkoutOption : list) {
            j00[] j00VarArrM151886c = j00.INSTANCE.m151886c();
            int length = j00VarArrM151886c.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    j00Var = null;
                    break;
                }
                j00Var = j00VarArrM151886c[i14];
                if (Intrinsics.m123810e(j00Var.getRawValue(), checkoutOption.getType())) {
                    break;
                }
                i14++;
            }
            if (j00Var == null) {
                j00Var = j00.f193266E;
            }
            arrayList.add(new CheckoutOptionInput(j00Var, checkoutOption.getValue()));
        }
        return arrayList;
    }

    private final List<CheckoutOptionInput> createCheckoutOptionsWithClientSideData(boolean swpApplied, String fencingAttributes) {
        List<CheckoutOptionInput> listM123533t = C41063f.m123533t(new CheckoutOptionInput(j00.f193264C, String.valueOf(swpApplied)));
        if (!this.propertyNaturalKeys.isEmpty()) {
            listM123533t.add(new CheckoutOptionInput(j00.f193275k, overwriteInventoryTypeIfNeeded(HotelGraphQLMapper.INSTANCE.toMapped(this.propertyNaturalKeys).get(0))));
        }
        if (fencingAttributes != null) {
            listM123533t.add(new CheckoutOptionInput(j00.f193273i, fencingAttributes));
        }
        return listM123533t;
    }

    private final MoneyInput createMoneyInputWithBackendData(LodgingPrepareCheckoutAction.TotalPrice totalPrice) {
        double amount = totalPrice.getMoney().getAmount();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        Money.CurrencyInfo currencyInfo = totalPrice.getMoney().getCurrencyInfo();
        return new MoneyInput(amount, companion.m146519c(currencyInfo != null ? currencyInfo.getCode() : null));
    }

    private final MoneyInput createMoneyInputWithClientSideData(Double amount, String currency) {
        if (amount == null || currency == null) {
            return null;
        }
        return new MoneyInput(amount.doubleValue(), AbstractC46506w0.INSTANCE.m146519c(currency));
    }

    private final List<OfferTokenInput> createOfferTokenInput(List<LodgingPrepareCheckoutAction.OfferToken> offerTokens) {
        if (offerTokens.isEmpty()) {
            return null;
        }
        List<LodgingPrepareCheckoutAction.OfferToken> list = offerTokens;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (LodgingPrepareCheckoutAction.OfferToken offerToken : list) {
            arrayList.add(new OfferTokenInput(offerToken.getOfferToken().getLineOfBusiness(), offerToken.getOfferToken().getToken()));
        }
        return arrayList;
    }

    private final String overwriteInventoryTypeIfNeeded(PropertyNaturalKeyInput key) {
        return Intrinsics.m123810e(key.getInventoryType().getRawValue(), "DIRECT_AGENCY") ? "AGENCY" : key.getInventoryType().getRawValue();
    }

    @NotNull
    public final List<Offer.PropertyNaturalKey> component1() {
        return this.propertyNaturalKeys;
    }

    public final List<String> component10() {
        return this.groundTransfersOfferToken;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getHotelName() {
        return this.hotelName;
    }

    @NotNull
    public final List<LodgingPrepareCheckoutAction.OfferToken> component3() {
        return this.offerTokens;
    }

    public final List<LodgingPrepareCheckoutAction.CheckoutOption> component4() {
        return this.checkoutOptions;
    }

    /* renamed from: component5, reason: from getter */
    public final LodgingPrepareCheckoutAction.TotalPrice getTotalPrice() {
        return this.totalPrice;
    }

    /* renamed from: component6, reason: from getter */
    public final Double getTotalPriceAmount() {
        return this.totalPriceAmount;
    }

    /* renamed from: component7, reason: from getter */
    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    /* renamed from: component8, reason: from getter */
    public final String getFencingAttributes() {
        return this.fencingAttributes;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getShopWithPoints() {
        return this.shopWithPoints;
    }

    @NotNull
    public final GraphQLHotelCreateTripParams copy(@NotNull List<Offer.PropertyNaturalKey> propertyNaturalKeys, @NotNull String hotelName, @NotNull List<LodgingPrepareCheckoutAction.OfferToken> offerTokens, List<LodgingPrepareCheckoutAction.CheckoutOption> checkoutOptions, LodgingPrepareCheckoutAction.TotalPrice totalPrice, Double totalPriceAmount, String currencyCode, String fencingAttributes, boolean shopWithPoints, List<String> groundTransfersOfferToken) {
        Intrinsics.checkNotNullParameter(propertyNaturalKeys, "propertyNaturalKeys");
        Intrinsics.checkNotNullParameter(hotelName, "hotelName");
        Intrinsics.checkNotNullParameter(offerTokens, "offerTokens");
        return new GraphQLHotelCreateTripParams(propertyNaturalKeys, hotelName, offerTokens, checkoutOptions, totalPrice, totalPriceAmount, currencyCode, fencingAttributes, shopWithPoints, groundTransfersOfferToken);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GraphQLHotelCreateTripParams)) {
            return false;
        }
        GraphQLHotelCreateTripParams graphQLHotelCreateTripParams = (GraphQLHotelCreateTripParams) other;
        return Intrinsics.m123810e(this.propertyNaturalKeys, graphQLHotelCreateTripParams.propertyNaturalKeys) && Intrinsics.m123810e(this.hotelName, graphQLHotelCreateTripParams.hotelName) && Intrinsics.m123810e(this.offerTokens, graphQLHotelCreateTripParams.offerTokens) && Intrinsics.m123810e(this.checkoutOptions, graphQLHotelCreateTripParams.checkoutOptions) && Intrinsics.m123810e(this.totalPrice, graphQLHotelCreateTripParams.totalPrice) && Intrinsics.m123810e(this.totalPriceAmount, graphQLHotelCreateTripParams.totalPriceAmount) && Intrinsics.m123810e(this.currencyCode, graphQLHotelCreateTripParams.currencyCode) && Intrinsics.m123810e(this.fencingAttributes, graphQLHotelCreateTripParams.fencingAttributes) && this.shopWithPoints == graphQLHotelCreateTripParams.shopWithPoints && Intrinsics.m123810e(this.groundTransfersOfferToken, graphQLHotelCreateTripParams.groundTransfersOfferToken);
    }

    public final List<LodgingPrepareCheckoutAction.CheckoutOption> getCheckoutOptions() {
        return this.checkoutOptions;
    }

    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    public final String getFencingAttributes() {
        return this.fencingAttributes;
    }

    public final List<String> getGroundTransfersOfferToken() {
        return this.groundTransfersOfferToken;
    }

    @NotNull
    public final String getHotelName() {
        return this.hotelName;
    }

    @NotNull
    public final List<LodgingPrepareCheckoutAction.OfferToken> getOfferTokens() {
        return this.offerTokens;
    }

    @NotNull
    public final List<Offer.PropertyNaturalKey> getPropertyNaturalKeys() {
        return this.propertyNaturalKeys;
    }

    public final boolean getShopWithPoints() {
        return this.shopWithPoints;
    }

    public final LodgingPrepareCheckoutAction.TotalPrice getTotalPrice() {
        return this.totalPrice;
    }

    public final Double getTotalPriceAmount() {
        return this.totalPriceAmount;
    }

    public int hashCode() {
        int iHashCode = ((((this.propertyNaturalKeys.hashCode() * 31) + this.hotelName.hashCode()) * 31) + this.offerTokens.hashCode()) * 31;
        List<LodgingPrepareCheckoutAction.CheckoutOption> list = this.checkoutOptions;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        LodgingPrepareCheckoutAction.TotalPrice totalPrice = this.totalPrice;
        int iHashCode3 = (iHashCode2 + (totalPrice == null ? 0 : totalPrice.hashCode())) * 31;
        Double d14 = this.totalPriceAmount;
        int iHashCode4 = (iHashCode3 + (d14 == null ? 0 : d14.hashCode())) * 31;
        String str = this.currencyCode;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.fencingAttributes;
        int iHashCode6 = (((iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.shopWithPoints)) * 31;
        List<String> list2 = this.groundTransfersOfferToken;
        return iHashCode6 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public final AndroidPropertyCheckoutPrepareCheckoutMutation toCreateTripMutation(@NotNull ContextInput contextInput) {
        AbstractC46506w0 abstractC46506w0M146517a;
        AbstractC46506w0 abstractC46506w0M146519c;
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(HotelGraphQLMapper.INSTANCE.toMapped(this.propertyNaturalKeys));
        List<String> list = this.groundTransfersOfferToken;
        if (list == null || list.isEmpty()) {
            abstractC46506w0M146517a = companion.m146517a();
        } else {
            List<String> list2 = this.groundTransfersOfferToken;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(new GroundTransfersNaturalKeyInput((String) it.next()));
            }
            abstractC46506w0M146517a = companion.m146519c(arrayList);
        }
        AbstractC46506w0 abstractC46506w0 = abstractC46506w0M146517a;
        List<String> list3 = this.groundTransfersOfferToken;
        if (list3 == null || list3.isEmpty()) {
            LodgingPrepareCheckoutAction.TotalPrice totalPrice = this.totalPrice;
            abstractC46506w0M146519c = totalPrice != null ? AbstractC46506w0.INSTANCE.m146519c(createMoneyInputWithBackendData(totalPrice)) : AbstractC46506w0.INSTANCE.m146519c(createMoneyInputWithClientSideData(this.totalPriceAmount, this.currencyCode));
        } else {
            abstractC46506w0M146519c = AbstractC46506w0.INSTANCE.m146517a();
        }
        AbstractC46506w0 abstractC46506w02 = abstractC46506w0M146519c;
        List<LodgingPrepareCheckoutAction.CheckoutOption> list4 = this.checkoutOptions;
        return new AndroidPropertyCheckoutPrepareCheckoutMutation(contextInput, abstractC46506w0M146519c2, null, null, null, abstractC46506w0, abstractC46506w02, (list4 == null || list4.isEmpty()) ? AbstractC46506w0.INSTANCE.m146519c(createCheckoutOptionsWithClientSideData(this.shopWithPoints, this.fencingAttributes)) : AbstractC46506w0.INSTANCE.m146519c(createCheckoutOptionsWithBackendData(this.checkoutOptions)), AbstractC46506w0.INSTANCE.m146519c(createOfferTokenInput(this.offerTokens)), 28, null);
    }

    @NotNull
    public String toString() {
        return "GraphQLHotelCreateTripParams(propertyNaturalKeys=" + this.propertyNaturalKeys + ", hotelName=" + this.hotelName + ", offerTokens=" + this.offerTokens + ", checkoutOptions=" + this.checkoutOptions + ", totalPrice=" + this.totalPrice + ", totalPriceAmount=" + this.totalPriceAmount + ", currencyCode=" + this.currencyCode + ", fencingAttributes=" + this.fencingAttributes + ", shopWithPoints=" + this.shopWithPoints + ", groundTransfersOfferToken=" + this.groundTransfersOfferToken + ")";
    }

    public /* synthetic */ GraphQLHotelCreateTripParams(List list, String str, List list2, List list3, LodgingPrepareCheckoutAction.TotalPrice totalPrice, Double d14, String str2, String str3, boolean z14, List list4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, str, list2, list3, totalPrice, d14, str2, str3, z14, (i14 & 512) != 0 ? null : list4);
    }
}
