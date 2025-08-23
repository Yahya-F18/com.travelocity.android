package com.expedia.packages.network.extensions;

import cd.MultiItemSearchContextCreatedResponse;
import cd.MultiItemSearchContextErrorResponse;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.bookings.data.pricepresentation.PackagePricePresentationFactory;
import com.expedia.bookings.platformfeatures.Money;
import com.expedia.packages.data.Analytics;
import com.expedia.packages.data.Button;
import com.expedia.packages.data.ClickAnalytics;
import com.expedia.packages.data.PrepareCheckoutFailureReason;
import com.expedia.packages.data.PricePresentationDialogData;
import com.expedia.packages.data.ToolbarData;
import com.expedia.packages.shared.data.ActivityNaturalKey;
import com.expedia.packages.shared.data.ActivityProduct;
import com.expedia.packages.shared.data.CheckoutOption;
import com.expedia.packages.shared.data.Date;
import com.expedia.packages.shared.data.FlightNaturalKey;
import com.expedia.packages.shared.data.FlightProduct;
import com.expedia.packages.shared.data.GTProduct;
import com.expedia.packages.shared.data.GroundTransfersNaturalKey;
import com.expedia.packages.shared.data.PackageNaturalKey;
import com.expedia.packages.shared.data.PackagesProduct;
import com.expedia.packages.shared.data.PropertyNaturalKey;
import com.expedia.packages.shared.data.PropertyProduct;
import com.expedia.packages.shared.data.PropertyRoom;
import com.expedia.packages.shared.data.ShoppingPathPrimers;
import com.expedia.packages.shared.data.TravelerDetail;
import com.expedia.packages.shared.data.TripSaveItemPrimer;
import com.expedia.packages.udp.data.FlightCardInput;
import com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewState;
import eg.PackageDetailsQuery;
import eg.PackagesPriceDetailsQuery;
import eg.PrepareCheckoutBySessionIdMutation;
import eg.PrepareCheckoutMutation;
import ge.EgdsStandardMessagingCard;
import gg.PrepareCheckoutResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ActivityNaturalKeyInput;
import md0.CheckoutOptionInput;
import md0.ContextInput;
import md0.DateInput;
import md0.FlightNaturalKeyInput;
import md0.FlightsDetailComponentsCriteriaInput;
import md0.FlightsJourneyCriteriaInput;
import md0.FlightsSearchContextInput;
import md0.FlightsTravelerDetailsInput;
import md0.GroundTransfersNaturalKeyInput;
import md0.MishopUIPropertyContentPrimerInput;
import md0.MoneyInput;
import md0.MultiItemContextInput;
import md0.MultiItemProductsInput;
import md0.PackageNaturalKeyInput;
import md0.PriceDetailsOptionsInput;
import md0.PropertyDetailsMultiItemShoppingActionInput;
import md0.PropertyNaturalKeyInput;
import md0.PropertyRoomInput;
import md0.PropertySearchMultiItemShoppingActionInput;
import md0.ShoppedProductInput;
import md0.ShoppingContextInput;
import md0.TravelerDetailsInput;
import md0.ak2;
import md0.ax1;
import md0.fp3;
import md0.hs2;
import md0.i91;
import md0.jc3;
import md0.td1;
import md0.ud1;
import org.jetbrains.annotations.NotNull;
import p587rx.PackagePricePresentation;
import p699wb.AndroidMishopSharedUIChangeSelectedProductMutation;
import p699wb.AndroidMishopSharedUIUpdateProductMutation;
import p699wb.PackageDetailsOneKeyBannerQuery;
import p699wb.PackagesAddProductMutation;
import p699wb.PackagesRemoveProductMutation;
import p755xw.MishopUIDialogFooterButton;
import p755xw.MishopUIFullscreenDialog;
import re.MishopUIPlacardNotification;
import x40.TripSaveItemQuery;

