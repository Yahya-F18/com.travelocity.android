package com.expedia.packages.network.extensions;

import bg.InlineNotification;
import bg.NotificationAction;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.data.packages.BooleanValue;
import com.expedia.bookings.data.packages.CarRentalDateTime;
import com.expedia.bookings.data.packages.CarRentalLocation;
import com.expedia.bookings.data.packages.CarSearchCriteria;
import com.expedia.bookings.data.packages.MultiItemSearchContext;
import com.expedia.bookings.data.packages.MultiItemSessionData;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.bookings.data.packages.PackagesErrorAction;
import com.expedia.bookings.data.packages.PackagesErrorData;
import com.expedia.bookings.data.packages.PrimaryCarSearchCriteria;
import com.expedia.bookings.data.packages.SecondaryCarSearchCriteria;
import com.expedia.bookings.data.packages.SelectedValue;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.shared.customerNotifications.Analytics;
import com.expedia.flights.shared.customerNotifications.CustomerNotificationsLinkData;
import com.expedia.packages.shared.data.ActivityNaturalKey;
import com.expedia.packages.shared.data.ActivityProduct;
import com.expedia.packages.shared.data.CarNaturalKey;
import com.expedia.packages.shared.data.CheckoutButtonPrimers;
import com.expedia.packages.shared.data.CheckoutPrimerProducts;
import com.expedia.packages.shared.data.Date;
import com.expedia.packages.shared.data.FlightProduct;
import com.expedia.packages.shared.data.GTProduct;
import com.expedia.packages.shared.data.GroundTransfersNaturalKey;
import com.expedia.packages.shared.data.PackageNaturalKey;
import com.expedia.packages.shared.data.PrimersError;
import com.expedia.packages.shared.data.PropertyProduct;
import com.expedia.packages.shared.data.PropertyRoom;
import com.expedia.packages.shared.data.Room;
import com.expedia.packages.shared.data.ShoppingPathPrimers;
import com.expedia.packages.shared.data.Traveler;
import com.expedia.packages.shared.data.TravelerDetail;
import com.expedia.packages.shared.data.TripSaveItemPrimer;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import eg.AndroidPackagesSelectProductsMutation;
import eg.AndroidPackagesShoppingPathPrimersQuery;
import ge.EgdsPlainText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ke.ClientSideAnalytics;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l10.ShoppingSearchCriteriaFragment;
import ma.AbstractC46506w0;
import ma.C46469e;
import md0.DateInput;
import md0.FlightNaturalKeyInput;
import md0.GroundTransfersNaturalKeyInput;
import md0.PackageNaturalKeyInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.PropertyDateRangeInput;
import md0.PropertyNaturalKeyInput;
import md0.PropertyRoomInput;
import md0.PropertySearchCriteriaInput;
import md0.TravelerDetailsInput;
import md0.ak2;
import md0.ax1;
import md0.fp3;
import md0.jc3;
import md0.uh1;
import oj2.InterfaceC57818k;
import oj2.PackagesError;
import oj2.PackagesErrorButton;
import org.jetbrains.annotations.NotNull;
import p415lq.MultiItemSelectProducts;
import p714wr.CarSearchCriteria;
import p755xw.FallbackErrorFragment;
import p755xw.FlightNaturalKey;
import p755xw.MishopUIEmptyStateError;
import p755xw.PropertyNaturalKey;
import p813zj.ShoppingContext;
import re.EgdsHeadingFragment;
import re.IconFragment;
import s30.CarRentalLocationFragment;
import s30.DateTimeFragment;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: PackagesGraphQLExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0096\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0017*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001e\u001a\u00020\u001d*\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010\"\u001a\u00020!*\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0013\u0010&\u001a\u00020%*\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u0013\u0010*\u001a\u00020)*\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u0013\u0010-\u001a\u00020,*\u00020\u000fH\u0002¢\u0006\u0004\b-\u0010.J\u0013\u00100\u001a\u00020/*\u00020%H\u0002¢\u0006\u0004\b0\u00101J\u0013\u00103\u001a\u00020,*\u000202H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00108\u001a\u0002072\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u0002072\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b:\u00109J\u0013\u0010=\u001a\u00020<*\u00020;H\u0002¢\u0006\u0004\b=\u0010>J\u0013\u0010A\u001a\u00020@*\u00020?H\u0002¢\u0006\u0004\bA\u0010BJ\u0013\u0010E\u001a\u00020D*\u00020CH\u0002¢\u0006\u0004\bE\u0010FJ7\u0010N\u001a\u0004\u0018\u00010M*\b\u0012\u0004\u0012\u00020H0G2\u0014\u0010K\u001a\u0010\u0012\u0004\u0012\u00020J\u0012\u0006\u0012\u0004\u0018\u00010\u00010I2\u0006\u0010L\u001a\u00020J¢\u0006\u0004\bN\u0010OJ\u0017\u0010Q\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020P0G¢\u0006\u0004\bQ\u0010RJ\u0011\u0010\"\u001a\u00020!*\u00020S¢\u0006\u0004\b\"\u0010TJ\u0013\u0010V\u001a\u0004\u0018\u00010U*\u00020S¢\u0006\u0004\bV\u0010WJ\u0011\u0010\"\u001a\u00020!*\u00020X¢\u0006\u0004\b\"\u0010YJ\u0011\u0010\\\u001a\u00020[*\u00020Z¢\u0006\u0004\b\\\u0010]J\u0011\u0010`\u001a\u00020_*\u00020^¢\u0006\u0004\b`\u0010aJ\u0011\u0010c\u001a\u00020b*\u00020J¢\u0006\u0004\bc\u0010dJ\u0011\u0010g\u001a\u00020f*\u00020e¢\u0006\u0004\bg\u0010hJ\u0011\u0010V\u001a\u00020U*\u00020i¢\u0006\u0004\bV\u0010jJ\u0013\u0010g\u001a\u0004\u0018\u00010f*\u00020S¢\u0006\u0004\bg\u0010kJ\u0011\u0010n\u001a\u00020m*\u00020l¢\u0006\u0004\bn\u0010oJ\u0011\u0010r\u001a\u00020q*\u00020p¢\u0006\u0004\br\u0010sJ\u0011\u0010v\u001a\u00020u*\u00020t¢\u0006\u0004\bv\u0010wJ\u0011\u0010y\u001a\u00020x*\u00020!¢\u0006\u0004\by\u0010zJ\u0011\u0010|\u001a\u00020{*\u00020[¢\u0006\u0004\b|\u0010}J\u0012\u0010\u007f\u001a\u00020~*\u00020_¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0015\u0010\u0082\u0001\u001a\u00030\u0081\u0001*\u00020f¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\"\u0010\u0086\u0001\u001a\u00030\u0084\u0001*\u00030\u0084\u00012\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0081\u0001¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J4\u0010\u008a\u0001\u001a\u00030\u0089\u0001*\u00030\u0088\u00012\u0014\u0010K\u001a\u0010\u0012\u0004\u0012\u00020J\u0012\u0006\u0012\u0004\u0018\u00010\u00010I2\u0006\u0010L\u001a\u00020J¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0015\u0010\u008d\u0001\u001a\u00030\u008c\u0001*\u00020u¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001¨\u0006\u008f\u0001"}, m122960d2 = {"Lcom/expedia/packages/network/extensions/PackagesGraphQLExtensions;", "", "<init>", "()V", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers;", "shoppingPathPrimers", "Leg/b$t1;", "tripSaveItemPrimer", "", "setTripSaveItemPrimer", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers;Leg/b$t1;)V", "Leg/b$j;", "checkoutButtonPrimer", "setCheckoutButtonPrimer", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers;Leg/b$j;)V", "Leg/b$p0;", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers$PropertyPrimers;", "toPropertyContentPrimers", "(Leg/b$p0;)Lcom/expedia/packages/shared/data/ShoppingPathPrimers$PropertyPrimers;", "Leg/b$m0;", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers$FlightPrimers;", "toFlightContentPrimers", "(Leg/b$m0;)Lcom/expedia/packages/shared/data/ShoppingPathPrimers$FlightPrimers;", "", "Leg/b$q;", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers$CrossSellProductPrimers;", "toCrossSellPrimers", "(Ljava/util/List;)Ljava/util/List;", "Leg/b$t;", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers$FlightPrimers$DetailsCriteria;", "toDetailsCriteria", "(Leg/b$t;)Lcom/expedia/packages/shared/data/ShoppingPathPrimers$FlightPrimers$DetailsCriteria;", "Leg/b$g0;", "Lcom/expedia/packages/shared/data/FlightNaturalKey;", "toFlightNaturalKey", "(Leg/b$g0;)Lcom/expedia/packages/shared/data/FlightNaturalKey;", "Lxw/y2$c;", "Lcom/expedia/packages/shared/data/Room;", "toPropertyRoom", "(Lxw/y2$c;)Lcom/expedia/packages/shared/data/Room;", "Lcom/expedia/packages/shared/data/Traveler;", "Lmd0/dp3;", "toTravelerDetailsInput", "(Lcom/expedia/packages/shared/data/Traveler;)Lmd0/dp3;", "Loj2/i;", "toLodgingFallbackErrorCard", "(Leg/b$p0;)Loj2/i;", "Lmd0/u23;", "toPropertyRoomInput", "(Lcom/expedia/packages/shared/data/Room;)Lmd0/u23;", "Leg/b$x;", "toComponentFallbackError", "(Leg/b$x;)Loj2/i;", "Lzj/w4$a;", "multiItem", "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "getSessionInfoFromMultiItem", "(Lzj/w4$a;)Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "getSessionInfoFromBexApiMultiItem", "Leg/a$i;", "Lcom/expedia/bookings/data/packages/MultiItemSearchContext;", "toLocalMultiItemSearchContext", "(Leg/a$i;)Lcom/expedia/bookings/data/packages/MultiItemSearchContext;", "Ls30/e;", "Lcom/expedia/bookings/data/packages/CarRentalLocation;", "toCarRentalLocation", "(Ls30/e;)Lcom/expedia/bookings/data/packages/CarRentalLocation;", "Ls30/s;", "Lcom/expedia/bookings/data/packages/CarRentalDateTime;", "toCarRentalDateTime", "(Ls30/s;)Lcom/expedia/bookings/data/packages/CarRentalDateTime;", "Lma/e;", "Leg/a$e;", "", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "sessionId", "Lcom/expedia/bookings/data/packages/MultiItemSessionData;", "toMultiItemSessionData", "(Lma/e;Ljava/util/Map;Ljava/lang/String;)Lcom/expedia/bookings/data/packages/MultiItemSessionData;", "Leg/b$r;", "toShoppingPathPrimers", "(Lma/e;)Lcom/expedia/packages/shared/data/ShoppingPathPrimers;", "Llq/eg;", "(Llq/eg;)Lcom/expedia/packages/shared/data/FlightNaturalKey;", "Lcom/expedia/packages/shared/data/CarNaturalKey;", "toCarNaturalKey", "(Llq/eg;)Lcom/expedia/packages/shared/data/CarNaturalKey;", "Lxw/l;", "(Lxw/l;)Lcom/expedia/packages/shared/data/FlightNaturalKey;", "Lxw/j2;", "Lcom/expedia/packages/shared/data/PackageNaturalKey;", "toPackageNaturalKey", "(Lxw/j2;)Lcom/expedia/packages/shared/data/PackageNaturalKey;", "Lxw/o;", "Lcom/expedia/packages/shared/data/GroundTransfersNaturalKey;", "toGTNaturalKey", "(Lxw/o;)Lcom/expedia/packages/shared/data/GroundTransfersNaturalKey;", "Lcom/expedia/packages/shared/data/ActivityNaturalKey;", "toActivityNaturalKey", "(Ljava/lang/String;)Lcom/expedia/packages/shared/data/ActivityNaturalKey;", "Lxw/y2;", "Lcom/expedia/packages/shared/data/PropertyNaturalKey;", "toPropertyNaturalKey", "(Lxw/y2;)Lcom/expedia/packages/shared/data/PropertyNaturalKey;", "Lxw/a;", "(Lxw/a;)Lcom/expedia/packages/shared/data/CarNaturalKey;", "(Llq/eg;)Lcom/expedia/packages/shared/data/PropertyNaturalKey;", "Leg/b$u;", "Lcom/expedia/packages/shared/data/PrimersError;", "toPrimersError", "(Leg/b$u;)Lcom/expedia/packages/shared/data/PrimersError;", "Lzf/a$d;", "Lcom/expedia/flights/shared/customerNotifications/CustomerNotificationsData;", "toCustomerNotificationsData", "(Lzf/a$d;)Lcom/expedia/flights/shared/customerNotifications/CustomerNotificationsData;", "Lke/z;", "Lcom/expedia/packages/shared/data/Date;", "toDate", "(Lke/z;)Lcom/expedia/packages/shared/data/Date;", "Lmd0/py0;", "toFlightNaturalKeyInput", "(Lcom/expedia/packages/shared/data/FlightNaturalKey;)Lmd0/py0;", "Lmd0/sj2;", "toPackageNaturalKeyInput", "(Lcom/expedia/packages/shared/data/PackageNaturalKey;)Lmd0/sj2;", "Lmd0/kf1;", "toGTNaturalKeyInput", "(Lcom/expedia/packages/shared/data/GroundTransfersNaturalKey;)Lmd0/kf1;", "Lmd0/t13;", "toPropertyNaturalKeyInput", "(Lcom/expedia/packages/shared/data/PropertyNaturalKey;)Lmd0/t13;", "Lmd0/w23;", "propertyNaturalKeyInput", "toSearchCriteriaWithUpdatedDate", "(Lmd0/w23;Lmd0/t13;)Lmd0/w23;", "Lxw/k0;", "Lcom/expedia/bookings/data/packages/PackagesErrorData;", "toPackageErrorData", "(Lxw/k0;Ljava/util/Map;Ljava/lang/String;)Lcom/expedia/bookings/data/packages/PackagesErrorData;", "Lmd0/fc0;", "toDateInput", "(Lcom/expedia/packages/shared/data/Date;)Lmd0/fc0;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackagesGraphQLExtensions {
    public static final int $stable = 0;

    @NotNull
    public static final PackagesGraphQLExtensions INSTANCE = new PackagesGraphQLExtensions();

    private PackagesGraphQLExtensions() {
    }

    private final MultiItemSessionInfo getSessionInfoFromBexApiMultiItem(ShoppingContext.MultiItem multiItem) {
        return new MultiItemSessionInfo(multiItem.getId(), multiItem.getPackageType().getRawValue());
    }

    private final MultiItemSessionInfo getSessionInfoFromMultiItem(ShoppingContext.MultiItem multiItem) {
        return new MultiItemSessionInfo(multiItem.getId(), multiItem.getPackageType().getRawValue());
    }

    private final void setCheckoutButtonPrimer(ShoppingPathPrimers shoppingPathPrimers, AndroidPackagesShoppingPathPrimersQuery.CheckoutButtonPrimer checkoutButtonPrimer) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        String strM73183f = checkoutButtonPrimer.getText();
        List<AndroidPackagesShoppingPathPrimersQuery.Flight1> listM73278b = checkoutButtonPrimer.getProducts().m73278b();
        ArrayList arrayList4 = null;
        if (listM73278b != null) {
            List<AndroidPackagesShoppingPathPrimersQuery.Flight1> list = listM73278b;
            ArrayList arrayList5 = new ArrayList(C41064g.m123540y(list, 10));
            for (AndroidPackagesShoppingPathPrimersQuery.Flight1 zVar : list) {
                List<String> listM264929c = zVar.getFlightNaturalKey().m264929c();
                String offerToken = zVar.getFlightNaturalKey().getOfferToken();
                List<FlightNaturalKey.Traveler> listM264930d = zVar.getFlightNaturalKey().m264930d();
                ArrayList arrayList6 = new ArrayList(C41064g.m123540y(listM264930d, 10));
                for (FlightNaturalKey.Traveler traveler : listM264930d) {
                    arrayList6.add(new TravelerDetail(traveler.getAge(), traveler.getType()));
                }
                arrayList5.add(new FlightProduct(listM264929c, offerToken, arrayList6));
            }
            arrayList = arrayList5;
        } else {
            arrayList = null;
        }
        List<AndroidPackagesShoppingPathPrimersQuery.Property1> listM73280d = checkoutButtonPrimer.getProducts().m73280d();
        if (listM73280d != null) {
            List<AndroidPackagesShoppingPathPrimersQuery.Property1> list2 = listM73280d;
            ArrayList arrayList7 = new ArrayList(C41064g.m123540y(list2, 10));
            for (AndroidPackagesShoppingPathPrimersQuery.Property1 b1Var : list2) {
                Date date = new Date(b1Var.getPropertyNaturalKey().getCheckIn().getDate().getDay(), b1Var.getPropertyNaturalKey().getCheckIn().getDate().getMonth(), b1Var.getPropertyNaturalKey().getCheckIn().getDate().getYear());
                Date date2 = new Date(b1Var.getPropertyNaturalKey().getCheckOut().getDate().getDay(), b1Var.getPropertyNaturalKey().getCheckOut().getDate().getMonth(), b1Var.getPropertyNaturalKey().getCheckOut().getDate().getYear());
                String id4 = b1Var.getPropertyNaturalKey().getId();
                String ratePlanId = b1Var.getPropertyNaturalKey().getRatePlanId();
                String ratePlanType = b1Var.getPropertyNaturalKey().getRatePlanType();
                String roomTypeId = b1Var.getPropertyNaturalKey().getRoomTypeId();
                List<PropertyNaturalKey.Room> listM265126j = b1Var.getPropertyNaturalKey().m265126j();
                ArrayList arrayList8 = new ArrayList(C41064g.m123540y(listM265126j, 10));
                for (PropertyNaturalKey.Room room : listM265126j) {
                    arrayList8.add(new PropertyRoom(room.m265132a(), room.getNumberOfAdults()));
                }
                arrayList7.add(new PropertyProduct(date, date2, id4, b1Var.getPropertyNaturalKey().getInventoryType(), b1Var.getPropertyNaturalKey().getNoCreditCard(), ratePlanId, ratePlanType, roomTypeId, arrayList8, b1Var.getPropertyNaturalKey().getShoppingPath()));
            }
            arrayList2 = arrayList7;
        } else {
            arrayList2 = null;
        }
        List<AndroidPackagesShoppingPathPrimersQuery.GroundTransfer1> listM73279c = checkoutButtonPrimer.getProducts().m73279c();
        if (listM73279c != null) {
            List<AndroidPackagesShoppingPathPrimersQuery.GroundTransfer1> list3 = listM73279c;
            ArrayList arrayList9 = new ArrayList(C41064g.m123540y(list3, 10));
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                arrayList9.add(new GTProduct(((AndroidPackagesShoppingPathPrimersQuery.GroundTransfer1) it.next()).getGroundTransfersNaturalKey().getOfferToken()));
            }
            arrayList3 = arrayList9;
        } else {
            arrayList3 = null;
        }
        List<AndroidPackagesShoppingPathPrimersQuery.Activity1> listM73277a = checkoutButtonPrimer.getProducts().m73277a();
        if (listM73277a != null) {
            List<AndroidPackagesShoppingPathPrimersQuery.Activity1> list4 = listM73277a;
            arrayList4 = new ArrayList(C41064g.m123540y(list4, 10));
            Iterator<T> it4 = list4.iterator();
            while (it4.hasNext()) {
                arrayList4.add(new ActivityProduct(((AndroidPackagesShoppingPathPrimersQuery.Activity1) it4.next()).getOfferToken()));
            }
        }
        CheckoutPrimerProducts checkoutPrimerProducts = new CheckoutPrimerProducts(arrayList, arrayList2, arrayList3, arrayList4, null, 16, null);
        com.expedia.packages.udp.extensions.PackagesUdpExtensions packagesUdpExtensions = com.expedia.packages.udp.extensions.PackagesUdpExtensions.INSTANCE;
        shoppingPathPrimers.setCheckoutButtonPrimers(new CheckoutButtonPrimers(strM73183f, checkoutPrimerProducts, packagesUdpExtensions.toClickAnalytics(checkoutButtonPrimer.getClickAnalytics().getClientSideAnalytics()), packagesUdpExtensions.toClickAnalytics(checkoutButtonPrimer.getErrorAnalytics().getClientSideAnalytics()), null, C41063f.m123527n()));
    }

    private final void setTripSaveItemPrimer(ShoppingPathPrimers shoppingPathPrimers, AndroidPackagesShoppingPathPrimersQuery.TripSaveItemPrimer tripSaveItemPrimer) {
        shoppingPathPrimers.setTripSaveItemPrimer(new TripSaveItemPrimer(tripSaveItemPrimer.getEncodedItemId()));
    }

    private final CarRentalDateTime toCarRentalDateTime(DateTimeFragment dateTimeFragment) {
        return new CarRentalDateTime(dateTimeFragment.getYear(), dateTimeFragment.getMonth(), dateTimeFragment.getDay(), dateTimeFragment.getHour(), dateTimeFragment.getMinute(), dateTimeFragment.getSecond());
    }

    private final CarRentalLocation toCarRentalLocation(CarRentalLocationFragment carRentalLocationFragment) {
        return new CarRentalLocation(carRentalLocationFragment.getAirportCode(), carRentalLocationFragment.getIsExactLocationSearch(), carRentalLocationFragment.getRegionId(), carRentalLocationFragment.getSearchTerm());
    }

    private final PackagesError toComponentFallbackError(AndroidPackagesShoppingPathPrimersQuery.FallbackError xVar) {
        EgdsHeadingFragment egdsHeadingFragment;
        FallbackErrorFragment.OnPackageUIButton onPackageUIButton;
        FallbackErrorFragment.Action1 action;
        FallbackErrorFragment.OnPackageUIButton onPackageUIButton2;
        FallbackErrorFragment.Button button;
        UiLinkAction.Analytics analytics;
        FallbackErrorFragment.OnPackageUIButton onPackageUIButton3;
        FallbackErrorFragment.Action1 action2;
        FallbackErrorFragment.Graphic graphic = xVar.getFallbackErrorFragment().getGraphic();
        IconFragment iconFragment = graphic != null ? graphic.getIconFragment() : null;
        FallbackErrorFragment.Action action3 = xVar.getFallbackErrorFragment().getAction();
        UiLinkAction uiLinkAction = (action3 == null || (onPackageUIButton3 = action3.getOnPackageUIButton()) == null || (action2 = onPackageUIButton3.getAction()) == null) ? null : action2.getUiLinkAction();
        ClientSideAnalytics clientSideAnalytics = (uiLinkAction == null || (analytics = uiLinkAction.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics();
        FallbackErrorFragment.Action action4 = xVar.getFallbackErrorFragment().getAction();
        String primary = (action4 == null || (onPackageUIButton2 = action4.getOnPackageUIButton()) == null || (button = onPackageUIButton2.getButton()) == null) ? null : button.getPrimary();
        AbstractC82441k.Primary primary2 = new AbstractC82441k.Primary(EnumC82438h.f340253g);
        FallbackErrorFragment.Action action5 = xVar.getFallbackErrorFragment().getAction();
        PackagesErrorButton packagesErrorButton = new PackagesErrorButton(primary, primary2, clientSideAnalytics, (action5 == null || (onPackageUIButton = action5.getOnPackageUIButton()) == null || (action = onPackageUIButton.getAction()) == null) ? null : action.getUiLinkAction());
        InterfaceC57818k.a aVar = InterfaceC57818k.a.f229941d;
        FallbackErrorFragment.Primary primary3 = xVar.getFallbackErrorFragment().getPrimary();
        String text = (primary3 == null || (egdsHeadingFragment = primary3.getEgdsHeadingFragment()) == null) ? null : egdsHeadingFragment.getText();
        String str = (text == null || text.length() <= 0) ? null : text;
        List<FallbackErrorFragment.Secondary> listM264825d = xVar.getFallbackErrorFragment().m264825d();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM264825d.iterator();
        while (it.hasNext()) {
            EgdsPlainText egdsPlainText = ((FallbackErrorFragment.Secondary) it.next()).getEgdsTextWrapper().getEgdsPlainText();
            String text2 = egdsPlainText != null ? egdsPlainText.getText() : null;
            if (text2 != null) {
                arrayList.add(text2);
            }
        }
        return new PackagesError(aVar, str, arrayList, packagesErrorButton, iconFragment != null ? new Icon(iconFragment.getId(), iconFragment.getDescription(), uh1.MEDIUM, iconFragment.getToken(), iconFragment.getTheme(), iconFragment.getTitle(), iconFragment.getSpotLight()) : null);
    }

    private final List<ShoppingPathPrimers.CrossSellProductPrimers> toCrossSellPrimers(List<AndroidPackagesShoppingPathPrimersQuery.CrossSellProductPrimer> list) {
        ShoppingPathPrimers.CrossSellProductPrimers crossSellProductPrimers;
        AndroidPackagesShoppingPathPrimersQuery.OnMishopUIActivitiesCrossSellPrimer j0VarM73234a;
        AndroidPackagesShoppingPathPrimersQuery.SearchContext e1VarM73185a;
        AndroidPackagesShoppingPathPrimersQuery.Travelers s1VarM73156a;
        ArrayList arrayList = new ArrayList();
        for (AndroidPackagesShoppingPathPrimersQuery.CrossSellProductPrimer qVar : list) {
            if (qVar == null || (j0VarM73234a = qVar.getOnMishopUIActivitiesCrossSellPrimer()) == null || (e1VarM73185a = j0VarM73234a.getSearchContext()) == null || (s1VarM73156a = e1VarM73185a.getTravelers()) == null) {
                crossSellProductPrimers = new ShoppingPathPrimers.CrossSellProductPrimers();
            } else {
                crossSellProductPrimers = new ShoppingPathPrimers.CrossSellProductPrimers();
                crossSellProductPrimers.setAdults(Integer.valueOf(s1VarM73156a.getAdults()));
                crossSellProductPrimers.setChildAges(s1VarM73156a.m73248b());
            }
            arrayList.add(crossSellProductPrimers);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.expedia.flights.shared.customerNotifications.CustomerNotificationsLinkData toCustomerNotificationsData$lambda$40(bg.InlineNotification.Link r6) {
        /*
            com.expedia.flights.shared.customerNotifications.CustomerNotificationsLinkData r0 = new com.expedia.flights.shared.customerNotifications.CustomerNotificationsLinkData
            java.lang.String r1 = r6.getText()
            bg.a$m r2 = r6.getUri()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r3 = r6.getId()
            java.util.List r6 = r6.m28225a()
            if (r6 == 0) goto L39
            java.util.stream.Stream r6 = r6.stream()
            if (r6 == 0) goto L39
            k83.a r4 = new k83.a
            r4.<init>()
            k83.b r5 = new k83.b
            r5.<init>()
            java.util.stream.Stream r6 = r6.map(r5)
            if (r6 == 0) goto L39
            java.util.stream.Collector r4 = java.util.stream.Collectors.toList()
            java.lang.Object r6 = r6.collect(r4)
            java.util.List r6 = (java.util.List) r6
            goto L3a
        L39:
            r6 = 0
        L3a:
            r0.<init>(r1, r2, r3, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.packages.network.extensions.PackagesGraphQLExtensions.toCustomerNotificationsData$lambda$40(bg.a$g):com.expedia.flights.shared.customerNotifications.CustomerNotificationsLinkData");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Analytics toCustomerNotificationsData$lambda$40$lambda$38(InlineNotification.Action1 action1) {
        NotificationAction.OnNotificationAnalytics onNotificationAnalytics = action1.getNotificationAction().getOnNotificationAnalytics();
        String description = onNotificationAnalytics != null ? onNotificationAnalytics.getDescription() : null;
        String referrerId = onNotificationAnalytics != null ? onNotificationAnalytics.getReferrerId() : null;
        if (referrerId == null) {
            referrerId = "";
        }
        return new Analytics(description, referrerId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Analytics toCustomerNotificationsData$lambda$40$lambda$39(Function1 function1, Object obj) {
        return (Analytics) function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CustomerNotificationsLinkData toCustomerNotificationsData$lambda$41(Function1 function1, Object obj) {
        return (CustomerNotificationsLinkData) function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Analytics toCustomerNotificationsData$lambda$42(InlineNotification.RevealAction revealAction) {
        NotificationAction.OnNotificationAnalytics onNotificationAnalytics = revealAction.getNotificationAction().getOnNotificationAnalytics();
        String description = onNotificationAnalytics != null ? onNotificationAnalytics.getDescription() : null;
        String referrerId = onNotificationAnalytics != null ? onNotificationAnalytics.getReferrerId() : null;
        if (referrerId == null) {
            referrerId = "";
        }
        return new Analytics(description, referrerId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Analytics toCustomerNotificationsData$lambda$43(Function1 function1, Object obj) {
        return (Analytics) function1.invoke(obj);
    }

    private final ShoppingPathPrimers.FlightPrimers.DetailsCriteria toDetailsCriteria(AndroidPackagesShoppingPathPrimersQuery.DetailsCriteria tVar) {
        ShoppingPathPrimers.FlightPrimers.DetailsCriteria detailsCriteria = new ShoppingPathPrimers.FlightPrimers.DetailsCriteria();
        List<AndroidPackagesShoppingPathPrimersQuery.JourneyCriterium> listM73249a = tVar.m73249a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM73249a, 10));
        for (AndroidPackagesShoppingPathPrimersQuery.JourneyCriterium e0Var : listM73249a) {
            ShoppingPathPrimers.FlightPrimers.JourneyCriteria journeyCriteria = new ShoppingPathPrimers.FlightPrimers.JourneyCriteria();
            journeyCriteria.setOrigin(e0Var.getOrigin());
            journeyCriteria.setDestination(e0Var.getDestination());
            journeyCriteria.setDepartureDate(INSTANCE.toDate(e0Var.getDepartureDate().getDate()));
            journeyCriteria.setCabinClass(e0Var.getFlightsCabinClass());
            arrayList.add(journeyCriteria);
        }
        detailsCriteria.setJourneyCriteria(arrayList);
        List<AndroidPackagesShoppingPathPrimersQuery.TravelerDetail> listM73250b = tVar.m73250b();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM73250b, 10));
        for (AndroidPackagesShoppingPathPrimersQuery.TravelerDetail r1Var : listM73250b) {
            ShoppingPathPrimers.FlightPrimers.TravelerDetails travelerDetails = new ShoppingPathPrimers.FlightPrimers.TravelerDetails();
            List<Integer> listM73241a = r1Var.m73241a();
            if (listM73241a == null) {
                listM73241a = C41063f.m123527n();
            }
            travelerDetails.setAges(listM73241a);
            travelerDetails.setCount(r1Var.getCount());
            travelerDetails.setType(r1Var.getTravelerType());
            arrayList2.add(travelerDetails);
        }
        detailsCriteria.setTravelerDetails(arrayList2);
        return detailsCriteria;
    }

    private final ShoppingPathPrimers.FlightPrimers toFlightContentPrimers(AndroidPackagesShoppingPathPrimersQuery.OnMishopUIFlightContentPrimer m0Var) {
        List<AndroidPackagesShoppingPathPrimersQuery.Secondary> listM73216b;
        AndroidPackagesShoppingPathPrimersQuery.Primary w0VarM73215a;
        ShoppingPathPrimers.FlightPrimers flightPrimers = new ShoppingPathPrimers.FlightPrimers();
        AndroidPackagesShoppingPathPrimersQuery.ContentHeader nVarM73206a = m0Var.getContentHeader();
        ArrayList arrayList = null;
        flightPrimers.setPrimaryHeading((nVarM73206a == null || (w0VarM73215a = nVarM73206a.getPrimary()) == null) ? null : w0VarM73215a.getText());
        AndroidPackagesShoppingPathPrimersQuery.ContentHeader nVarM73206a2 = m0Var.getContentHeader();
        if (nVarM73206a2 != null && (listM73216b = nVarM73206a2.m73216b()) != null) {
            List<AndroidPackagesShoppingPathPrimersQuery.Secondary> list = listM73216b;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((AndroidPackagesShoppingPathPrimersQuery.Secondary) it.next()).getText());
            }
        }
        flightPrimers.setSecondaries(arrayList);
        flightPrimers.setDetailsCriteria(toDetailsCriteria(m0Var.getDetailsCriteria()));
        flightPrimers.setNaturalKey(toFlightNaturalKey(m0Var.getNaturalKey()));
        flightPrimers.setSupportedAncillaries(m0Var.m73211f());
        flightPrimers.setUpsellOfferToken(m0Var.getUpsellOfferToken());
        flightPrimers.setModuleFallbackError(toComponentFallbackError(m0Var.getFallbackError()));
        flightPrimers.setSupportedAncillaries(m0Var.m73211f());
        return flightPrimers;
    }

    private final com.expedia.packages.shared.data.FlightNaturalKey toFlightNaturalKey(AndroidPackagesShoppingPathPrimersQuery.NaturalKey g0Var) {
        String ancillaryId = g0Var.getFlightNaturalKey().getAncillaryId();
        String offerToken = g0Var.getFlightNaturalKey().getOfferToken();
        List<String> listM264929c = g0Var.getFlightNaturalKey().m264929c();
        List<FlightNaturalKey.Traveler> listM264930d = g0Var.getFlightNaturalKey().m264930d();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM264930d, 10));
        for (FlightNaturalKey.Traveler traveler : listM264930d) {
            arrayList.add(new Traveler(traveler.getAge(), traveler.getType()));
        }
        return new com.expedia.packages.shared.data.FlightNaturalKey(ancillaryId, offerToken, listM264929c, arrayList);
    }

    private final MultiItemSearchContext toLocalMultiItemSearchContext(AndroidPackagesSelectProductsMutation.MultiItemSearchContext iVar) {
        AndroidPackagesSelectProductsMutation.Car bVar;
        ShoppingSearchCriteriaFragment shoppingSearchCriteriaFragment;
        ArrayList arrayList;
        CarRentalLocationFragment carRentalLocationFragment;
        List<AndroidPackagesSelectProductsMutation.Car> listM73099a = iVar.m73099a();
        CarSearchCriteria carSearchCriteria = null;
        ArrayList arrayList2 = null;
        secondaryCarSearchCriteria = null;
        SecondaryCarSearchCriteria secondaryCarSearchCriteria = null;
        carSearchCriteria = null;
        if (listM73099a != null && (bVar = (AndroidPackagesSelectProductsMutation.Car) CollectionsKt.firstOrNull(listM73099a)) != null) {
            CarSearchCriteria.OnPrimaryCarCriteria onPrimaryCarCriteria = bVar.getCarSearchCriteria().getPrimary().getOnPrimaryCarCriteria();
            PackagesGraphQLExtensions packagesGraphQLExtensions = INSTANCE;
            CarRentalDateTime carRentalDateTime = packagesGraphQLExtensions.toCarRentalDateTime(onPrimaryCarCriteria.getDropOffDateTime().getDateTimeFragment());
            CarSearchCriteria.DropOffLocation dropOffLocation = onPrimaryCarCriteria.getDropOffLocation();
            PrimaryCarSearchCriteria primaryCarSearchCriteria = new PrimaryCarSearchCriteria(carRentalDateTime, (dropOffLocation == null || (carRentalLocationFragment = dropOffLocation.getCarRentalLocationFragment()) == null) ? null : packagesGraphQLExtensions.toCarRentalLocation(carRentalLocationFragment), packagesGraphQLExtensions.toCarRentalDateTime(onPrimaryCarCriteria.getPickUpDateTime().getDateTimeFragment()), packagesGraphQLExtensions.toCarRentalLocation(onPrimaryCarCriteria.getPickUpLocation().getCarRentalLocationFragment()));
            CarSearchCriteria.Secondary secondary = bVar.getCarSearchCriteria().getSecondary();
            if (secondary != null && (shoppingSearchCriteriaFragment = secondary.getShoppingSearchCriteriaFragment()) != null) {
                List<ShoppingSearchCriteriaFragment.Boolean> listM134454a = shoppingSearchCriteriaFragment.m134454a();
                if (listM134454a != null) {
                    List<ShoppingSearchCriteriaFragment.Boolean> list = listM134454a;
                    arrayList = new ArrayList(C41064g.m123540y(list, 10));
                    for (ShoppingSearchCriteriaFragment.Boolean r44 : list) {
                        arrayList.add(new BooleanValue(r44.getBooleanValueFragment().getId(), r44.getBooleanValueFragment().getValue()));
                    }
                } else {
                    arrayList = null;
                }
                List<ShoppingSearchCriteriaFragment.Selection> listM134458e = shoppingSearchCriteriaFragment.m134458e();
                if (listM134458e != null) {
                    List<ShoppingSearchCriteriaFragment.Selection> list2 = listM134458e;
                    arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
                    for (ShoppingSearchCriteriaFragment.Selection selection : list2) {
                        arrayList2.add(new SelectedValue(selection.getSelectedValueFragment().getId(), selection.getSelectedValueFragment().getValue()));
                    }
                }
                secondaryCarSearchCriteria = new SecondaryCarSearchCriteria(arrayList, arrayList2);
            }
            carSearchCriteria = new com.expedia.bookings.data.packages.CarSearchCriteria(primaryCarSearchCriteria, secondaryCarSearchCriteria);
        }
        return new MultiItemSearchContext(carSearchCriteria);
    }

    private final PackagesError toLodgingFallbackErrorCard(AndroidPackagesShoppingPathPrimersQuery.OnMishopUIPropertyContentPrimer p0Var) {
        EgdsHeadingFragment egdsHeadingFragment;
        FallbackErrorFragment.OnPackageUIButton onPackageUIButton;
        FallbackErrorFragment.Action1 action;
        FallbackErrorFragment.OnPackageUIButton onPackageUIButton2;
        FallbackErrorFragment.Button button;
        UiLinkAction.Analytics analytics;
        FallbackErrorFragment.OnPackageUIButton onPackageUIButton3;
        FallbackErrorFragment.Action1 action2;
        FallbackErrorFragment fallbackErrorFragmentM73272a = p0Var.getFallbackErrorCard().getFallbackErrorFragment();
        FallbackErrorFragment.Graphic graphic = fallbackErrorFragmentM73272a.getGraphic();
        IconFragment iconFragment = graphic != null ? graphic.getIconFragment() : null;
        FallbackErrorFragment.Action action3 = fallbackErrorFragmentM73272a.getAction();
        UiLinkAction uiLinkAction = (action3 == null || (onPackageUIButton3 = action3.getOnPackageUIButton()) == null || (action2 = onPackageUIButton3.getAction()) == null) ? null : action2.getUiLinkAction();
        ClientSideAnalytics clientSideAnalytics = (uiLinkAction == null || (analytics = uiLinkAction.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics();
        FallbackErrorFragment.Action action4 = fallbackErrorFragmentM73272a.getAction();
        String primary = (action4 == null || (onPackageUIButton2 = action4.getOnPackageUIButton()) == null || (button = onPackageUIButton2.getButton()) == null) ? null : button.getPrimary();
        AbstractC82441k.Primary primary2 = new AbstractC82441k.Primary(EnumC82438h.f340253g);
        FallbackErrorFragment.Action action5 = fallbackErrorFragmentM73272a.getAction();
        PackagesErrorButton packagesErrorButton = new PackagesErrorButton(primary, primary2, clientSideAnalytics, (action5 == null || (onPackageUIButton = action5.getOnPackageUIButton()) == null || (action = onPackageUIButton.getAction()) == null) ? null : action.getUiLinkAction());
        InterfaceC57818k.c cVar = InterfaceC57818k.c.f229950d;
        FallbackErrorFragment.Primary primary3 = fallbackErrorFragmentM73272a.getPrimary();
        String text = (primary3 == null || (egdsHeadingFragment = primary3.getEgdsHeadingFragment()) == null) ? null : egdsHeadingFragment.getText();
        String str = (text == null || text.length() <= 0) ? null : text;
        List<FallbackErrorFragment.Secondary> listM264825d = fallbackErrorFragmentM73272a.m264825d();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM264825d.iterator();
        while (it.hasNext()) {
            EgdsPlainText egdsPlainText = ((FallbackErrorFragment.Secondary) it.next()).getEgdsTextWrapper().getEgdsPlainText();
            String text2 = egdsPlainText != null ? egdsPlainText.getText() : null;
            if (text2 != null) {
                arrayList.add(text2);
            }
        }
        return new PackagesError(cVar, str, arrayList, packagesErrorButton, iconFragment != null ? new Icon(iconFragment.getId(), iconFragment.getDescription(), uh1.MEDIUM, iconFragment.getToken(), iconFragment.getTheme(), iconFragment.getTitle(), iconFragment.getSpotLight()) : null);
    }

    private final ShoppingPathPrimers.PropertyPrimers toPropertyContentPrimers(AndroidPackagesShoppingPathPrimersQuery.OnMishopUIPropertyContentPrimer p0Var) {
        ShoppingPathPrimers.PropertyPrimers propertyPrimers = new ShoppingPathPrimers.PropertyPrimers();
        propertyPrimers.setPrimaryHeading(p0Var.getPropertyContentHeader().getPrimary().getText());
        List<AndroidPackagesShoppingPathPrimersQuery.Secondary1> listM73149b = p0Var.getPropertyContentHeader().m73149b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM73149b, 10));
        Iterator<T> it = listM73149b.iterator();
        while (it.hasNext()) {
            arrayList.add(((AndroidPackagesShoppingPathPrimersQuery.Secondary1) it.next()).getText());
        }
        propertyPrimers.setSecondaries(arrayList);
        ShoppingContext.MultiItem multiItem = p0Var.getChangePropertyAction().getShoppingContext().getShoppingContext().getMultiItem();
        if (multiItem != null) {
            propertyPrimers.setChangeProperty(new MultiItemSessionInfo(multiItem.getId(), multiItem.getPackageType().getRawValue()));
        }
        ShoppingContext.MultiItem multiItem2 = p0Var.getChangeRoomAction().getShoppingContext().getShoppingContext().getMultiItem();
        if (multiItem2 != null) {
            propertyPrimers.setChangeRoom(new MultiItemSessionInfo(multiItem2.getId(), multiItem2.getPackageType().getRawValue()));
        }
        PackagesGraphQLExtensions packagesGraphQLExtensions = INSTANCE;
        propertyPrimers.setFallbackErrorCard(packagesGraphQLExtensions.toLodgingFallbackErrorCard(p0Var));
        propertyPrimers.setPropertyNaturalKey(packagesGraphQLExtensions.toPropertyNaturalKey(p0Var.getNaturalKey().getPropertyNaturalKey()));
        propertyPrimers.setChangeRooomLink(p0Var.getRelativeChangeRoomLink());
        propertyPrimers.setChangePropertyLink(p0Var.getRelativeChangePropertyLink());
        return propertyPrimers;
    }

    private final Room toPropertyRoom(PropertyNaturalKey.Room room) {
        return new Room(room.getNumberOfAdults(), room.m265132a());
    }

    private final PropertyRoomInput toPropertyRoomInput(Room room) {
        return new PropertyRoomInput(room.getChildAges(), room.getNumberOfAdults(), null, 4, null);
    }

    private final TravelerDetailsInput toTravelerDetailsInput(Traveler traveler) {
        return new TravelerDetailsInput(AbstractC46506w0.INSTANCE.m146518b(traveler.getAge()), traveler.getType());
    }

    @NotNull
    public final ActivityNaturalKey toActivityNaturalKey(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return new ActivityNaturalKey(str);
    }

    public final CarNaturalKey toCarNaturalKey(@NotNull MultiItemSelectProducts multiItemSelectProducts) {
        MultiItemSelectProducts.PackagedProductsNaturalKey packagedProductsNaturalKey;
        p755xw.CarNaturalKey carNaturalKey;
        Intrinsics.checkNotNullParameter(multiItemSelectProducts, "<this>");
        List<MultiItemSelectProducts.PackagedProductsNaturalKey> listM140625b = multiItemSelectProducts.getFlightsOfferNaturalKeys().m140625b();
        if (listM140625b == null || (packagedProductsNaturalKey = (MultiItemSelectProducts.PackagedProductsNaturalKey) CollectionsKt.firstOrNull(listM140625b)) == null || (carNaturalKey = packagedProductsNaturalKey.getCarNaturalKey()) == null) {
            return null;
        }
        return toCarNaturalKey(carNaturalKey);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003e  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.expedia.flights.shared.customerNotifications.CustomerNotificationsData toCustomerNotificationsData(@org.jetbrains.annotations.NotNull p809zf.InlineNotificationQuery.Notification r9) {
        /*
            r8 = this;
            java.lang.String r8 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r8)
            zf.a$c r8 = r9.getInlineNotification()
            bg.a r8 = r8.getInlineNotification()
            zf.a$c r0 = r9.getInlineNotification()
            bg.a r0 = r0.getInlineNotification()
            java.util.List r0 = r0.m28208d()
            r1 = 0
            if (r0 == 0) goto L3e
            java.util.stream.Stream r0 = r0.stream()
            if (r0 == 0) goto L3e
            k83.c r2 = new k83.c
            r2.<init>()
            k83.d r3 = new k83.d
            r3.<init>()
            java.util.stream.Stream r0 = r0.map(r3)
            if (r0 == 0) goto L3e
            java.util.stream.Collector r2 = java.util.stream.Collectors.toList()
            java.lang.Object r0 = r0.collect(r2)
            java.util.List r0 = (java.util.List) r0
            r5 = r0
            goto L3f
        L3e:
            r5 = r1
        L3f:
            com.expedia.flights.shared.customerNotifications.CustomerNotificationsData r2 = new com.expedia.flights.shared.customerNotifications.CustomerNotificationsData
            bg.a$l r0 = r8.getTitle()
            if (r0 == 0) goto L53
            bg.w r0 = r0.getNotificationPhrase()
            if (r0 == 0) goto L53
            java.lang.String r0 = r0.getCompleteText()
            r3 = r0
            goto L54
        L53:
            r3 = r1
        L54:
            java.util.List r8 = r8.m28205a()
            if (r8 == 0) goto L6e
            java.lang.Object r8 = kotlin.collections.CollectionsKt.firstOrNull(r8)
            bg.a$d r8 = (bg.InlineNotification.Body) r8
            if (r8 == 0) goto L6e
            bg.w r8 = r8.getNotificationPhrase()
            if (r8 == 0) goto L6e
            java.lang.String r8 = r8.getCompleteText()
            r4 = r8
            goto L6f
        L6e:
            r4 = r1
        L6f:
            zf.a$c r8 = r9.getInlineNotification()
            bg.a r8 = r8.getInlineNotification()
            java.util.List r8 = r8.m28209e()
            if (r8 == 0) goto L9e
            java.util.stream.Stream r8 = r8.stream()
            if (r8 == 0) goto L9e
            k83.e r9 = new k83.e
            r9.<init>()
            k83.f r0 = new k83.f
            r0.<init>()
            java.util.stream.Stream r8 = r8.map(r0)
            if (r8 == 0) goto L9e
            java.util.stream.Collector r9 = java.util.stream.Collectors.toList()
            java.lang.Object r8 = r8.collect(r9)
            r1 = r8
            java.util.List r1 = (java.util.List) r1
        L9e:
            r6 = r1
            java.util.Map r7 = kotlin.collections.C41077t.m123590j()
            r2.<init>(r3, r4, r5, r6, r7)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.packages.network.extensions.PackagesGraphQLExtensions.toCustomerNotificationsData(zf.a$d):com.expedia.flights.shared.customerNotifications.CustomerNotificationsData");
    }

    @NotNull
    public final Date toDate(@NotNull ke.Date date) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        return new Date(date.getDay(), date.getMonth(), date.getYear());
    }

    @NotNull
    public final DateInput toDateInput(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        return new DateInput(date.getDay(), date.getMonth(), date.getYear());
    }

    @NotNull
    public final FlightNaturalKeyInput toFlightNaturalKeyInput(@NotNull com.expedia.packages.shared.data.FlightNaturalKey flightNaturalKey) {
        Intrinsics.checkNotNullParameter(flightNaturalKey, "<this>");
        AbstractC46506w0 abstractC46506w0M146519c = AbstractC46506w0.INSTANCE.m146519c(flightNaturalKey.getAncillaryId());
        String offerToken = flightNaturalKey.getOfferToken();
        List<String> productToken = flightNaturalKey.getProductToken();
        List<Traveler> travelers = flightNaturalKey.getTravelers();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(travelers, 10));
        Iterator<T> it = travelers.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.toTravelerDetailsInput((Traveler) it.next()));
        }
        return new FlightNaturalKeyInput(abstractC46506w0M146519c, null, offerToken, productToken, arrayList, 2, null);
    }

    @NotNull
    public final GroundTransfersNaturalKey toGTNaturalKey(@NotNull p755xw.GroundTransfersNaturalKey groundTransfersNaturalKey) {
        Intrinsics.checkNotNullParameter(groundTransfersNaturalKey, "<this>");
        return new GroundTransfersNaturalKey(groundTransfersNaturalKey.getOfferToken());
    }

    @NotNull
    public final GroundTransfersNaturalKeyInput toGTNaturalKeyInput(@NotNull GroundTransfersNaturalKey groundTransfersNaturalKey) {
        Intrinsics.checkNotNullParameter(groundTransfersNaturalKey, "<this>");
        return new GroundTransfersNaturalKeyInput(groundTransfersNaturalKey.getOfferToken());
    }

    public final MultiItemSessionData toMultiItemSessionData(@NotNull C46469e<AndroidPackagesSelectProductsMutation.Data> c46469e, @NotNull Map<String, ? extends Object> extensions, @NotNull String sessionId) {
        AndroidPackagesSelectProductsMutation.Action aVarM73109a;
        AndroidPackagesSelectProductsMutation.OnPropertySearchMultiItemShoppingAction pVarM73085d;
        AndroidPackagesSelectProductsMutation.ShoppingContext2 sVarM73112a;
        AndroidPackagesSelectProductsMutation.MultiItem2 gVarM73118a;
        AndroidPackagesSelectProductsMutation.ShoppingContext3 tVarM73102b;
        ShoppingContext shoppingContextM73119a;
        ShoppingContext.MultiItem multiItem;
        AndroidPackagesSelectProductsMutation.MultiItemSearchContext iVarM73101a;
        AndroidPackagesSelectProductsMutation.Action aVarM73109a2;
        AndroidPackagesSelectProductsMutation.ShoppingContext1 rVarM73104a;
        AndroidPackagesSelectProductsMutation.MultiItem1 fVarM73117a;
        AndroidPackagesSelectProductsMutation.Action aVarM73109a3;
        AndroidPackagesSelectProductsMutation.Action aVarM73109a4;
        MishopUIEmptyStateError mishopUIEmptyStateErrorM73090a;
        AndroidPackagesSelectProductsMutation.MultiItemShopping jVarM73092a;
        AndroidPackagesSelectProductsMutation.SelectProducts qVarM73100a;
        AndroidPackagesSelectProductsMutation.MultiItemShopping jVarM73092a2;
        AndroidPackagesSelectProductsMutation.SelectProducts qVarM73100a2;
        Intrinsics.checkNotNullParameter(c46469e, "<this>");
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        AndroidPackagesSelectProductsMutation.Data eVar = (AndroidPackagesSelectProductsMutation.Data) c46469e.data;
        MultiItemSearchContext localMultiItemSearchContext = null;
        packageErrorData = null;
        PackagesErrorData packageErrorData = null;
        localMultiItemSearchContext = null;
        AndroidPackagesSelectProductsMutation.OnMultiItemSearchContextCreatedResponse nVarM73114a = (eVar == null || (jVarM73092a2 = eVar.getMultiItemShopping()) == null || (qVarM73100a2 = jVarM73092a2.getSelectProducts()) == null) ? null : qVarM73100a2.getOnMultiItemSearchContextCreatedResponse();
        AndroidPackagesSelectProductsMutation.Data eVar2 = (AndroidPackagesSelectProductsMutation.Data) c46469e.data;
        AndroidPackagesSelectProductsMutation.OnMultiItemSearchContextErrorResponse oVarM73115b = (eVar2 == null || (jVarM73092a = eVar2.getMultiItemShopping()) == null || (qVarM73100a = jVarM73092a.getSelectProducts()) == null) ? null : qVarM73100a.getOnMultiItemSearchContextErrorResponse();
        if (oVarM73115b != null) {
            AndroidPackagesSelectProductsMutation.Content dVarM73110a = oVarM73115b.getContent();
            if (dVarM73110a != null && (mishopUIEmptyStateErrorM73090a = dVarM73110a.getMishopUIEmptyStateError()) != null) {
                packageErrorData = toPackageErrorData(mishopUIEmptyStateErrorM73090a, extensions, sessionId);
            }
            return new MultiItemSessionData(null, null, packageErrorData, null, false, null, null, Constants.SWIPE_MIN_DISTANCE, null);
        }
        if (((nVarM73114a == null || (aVarM73109a4 = nVarM73114a.getAction()) == null) ? null : aVarM73109a4.getOnFlightSearchMultiItemShoppingAction()) != null) {
            AndroidPackagesSelectProductsMutation.OnFlightSearchMultiItemShoppingAction mVarM73084c = nVarM73114a.getAction().getOnFlightSearchMultiItemShoppingAction();
            if (mVarM73084c == null) {
                return null;
            }
            AndroidPackagesSelectProductsMutation.MultiItem hVarM73121a = mVarM73084c.getShoppingContext().getMultiItem();
            return new MultiItemSessionData(hVarM73121a != null ? new MultiItemSessionInfo(hVarM73121a.getId(), hVarM73121a.getPackageType().getRawValue()) : null, null, null, "FSR1", false, null, mVarM73084c.getJourneyContinuationId(), 48, null);
        }
        if (((nVarM73114a == null || (aVarM73109a3 = nVarM73114a.getAction()) == null) ? null : aVarM73109a3.getOnDetailsMultiItemShoppingAction()) != null) {
            AndroidPackagesSelectProductsMutation.OnDetailsMultiItemShoppingAction lVarM73083b = nVarM73114a.getAction().getOnDetailsMultiItemShoppingAction();
            if (lVarM73083b == null || (rVarM73104a = lVarM73083b.getShoppingContext()) == null || (fVarM73117a = rVarM73104a.getMultiItem()) == null) {
                return null;
            }
            return new MultiItemSessionData(new MultiItemSessionInfo(fVarM73117a.getId(), fVarM73117a.getPackageType().getRawValue()), null, null, "UDP", false, null, null, 112, null);
        }
        if (((nVarM73114a == null || (aVarM73109a2 = nVarM73114a.getAction()) == null) ? null : aVarM73109a2.getOnCarSearchMultiItemShoppingAction()) == null) {
            if (nVarM73114a == null || (aVarM73109a = nVarM73114a.getAction()) == null || (pVarM73085d = aVarM73109a.getOnPropertySearchMultiItemShoppingAction()) == null || (sVarM73112a = pVarM73085d.getShoppingContext()) == null || (gVarM73118a = sVarM73112a.getMultiItem()) == null) {
                return null;
            }
            return new MultiItemSessionData(new MultiItemSessionInfo(gVarM73118a.getId(), gVarM73118a.getPackageType().getRawValue()), null, null, "HSR", false, null, null, 112, null);
        }
        AndroidPackagesSelectProductsMutation.OnCarSearchMultiItemShoppingAction kVarM73082a = nVarM73114a.getAction().getOnCarSearchMultiItemShoppingAction();
        if (kVarM73082a == null || (tVarM73102b = kVarM73082a.getShoppingContext()) == null || (shoppingContextM73119a = tVarM73102b.getShoppingContext()) == null || (multiItem = shoppingContextM73119a.getMultiItem()) == null) {
            return null;
        }
        MultiItemSessionInfo multiItemSessionInfo = new MultiItemSessionInfo(multiItem.getId(), multiItem.getPackageType().getRawValue());
        AndroidPackagesSelectProductsMutation.OnCarSearchMultiItemShoppingAction kVarM73082a2 = nVarM73114a.getAction().getOnCarSearchMultiItemShoppingAction();
        if (kVarM73082a2 != null && (iVarM73101a = kVarM73082a2.getMultiItemSearchContext()) != null) {
            localMultiItemSearchContext = INSTANCE.toLocalMultiItemSearchContext(iVarM73101a);
        }
        return new MultiItemSessionData(multiItemSessionInfo, null, null, "CSR", false, localMultiItemSearchContext, null, 80, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0101  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.expedia.bookings.data.packages.PackagesErrorData toPackageErrorData(@org.jetbrains.annotations.NotNull p755xw.MishopUIEmptyStateError r13, @org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, ? extends java.lang.Object> r14, @org.jetbrains.annotations.NotNull java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.packages.network.extensions.PackagesGraphQLExtensions.toPackageErrorData(xw.k0, java.util.Map, java.lang.String):com.expedia.bookings.data.packages.PackagesErrorData");
    }

    @NotNull
    public final PackageNaturalKey toPackageNaturalKey(@NotNull p755xw.PackageNaturalKey packageNaturalKey) {
        Intrinsics.checkNotNullParameter(packageNaturalKey, "<this>");
        return new PackageNaturalKey(packageNaturalKey.getOfferToken());
    }

    @NotNull
    public final PackageNaturalKeyInput toPackageNaturalKeyInput(@NotNull PackageNaturalKey packageNaturalKey) {
        Intrinsics.checkNotNullParameter(packageNaturalKey, "<this>");
        return new PackageNaturalKeyInput(packageNaturalKey.getOfferToken());
    }

    @NotNull
    public final PrimersError toPrimersError(@NotNull AndroidPackagesShoppingPathPrimersQuery.Error uVar) {
        AndroidPackagesShoppingPathPrimersQuery.Action2 bVarM73197a;
        AndroidPackagesShoppingPathPrimersQuery.Analytics1 fVarM73198b;
        ClientSideAnalytics clientSideAnalyticsM73157a;
        AndroidPackagesShoppingPathPrimersQuery.Analytics1 fVarM73198b2;
        ClientSideAnalytics clientSideAnalyticsM73157a2;
        AndroidPackagesShoppingPathPrimersQuery.OnMishopUIEmptyStateErrorElement k0VarM73203b;
        List<AndroidPackagesShoppingPathPrimersQuery.Secondary2> listM73193d;
        AndroidPackagesShoppingPathPrimersQuery.Secondary2 g1Var;
        AndroidPackagesShoppingPathPrimersQuery.OnMishopUIText q0VarM73166a;
        AndroidPackagesShoppingPathPrimersQuery.OnMishopUIEmptyStateErrorElement k0VarM73203b2;
        AndroidPackagesShoppingPathPrimersQuery.Primary2 v0VarM73192c;
        AndroidPackagesShoppingPathPrimersQuery.OnMishopUIHeaderText1 n0VarM73258a;
        AndroidPackagesShoppingPathPrimersQuery.OnMishopUIEmptyStateErrorElement k0VarM73203b3;
        AndroidPackagesShoppingPathPrimersQuery.Icon d0VarM73191b;
        AndroidPackagesShoppingPathPrimersQuery.OnMishopUIEmptyStateErrorElement k0VarM73203b4;
        AndroidPackagesShoppingPathPrimersQuery.Action1 aVarM73190a;
        Intrinsics.checkNotNullParameter(uVar, "<this>");
        AndroidPackagesShoppingPathPrimersQuery.Content mVar = (AndroidPackagesShoppingPathPrimersQuery.Content) CollectionsKt.m123306I0(uVar.m73254a());
        String strM73134b = null;
        AndroidPackagesShoppingPathPrimersQuery.OnMishopUIExternalLinkButton l0VarM73125a = (mVar == null || (k0VarM73203b4 = mVar.getOnMishopUIEmptyStateErrorElement()) == null || (aVarM73190a = k0VarM73203b4.getAction()) == null) ? null : aVarM73190a.getOnMishopUIExternalLinkButton();
        String strM73147a = (mVar == null || (k0VarM73203b3 = mVar.getOnMishopUIEmptyStateErrorElement()) == null || (d0VarM73191b = k0VarM73203b3.getIcon()) == null) ? null : d0VarM73191b.getId();
        String str = strM73147a == null ? "" : strM73147a;
        String strM73217a = (mVar == null || (k0VarM73203b2 = mVar.getOnMishopUIEmptyStateErrorElement()) == null || (v0VarM73192c = k0VarM73203b2.getPrimary()) == null || (n0VarM73258a = v0VarM73192c.getOnMishopUIHeaderText()) == null) ? null : n0VarM73258a.getText();
        String str2 = strM73217a == null ? "" : strM73217a;
        String strM73236a = (mVar == null || (k0VarM73203b = mVar.getOnMishopUIEmptyStateErrorElement()) == null || (listM73193d = k0VarM73203b.m73193d()) == null || (g1Var = (AndroidPackagesShoppingPathPrimersQuery.Secondary2) CollectionsKt.firstOrNull(listM73193d)) == null || (q0VarM73166a = g1Var.getOnMishopUIText()) == null) ? null : q0VarM73166a.getText();
        String str3 = strM73236a == null ? "" : strM73236a;
        String strM73199c = l0VarM73125a != null ? l0VarM73125a.getLabel() : null;
        String linkName = (l0VarM73125a == null || (fVarM73198b2 = l0VarM73125a.getAnalytics()) == null || (clientSideAnalyticsM73157a2 = fVarM73198b2.getClientSideAnalytics()) == null) ? null : clientSideAnalyticsM73157a2.getLinkName();
        String str4 = linkName == null ? "" : linkName;
        String referrerId = (l0VarM73125a == null || (fVarM73198b = l0VarM73125a.getAnalytics()) == null || (clientSideAnalyticsM73157a = fVarM73198b.getClientSideAnalytics()) == null) ? null : clientSideAnalyticsM73157a.getReferrerId();
        String str5 = referrerId == null ? "" : referrerId;
        if (l0VarM73125a != null && (bVarM73197a = l0VarM73125a.getAction()) != null) {
            strM73134b = bVarM73197a.get__typename();
        }
        return new PrimersError(str2, str, str3, strM73199c, Intrinsics.m123810e(strM73134b, "RetryMultiItemShoppingAction") ? PackagesErrorAction.RETRY : PackagesErrorAction.GO_TO_SEARCH, str4, str5);
    }

    @NotNull
    public final com.expedia.packages.shared.data.PropertyNaturalKey toPropertyNaturalKey(@NotNull PropertyNaturalKey propertyNaturalKey) {
        Intrinsics.checkNotNullParameter(propertyNaturalKey, "<this>");
        Date date = toDate(propertyNaturalKey.getCheckIn().getDate());
        Date date2 = toDate(propertyNaturalKey.getCheckOut().getDate());
        String id4 = propertyNaturalKey.getId();
        ax1 ax1VarM147495b = ax1.INSTANCE.m147495b(propertyNaturalKey.getInventoryType().getRawValue());
        Boolean noCreditCard = propertyNaturalKey.getNoCreditCard();
        boolean zBooleanValue = noCreditCard != null ? noCreditCard.booleanValue() : false;
        String ratePlanId = propertyNaturalKey.getRatePlanId();
        String ratePlanType = propertyNaturalKey.getRatePlanType();
        String roomTypeId = propertyNaturalKey.getRoomTypeId();
        jc3 shoppingPath = propertyNaturalKey.getShoppingPath();
        jc3 jc3VarM152102b = shoppingPath != null ? jc3.INSTANCE.m152102b(shoppingPath.getRawValue()) : null;
        List<PropertyNaturalKey.Room> listM265126j = propertyNaturalKey.m265126j();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM265126j, 10));
        Iterator<T> it = listM265126j.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.toPropertyRoom((PropertyNaturalKey.Room) it.next()));
        }
        return new com.expedia.packages.shared.data.PropertyNaturalKey(date, date2, id4, ax1VarM147495b, zBooleanValue, ratePlanId, ratePlanType, roomTypeId, jc3VarM152102b, arrayList);
    }

    @NotNull
    public final PropertyNaturalKeyInput toPropertyNaturalKeyInput(@NotNull com.expedia.packages.shared.data.PropertyNaturalKey propertyNaturalKey) {
        Intrinsics.checkNotNullParameter(propertyNaturalKey, "<this>");
        DateInput dateInput = toDateInput(propertyNaturalKey.getCheckIn());
        DateInput dateInput2 = toDateInput(propertyNaturalKey.getCheckOut());
        String propertyId = propertyNaturalKey.getPropertyId();
        ax1 inventoryType = propertyNaturalKey.getInventoryType();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0.Present presentM146518b = companion.m146518b(Boolean.valueOf(propertyNaturalKey.getNoCreditCard()));
        String ratePlanId = propertyNaturalKey.getRatePlanId();
        AbstractC46506w0.Present presentM146518b2 = companion.m146518b(propertyNaturalKey.getRatePlanType());
        String roomTypeId = propertyNaturalKey.getRoomTypeId();
        List<Room> rooms = propertyNaturalKey.getRooms();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(rooms, 10));
        Iterator<T> it = rooms.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.toPropertyRoomInput((Room) it.next()));
        }
        return new PropertyNaturalKeyInput(null, dateInput, dateInput2, null, propertyId, inventoryType, null, null, null, presentM146518b, null, ratePlanId, presentM146518b2, arrayList, roomTypeId, AbstractC46506w0.INSTANCE.m146518b(propertyNaturalKey.getShoppingPath()), 1481, null);
    }

    @NotNull
    public final PropertySearchCriteriaInput toSearchCriteriaWithUpdatedDate(@NotNull PropertySearchCriteriaInput propertySearchCriteriaInput, PropertyNaturalKeyInput propertyNaturalKeyInput) {
        DateInput checkIn;
        PropertyDateRangeInput propertyDateRangeInputM146515a;
        Intrinsics.checkNotNullParameter(propertySearchCriteriaInput, "<this>");
        PropertyDateRangeInput propertyDateRangeInputM152467b = (propertyNaturalKeyInput == null || (checkIn = propertyNaturalKeyInput.getCheckIn()) == null || (propertyDateRangeInputM146515a = propertySearchCriteriaInput.getPrimary().m153515c().m146515a()) == null) ? null : PropertyDateRangeInput.m152467b(propertyDateRangeInputM146515a, new DateInput(checkIn.getDay(), checkIn.getMonth(), checkIn.getYear()), null, 2, null);
        return PropertySearchCriteriaInput.m161534b(propertySearchCriteriaInput, PrimaryPropertyCriteriaInput.m153513b(propertySearchCriteriaInput.getPrimary(), propertyDateRangeInputM152467b != null ? new AbstractC46506w0.Present<>(propertyDateRangeInputM152467b) : propertySearchCriteriaInput.getPrimary().m153515c(), null, null, null, 14, null), null, 2, null);
    }

    @NotNull
    public final ShoppingPathPrimers toShoppingPathPrimers(@NotNull C46469e<AndroidPackagesShoppingPathPrimersQuery.Data> c46469e) {
        ArrayList arrayList;
        AndroidPackagesShoppingPathPrimersQuery.TripSaveItemPrimer t1VarM73271h;
        AndroidPackagesShoppingPathPrimersQuery.Error uVarM73266c;
        AndroidPackagesShoppingPathPrimersQuery.State o1VarM73269f;
        AndroidPackagesShoppingPathPrimersQuery.StepIndicatorPrimer p1VarM73270g;
        AndroidPackagesShoppingPathPrimersQuery.CrossSellPrimer pVarM73265b;
        List<AndroidPackagesShoppingPathPrimersQuery.CrossSellProductPrimer> listM73225a;
        AndroidPackagesShoppingPathPrimersQuery.PricingDetailsPrimer t0VarM73267d;
        List<AndroidPackagesShoppingPathPrimersQuery.ShoppedProduct> listM73252a;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        AndroidPackagesShoppingPathPrimersQuery.ProductContentPrimer y0VarM73268e;
        List<AndroidPackagesShoppingPathPrimersQuery.ContentPrimer> listM73274a;
        ShoppingPathPrimers.FlightPrimers flightContentPrimers;
        ShoppingPathPrimers.PropertyPrimers propertyContentPrimers;
        String rawValue;
        AndroidPackagesShoppingPathPrimersQuery.ShoppingPathPrimers n1VarM73239a;
        AndroidPackagesShoppingPathPrimersQuery.OnShoppingPathPrimersQuery s0VarM73218a;
        Intrinsics.checkNotNullParameter(c46469e, "<this>");
        ShoppingPathPrimers shoppingPathPrimers = new ShoppingPathPrimers();
        AndroidPackagesShoppingPathPrimersQuery.Data rVar = (AndroidPackagesShoppingPathPrimersQuery.Data) c46469e.data;
        AndroidPackagesShoppingPathPrimersQuery.Primers x0VarM73246a = (rVar == null || (n1VarM73239a = rVar.getShoppingPathPrimers()) == null || (s0VarM73218a = n1VarM73239a.getOnShoppingPathPrimersQuery()) == null) ? null : s0VarM73218a.getPrimers();
        if (x0VarM73246a != null && (y0VarM73268e = x0VarM73246a.getProductContentPrimer()) != null && (listM73274a = y0VarM73268e.m73274a()) != null) {
            for (AndroidPackagesShoppingPathPrimersQuery.ContentPrimer oVar : listM73274a) {
                AndroidPackagesShoppingPathPrimersQuery.OnMishopUIPropertyContentPrimer p0VarM73221b = oVar.getOnMishopUIPropertyContentPrimer();
                if (p0VarM73221b != null && (propertyContentPrimers = INSTANCE.toPropertyContentPrimers(p0VarM73221b)) != null) {
                    shoppingPathPrimers.setPropertyPrimers(propertyContentPrimers);
                    MultiItemSessionInfo changeProperty = propertyContentPrimers.getChangeProperty();
                    if (changeProperty == null || (rawValue = changeProperty.getPackageType()) == null) {
                        rawValue = ak2.f187879h.getRawValue();
                    }
                    shoppingPathPrimers.setPackageType(ak2.valueOf(rawValue));
                }
                AndroidPackagesShoppingPathPrimersQuery.OnMishopUIFlightContentPrimer m0VarM73220a = oVar.getOnMishopUIFlightContentPrimer();
                if (m0VarM73220a != null && (flightContentPrimers = INSTANCE.toFlightContentPrimers(m0VarM73220a)) != null) {
                    shoppingPathPrimers.setFlightPrimers(flightContentPrimers);
                }
            }
        }
        if (x0VarM73246a == null || (t0VarM73267d = x0VarM73246a.getPricingDetailsPrimer()) == null || (listM73252a = t0VarM73267d.m73252a()) == null) {
            arrayList = null;
        } else {
            List<AndroidPackagesShoppingPathPrimersQuery.ShoppedProduct> list = listM73252a;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (AndroidPackagesShoppingPathPrimersQuery.ShoppedProduct i1Var : list) {
                ShoppingPathPrimers.ShoppedProducts shoppedProducts = new ShoppingPathPrimers.ShoppedProducts();
                ShoppingPathPrimers.ShoppedProducts.MultiItemProducts multiItemProducts = new ShoppingPathPrimers.ShoppedProducts.MultiItemProducts();
                List<AndroidPackagesShoppingPathPrimersQuery.Flight> listM73130b = i1Var.getProducts().m73130b();
                if (listM73130b != null) {
                    List<AndroidPackagesShoppingPathPrimersQuery.Flight> list2 = listM73130b;
                    arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(INSTANCE.toFlightNaturalKey(((AndroidPackagesShoppingPathPrimersQuery.Flight) it.next()).getFlightNaturalKey()));
                    }
                } else {
                    arrayList2 = null;
                }
                multiItemProducts.setFlights(arrayList2);
                List<AndroidPackagesShoppingPathPrimersQuery.Property> listM73132d = i1Var.getProducts().m73132d();
                if (listM73132d != null) {
                    List<AndroidPackagesShoppingPathPrimersQuery.Property> list3 = listM73132d;
                    arrayList3 = new ArrayList(C41064g.m123540y(list3, 10));
                    Iterator<T> it4 = list3.iterator();
                    while (it4.hasNext()) {
                        arrayList3.add(INSTANCE.toPropertyNaturalKey(((AndroidPackagesShoppingPathPrimersQuery.Property) it4.next()).getPropertyNaturalKey()));
                    }
                } else {
                    arrayList3 = null;
                }
                multiItemProducts.setProperty(arrayList3);
                List<AndroidPackagesShoppingPathPrimersQuery.GroundTransfer> listM73131c = i1Var.getProducts().m73131c();
                if (listM73131c != null) {
                    List<AndroidPackagesShoppingPathPrimersQuery.GroundTransfer> list4 = listM73131c;
                    arrayList4 = new ArrayList(C41064g.m123540y(list4, 10));
                    Iterator<T> it5 = list4.iterator();
                    while (it5.hasNext()) {
                        arrayList4.add(INSTANCE.toGTNaturalKey(((AndroidPackagesShoppingPathPrimersQuery.GroundTransfer) it5.next()).getGroundTransfersNaturalKey()));
                    }
                } else {
                    arrayList4 = null;
                }
                multiItemProducts.setGroundTransfer(arrayList4);
                List<AndroidPackagesShoppingPathPrimersQuery.Activity> listM73129a = i1Var.getProducts().m73129a();
                if (listM73129a != null) {
                    List<AndroidPackagesShoppingPathPrimersQuery.Activity> list5 = listM73129a;
                    arrayList5 = new ArrayList(C41064g.m123540y(list5, 10));
                    Iterator<T> it6 = list5.iterator();
                    while (it6.hasNext()) {
                        arrayList5.add(INSTANCE.toActivityNaturalKey(((AndroidPackagesShoppingPathPrimersQuery.Activity) it6.next()).getOfferToken()));
                    }
                } else {
                    arrayList5 = null;
                }
                multiItemProducts.setActivities(arrayList5);
                shoppedProducts.setProducts(multiItemProducts);
                shoppedProducts.setShoppingPath(i1Var.getShoppingPath());
                arrayList.add(shoppedProducts);
            }
        }
        shoppingPathPrimers.setPricingDetailsPrimers(arrayList);
        shoppingPathPrimers.setCrossSellPrimer((x0VarM73246a == null || (pVarM73265b = x0VarM73246a.getCrossSellPrimer()) == null || (listM73225a = pVarM73265b.m73225a()) == null) ? null : toCrossSellPrimers(listM73225a));
        shoppingPathPrimers.setStepIndicatorMultiSessionId((x0VarM73246a == null || (p1VarM73270g = x0VarM73246a.getStepIndicatorPrimer()) == null) ? null : p1VarM73270g.getMultiItemSessionId());
        shoppingPathPrimers.setSessionId((x0VarM73246a == null || (o1VarM73269f = x0VarM73246a.getState()) == null) ? null : o1VarM73269f.getMultiItemSessionId());
        shoppingPathPrimers.setPrimersError((x0VarM73246a == null || (uVarM73266c = x0VarM73246a.getError()) == null) ? null : toPrimersError(uVarM73266c));
        AndroidPackagesShoppingPathPrimersQuery.CheckoutButtonPrimer jVarM73264a = x0VarM73246a != null ? x0VarM73246a.getCheckoutButtonPrimer() : null;
        if (jVarM73264a != null) {
            setCheckoutButtonPrimer(shoppingPathPrimers, jVarM73264a);
        }
        if (x0VarM73246a != null && (t1VarM73271h = x0VarM73246a.getTripSaveItemPrimer()) != null) {
            INSTANCE.setTripSaveItemPrimer(shoppingPathPrimers, t1VarM73271h);
        }
        return shoppingPathPrimers;
    }

    @NotNull
    public final CarNaturalKey toCarNaturalKey(@NotNull p755xw.CarNaturalKey carNaturalKey) {
        Intrinsics.checkNotNullParameter(carNaturalKey, "<this>");
        return new CarNaturalKey(carNaturalKey.getOfferToken());
    }

    @NotNull
    public final com.expedia.packages.shared.data.FlightNaturalKey toFlightNaturalKey(@NotNull MultiItemSelectProducts multiItemSelectProducts) {
        Intrinsics.checkNotNullParameter(multiItemSelectProducts, "<this>");
        return toFlightNaturalKey(multiItemSelectProducts.getFlightsOfferNaturalKeys().getFlightNaturalKey().getFlightNaturalKey());
    }

    @NotNull
    public final com.expedia.packages.shared.data.FlightNaturalKey toFlightNaturalKey(@NotNull FlightNaturalKey flightNaturalKey) {
        Intrinsics.checkNotNullParameter(flightNaturalKey, "<this>");
        String ancillaryId = flightNaturalKey.getAncillaryId();
        String offerToken = flightNaturalKey.getOfferToken();
        List<String> listM264929c = flightNaturalKey.m264929c();
        List<FlightNaturalKey.Traveler> listM264930d = flightNaturalKey.m264930d();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM264930d, 10));
        for (FlightNaturalKey.Traveler traveler : listM264930d) {
            arrayList.add(new Traveler(traveler.getAge(), fp3.INSTANCE.m150109b(traveler.getType().getRawValue())));
        }
        return new com.expedia.packages.shared.data.FlightNaturalKey(ancillaryId, offerToken, listM264929c, arrayList);
    }

    public final com.expedia.packages.shared.data.PropertyNaturalKey toPropertyNaturalKey(@NotNull MultiItemSelectProducts multiItemSelectProducts) {
        MultiItemSelectProducts.PackagedProductsNaturalKey packagedProductsNaturalKey;
        PropertyNaturalKey propertyNaturalKey;
        Intrinsics.checkNotNullParameter(multiItemSelectProducts, "<this>");
        List<MultiItemSelectProducts.PackagedProductsNaturalKey> listM140625b = multiItemSelectProducts.getFlightsOfferNaturalKeys().m140625b();
        if (listM140625b == null || (packagedProductsNaturalKey = (MultiItemSelectProducts.PackagedProductsNaturalKey) CollectionsKt.firstOrNull(listM140625b)) == null || (propertyNaturalKey = packagedProductsNaturalKey.getPropertyNaturalKey()) == null) {
            return null;
        }
        return toPropertyNaturalKey(propertyNaturalKey);
    }
}
