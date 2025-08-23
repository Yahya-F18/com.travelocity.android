package com.expedia.hotels.search.swp;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.extensions.ObservableExtensionsKt;
import com.expedia.bookings.extensions.ObservableOld;
import com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.platformfeatures.user.IUser;
import com.expedia.bookings.platformfeatures.user.LoyaltyMonetaryValue;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.platformfeatures.user.UserLoyaltyMembershipInfo;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.reviews.tracking.IHotelTracking;
import com.expedia.hotels.utils.IHotelSWPAvailabilityProvider;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import java.text.NumberFormat;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;
import ws3.AbstractC80849q;
import xs3.C83961b;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;

/* compiled from: ShopWithPointsViewModel.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\n \u0019*\u0004\u0018\u00010\u00120\u00122\u0006\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u001c\u0010\u0014J#\u0010\u001e\u001a\u00020\u00122\b\b\u0001\u0010\u001d\u001a\u00020\u00152\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010!\u001a\u00020 ¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010%R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010&R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010'R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R%\u00101\u001a\u0010\u0012\f\u0012\n \u0019*\u0004\u0018\u000100000/8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b1\u00103R\"\u00105\u001a\r\u0012\t\u0012\u000700¢\u0006\u0002\b40/8\u0006¢\u0006\f\n\u0004\b5\u00102\u001a\u0004\b6\u00103R\"\u00108\u001a\r\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b4078\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R%\u0010<\u001a\u0010\u0012\f\u0012\n \u0019*\u0004\u0018\u000100000/8\u0006¢\u0006\f\n\u0004\b<\u00102\u001a\u0004\b=\u00103R%\u0010?\u001a\u0010\u0012\f\u0012\n \u0019*\u0004\u0018\u000100000>8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\"\u0010C\u001a\r\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b4078\u0006¢\u0006\f\n\u0004\bC\u00109\u001a\u0004\bD\u0010;R\"\u0010E\u001a\r\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b4078\u0006¢\u0006\f\n\u0004\bE\u00109\u001a\u0004\bF\u0010;R\u001f\u0010G\u001a\r\u0012\t\u0012\u000700¢\u0006\u0002\b4078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u00109¨\u0006H"}, m122960d2 = {"Lcom/expedia/hotels/search/swp/ShopWithPointsViewModel;", "", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginChangedModel", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "userStateManager", "Lcom/expedia/hotels/utils/IHotelSWPAvailabilityProvider;", "hotelSWPAvailabilityProvider", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;", "featureConfiguration", "Lcom/expedia/hotels/reviews/tracking/IHotelTracking;", "propertySearchTracking", "<init>", "(Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;Lcom/expedia/hotels/utils/IHotelSWPAvailabilityProvider;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;Lcom/expedia/hotels/reviews/tracking/IHotelTracking;)V", "Lcom/expedia/bookings/platformfeatures/user/IUser;", RewardsTrackingProviderFactoryKt.USER, "", "getPointsAsCurrency", "(Lcom/expedia/bookings/platformfeatures/user/IUser;)Ljava/lang/String;", "", "getPointsAsInt", "(Lcom/expedia/bookings/platformfeatures/user/IUser;)Ljava/lang/Integer;", "points", "kotlin.jvm.PlatformType", "getPointsAsString", "(I)Ljava/lang/String;", "getPointsDetailString", "stringRes", "getPointsAsCurrencyDetailString", "(ILcom/expedia/bookings/platformfeatures/user/IUser;)Ljava/lang/String;", "", "onDestroy", "()V", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "Lcom/expedia/hotels/utils/IHotelSWPAvailabilityProvider;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;", "Lcom/expedia/hotels/reviews/tracking/IHotelTracking;", "Lxs3/b;", "subscriptions", "Lxs3/b;", "getSubscriptions", "()Lxs3/b;", "setSubscriptions", "(Lxs3/b;)V", "Lvt3/a;", "", "isShopWithPointsAvailableObservable", "Lvt3/a;", "()Lvt3/a;", "Lkotlin/jvm/internal/EnhancedNullability;", "shopWithPointsToggleObservable", "getShopWithPointsToggleObservable", "Lws3/q;", "swpHeaderStringObservable", "Lws3/q;", "getSwpHeaderStringObservable", "()Lws3/q;", "swpEffectiveAvailability", "getSwpEffectiveAvailability", "Lvt3/b;", "swpToggleSubject", "Lvt3/b;", "getSwpToggleSubject", "()Lvt3/b;", "pointsDetailStringObservable", "getPointsDetailStringObservable", "swpUdsToggleTextObservable", "getSwpUdsToggleTextObservable", "isShopWithPointsAvailableObservableIntermediateStream", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ShopWithPointsViewModel {
    public static final int $stable = 8;

    @NotNull
    private final BaseFeatureConfigurationInterface featureConfiguration;

    @NotNull
    private final IHotelSWPAvailabilityProvider hotelSWPAvailabilityProvider;

    @NotNull
    private final C78331a<Boolean> isShopWithPointsAvailableObservable;

    @NotNull
    private final AbstractC80849q<Boolean> isShopWithPointsAvailableObservableIntermediateStream;

    @NotNull
    private final AbstractC80849q<String> pointsDetailStringObservable;

    @NotNull
    private final IHotelTracking propertySearchTracking;

    @NotNull
    private final C78331a<Boolean> shopWithPointsToggleObservable;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private C83961b subscriptions;

    @NotNull
    private final C78331a<Boolean> swpEffectiveAvailability;

    @NotNull
    private final AbstractC80849q<String> swpHeaderStringObservable;

    @NotNull
    private final C78332b<Boolean> swpToggleSubject;

    @NotNull
    private final AbstractC80849q<String> swpUdsToggleTextObservable;

    @NotNull
    private final IBaseUserStateManager userStateManager;

    public ShopWithPointsViewModel(@NotNull UserLoginStateChangeListener userLoginChangedModel, @NotNull IBaseUserStateManager userStateManager, @NotNull IHotelSWPAvailabilityProvider hotelSWPAvailabilityProvider, @NotNull StringSource stringSource, @NotNull BaseFeatureConfigurationInterface featureConfiguration, @NotNull IHotelTracking propertySearchTracking) {
        Intrinsics.checkNotNullParameter(userLoginChangedModel, "userLoginChangedModel");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(hotelSWPAvailabilityProvider, "hotelSWPAvailabilityProvider");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(featureConfiguration, "featureConfiguration");
        Intrinsics.checkNotNullParameter(propertySearchTracking, "propertySearchTracking");
        this.userStateManager = userStateManager;
        this.hotelSWPAvailabilityProvider = hotelSWPAvailabilityProvider;
        this.stringSource = stringSource;
        this.featureConfiguration = featureConfiguration;
        this.propertySearchTracking = propertySearchTracking;
        this.subscriptions = new C83961b();
        C78331a<Boolean> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.isShopWithPointsAvailableObservable = c78331aM246046c;
        C78331a<Boolean> c78331aM246047d = C78331a.m246047d(Boolean.TRUE);
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d, "createDefault(...)");
        this.shopWithPointsToggleObservable = c78331aM246047d;
        AbstractC80849q map = c78331aM246047d.map(new InterfaceC88525o() { // from class: com.expedia.hotels.search.swp.ShopWithPointsViewModel$swpHeaderStringObservable$1
            @Override // zs3.InterfaceC88525o
            public final String apply(Boolean bool) {
                return this.this$0.stringSource.fetch(bool.booleanValue() ? C15181R.string.swp_on_widget_header : C15181R.string.swp_off_widget_header);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        this.swpHeaderStringObservable = map;
        C78331a<Boolean> c78331aM246046c2 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c2, "create(...)");
        this.swpEffectiveAvailability = c78331aM246046c2;
        C78332b<Boolean> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.swpToggleSubject = c78332bM246056c;
        AbstractC80849q map2 = c78331aM246046c.map(new InterfaceC88525o() { // from class: com.expedia.hotels.search.swp.ShopWithPointsViewModel$pointsDetailStringObservable$1
            @Override // zs3.InterfaceC88525o
            public final String apply(Boolean bool) {
                IUser user = this.this$0.userStateManager.getUserSource().getUser();
                return !this.this$0.featureConfiguration.isRewardProgramPointsType() ? this.this$0.getPointsAsCurrencyDetailString(C15181R.string.swp_widget_currency_value_TEMPLATE, user) : this.this$0.getPointsDetailString(user);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map2, "map(...)");
        this.pointsDetailStringObservable = map2;
        AbstractC80849q map3 = c78331aM246046c.map(new InterfaceC88525o() { // from class: com.expedia.hotels.search.swp.ShopWithPointsViewModel$swpUdsToggleTextObservable$1
            @Override // zs3.InterfaceC88525o
            public final String apply(Boolean bool) {
                return this.this$0.getPointsAsCurrencyDetailString(C15181R.string.swp_uds_toggle_currency_value_TEMPLATE, this.this$0.userStateManager.getUserSource().getUser());
            }
        });
        Intrinsics.checkNotNullExpressionValue(map3, "map(...)");
        this.swpUdsToggleTextObservable = map3;
        AbstractC80849q<Boolean> map4 = AbstractC80849q.concat(AbstractC80849q.just(Boolean.valueOf(userStateManager.isUserAuthenticated())), userLoginChangedModel.getUserLoginStateChanged()).map(new InterfaceC88525o() { // from class: com.expedia.hotels.search.swp.ShopWithPointsViewModel$isShopWithPointsAvailableObservableIntermediateStream$1
            @Override // zs3.InterfaceC88525o
            public final Boolean apply(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(this.this$0.hotelSWPAvailabilityProvider.isShopWithPointsAvailable());
            }
        });
        Intrinsics.checkNotNullExpressionValue(map4, "map(...)");
        this.isShopWithPointsAvailableObservableIntermediateStream = map4;
        ObservableOld.INSTANCE.combineLatest(c78331aM246047d, c78331aM246046c, new Function2() { // from class: com.expedia.hotels.search.swp.a
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(ShopWithPointsViewModel._init_$lambda$0((Boolean) obj, (Boolean) obj2));
            }
        }).subscribe(c78331aM246046c2);
        this.subscriptions.mo25118a(c78331aM246047d.skip(1L).subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.search.swp.ShopWithPointsViewModel.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean bool) {
                IHotelTracking iHotelTracking = ShopWithPointsViewModel.this.propertySearchTracking;
                Intrinsics.m123812g(bool);
                iHotelTracking.trackSearchFormSwPToggle(bool.booleanValue());
            }
        }));
        this.subscriptions.mo25118a(ObservableExtensionsKt.subscribeObserver(map4, c78331aM246046c));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0(Boolean bool, Boolean bool2) {
        return bool2.booleanValue() && bool.booleanValue();
    }

    private final String getPointsAsCurrency(IUser user) {
        UserLoyaltyMembershipInfo loyaltyMembershipInformation;
        LoyaltyMonetaryValue loyaltyMonetaryValue;
        if (user == null || (loyaltyMembershipInformation = user.getLoyaltyMembershipInformation()) == null || (loyaltyMonetaryValue = loyaltyMembershipInformation.getLoyaltyMonetaryValue()) == null || !loyaltyMonetaryValue.isGreaterThanZero()) {
            return null;
        }
        return loyaltyMonetaryValue.getFormattedMoneyFromAmountAndCurrencyCode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getPointsAsCurrencyDetailString(int stringRes, IUser user) {
        String pointsAsCurrency = getPointsAsCurrency(user);
        return pointsAsCurrency != null ? this.stringSource.fetchWithPhrase(stringRes, C41076s.m123584f(TuplesKt.m122991a("amount", pointsAsCurrency))) : "";
    }

    private final Integer getPointsAsInt(IUser user) {
        UserLoyaltyMembershipInfo loyaltyMembershipInformation;
        if (user == null || (loyaltyMembershipInformation = user.getLoyaltyMembershipInformation()) == null) {
            return null;
        }
        return Integer.valueOf((int) loyaltyMembershipInformation.getLoyaltyPointsAvailable());
    }

    private final String getPointsAsString(int points) {
        return NumberFormat.getInstance().format(Integer.valueOf(points));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getPointsDetailString(IUser user) {
        Integer pointsAsInt = getPointsAsInt(user);
        return pointsAsInt != null ? this.stringSource.fetchWithPhrase(C15181R.string.swp_widget_points_value_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("points_or_amount", getPointsAsString(pointsAsInt.intValue())))) : "";
    }

    @NotNull
    public final AbstractC80849q<String> getPointsDetailStringObservable() {
        return this.pointsDetailStringObservable;
    }

    @NotNull
    public final C78331a<Boolean> getShopWithPointsToggleObservable() {
        return this.shopWithPointsToggleObservable;
    }

    @NotNull
    public final C83961b getSubscriptions() {
        return this.subscriptions;
    }

    @NotNull
    public final C78331a<Boolean> getSwpEffectiveAvailability() {
        return this.swpEffectiveAvailability;
    }

    @NotNull
    public final AbstractC80849q<String> getSwpHeaderStringObservable() {
        return this.swpHeaderStringObservable;
    }

    @NotNull
    public final C78332b<Boolean> getSwpToggleSubject() {
        return this.swpToggleSubject;
    }

    @NotNull
    public final AbstractC80849q<String> getSwpUdsToggleTextObservable() {
        return this.swpUdsToggleTextObservable;
    }

    @NotNull
    public final C78331a<Boolean> isShopWithPointsAvailableObservable() {
        return this.isShopWithPointsAvailableObservable;
    }

    public final void onDestroy() {
        this.subscriptions.dispose();
    }

    public final void setSubscriptions(@NotNull C83961b c83961b) {
        Intrinsics.checkNotNullParameter(c83961b, "<set-?>");
        this.subscriptions = c83961b;
    }
}