/* compiled from: PackagesUdpExtensions.kt */
@Metadata(m122959d1 = {"\u0000Ð\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\b\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0007J\u001f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u000f0\u000b2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u000f0\u000b2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0014J+\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u000f0\u000b2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u0014J+\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u000f0\u000b2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u000fH\u0002¢\u0006\u0004\b \u0010\u0014J+\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u000f0\u000b2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u000fH\u0002¢\u0006\u0004\b$\u0010\u0014J\u0019\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020*2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b+\u0010,J+\u00103\u001a\u0004\u0018\u000102*\u00020%2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020*¢\u0006\u0004\b3\u00104J#\u00106\u001a\u0004\u0018\u000105*\u00020%2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/¢\u0006\u0004\b6\u00107J#\u00109\u001a\u0004\u0018\u000108*\u00020%2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/¢\u0006\u0004\b9\u0010:J#\u0010>\u001a\u00020=*\u00020;2\u0006\u0010.\u001a\u00020-2\b\u0010<\u001a\u0004\u0018\u00010/¢\u0006\u0004\b>\u0010?J\u0011\u0010A\u001a\u00020@*\u00020\u0004¢\u0006\u0004\bA\u0010BJ}\u0010H\u001a\u00020G2\u0006\u0010.\u001a\u00020-2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u000f2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u000f2\u000e\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u000f2\u000e\u0010D\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020E0\u000f¢\u0006\u0004\bH\u0010IJ+\u0010L\u001a\u00020K2\u0006\u0010.\u001a\u00020-2\u0006\u0010J\u001a\u00020/2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020E0\u000f¢\u0006\u0004\bL\u0010MJ\u001d\u0010O\u001a\n\u0012\u0004\u0012\u00020N\u0018\u00010\u000f2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\bO\u0010PJ\u0019\u0010S\u001a\u0004\u0018\u00010R2\b\u0010&\u001a\u0004\u0018\u00010Q¢\u0006\u0004\bS\u0010TJ\u0017\u0010V\u001a\u0004\u0018\u00010U2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\bV\u0010WJ3\u0010^\u001a\u0004\u0018\u00010]*\u00020X2\u0006\u0010Z\u001a\u00020Y2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010/2\n\b\u0002\u0010\\\u001a\u0004\u0018\u00010[¢\u0006\u0004\b^\u0010_J!\u0010c\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010/\u0012\u0006\u0012\u0004\u0018\u00010b0a*\u00020`¢\u0006\u0004\bc\u0010dJ!\u0010f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010e\u0012\u0006\u0012\u0004\u0018\u00010/0a*\u00020`¢\u0006\u0004\bf\u0010dJ\u0013\u0010h\u001a\u0004\u0018\u00010g*\u00020`¢\u0006\u0004\bh\u0010iJ\u0013\u0010h\u001a\u0004\u0018\u00010g*\u00020j¢\u0006\u0004\bh\u0010kJ)\u0010c\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010/\u0012\u0006\u0012\u0004\u0018\u00010/\u0012\u0006\u0012\u0004\u0018\u00010m0l*\u00020j¢\u0006\u0004\bc\u0010nJ\u0013\u0010o\u001a\u0004\u0018\u00010/*\u00020j¢\u0006\u0004\bo\u0010pJ\u0013\u0010h\u001a\u0004\u0018\u00010g*\u00020q¢\u0006\u0004\bh\u0010rJ)\u0010c\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010/\u0012\u0006\u0012\u0004\u0018\u00010/\u0012\u0006\u0012\u0004\u0018\u00010m0l*\u00020q¢\u0006\u0004\bc\u0010sJ\u0013\u0010o\u001a\u0004\u0018\u00010/*\u00020q¢\u0006\u0004\bo\u0010tJ\u0013\u0010v\u001a\u0004\u0018\u00010/*\u00020u¢\u0006\u0004\bv\u0010wJ\u0013\u0010h\u001a\u0004\u0018\u00010g*\u00020u¢\u0006\u0004\bh\u0010xJ\u0011\u0010z\u001a\u00020/*\u00020y¢\u0006\u0004\bz\u0010{¨\u0006|"}, m122960d2 = {"Lcom/expedia/packages/network/extensions/PackagesUdpExtensions;", "", "<init>", "()V", "Lgg/p0$g;", "Lcom/expedia/packages/data/Button;", "getHomeButton", "(Lgg/p0$g;)Lcom/expedia/packages/data/Button;", "getRetryButton", "Lcom/expedia/bookings/platformfeatures/Money;", "totalPrice", "Lma/w0;", "Lmd0/uc2;", "getMoneyInput", "(Lcom/expedia/bookings/platformfeatures/Money;)Lma/w0;", "", "Lcom/expedia/packages/shared/data/FlightProduct;", "flightProduct", "Lmd0/py0;", "createFlightNaturalKeyInput", "(Ljava/util/List;)Lma/w0;", "Lcom/expedia/packages/shared/data/GTProduct;", "gtProduct", "Lmd0/kf1;", "createGTNaturalKeyInput", "Lcom/expedia/packages/shared/data/PackagesProduct;", "packageProduct", "Lmd0/sj2;", "createPackagesNaturalKeyInput", "Lcom/expedia/packages/shared/data/ActivityProduct;", "activityProducts", "Lmd0/t2;", "createActivitiesNaturalKeyInput", "Lcom/expedia/packages/shared/data/PropertyProduct;", "propertyProduct", "Lmd0/t13;", "createPropertyNaturalKeyInput", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers;", "shoppingPathPrimers", "Lmd0/bc2;", "getMishopUIPropertyContentPrimer", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers;)Lmd0/bc2;", "", "isPropertyPrimersValid", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers;)Z", "Lmd0/u40;", "contextInput", "", "priceToken", "isQuerySplitEnabled", "Leg/d;", "toAndroidPackagesRateDetailPackagesDetailQuery", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers;Lmd0/u40;Ljava/lang/String;Z)Leg/d;", "Leg/e;", "toAndroidPackagesPriceDetailsQuery", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers;Lmd0/u40;Ljava/lang/String;)Leg/e;", "Lwb/q0;", "toAndroidPackageDetailsOneKeyBannerQuery", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers;Lmd0/u40;Ljava/lang/String;)Lwb/q0;", "Lcom/expedia/packages/shared/data/TripSaveItemPrimer;", "encodedString", "Lx40/a;", "toTripSaveItemQuery", "(Lcom/expedia/packages/shared/data/TripSaveItemPrimer;Lmd0/u40;Ljava/lang/String;)Lx40/a;", "Lcom/expedia/packages/data/PrepareCheckoutFailureReason;", "toPrepareCheckoutFailureReason", "(Lgg/p0$g;)Lcom/expedia/packages/data/PrepareCheckoutFailureReason;", "packagesProduct", "activitiesProduct", "Lcom/expedia/packages/shared/data/CheckoutOption;", "checkoutOptions", "Leg/g;", "createMutation", "(Lmd0/u40;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/expedia/bookings/platformfeatures/Money;Ljava/util/List;)Leg/g;", "sessionId", "Leg/f;", "createCheckoutMutation", "(Lmd0/u40;Ljava/lang/String;Ljava/util/List;)Leg/f;", "Lmd0/ba3;", "getShoppedProducts", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers;)Ljava/util/List;", "Lre/c30$g;", "Lmd0/ns2;", "getPriceDetailsInput", "(Lre/c30$g;)Lmd0/ns2;", "Lmd0/v21;", "getFlightsDetailComponentCriteria", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers;)Lmd0/v21;", "Lxw/y0;", "Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationFactory;", "pricePresentationFactory", "Lge/b8;", "reassuranceCard", "Lcom/expedia/packages/data/PricePresentationDialogData;", "toPricePresentationDialogData", "(Lxw/y0;Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationFactory;Ljava/lang/String;Lge/b8;)Lcom/expedia/packages/data/PricePresentationDialogData;", "Lwb/d$b;", "Lkotlin/Pair;", "", "extractSessionWithToken", "(Lwb/d$b;)Lkotlin/Pair;", "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "extractSessionInfoWithToken", "Lcd/g;", "errorNode", "(Lwb/d$b;)Lcd/g;", "Lwb/v0$c;", "(Lwb/v0$c;)Lcd/g;", "Lkotlin/Triple;", "Lmd0/ak2;", "(Lwb/v0$c;)Lkotlin/Triple;", "extractToastMessage", "(Lwb/v0$c;)Ljava/lang/String;", "Lwb/x0$b;", "(Lwb/x0$b;)Lcd/g;", "(Lwb/x0$b;)Lkotlin/Triple;", "(Lwb/x0$b;)Ljava/lang/String;", "Lwb/c$c;", "extractSession", "(Lwb/c$c;)Ljava/lang/String;", "(Lwb/c$c;)Lcd/g;", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerViewState;", "toMultiItemPriceToken", "(Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerViewState;)Ljava/lang/String;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackagesUdpExtensions {
    public static final int $stable = 0;

    @NotNull
    public static final PackagesUdpExtensions INSTANCE = new PackagesUdpExtensions();

    private PackagesUdpExtensions() {
    }

    private final AbstractC46506w0<List<ActivityNaturalKeyInput>> createActivitiesNaturalKeyInput(List<ActivityProduct> activityProducts) {
        ArrayList arrayList;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        if (activityProducts != null) {
            List<ActivityProduct> list = activityProducts;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new ActivityNaturalKeyInput(((ActivityProduct) it.next()).getOfferToken(), ""));
            }
        } else {
            arrayList = null;
        }
        return companion.m146519c(arrayList);
    }

    private final AbstractC46506w0<List<FlightNaturalKeyInput>> createFlightNaturalKeyInput(List<FlightProduct> flightProduct) {
        ArrayList arrayList;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        if (flightProduct != null) {
            List<FlightProduct> list = flightProduct;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (FlightProduct flightProduct2 : list) {
                String offerToken = flightProduct2.getOfferToken();
                List<String> productTokens = flightProduct2.getProductTokens();
                List<TravelerDetail> travelers = flightProduct2.getTravelers();
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(travelers, 10));
                for (TravelerDetail travelerDetail : travelers) {
                    arrayList2.add(new TravelerDetailsInput(AbstractC46506w0.INSTANCE.m146519c(travelerDetail.getAge()), travelerDetail.getType()));
                }
                arrayList.add(new FlightNaturalKeyInput(null, null, offerToken, productTokens, arrayList2, 3, null));
            }
        } else {
            arrayList = null;
        }
        return companion.m146519c(arrayList);
    }

    private final AbstractC46506w0<List<GroundTransfersNaturalKeyInput>> createGTNaturalKeyInput(List<GTProduct> gtProduct) {
        ArrayList arrayList;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        if (gtProduct != null) {
            List<GTProduct> list = gtProduct;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new GroundTransfersNaturalKeyInput(((GTProduct) it.next()).getOfferToken()));
            }
        } else {
            arrayList = null;
        }
        return companion.m146519c(arrayList);
    }

    private final AbstractC46506w0<List<PackageNaturalKeyInput>> createPackagesNaturalKeyInput(List<PackagesProduct> packageProduct) {
        ArrayList arrayList;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        if (packageProduct != null) {
            List<PackagesProduct> list = packageProduct;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new PackageNaturalKeyInput(((PackagesProduct) it.next()).getOfferToken()));
            }
        } else {
            arrayList = null;
        }
        return companion.m146519c(arrayList);
    }

    private final AbstractC46506w0<List<PropertyNaturalKeyInput>> createPropertyNaturalKeyInput(List<PropertyProduct> propertyProduct) {
        ArrayList arrayList;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        if (propertyProduct != null) {
            List<PropertyProduct> list = propertyProduct;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (PropertyProduct propertyProduct2 : list) {
                DateInput dateInput = new DateInput(propertyProduct2.getCheckOut().getDay(), propertyProduct2.getCheckOut().getMonth(), propertyProduct2.getCheckOut().getYear());
                DateInput dateInput2 = new DateInput(propertyProduct2.getCheckIn().getDay(), propertyProduct2.getCheckIn().getMonth(), propertyProduct2.getCheckIn().getYear());
                String id4 = propertyProduct2.getId();
                ax1 inventoryType = propertyProduct2.getInventoryType();
                AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
                AbstractC46506w0 abstractC46506w0M146519c = companion2.m146519c(propertyProduct2.getNoCreditCard());
                String ratePlanId = propertyProduct2.getRatePlanId();
                AbstractC46506w0 abstractC46506w0M146519c2 = companion2.m146519c(propertyProduct2.getRatePlanType());
                String roomTypeId = propertyProduct2.getRoomTypeId();
                List<PropertyRoom> rooms = propertyProduct2.getRooms();
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(rooms, 10));
                for (PropertyRoom propertyRoom : rooms) {
                    arrayList2.add(new PropertyRoomInput(propertyRoom.getChildAges(), propertyRoom.getNumberOfAdults(), null, 4, null));
                }
                arrayList.add(new PropertyNaturalKeyInput(null, dateInput2, dateInput, null, id4, inventoryType, null, null, null, abstractC46506w0M146519c, null, ratePlanId, abstractC46506w0M146519c2, arrayList2, roomTypeId, AbstractC46506w0.INSTANCE.m146519c(propertyProduct2.getShoppingPath()), 1481, null));
            }
        } else {
            arrayList = null;
        }
        return companion.m146519c(arrayList);
    }

    private final Button getHomeButton(PrepareCheckoutResponse.OnCheckoutFailureReason onCheckoutFailureReason) {
        String text;
        String referrerId;
        PrepareCheckoutResponse.OnMishopUIDialogHomeButton onMishopUIDialogHomeButton;
        MishopUIDialogFooterButton mishopUIDialogFooterButton;
        MishopUIDialogFooterButton.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics;
        String linkName;
        PrepareCheckoutResponse.OnMishopUIDialogHomeButton onMishopUIDialogHomeButton2;
        MishopUIDialogFooterButton mishopUIDialogFooterButton2;
        MishopUIDialogFooterButton.Analytics analytics2;
        ClientSideAnalytics clientSideAnalytics2;
        PrepareCheckoutResponse.OnMishopUIDialogHomeButton onMishopUIDialogHomeButton3;
        MishopUIDialogFooterButton mishopUIDialogFooterButton3;
        PrepareCheckoutResponse.Button button = (PrepareCheckoutResponse.Button) CollectionsKt.firstOrNull(onCheckoutFailureReason.getFailureDialog().getFooter().m89194a());
        String str = "";
        if (button == null || (onMishopUIDialogHomeButton3 = button.getOnMishopUIDialogHomeButton()) == null || (mishopUIDialogFooterButton3 = onMishopUIDialogHomeButton3.getMishopUIDialogFooterButton()) == null || (text = mishopUIDialogFooterButton3.getText()) == null) {
            text = "";
        }
        PrepareCheckoutResponse.Button button2 = (PrepareCheckoutResponse.Button) CollectionsKt.firstOrNull(onCheckoutFailureReason.getFailureDialog().getFooter().m89194a());
        if (button2 == null || (onMishopUIDialogHomeButton2 = button2.getOnMishopUIDialogHomeButton()) == null || (mishopUIDialogFooterButton2 = onMishopUIDialogHomeButton2.getMishopUIDialogFooterButton()) == null || (analytics2 = mishopUIDialogFooterButton2.getAnalytics()) == null || (clientSideAnalytics2 = analytics2.getClientSideAnalytics()) == null || (referrerId = clientSideAnalytics2.getReferrerId()) == null) {
            referrerId = "";
        }
        PrepareCheckoutResponse.Button button3 = (PrepareCheckoutResponse.Button) CollectionsKt.firstOrNull(onCheckoutFailureReason.getFailureDialog().getFooter().m89194a());
        if (button3 != null && (onMishopUIDialogHomeButton = button3.getOnMishopUIDialogHomeButton()) != null && (mishopUIDialogFooterButton = onMishopUIDialogHomeButton.getMishopUIDialogFooterButton()) != null && (analytics = mishopUIDialogFooterButton.getAnalytics()) != null && (clientSideAnalytics = analytics.getClientSideAnalytics()) != null && (linkName = clientSideAnalytics.getLinkName()) != null) {
            str = linkName;
        }
        return new Button(text, new ClickAnalytics(referrerId, str));
    }

    private final MishopUIPropertyContentPrimerInput getMishopUIPropertyContentPrimer(ShoppingPathPrimers shoppingPathPrimers) {
        String packageType;
        PropertyNaturalKey propertyNaturalKey;
        MultiItemSessionInfo changeRoom;
        String packageType2;
        MultiItemSessionInfo changeRoom2;
        MultiItemSessionInfo changeProperty;
        MultiItemSessionInfo changeProperty2;
        if (!isPropertyPrimersValid(shoppingPathPrimers)) {
            return null;
        }
        ShoppingPathPrimers.PropertyPrimers propertyPrimers = shoppingPathPrimers.getPropertyPrimers();
        String sessionId = (propertyPrimers == null || (changeProperty2 = propertyPrimers.getChangeProperty()) == null) ? null : changeProperty2.getSessionId();
        Intrinsics.m123813h(sessionId, "null cannot be cast to non-null type kotlin.String");
        ak2.Companion companion = ak2.INSTANCE;
        ShoppingPathPrimers.PropertyPrimers propertyPrimers2 = shoppingPathPrimers.getPropertyPrimers();
        String str = "";
        if (propertyPrimers2 == null || (changeProperty = propertyPrimers2.getChangeProperty()) == null || (packageType = changeProperty.getPackageType()) == null) {
            packageType = "";
        }
        ShoppingContextInput shoppingContextInput = new ShoppingContextInput(new AbstractC46506w0.Present(new MultiItemContextInput(sessionId, companion.m147297d(packageType), null, 4, null)));
        ShoppingPathPrimers.PropertyPrimers propertyPrimers3 = shoppingPathPrimers.getPropertyPrimers();
        String sessionId2 = (propertyPrimers3 == null || (changeRoom2 = propertyPrimers3.getChangeRoom()) == null) ? null : changeRoom2.getSessionId();
        Intrinsics.m123813h(sessionId2, "null cannot be cast to non-null type kotlin.String");
        ShoppingPathPrimers.PropertyPrimers propertyPrimers4 = shoppingPathPrimers.getPropertyPrimers();
        if (propertyPrimers4 != null && (changeRoom = propertyPrimers4.getChangeRoom()) != null && (packageType2 = changeRoom.getPackageType()) != null) {
            str = packageType2;
        }
        ShoppingContextInput shoppingContextInput2 = new ShoppingContextInput(new AbstractC46506w0.Present(new MultiItemContextInput(sessionId2, companion.m147297d(str), null, 4, null)));
        PropertySearchMultiItemShoppingActionInput propertySearchMultiItemShoppingActionInput = new PropertySearchMultiItemShoppingActionInput(shoppingContextInput);
        PropertyDetailsMultiItemShoppingActionInput propertyDetailsMultiItemShoppingActionInput = new PropertyDetailsMultiItemShoppingActionInput(shoppingContextInput2);
        ShoppingPathPrimers.PropertyPrimers propertyPrimers5 = shoppingPathPrimers.getPropertyPrimers();
        PropertyNaturalKeyInput propertyNaturalKeyInput = (propertyPrimers5 == null || (propertyNaturalKey = propertyPrimers5.getPropertyNaturalKey()) == null) ? null : PackagesGraphQLExtensions.INSTANCE.toPropertyNaturalKeyInput(propertyNaturalKey);
        Intrinsics.m123813h(propertyNaturalKeyInput, "null cannot be cast to non-null type com.bex.graphqlmodels.type.PropertyNaturalKeyInput");
        AbstractC46506w0.a aVarM146517a = AbstractC46506w0.INSTANCE.m146517a();
        ShoppingPathPrimers.PropertyPrimers propertyPrimers6 = shoppingPathPrimers.getPropertyPrimers();
        String changePropertyLink = propertyPrimers6 != null ? propertyPrimers6.getChangePropertyLink() : null;
        Intrinsics.m123813h(changePropertyLink, "null cannot be cast to non-null type kotlin.String");
        ShoppingPathPrimers.PropertyPrimers propertyPrimers7 = shoppingPathPrimers.getPropertyPrimers();
        String changeRooomLink = propertyPrimers7 != null ? propertyPrimers7.getChangeRooomLink() : null;
        Intrinsics.m123813h(changeRooomLink, "null cannot be cast to non-null type kotlin.String");
        return new MishopUIPropertyContentPrimerInput(propertySearchMultiItemShoppingActionInput, propertyDetailsMultiItemShoppingActionInput, propertyNaturalKeyInput, aVarM146517a, changePropertyLink, changeRooomLink);
    }

    private final AbstractC46506w0<MoneyInput> getMoneyInput(Money totalPrice) {
        if (totalPrice == null) {
            return AbstractC46506w0.INSTANCE.m146517a();
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return companion.m146519c(new MoneyInput(totalPrice.amount.doubleValue(), companion.m146519c(totalPrice.currencyCode)));
    }

    private final Button getRetryButton(PrepareCheckoutResponse.OnCheckoutFailureReason onCheckoutFailureReason) {
        String text;
        String referrerId;
        PrepareCheckoutResponse.OnMishopUIDialogRetryButton onMishopUIDialogRetryButton;
        MishopUIDialogFooterButton mishopUIDialogFooterButton;
        MishopUIDialogFooterButton.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics;
        String linkName;
        PrepareCheckoutResponse.OnMishopUIDialogRetryButton onMishopUIDialogRetryButton2;
        MishopUIDialogFooterButton mishopUIDialogFooterButton2;
        MishopUIDialogFooterButton.Analytics analytics2;
        ClientSideAnalytics clientSideAnalytics2;
        PrepareCheckoutResponse.OnMishopUIDialogRetryButton onMishopUIDialogRetryButton3;
        MishopUIDialogFooterButton mishopUIDialogFooterButton3;
        PrepareCheckoutResponse.Button button = (PrepareCheckoutResponse.Button) CollectionsKt.m123365x0(onCheckoutFailureReason.getFailureDialog().getFooter().m89194a(), 1);
        String str = "";
        if (button == null || (onMishopUIDialogRetryButton3 = button.getOnMishopUIDialogRetryButton()) == null || (mishopUIDialogFooterButton3 = onMishopUIDialogRetryButton3.getMishopUIDialogFooterButton()) == null || (text = mishopUIDialogFooterButton3.getText()) == null) {
            text = "";
        }
        PrepareCheckoutResponse.Button button2 = (PrepareCheckoutResponse.Button) CollectionsKt.m123365x0(onCheckoutFailureReason.getFailureDialog().getFooter().m89194a(), 1);
        if (button2 == null || (onMishopUIDialogRetryButton2 = button2.getOnMishopUIDialogRetryButton()) == null || (mishopUIDialogFooterButton2 = onMishopUIDialogRetryButton2.getMishopUIDialogFooterButton()) == null || (analytics2 = mishopUIDialogFooterButton2.getAnalytics()) == null || (clientSideAnalytics2 = analytics2.getClientSideAnalytics()) == null || (referrerId = clientSideAnalytics2.getReferrerId()) == null) {
            referrerId = "";
        }
        PrepareCheckoutResponse.Button button3 = (PrepareCheckoutResponse.Button) CollectionsKt.m123365x0(onCheckoutFailureReason.getFailureDialog().getFooter().m89194a(), 1);
        if (button3 != null && (onMishopUIDialogRetryButton = button3.getOnMishopUIDialogRetryButton()) != null && (mishopUIDialogFooterButton = onMishopUIDialogRetryButton.getMishopUIDialogFooterButton()) != null && (analytics = mishopUIDialogFooterButton.getAnalytics()) != null && (clientSideAnalytics = analytics.getClientSideAnalytics()) != null && (linkName = clientSideAnalytics.getLinkName()) != null) {
            str = linkName;
        }
        return new Button(text, new ClickAnalytics(referrerId, str));
    }

    private final boolean isPropertyPrimersValid(ShoppingPathPrimers shoppingPathPrimers) {
        ShoppingPathPrimers.PropertyPrimers propertyPrimers = shoppingPathPrimers.getPropertyPrimers();
        return ((propertyPrimers != null ? propertyPrimers.getChangeProperty() : null) == null || propertyPrimers.getChangeRoom() == null || propertyPrimers.getPropertyNaturalKey() == null || propertyPrimers.getChangePropertyLink() == null || propertyPrimers.getChangeRooomLink() == null) ? false : true;
    }

    public static /* synthetic */ PricePresentationDialogData toPricePresentationDialogData$default(PackagesUdpExtensions packagesUdpExtensions, MishopUIFullscreenDialog mishopUIFullscreenDialog, PackagePricePresentationFactory packagePricePresentationFactory, String str, EgdsStandardMessagingCard egdsStandardMessagingCard, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = null;
        }
        if ((i14 & 4) != 0) {
            egdsStandardMessagingCard = null;
        }
        return packagesUdpExtensions.toPricePresentationDialogData(mishopUIFullscreenDialog, packagePricePresentationFactory, str, egdsStandardMessagingCard);
    }

    @NotNull
    public final PrepareCheckoutBySessionIdMutation createCheckoutMutation(@NotNull ContextInput contextInput, @NotNull String sessionId, @NotNull List<CheckoutOption> checkoutOptions) {
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(checkoutOptions, "checkoutOptions");
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        List<CheckoutOption> list = checkoutOptions;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (CheckoutOption checkoutOption : list) {
            arrayList.add(new CheckoutOptionInput(checkoutOption.getType(), checkoutOption.getValue()));
        }
        return new PrepareCheckoutBySessionIdMutation(contextInput, sessionId, companion.m146518b(arrayList));
    }

    @NotNull
    public final PrepareCheckoutMutation createMutation(@NotNull ContextInput contextInput, List<FlightProduct> flightProduct, List<PropertyProduct> propertyProduct, List<GTProduct> gtProduct, List<PackagesProduct> packagesProduct, List<ActivityProduct> activitiesProduct, Money totalPrice, @NotNull List<CheckoutOption> checkoutOptions) {
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(checkoutOptions, "checkoutOptions");
        AbstractC46506w0<List<FlightNaturalKeyInput>> abstractC46506w0CreateFlightNaturalKeyInput = createFlightNaturalKeyInput(flightProduct);
        AbstractC46506w0<List<PropertyNaturalKeyInput>> abstractC46506w0CreatePropertyNaturalKeyInput = createPropertyNaturalKeyInput(propertyProduct);
        AbstractC46506w0<List<GroundTransfersNaturalKeyInput>> abstractC46506w0CreateGTNaturalKeyInput = createGTNaturalKeyInput(gtProduct);
        AbstractC46506w0<List<PackageNaturalKeyInput>> abstractC46506w0CreatePackagesNaturalKeyInput = createPackagesNaturalKeyInput(packagesProduct);
        AbstractC46506w0<List<ActivityNaturalKeyInput>> abstractC46506w0CreateActivitiesNaturalKeyInput = createActivitiesNaturalKeyInput(activitiesProduct);
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(C41062e.m123518e(hs2.f192464g));
        AbstractC46506w0<MoneyInput> moneyInput = getMoneyInput(totalPrice);
        List<CheckoutOption> list = checkoutOptions;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (CheckoutOption checkoutOption : list) {
            arrayList.add(new CheckoutOptionInput(checkoutOption.getType(), checkoutOption.getValue()));
        }
        return new PrepareCheckoutMutation(contextInput, abstractC46506w0CreateFlightNaturalKeyInput, abstractC46506w0CreatePropertyNaturalKeyInput, abstractC46506w0CreateGTNaturalKeyInput, abstractC46506w0CreateActivitiesNaturalKeyInput, abstractC46506w0CreatePackagesNaturalKeyInput, abstractC46506w0M146519c, moneyInput, companion.m146518b(arrayList));
    }

    public final MultiItemSearchContextErrorResponse errorNode(@NotNull AndroidMishopSharedUIUpdateProductMutation.Data data) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        return data.getMultiItemShopping().getUpdateProduct().getMultiItemSearchContextResult().getMultiItemSearchContextErrorResponse();
    }

    public final String extractSession(@NotNull AndroidMishopSharedUIChangeSelectedProductMutation.Data data) {
        MultiItemSearchContextCreatedResponse.Action action;
        MultiItemSearchContextCreatedResponse.ShoppingContext shoppingContext;
        MultiItemSearchContextCreatedResponse.MultiItem multiItem;
        Intrinsics.checkNotNullParameter(data, "<this>");
        MultiItemSearchContextCreatedResponse multiItemSearchContextCreatedResponse = data.getMultiItemShopping().getChangeSelectedProduct().getMultiItemSearchContextResult().getMultiItemSearchContextCreatedResponse();
        if (multiItemSearchContextCreatedResponse == null || (action = multiItemSearchContextCreatedResponse.getAction()) == null || (shoppingContext = action.getShoppingContext()) == null || (multiItem = shoppingContext.getMultiItem()) == null) {
            return null;
        }
        return multiItem.getId();
    }

    @NotNull
    public final Pair<MultiItemSessionInfo, String> extractSessionInfoWithToken(@NotNull AndroidMishopSharedUIUpdateProductMutation.Data data) {
        MultiItemSearchContextCreatedResponse.Action action;
        MultiItemSearchContextCreatedResponse.ShoppingContext shoppingContext;
        MultiItemSearchContextCreatedResponse.MultiItem multiItem;
        MultiItemSearchContextCreatedResponse.Action action2;
        MultiItemSearchContextCreatedResponse.ShoppingContext shoppingContext2;
        MultiItemSearchContextCreatedResponse.MultiItem multiItem2;
        Intrinsics.checkNotNullParameter(data, "<this>");
        MultiItemSearchContextCreatedResponse multiItemSearchContextCreatedResponse = data.getMultiItemShopping().getUpdateProduct().getMultiItemSearchContextResult().getMultiItemSearchContextCreatedResponse();
        String priceToken = null;
        MultiItemSessionInfo multiItemSessionInfo = (multiItemSearchContextCreatedResponse == null || (action2 = multiItemSearchContextCreatedResponse.getAction()) == null || (shoppingContext2 = action2.getShoppingContext()) == null || (multiItem2 = shoppingContext2.getMultiItem()) == null) ? null : new MultiItemSessionInfo(multiItem2.getId(), multiItem2.getPackageType().name());
        MultiItemSearchContextCreatedResponse multiItemSearchContextCreatedResponse2 = data.getMultiItemShopping().getUpdateProduct().getMultiItemSearchContextResult().getMultiItemSearchContextCreatedResponse();
        if (multiItemSearchContextCreatedResponse2 != null && (action = multiItemSearchContextCreatedResponse2.getAction()) != null && (shoppingContext = action.getShoppingContext()) != null && (multiItem = shoppingContext.getMultiItem()) != null) {
            priceToken = multiItem.getPriceToken();
        }
        return new Pair<>(multiItemSessionInfo, priceToken);
    }

    @NotNull
    public final Pair extractSessionWithToken(@NotNull AndroidMishopSharedUIUpdateProductMutation.Data data) {
        MultiItemSearchContextCreatedResponse.Action action;
        MultiItemSearchContextCreatedResponse.ShoppingContext shoppingContext;
        MultiItemSearchContextCreatedResponse.MultiItem multiItem;
        Intrinsics.checkNotNullParameter(data, "<this>");
        MultiItemSearchContextCreatedResponse multiItemSearchContextCreatedResponse = data.getMultiItemShopping().getUpdateProduct().getMultiItemSearchContextResult().getMultiItemSearchContextCreatedResponse();
        return new Pair((multiItemSearchContextCreatedResponse == null || (action = multiItemSearchContextCreatedResponse.getAction()) == null || (shoppingContext = action.getShoppingContext()) == null || (multiItem = shoppingContext.getMultiItem()) == null) ? null : multiItem.getId(), null);
    }

    public final String extractToastMessage(@NotNull PackagesAddProductMutation.Data data) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        MultiItemSearchContextCreatedResponse multiItemSearchContextCreatedResponse = data.getMultiItemShopping().getAddProducts().getMultiItemSearchContextResult().getMultiItemSearchContextCreatedResponse();
        if (multiItemSearchContextCreatedResponse != null) {
            return multiItemSearchContextCreatedResponse.getMessage();
        }
        return null;
    }

    public final FlightsDetailComponentsCriteriaInput getFlightsDetailComponentCriteria(@NotNull ShoppingPathPrimers shoppingPathPrimers) {
        ArrayList arrayList;
        ArrayList arrayList2;
        FlightNaturalKey naturalKey;
        FlightNaturalKey naturalKey2;
        ShoppingPathPrimers.FlightPrimers.DetailsCriteria detailsCriteria;
        List<ShoppingPathPrimers.FlightPrimers.TravelerDetails> travelerDetails;
        ShoppingPathPrimers.FlightPrimers.DetailsCriteria detailsCriteria2;
        List<ShoppingPathPrimers.FlightPrimers.JourneyCriteria> journeyCriteria;
        Intrinsics.checkNotNullParameter(shoppingPathPrimers, "shoppingPathPrimers");
        ShoppingPathPrimers.FlightPrimers flightPrimers = shoppingPathPrimers.getFlightPrimers();
        if (flightPrimers == null || (detailsCriteria2 = flightPrimers.getDetailsCriteria()) == null || (journeyCriteria = detailsCriteria2.getJourneyCriteria()) == null) {
            arrayList = null;
        } else {
            ArrayList<ShoppingPathPrimers.FlightPrimers.JourneyCriteria> arrayList3 = new ArrayList();
            for (Object obj : journeyCriteria) {
                ShoppingPathPrimers.FlightPrimers.JourneyCriteria journeyCriteria2 = (ShoppingPathPrimers.FlightPrimers.JourneyCriteria) obj;
                if (journeyCriteria2.getCabinClass() != null && journeyCriteria2.getOrigin() != null && journeyCriteria2.getDestination() != null && journeyCriteria2.getDepartureDate() != null) {
                    arrayList3.add(obj);
                }
            }
            ArrayList arrayList4 = new ArrayList(C41064g.m123540y(arrayList3, 10));
            for (ShoppingPathPrimers.FlightPrimers.JourneyCriteria journeyCriteria3 : arrayList3) {
                Date departureDate = journeyCriteria3.getDepartureDate();
                DateInput dateInput = departureDate != null ? PackagesGraphQLExtensions.INSTANCE.toDateInput(departureDate) : null;
                Intrinsics.m123813h(dateInput, "null cannot be cast to non-null type com.bex.graphqlmodels.type.DateInput");
                String destination = journeyCriteria3.getDestination();
                Intrinsics.m123813h(destination, "null cannot be cast to non-null type kotlin.String");
                AbstractC46506w0.Present present = new AbstractC46506w0.Present(journeyCriteria3.getCabinClass());
                String origin = journeyCriteria3.getOrigin();
                Intrinsics.m123813h(origin, "null cannot be cast to non-null type kotlin.String");
                arrayList4.add(new FlightsJourneyCriteriaInput(null, dateInput, destination, null, present, origin, null, 73, null));
            }
            arrayList = arrayList4;
        }
        ShoppingPathPrimers.FlightPrimers flightPrimers2 = shoppingPathPrimers.getFlightPrimers();
        if (flightPrimers2 == null || (detailsCriteria = flightPrimers2.getDetailsCriteria()) == null || (travelerDetails = detailsCriteria.getTravelerDetails()) == null) {
            arrayList2 = null;
        } else {
            ArrayList<ShoppingPathPrimers.FlightPrimers.TravelerDetails> arrayList5 = new ArrayList();
            for (Object obj2 : travelerDetails) {
                if (((ShoppingPathPrimers.FlightPrimers.TravelerDetails) obj2).getType() != null) {
                    arrayList5.add(obj2);
                }
            }
            ArrayList arrayList6 = new ArrayList(C41064g.m123540y(arrayList5, 10));
            for (ShoppingPathPrimers.FlightPrimers.TravelerDetails travelerDetails2 : arrayList5) {
                AbstractC46506w0.Present present2 = new AbstractC46506w0.Present(travelerDetails2.getAges());
                int count = travelerDetails2.getCount();
                td1.Companion companion = td1.INSTANCE;
                fp3 type = travelerDetails2.getType();
                String rawValue = type != null ? type.getRawValue() : null;
                Intrinsics.m123813h(rawValue, "null cannot be cast to non-null type kotlin.String");
                arrayList6.add(new FlightsTravelerDetailsInput(present2, count, companion.m158532b(rawValue)));
            }
            arrayList2 = arrayList6;
        }
        if (arrayList != null && !arrayList.isEmpty() && arrayList2 != null && !arrayList2.isEmpty()) {
            ShoppingPathPrimers.FlightPrimers flightPrimers3 = shoppingPathPrimers.getFlightPrimers();
            if (((flightPrimers3 == null || (naturalKey2 = flightPrimers3.getNaturalKey()) == null) ? null : naturalKey2.getOfferToken()) != null) {
                FlightsSearchContextInput flightsSearchContextInput = new FlightsSearchContextInput(null, null, null, null, null, null, ud1.f202151i, 63, null);
                ShoppingPathPrimers.FlightPrimers flightPrimers4 = shoppingPathPrimers.getFlightPrimers();
                String offerToken = (flightPrimers4 == null || (naturalKey = flightPrimers4.getNaturalKey()) == null) ? null : naturalKey.getOfferToken();
                Intrinsics.m123813h(offerToken, "null cannot be cast to non-null type kotlin.String");
                AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
                ShoppingPathPrimers.FlightPrimers flightPrimers5 = shoppingPathPrimers.getFlightPrimers();
                return new FlightsDetailComponentsCriteriaInput(flightsSearchContextInput, arrayList, offerToken, null, null, null, arrayList2, companion2.m146519c(flightPrimers5 != null ? flightPrimers5.getUpsellOfferToken() : null), 56, null);
            }
        }
        return null;
    }

    public final PriceDetailsOptionsInput getPriceDetailsInput(MishopUIPlacardNotification.PriceDetailsOptions shoppingPathPrimers) {
        if (shoppingPathPrimers != null) {
            return new PriceDetailsOptionsInput(null, shoppingPathPrimers.getMetaDeeplink(), AbstractC46506w0.INSTANCE.m146518b(shoppingPathPrimers.getNative()), null, 9, null);
        }
        return null;
    }

    public final List<ShoppedProductInput> getShoppedProducts(@NotNull ShoppingPathPrimers shoppingPathPrimers) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        List<ActivityNaturalKey> activities;
        List<PackageNaturalKey> packages;
        List<GroundTransfersNaturalKey> groundTransfer;
        List<PropertyNaturalKey> property;
        List<FlightNaturalKey> flights;
        Intrinsics.checkNotNullParameter(shoppingPathPrimers, "shoppingPathPrimers");
        List<ShoppingPathPrimers.ShoppedProducts> pricingDetailsPrimers = shoppingPathPrimers.getPricingDetailsPrimers();
        if (pricingDetailsPrimers == null) {
            return null;
        }
        List<ShoppingPathPrimers.ShoppedProducts> list = pricingDetailsPrimers;
        ArrayList arrayList6 = new ArrayList(C41064g.m123540y(list, 10));
        for (ShoppingPathPrimers.ShoppedProducts shoppedProducts : list) {
            ShoppingPathPrimers.ShoppedProducts.MultiItemProducts products = shoppedProducts.getProducts();
            if (products == null || (flights = products.getFlights()) == null) {
                arrayList = null;
            } else {
                List<FlightNaturalKey> list2 = flights;
                arrayList = new ArrayList(C41064g.m123540y(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(PackagesGraphQLExtensions.INSTANCE.toFlightNaturalKeyInput((FlightNaturalKey) it.next()));
                }
            }
            AbstractC46506w0.Present present = new AbstractC46506w0.Present(arrayList);
            ShoppingPathPrimers.ShoppedProducts.MultiItemProducts products2 = shoppedProducts.getProducts();
            if (products2 == null || (property = products2.getProperty()) == null) {
                arrayList2 = null;
            } else {
                List<PropertyNaturalKey> list3 = property;
                arrayList2 = new ArrayList(C41064g.m123540y(list3, 10));
                Iterator<T> it4 = list3.iterator();
                while (it4.hasNext()) {
                    arrayList2.add(PackagesGraphQLExtensions.INSTANCE.toPropertyNaturalKeyInput((PropertyNaturalKey) it4.next()));
                }
            }
            AbstractC46506w0.Present present2 = new AbstractC46506w0.Present(arrayList2);
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            ShoppingPathPrimers.ShoppedProducts.MultiItemProducts products3 = shoppedProducts.getProducts();
            if (products3 == null || (groundTransfer = products3.getGroundTransfer()) == null) {
                arrayList3 = null;
            } else {
                List<GroundTransfersNaturalKey> list4 = groundTransfer;
                arrayList3 = new ArrayList(C41064g.m123540y(list4, 10));
                Iterator<T> it5 = list4.iterator();
                while (it5.hasNext()) {
                    arrayList3.add(PackagesGraphQLExtensions.INSTANCE.toGTNaturalKeyInput((GroundTransfersNaturalKey) it5.next()));
                }
            }
            AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(arrayList3);
            AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
            ShoppingPathPrimers.ShoppedProducts.MultiItemProducts products4 = shoppedProducts.getProducts();
            if (products4 == null || (packages = products4.getPackages()) == null) {
                arrayList4 = null;
            } else {
                List<PackageNaturalKey> list5 = packages;
                arrayList4 = new ArrayList(C41064g.m123540y(list5, 10));
                Iterator<T> it6 = list5.iterator();
                while (it6.hasNext()) {
                    arrayList4.add(PackagesGraphQLExtensions.INSTANCE.toPackageNaturalKeyInput((PackageNaturalKey) it6.next()));
                }
            }
            AbstractC46506w0 abstractC46506w0M146519c2 = companion2.m146519c(arrayList4);
            AbstractC46506w0.Companion companion3 = AbstractC46506w0.INSTANCE;
            ShoppingPathPrimers.ShoppedProducts.MultiItemProducts products5 = shoppedProducts.getProducts();
            if (products5 == null || (activities = products5.getActivities()) == null) {
                arrayList5 = null;
            } else {
                List<ActivityNaturalKey> list6 = activities;
                arrayList5 = new ArrayList(C41064g.m123540y(list6, 10));
                Iterator<T> it7 = list6.iterator();
                while (it7.hasNext()) {
                    arrayList5.add(new ActivityNaturalKeyInput(((ActivityNaturalKey) it7.next()).getOfferToken(), ""));
                }
            }
            arrayList6.add(new ShoppedProductInput(new MultiItemProductsInput(companion3.m146519c(arrayList5), null, present, abstractC46506w0M146519c, abstractC46506w0M146519c2, present2, 2, null), jc3.f193601h));
        }
        return arrayList6;
    }

    public final PackageDetailsOneKeyBannerQuery toAndroidPackageDetailsOneKeyBannerQuery(@NotNull ShoppingPathPrimers shoppingPathPrimers, @NotNull ContextInput contextInput, @NotNull String priceToken) {
        Intrinsics.checkNotNullParameter(shoppingPathPrimers, "<this>");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(priceToken, "priceToken");
        List<ShoppedProductInput> shoppedProducts = getShoppedProducts(shoppingPathPrimers);
        MishopUIPropertyContentPrimerInput mishopUIPropertyContentPrimer = getMishopUIPropertyContentPrimer(shoppingPathPrimers);
        FlightsDetailComponentsCriteriaInput flightsDetailComponentCriteria = getFlightsDetailComponentCriteria(shoppingPathPrimers);
        boolean z14 = true;
        boolean z15 = mishopUIPropertyContentPrimer == null;
        if (flightsDetailComponentCriteria != null && shoppingPathPrimers.getSessionId() != null) {
            z14 = false;
        }
        if (z15 || z14 || shoppedProducts == null) {
            return null;
        }
        return new PackageDetailsOneKeyBannerQuery(contextInput, priceToken, shoppedProducts.get(0).getProducts());
    }

    public final PackagesPriceDetailsQuery toAndroidPackagesPriceDetailsQuery(@NotNull ShoppingPathPrimers shoppingPathPrimers, @NotNull ContextInput contextInput, @NotNull String priceToken) {
        Intrinsics.checkNotNullParameter(shoppingPathPrimers, "<this>");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(priceToken, "priceToken");
        List<ShoppedProductInput> shoppedProducts = getShoppedProducts(shoppingPathPrimers);
        MishopUIPropertyContentPrimerInput mishopUIPropertyContentPrimer = getMishopUIPropertyContentPrimer(shoppingPathPrimers);
        FlightsDetailComponentsCriteriaInput flightsDetailComponentCriteria = getFlightsDetailComponentCriteria(shoppingPathPrimers);
        boolean z14 = mishopUIPropertyContentPrimer == null;
        boolean z15 = flightsDetailComponentCriteria == null || shoppingPathPrimers.getSessionId() == null;
        if (z14 || z15) {
            return null;
        }
        Intrinsics.m123813h(shoppedProducts, "null cannot be cast to non-null type kotlin.collections.List<com.bex.graphqlmodels.type.ShoppedProductInput>");
        return new PackagesPriceDetailsQuery(contextInput, shoppedProducts, priceToken, AbstractC46506w0.INSTANCE.m146519c(shoppingPathPrimers.getSessionId()));
    }

    public final PackageDetailsQuery toAndroidPackagesRateDetailPackagesDetailQuery(@NotNull ShoppingPathPrimers shoppingPathPrimers, @NotNull ContextInput contextInput, @NotNull String priceToken, boolean z14) {
        Intrinsics.checkNotNullParameter(shoppingPathPrimers, "<this>");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(priceToken, "priceToken");
        List<ShoppedProductInput> shoppedProducts = getShoppedProducts(shoppingPathPrimers);
        MishopUIPropertyContentPrimerInput mishopUIPropertyContentPrimer = getMishopUIPropertyContentPrimer(shoppingPathPrimers);
        FlightsDetailComponentsCriteriaInput flightsDetailComponentCriteria = getFlightsDetailComponentCriteria(shoppingPathPrimers);
        boolean z15 = true;
        boolean z16 = shoppedProducts == null || mishopUIPropertyContentPrimer == null;
        if (flightsDetailComponentCriteria != null && shoppingPathPrimers.getSessionId() != null) {
            z15 = false;
        }
        if (z16 || z15) {
            return null;
        }
        String sessionId = shoppingPathPrimers.getSessionId();
        Intrinsics.m123813h(sessionId, "null cannot be cast to non-null type kotlin.String");
        ak2 packageType = shoppingPathPrimers.getPackageType();
        if (packageType == null) {
            packageType = ak2.f187879h;
        }
        ShoppingContextInput shoppingContextInput = new ShoppingContextInput(new AbstractC46506w0.Present(new MultiItemContextInput(sessionId, packageType, null, 4, null)));
        Intrinsics.m123813h(shoppedProducts, "null cannot be cast to non-null type kotlin.collections.List<com.bex.graphqlmodels.type.ShoppedProductInput>");
        Intrinsics.m123813h(mishopUIPropertyContentPrimer, "null cannot be cast to non-null type com.bex.graphqlmodels.type.MishopUIPropertyContentPrimerInput");
        AbstractC46506w0.Present present = new AbstractC46506w0.Present(i91.f192828g);
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new PackageDetailsQuery(contextInput, shoppedProducts, mishopUIPropertyContentPrimer, present, companion.m146517a(), new AbstractC46506w0.Present(shoppingContextInput), new AbstractC46506w0.Present(flightsDetailComponentCriteria), priceToken, shoppedProducts.get(0).getProducts(), companion.m146519c(shoppingPathPrimers.getSessionId()), companion.m146518b(Boolean.valueOf(z14)), null, null, null, 14336, null);
    }

    @NotNull
    public final String toMultiItemPriceToken(@NotNull PackageUDPContainerViewState packageUDPContainerViewState) {
        ShoppingContextInput shoppingContext;
        AbstractC46506w0<MultiItemContextInput> abstractC46506w0M148775a;
        MultiItemContextInput multiItemContextInputM146515a;
        AbstractC46506w0<String> abstractC46506w0M148803c;
        Intrinsics.checkNotNullParameter(packageUDPContainerViewState, "<this>");
        FlightCardInput flightCardInput = packageUDPContainerViewState.getFlightCardInput();
        String strM146515a = (flightCardInput == null || (shoppingContext = flightCardInput.getShoppingContext()) == null || (abstractC46506w0M148775a = shoppingContext.m148775a()) == null || (multiItemContextInputM146515a = abstractC46506w0M148775a.m146515a()) == null || (abstractC46506w0M148803c = multiItemContextInputM146515a.m148803c()) == null) ? null : abstractC46506w0M148803c.m146515a();
        return strM146515a == null ? "" : strM146515a;
    }

    @NotNull
    public final PrepareCheckoutFailureReason toPrepareCheckoutFailureReason(@NotNull PrepareCheckoutResponse.OnCheckoutFailureReason onCheckoutFailureReason) {
        String text;
        PrepareCheckoutResponse.OnMishopUIDialogErrorElement onMishopUIDialogErrorElement;
        List<PrepareCheckoutResponse.Secondary> listM89197b;
        PrepareCheckoutResponse.OnMishopUIDialogErrorElement onMishopUIDialogErrorElement2;
        PrepareCheckoutResponse.Primary primary;
        Intrinsics.checkNotNullParameter(onCheckoutFailureReason, "<this>");
        PrepareCheckoutResponse.Element element = (PrepareCheckoutResponse.Element) CollectionsKt.firstOrNull(onCheckoutFailureReason.getFailureDialog().getContent().m89187a());
        String str = "";
        if (element == null || (onMishopUIDialogErrorElement2 = element.getOnMishopUIDialogErrorElement()) == null || (primary = onMishopUIDialogErrorElement2.getPrimary()) == null || (text = primary.getText()) == null) {
            text = "";
        }
        PrepareCheckoutResponse.Element element2 = (PrepareCheckoutResponse.Element) CollectionsKt.firstOrNull(onCheckoutFailureReason.getFailureDialog().getContent().m89187a());
        if (element2 != null && (onMishopUIDialogErrorElement = element2.getOnMishopUIDialogErrorElement()) != null && (listM89197b = onMishopUIDialogErrorElement.m89197b()) != null) {
            List<PrepareCheckoutResponse.Secondary> list = listM89197b;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((PrepareCheckoutResponse.Secondary) it.next()).getText());
            }
            String str2 = (String) arrayList.get(0);
            if (str2 != null) {
                str = str2;
            }
        }
        return new PrepareCheckoutFailureReason(text, str, getRetryButton(onCheckoutFailureReason), getHomeButton(onCheckoutFailureReason));
    }

    public final PricePresentationDialogData toPricePresentationDialogData(@NotNull MishopUIFullscreenDialog mishopUIFullscreenDialog, @NotNull PackagePricePresentationFactory pricePresentationFactory, String str, EgdsStandardMessagingCard egdsStandardMessagingCard) {
        MishopUIFullscreenDialog.OnMishopUIPricePresentation onMishopUIPricePresentation;
        MishopUIFullscreenDialog.PricePresentation pricePresentation;
        PackagePricePresentation packagePricePresentation;
        Intrinsics.checkNotNullParameter(mishopUIFullscreenDialog, "<this>");
        Intrinsics.checkNotNullParameter(pricePresentationFactory, "pricePresentationFactory");
        MishopUIFullscreenDialog.Element element = (MishopUIFullscreenDialog.Element) CollectionsKt.firstOrNull(mishopUIFullscreenDialog.getContent().m265101a());
        if (element == null || (onMishopUIPricePresentation = element.getOnMishopUIPricePresentation()) == null || (pricePresentation = onMishopUIPricePresentation.getPricePresentation()) == null || (packagePricePresentation = pricePresentation.getPackagePricePresentation()) == null) {
            return null;
        }
        return new PricePresentationDialogData(new Analytics(mishopUIFullscreenDialog.getCloseAnalytics().getClientSideAnalytics().getLinkName(), mishopUIFullscreenDialog.getCloseAnalytics().getClientSideAnalytics().getReferrerId()), pricePresentationFactory.create(packagePricePresentation, egdsStandardMessagingCard), new ToolbarData(mishopUIFullscreenDialog.getToolbar().getTitle(), mishopUIFullscreenDialog.getToolbar().getIconLabel()), str);
    }

    @NotNull
    public final TripSaveItemQuery toTripSaveItemQuery(@NotNull TripSaveItemPrimer tripSaveItemPrimer, @NotNull ContextInput contextInput, String str) {
        Intrinsics.checkNotNullParameter(tripSaveItemPrimer, "<this>");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        if (str == null) {
            str = "";
        }
        return new TripSaveItemQuery(contextInput, str);
    }

    public final MultiItemSearchContextErrorResponse errorNode(@NotNull PackagesAddProductMutation.Data data) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        return data.getMultiItemShopping().getAddProducts().getMultiItemSearchContextResult().getMultiItemSearchContextErrorResponse();
    }

    public final String extractToastMessage(@NotNull PackagesRemoveProductMutation.Data data) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        MultiItemSearchContextCreatedResponse multiItemSearchContextCreatedResponse = data.getMultiItemShopping().getRemoveProducts().getMultiItemSearchContextResult().getMultiItemSearchContextCreatedResponse();
        if (multiItemSearchContextCreatedResponse != null) {
            return multiItemSearchContextCreatedResponse.getMessage();
        }
        return null;
    }

    @NotNull
    public final Triple<String, String, ak2> extractSessionWithToken(@NotNull PackagesAddProductMutation.Data data) {
        MultiItemSearchContextCreatedResponse.Action action;
        MultiItemSearchContextCreatedResponse.ShoppingContext shoppingContext;
        Intrinsics.checkNotNullParameter(data, "<this>");
        MultiItemSearchContextCreatedResponse multiItemSearchContextCreatedResponse = data.getMultiItemShopping().getAddProducts().getMultiItemSearchContextResult().getMultiItemSearchContextCreatedResponse();
        MultiItemSearchContextCreatedResponse.MultiItem multiItem = (multiItemSearchContextCreatedResponse == null || (action = multiItemSearchContextCreatedResponse.getAction()) == null || (shoppingContext = action.getShoppingContext()) == null) ? null : shoppingContext.getMultiItem();
        return new Triple<>(multiItem != null ? multiItem.getId() : null, multiItem != null ? multiItem.getPriceToken() : null, multiItem != null ? multiItem.getPackageType() : null);
    }

    public final MultiItemSearchContextErrorResponse errorNode(@NotNull PackagesRemoveProductMutation.Data data) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        return data.getMultiItemShopping().getRemoveProducts().getMultiItemSearchContextResult().getMultiItemSearchContextErrorResponse();
    }

    public final MultiItemSearchContextErrorResponse errorNode(@NotNull AndroidMishopSharedUIChangeSelectedProductMutation.Data data) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        return data.getMultiItemShopping().getChangeSelectedProduct().getMultiItemSearchContextResult().getMultiItemSearchContextErrorResponse();
    }

    @NotNull
    public final Triple<String, String, ak2> extractSessionWithToken(@NotNull PackagesRemoveProductMutation.Data data) {
        MultiItemSearchContextCreatedResponse.Action action;
        MultiItemSearchContextCreatedResponse.ShoppingContext shoppingContext;
        Intrinsics.checkNotNullParameter(data, "<this>");
        MultiItemSearchContextCreatedResponse multiItemSearchContextCreatedResponse = data.getMultiItemShopping().getRemoveProducts().getMultiItemSearchContextResult().getMultiItemSearchContextCreatedResponse();
        MultiItemSearchContextCreatedResponse.MultiItem multiItem = (multiItemSearchContextCreatedResponse == null || (action = multiItemSearchContextCreatedResponse.getAction()) == null || (shoppingContext = action.getShoppingContext()) == null) ? null : shoppingContext.getMultiItem();
        return new Triple<>(multiItem != null ? multiItem.getId() : null, multiItem != null ? multiItem.getPriceToken() : null, multiItem != null ? multiItem.getPackageType() : null);
    }
}
