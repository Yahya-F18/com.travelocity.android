package com.expedia.bookings.itin.car.pricingRewards;

import android.annotation.SuppressLint;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.extensions.StringExtensionsKt;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.FontProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.common.TaxesLabelProvider;
import com.expedia.bookings.itin.common.pricing.bundle.ItinPricingBundleDescriptionViewModel;
import com.expedia.bookings.itin.common.pricing.bundle.ItinPricingBundleDescriptionViewModelImpl;
import com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsPriceLineItem;
import com.expedia.bookings.itin.tripstore.data.CarPaymentModel;
import com.expedia.bookings.itin.tripstore.data.CarPrice;
import com.expedia.bookings.itin.tripstore.data.CarPriceBreakdownList;
import com.expedia.bookings.itin.tripstore.data.CarPriceBreakdownMap;
import com.expedia.bookings.itin.tripstore.data.CarPriceBreakdownPrice;
import com.expedia.bookings.itin.tripstore.data.CarPriceBreakdownTotalPrice;
import com.expedia.bookings.itin.tripstore.data.CarRule;
import com.expedia.bookings.itin.tripstore.data.CurrencyAmountInfo;
import com.expedia.bookings.itin.tripstore.data.Insurance;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinCar;
import com.expedia.bookings.itin.tripstore.data.ItinPackage;
import com.expedia.bookings.itin.tripstore.data.PaymentDetails;
import com.expedia.bookings.itin.tripstore.data.PaymentSummary;
import com.expedia.bookings.itin.tripstore.data.Points;
import com.expedia.bookings.itin.tripstore.data.Price;
import com.expedia.bookings.itin.tripstore.data.PriceByFormOfPayment;
import com.expedia.bookings.itin.tripstore.data.VirtualPriceInfo;
import com.expedia.bookings.itin.tripstore.data.extensions.TripExtensionsKt;
import com.expedia.bookings.itin.utils.ItinPriceUtil;
import com.expedia.bookings.itin.utils.navigation.AnimationDirection;
import com.expedia.bookings.itin.utils.navigation.ItinActivityLauncher;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expedia.bookings.itin.utils.tracking.ITripsTracking;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.p125lx.common.MapConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Deprecated;
import kotlin.EnumC72525i;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: CarItinPricingSummaryViewModelImpl.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B_\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u00020\u001c2\b\u0010&\u001a\u0004\u0018\u00010%H\u0003¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\tH\u0003¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b+\u0010$J\u0017\u0010,\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b,\u0010$J\u0017\u0010-\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b-\u0010$J\u0017\u0010.\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b.\u0010$J\u0019\u00100\u001a\u00020\u001c2\b\u0010/\u001a\u0004\u0018\u00010%H\u0003¢\u0006\u0004\b0\u0010(J\u0017\u00101\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\tH\u0002¢\u0006\u0004\b1\u0010*J\u0017\u00102\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\tH\u0002¢\u0006\u0004\b2\u0010*J\u0019\u00104\u001a\u00020\u001c2\b\u00103\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b4\u0010\"J\u0019\u00106\u001a\u00020\u001c2\b\u00105\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b6\u0010\"J\u001f\u00107\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b7\u0010\u001eJ\u0019\u00108\u001a\u00020\u001c2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b8\u0010\"J\u0017\u00109\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b9\u0010$J#\u0010;\u001a\u00020\u001c2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010:\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b=\u0010$J\u000f\u0010>\u001a\u00020\u001cH\u0002¢\u0006\u0004\b>\u0010?J\u0017\u0010B\u001a\u00020\u001f2\u0006\u0010A\u001a\u00020@H\u0002¢\u0006\u0004\bB\u0010CR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010DR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010ER\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010FR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010GR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010HR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010IR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010JR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010KR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010LR \u0010O\u001a\b\u0012\u0004\u0012\u00020N0M8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR \u0010S\u001a\b\u0012\u0004\u0012\u00020N0M8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bS\u0010P\u001a\u0004\bT\u0010RR \u0010U\u001a\b\u0012\u0004\u0012\u00020N0M8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bU\u0010P\u001a\u0004\bV\u0010RR \u0010W\u001a\b\u0012\u0004\u0012\u00020N0M8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bW\u0010P\u001a\u0004\bX\u0010RR \u0010Y\u001a\b\u0012\u0004\u0012\u00020N0M8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bY\u0010P\u001a\u0004\bZ\u0010RR \u0010[\u001a\b\u0012\u0004\u0012\u00020N0M8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b[\u0010P\u001a\u0004\b\\\u0010RR \u0010]\u001a\b\u0012\u0004\u0012\u00020N0M8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b]\u0010P\u001a\u0004\b^\u0010RR \u0010_\u001a\b\u0012\u0004\u0012\u00020N0M8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b_\u0010P\u001a\u0004\b`\u0010RR \u0010a\u001a\b\u0012\u0004\u0012\u00020N0M8\u0016X\u0096\u0004¢\u0006\f\n\u0004\ba\u0010P\u001a\u0004\bb\u0010RR \u0010c\u001a\b\u0012\u0004\u0012\u00020N0M8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bc\u0010P\u001a\u0004\bd\u0010RR \u0010e\u001a\b\u0012\u0004\u0012\u00020\u001f0M8\u0016X\u0096\u0004¢\u0006\f\n\u0004\be\u0010P\u001a\u0004\bf\u0010RR \u0010g\u001a\b\u0012\u0004\u0012\u00020N0M8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bg\u0010P\u001a\u0004\bh\u0010RR \u0010i\u001a\b\u0012\u0004\u0012\u00020\u001f0M8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bi\u0010P\u001a\u0004\bj\u0010RR \u0010k\u001a\b\u0012\u0004\u0012\u00020\u001f0M8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bk\u0010P\u001a\u0004\bl\u0010RR \u0010m\u001a\b\u0012\u0004\u0012\u00020\u001c0M8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bm\u0010P\u001a\u0004\bn\u0010RR\u001a\u0010p\u001a\u00020o8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010s¨\u0006t"}, m122960d2 = {"Lcom/expedia/bookings/itin/car/pricingRewards/CarItinPricingSummaryViewModelImpl;", "Lcom/expedia/bookings/itin/car/pricingRewards/CarItinPricingSummaryViewModel;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "strings", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Lcom/expedia/bookings/androidcommon/utils/FontProvider;", "fontProvider", "Lvt3/a;", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "itinSubject", "Lcom/expedia/bookings/itin/utils/navigation/ItinActivityLauncher;", "activityLauncher", "Lcom/expedia/bookings/itin/utils/tracking/ITripsTracking;", "tripsTracking", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "posInfoProvider", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "brandNameSource", "Lcom/expedia/bookings/itin/utils/ItinPriceUtil;", "itinPriceUtil", "Lcom/expedia/bookings/itin/common/TaxesLabelProvider;", "taxesLabelProvider", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;Lcom/expedia/bookings/androidcommon/utils/FontProvider;Lvt3/a;Lcom/expedia/bookings/itin/utils/navigation/ItinActivityLauncher;Lcom/expedia/bookings/itin/utils/tracking/ITripsTracking;Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;Lcom/expedia/bookings/itin/utils/ItinPriceUtil;Lcom/expedia/bookings/itin/common/TaxesLabelProvider;)V", "itin", "Lcom/expedia/bookings/itin/tripstore/data/ItinCar;", "itinCar", "", "setTotalPaidToExpedia", "(Lcom/expedia/bookings/itin/tripstore/data/Itin;Lcom/expedia/bookings/itin/tripstore/data/ItinCar;)V", "", "totalFormatted", "setTotalPaidToExpediaItem", "(Ljava/lang/String;)V", "setExpediaCollectBreakdown", "(Lcom/expedia/bookings/itin/tripstore/data/ItinCar;)V", "Lcom/expedia/bookings/itin/tripstore/data/CarPriceBreakdownItem;", "priceBreakdownItem", "setExpediaCollectBreakdownItem", "(Lcom/expedia/bookings/itin/tripstore/data/CarPriceBreakdownItem;)V", "setCollisionDamagePlan", "(Lcom/expedia/bookings/itin/tripstore/data/Itin;)V", "setEstimatedTotalDueAtCounter", "setBasePriceCounter", "setTaxesAndFeesCounter", "setEquipment", "equipment", "setSingleEquipment", "setPointsAndSubTotal", "setSubTotal", "subTotal", "setSubTotalItem", "fees", "setTaxesAndFeesSubTotalItem", "setTotalPrice", "setTotalPriceItem", "setLocalCurrencyDisclaimer", "currencyName", "setLocalCurrencyDisclaimerHelper", "(Ljava/lang/String;Ljava/lang/String;)V", "setCurrencyDisclaimer", "setAdditionalPricingInfo", "()V", "", "total", "getFormattedPrice", "(D)Ljava/lang/String;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "Lcom/expedia/bookings/androidcommon/utils/FontProvider;", "Lcom/expedia/bookings/itin/utils/navigation/ItinActivityLauncher;", "Lcom/expedia/bookings/itin/utils/tracking/ITripsTracking;", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "Lcom/expedia/bookings/itin/utils/ItinPriceUtil;", "Lcom/expedia/bookings/itin/common/TaxesLabelProvider;", "Lvt3/b;", "Lcom/expedia/bookings/itin/common/pricing/rewards/ItinPricingRewardsPriceLineItem;", "totalPaidToExpediaSubject", "Lvt3/b;", "getTotalPaidToExpediaSubject", "()Lvt3/b;", "expediaCollectBreakdownSubject", "getExpediaCollectBreakdownSubject", "collisionDamagePlanSubject", "getCollisionDamagePlanSubject", "estimatedTotalDueAtCounterSubject", "getEstimatedTotalDueAtCounterSubject", "basePriceCounterSubject", "getBasePriceCounterSubject", "taxesAndFeesCounterSubject", "getTaxesAndFeesCounterSubject", "equipmentBreakdownSubject", "getEquipmentBreakdownSubject", "subTotalSubject", "getSubTotalSubject", "taxesAndFeesSubTotalSubject", "getTaxesAndFeesSubTotalSubject", "pointsSubject", "getPointsSubject", "pointsContDescSubject", "getPointsContDescSubject", "totalPriceSubject", "getTotalPriceSubject", "localCurrencyDisclaimerSubject", "getLocalCurrencyDisclaimerSubject", "currencyDisclaimerSubject", "getCurrencyDisclaimerSubject", "additionalPricingInfoSubject", "getAdditionalPricingInfoSubject", "Lcom/expedia/bookings/itin/common/pricing/bundle/ItinPricingBundleDescriptionViewModel;", "itinPricingBundleDescriptionViewModel", "Lcom/expedia/bookings/itin/common/pricing/bundle/ItinPricingBundleDescriptionViewModel;", "getItinPricingBundleDescriptionViewModel", "()Lcom/expedia/bookings/itin/common/pricing/bundle/ItinPricingBundleDescriptionViewModel;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class CarItinPricingSummaryViewModelImpl implements CarItinPricingSummaryViewModel {
    public static final int $stable = 8;

    @NotNull
    private final ItinActivityLauncher activityLauncher;

    @NotNull
    private final C78332b<Unit> additionalPricingInfoSubject;

    @NotNull
    private final C78332b<ItinPricingRewardsPriceLineItem> basePriceCounterSubject;

    @NotNull
    private final BrandNameSource brandNameSource;

    @NotNull
    private final C78332b<ItinPricingRewardsPriceLineItem> collisionDamagePlanSubject;

    @NotNull
    private final C78332b<String> currencyDisclaimerSubject;

    @NotNull
    private final C78332b<ItinPricingRewardsPriceLineItem> equipmentBreakdownSubject;

    @NotNull
    private final C78332b<ItinPricingRewardsPriceLineItem> estimatedTotalDueAtCounterSubject;

    @NotNull
    private final C78332b<ItinPricingRewardsPriceLineItem> expediaCollectBreakdownSubject;

    @NotNull
    private final FontProvider fontProvider;

    @NotNull
    private final ItinIdentifier identifier;

    @NotNull
    private final ItinPriceUtil itinPriceUtil;

    @NotNull
    private final ItinPricingBundleDescriptionViewModel itinPricingBundleDescriptionViewModel;

    @NotNull
    private final C78332b<String> localCurrencyDisclaimerSubject;

    @NotNull
    private final C78332b<String> pointsContDescSubject;

    @NotNull
    private final C78332b<ItinPricingRewardsPriceLineItem> pointsSubject;

    @NotNull
    private final IPOSInfoProvider posInfoProvider;

    @NotNull
    private final StringSource strings;

    @NotNull
    private final C78332b<ItinPricingRewardsPriceLineItem> subTotalSubject;

    @NotNull
    private final C78332b<ItinPricingRewardsPriceLineItem> taxesAndFeesCounterSubject;

    @NotNull
    private final C78332b<ItinPricingRewardsPriceLineItem> taxesAndFeesSubTotalSubject;

    @NotNull
    private final TaxesLabelProvider taxesLabelProvider;

    @NotNull
    private final C78332b<ItinPricingRewardsPriceLineItem> totalPaidToExpediaSubject;

    @NotNull
    private final C78332b<ItinPricingRewardsPriceLineItem> totalPriceSubject;

    @NotNull
    private final ITripsTracking tripsTracking;

    /* compiled from: CarItinPricingSummaryViewModelImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CarPaymentModel.values().length];
            try {
                iArr[CarPaymentModel.AGENCY_COLLECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CarPaymentModel.EXPEDIA_COLLECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public CarItinPricingSummaryViewModelImpl(@NotNull StringSource strings, @NotNull ItinIdentifier identifier, @NotNull FontProvider fontProvider, @NotNull C78331a<Itin> itinSubject, @NotNull ItinActivityLauncher activityLauncher, @NotNull ITripsTracking tripsTracking, @NotNull IPOSInfoProvider posInfoProvider, @NotNull BrandNameSource brandNameSource, @NotNull ItinPriceUtil itinPriceUtil, @NotNull TaxesLabelProvider taxesLabelProvider) {
        Intrinsics.checkNotNullParameter(strings, "strings");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(fontProvider, "fontProvider");
        Intrinsics.checkNotNullParameter(itinSubject, "itinSubject");
        Intrinsics.checkNotNullParameter(activityLauncher, "activityLauncher");
        Intrinsics.checkNotNullParameter(tripsTracking, "tripsTracking");
        Intrinsics.checkNotNullParameter(posInfoProvider, "posInfoProvider");
        Intrinsics.checkNotNullParameter(brandNameSource, "brandNameSource");
        Intrinsics.checkNotNullParameter(itinPriceUtil, "itinPriceUtil");
        Intrinsics.checkNotNullParameter(taxesLabelProvider, "taxesLabelProvider");
        this.strings = strings;
        this.identifier = identifier;
        this.fontProvider = fontProvider;
        this.activityLauncher = activityLauncher;
        this.tripsTracking = tripsTracking;
        this.posInfoProvider = posInfoProvider;
        this.brandNameSource = brandNameSource;
        this.itinPriceUtil = itinPriceUtil;
        this.taxesLabelProvider = taxesLabelProvider;
        C78332b<ItinPricingRewardsPriceLineItem> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.totalPaidToExpediaSubject = c78332bM246056c;
        C78332b<ItinPricingRewardsPriceLineItem> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.expediaCollectBreakdownSubject = c78332bM246056c2;
        C78332b<ItinPricingRewardsPriceLineItem> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.collisionDamagePlanSubject = c78332bM246056c3;
        C78332b<ItinPricingRewardsPriceLineItem> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.estimatedTotalDueAtCounterSubject = c78332bM246056c4;
        C78332b<ItinPricingRewardsPriceLineItem> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.basePriceCounterSubject = c78332bM246056c5;
        C78332b<ItinPricingRewardsPriceLineItem> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.taxesAndFeesCounterSubject = c78332bM246056c6;
        C78332b<ItinPricingRewardsPriceLineItem> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.equipmentBreakdownSubject = c78332bM246056c7;
        C78332b<ItinPricingRewardsPriceLineItem> c78332bM246056c8 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c8, "create(...)");
        this.subTotalSubject = c78332bM246056c8;
        C78332b<ItinPricingRewardsPriceLineItem> c78332bM246056c9 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c9, "create(...)");
        this.taxesAndFeesSubTotalSubject = c78332bM246056c9;
        C78332b<ItinPricingRewardsPriceLineItem> c78332bM246056c10 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c10, "create(...)");
        this.pointsSubject = c78332bM246056c10;
        C78332b<String> c78332bM246056c11 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c11, "create(...)");
        this.pointsContDescSubject = c78332bM246056c11;
        C78332b<ItinPricingRewardsPriceLineItem> c78332bM246056c12 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c12, "create(...)");
        this.totalPriceSubject = c78332bM246056c12;
        C78332b<String> c78332bM246056c13 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c13, "create(...)");
        this.localCurrencyDisclaimerSubject = c78332bM246056c13;
        C78332b<String> c78332bM246056c14 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c14, "create(...)");
        this.currencyDisclaimerSubject = c78332bM246056c14;
        C78332b<Unit> c78332bM246056c15 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c15, "create(...)");
        this.additionalPricingInfoSubject = c78332bM246056c15;
        this.itinPricingBundleDescriptionViewModel = new ItinPricingBundleDescriptionViewModelImpl(itinSubject, strings);
        itinSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryViewModelImpl.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Itin itin) {
                ItinPackage itinPackage;
                Price price;
                Intrinsics.m123812g(itin);
                ItinCar carMatchingUniqueIdOrFirstCarIfPresent = TripExtensionsKt.getCarMatchingUniqueIdOrFirstCarIfPresent(itin, CarItinPricingSummaryViewModelImpl.this.identifier.getUniqueId());
                if (TripExtensionsKt.isPackage(itin)) {
                    List<ItinPackage> packages = itin.getPackages();
                    if (packages != null && (itinPackage = (ItinPackage) CollectionsKt.firstOrNull(packages)) != null && (price = itinPackage.getPrice()) != null) {
                        subTotalFormatted = price.getSubTotalFormatted();
                    }
                    CarItinPricingSummaryViewModelImpl.this.setSubTotalItem(subTotalFormatted);
                    CarItinPricingSummaryViewModelImpl.this.setTotalPriceItem(TripExtensionsKt.packagePrice(itin));
                    return;
                }
                if (TripExtensionsKt.isMultiItemCheckout(itin)) {
                    PaymentSummary paymentSummary = itin.getPaymentSummary();
                    CarItinPricingSummaryViewModelImpl.this.setSubTotalItem(paymentSummary != null ? paymentSummary.getSubTotalPaidLocalizedPrice() : null);
                    PaymentSummary paymentSummary2 = itin.getPaymentSummary();
                    CarItinPricingSummaryViewModelImpl.this.setTaxesAndFeesSubTotalItem(paymentSummary2 != null ? paymentSummary2.getTotalPaidTaxAndFeesLocalizedPrice() : null);
                    PaymentSummary paymentSummary3 = itin.getPaymentSummary();
                    CarItinPricingSummaryViewModelImpl.this.setTotalPriceItem(paymentSummary3 != null ? paymentSummary3.getTotalPaidLocalizedPrice() : null);
                    if (carMatchingUniqueIdOrFirstCarIfPresent != null) {
                        CarItinPricingSummaryViewModelImpl.this.setCurrencyDisclaimer(carMatchingUniqueIdOrFirstCarIfPresent);
                        return;
                    }
                    return;
                }
                if (carMatchingUniqueIdOrFirstCarIfPresent != null) {
                    CarItinPricingSummaryViewModelImpl carItinPricingSummaryViewModelImpl = CarItinPricingSummaryViewModelImpl.this;
                    carItinPricingSummaryViewModelImpl.setTotalPaidToExpedia(itin, carMatchingUniqueIdOrFirstCarIfPresent);
                    carItinPricingSummaryViewModelImpl.setExpediaCollectBreakdown(carMatchingUniqueIdOrFirstCarIfPresent);
                    carItinPricingSummaryViewModelImpl.setCollisionDamagePlan(itin);
                    carItinPricingSummaryViewModelImpl.setEstimatedTotalDueAtCounter(carMatchingUniqueIdOrFirstCarIfPresent);
                    carItinPricingSummaryViewModelImpl.setBasePriceCounter(carMatchingUniqueIdOrFirstCarIfPresent);
                    carItinPricingSummaryViewModelImpl.setTaxesAndFeesCounter(carMatchingUniqueIdOrFirstCarIfPresent);
                    carItinPricingSummaryViewModelImpl.setEquipment(carMatchingUniqueIdOrFirstCarIfPresent);
                    carItinPricingSummaryViewModelImpl.setPointsAndSubTotal(itin);
                    carItinPricingSummaryViewModelImpl.setTotalPrice(itin, carMatchingUniqueIdOrFirstCarIfPresent);
                    carItinPricingSummaryViewModelImpl.setLocalCurrencyDisclaimer(carMatchingUniqueIdOrFirstCarIfPresent);
                    carItinPricingSummaryViewModelImpl.setCurrencyDisclaimer(carMatchingUniqueIdOrFirstCarIfPresent);
                }
            }
        });
        setAdditionalPricingInfo();
    }

    private final String getFormattedPrice(double total) {
        String twoLetterCountryCode = this.posInfoProvider.getTwoLetterCountryCode();
        String strSubstring = this.posInfoProvider.getLocaleIdentifier().substring(0, 2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String str = NumberFormat.getCurrencyInstance(Locale.forLanguageTag(strSubstring + FlightsConstants.MINUS_OPERATOR + twoLetterCountryCode)).format(total);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final void setAdditionalPricingInfo() {
        getAdditionalPricingInfoSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryViewModelImpl.setAdditionalPricingInfo.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                CarItinPricingSummaryViewModelImpl.this.activityLauncher.launchActivity(CarItinPricingAdditionalInfoActivity.INSTANCE, CarItinPricingSummaryViewModelImpl.this.identifier, AnimationDirection.SLIDE_UP);
                CarItinPricingSummaryViewModelImpl.this.tripsTracking.trackItinPricingAdditionalInfoClick("CAR");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBasePriceCounter(ItinCar itinCar) {
        if (itinCar.getPaymentModel() == null || itinCar.getPaymentModel() != CarPaymentModel.AGENCY_COLLECT) {
            return;
        }
        CarPrice price = itinCar.getPrice();
        String baseFormatted = price != null ? price.getBaseFormatted() : null;
        if (baseFormatted == null || StringsKt.m130339n0(baseFormatted)) {
            return;
        }
        getBasePriceCounterSubject().onNext(new ItinPricingRewardsPriceLineItem(this.strings.fetch(C9867R.string.itin_car_base_price), baseFormatted, C9867R.color.itin_price_summary_label_gray_light, 0.0f, this.fontProvider.getFont(EnumC72525i.f292902e), 8, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"DefaultLocale"})
    public final void setCollisionDamagePlan(Itin itin) {
        List<Insurance> insurance = itin.getInsurance();
        Insurance insurance2 = insurance != null ? (Insurance) CollectionsKt.firstOrNull(insurance) : null;
        String displayName = insurance2 != null ? insurance2.getDisplayName() : null;
        double itinInsurancePriceWithRefunds = this.itinPriceUtil.getItinInsurancePriceWithRefunds(itin);
        String formattedPrice = itinInsurancePriceWithRefunds > MapConstants.DEFAULT_COORDINATE ? getFormattedPrice(itinInsurancePriceWithRefunds) : null;
        if (formattedPrice == null || displayName == null || StringsKt.m130339n0(displayName)) {
            return;
        }
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = displayName.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Locale locale2 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
        getCollisionDamagePlanSubject().onNext(new ItinPricingRewardsPriceLineItem(StringExtensionsKt.capitalizeString(lowerCase, locale2), formattedPrice, C9867R.color.itin_price_summary_label_gray_light, 0.0f, this.fontProvider.getFont(EnumC72525i.f292902e), 8, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCurrencyDisclaimer(ItinCar itinCar) {
        Object obj;
        Object next;
        String text;
        String text2;
        List<CarRule> rules = itinCar.getRules();
        if (rules != null) {
            ArrayList arrayList = new ArrayList();
            List<CarRule> list = rules;
            Iterator<T> it = list.iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (Intrinsics.m123810e(((CarRule) next).getRuleName(), "CURRENCY_DISCLAIMER_TEXT")) {
                        break;
                    }
                }
            }
            CarRule carRule = (CarRule) next;
            if (carRule != null && (text2 = carRule.getText()) != null && !StringsKt.m130339n0(text2)) {
                arrayList.add(text2);
            }
            Iterator<T> it4 = list.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                Object next2 = it4.next();
                if (Intrinsics.m123810e(((CarRule) next2).getRuleName(), "TAXES_AND_FEES_INCLUDED")) {
                    obj = next2;
                    break;
                }
            }
            CarRule carRule2 = (CarRule) obj;
            if (carRule2 != null && (text = carRule2.getText()) != null && !StringsKt.m130339n0(text)) {
                arrayList.add(text);
            }
            if (arrayList.isEmpty()) {
                return;
            }
            getCurrencyDisclaimerSubject().onNext(CollectionsKt.m123302E0(arrayList, " ", null, null, 0, null, null, 62, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setEquipment(ItinCar itinCar) {
        CarPriceBreakdownList vendorCollectPriceBreakdownList;
        CarPriceBreakdownMap priceBreakdownMap;
        CarPrice price = itinCar.getPrice();
        if (price == null || (vendorCollectPriceBreakdownList = price.getVendorCollectPriceBreakdownList()) == null || (priceBreakdownMap = vendorCollectPriceBreakdownList.getPriceBreakdownMap()) == null) {
            return;
        }
        setSingleEquipment(priceBreakdownMap.getEquipment0());
        setSingleEquipment(priceBreakdownMap.getEquipment1());
        setSingleEquipment(priceBreakdownMap.getEquipment2());
        setSingleEquipment(priceBreakdownMap.getEquipment3());
        setSingleEquipment(priceBreakdownMap.getEquipment4());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setEstimatedTotalDueAtCounter(ItinCar itinCar) {
        CarPrice price;
        CarPriceBreakdownList vendorCollectPriceBreakdownList;
        CarPriceBreakdownTotalPrice totalPrice;
        CarPaymentModel paymentModel = itinCar.getPaymentModel();
        int i14 = paymentModel == null ? -1 : WhenMappings.$EnumSwitchMapping$0[paymentModel.ordinal()];
        String totalFormatted = null;
        if (i14 == 1) {
            CarPrice price2 = itinCar.getPrice();
            if (price2 != null) {
                totalFormatted = price2.getTotalFormatted();
            }
        } else if (i14 == 2 && (price = itinCar.getPrice()) != null && (vendorCollectPriceBreakdownList = price.getVendorCollectPriceBreakdownList()) != null && (totalPrice = vendorCollectPriceBreakdownList.getTotalPrice()) != null) {
            totalFormatted = totalPrice.getPriceFormatted();
        }
        String str = totalFormatted;
        if (str == null || StringsKt.m130339n0(str)) {
            return;
        }
        getEstimatedTotalDueAtCounterSubject().onNext(new ItinPricingRewardsPriceLineItem(this.strings.fetch(C9867R.string.itin_car_estimated_total_due_at_counter), str, C9867R.color.itin_price_summary_label_gray_dark, 0.0f, this.fontProvider.getFont(EnumC72525i.f292907j), 8, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setExpediaCollectBreakdown(ItinCar itinCar) {
        CarPriceBreakdownList expediaCollectPriceBreakdownList;
        CarPriceBreakdownMap priceBreakdownMap;
        CarPrice price = itinCar.getPrice();
        if (price == null || (expediaCollectPriceBreakdownList = price.getExpediaCollectPriceBreakdownList()) == null || (priceBreakdownMap = expediaCollectPriceBreakdownList.getPriceBreakdownMap()) == null) {
            return;
        }
        setExpediaCollectBreakdownItem(priceBreakdownMap.getPosBasePrice());
        setExpediaCollectBreakdownItem(priceBreakdownMap.getPosTaxesAndFees());
        setExpediaCollectBreakdownItem(priceBreakdownMap.getInsuranceIncludedItem());
        setExpediaCollectBreakdownItem(priceBreakdownMap.getCollisionDamageWaiver());
        setExpediaCollectBreakdownItem(priceBreakdownMap.getWinterFeesIncludedItem());
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    @android.annotation.SuppressLint({"DefaultLocale"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setExpediaCollectBreakdownItem(com.expedia.bookings.itin.tripstore.data.CarPriceBreakdownItem r10) {
        /*
            r9 = this;
            if (r10 == 0) goto L29
            java.lang.String r0 = r10.getDescription()
            if (r0 == 0) goto L29
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r2 = "getDefault(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.String r0 = r0.toLowerCase(r1)
            java.lang.String r1 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            if (r0 == 0) goto L29
            java.util.Locale r1 = java.util.Locale.getDefault()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.String r0 = com.expedia.bookings.androidcommon.extensions.StringExtensionsKt.capitalizeString(r0, r1)
        L27:
            r2 = r0
            goto L2b
        L29:
            r0 = 0
            goto L27
        L2b:
            if (r2 == 0) goto L5d
            boolean r0 = kotlin.text.StringsKt.m130339n0(r2)
            if (r0 == 0) goto L34
            goto L5d
        L34:
            com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsPriceLineItem r1 = new com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsPriceLineItem
            java.lang.String r10 = r10.getPriceFormatted()
            if (r10 != 0) goto L44
            com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource r10 = r9.strings
            int r0 = com.expedia.android.trips.C9867R.string.itin_car_price_included
            java.lang.String r10 = r10.fetch(r0)
        L44:
            r3 = r10
            int r4 = com.expedia.android.trips.C9867R.color.itin_price_summary_label_gray_light
            com.expedia.bookings.androidcommon.utils.FontProvider r10 = r9.fontProvider
            tf3.i r0 = kotlin.EnumC72525i.f292902e
            com.expediagroup.egds.tokens.l r6 = r10.getFont(r0)
            r7 = 8
            r8 = 0
            r5 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            vt3.b r9 = r9.getExpediaCollectBreakdownSubject()
            r9.onNext(r1)
        L5d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryViewModelImpl.setExpediaCollectBreakdownItem(com.expedia.bookings.itin.tripstore.data.CarPriceBreakdownItem):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLocalCurrencyDisclaimer(ItinCar itinCar) {
        CarPriceBreakdownList vendorCollectPriceBreakdownList;
        CarPriceBreakdownTotalPrice totalPrice;
        CarPrice price = itinCar.getPrice();
        String totalFormatted = null;
        String currencyName = price != null ? price.getCurrencyName() : null;
        CarPrice localPrice = itinCar.getLocalPrice();
        CarPaymentModel paymentModel = itinCar.getPaymentModel();
        int i14 = paymentModel == null ? -1 : WhenMappings.$EnumSwitchMapping$0[paymentModel.ordinal()];
        if (i14 != 1) {
            if (i14 == 2 && localPrice != null && (vendorCollectPriceBreakdownList = localPrice.getVendorCollectPriceBreakdownList()) != null && (totalPrice = vendorCollectPriceBreakdownList.getTotalPrice()) != null) {
                totalFormatted = totalPrice.getPriceFormatted();
            }
        } else if (localPrice != null) {
            totalFormatted = localPrice.getTotalFormatted();
        }
        setLocalCurrencyDisclaimerHelper(totalFormatted, currencyName);
    }

    private final void setLocalCurrencyDisclaimerHelper(String totalFormatted, String currencyName) {
        if (currencyName == null || StringsKt.m130339n0(currencyName) || totalFormatted == null || StringsKt.m130339n0(totalFormatted)) {
            return;
        }
        getLocalCurrencyDisclaimerSubject().onNext(this.strings.fetchWithPhrase(C9867R.string.itin_car_local_currency_disclaimer_TEMPLATE, C41077t.m123594n(TuplesKt.m122991a("currencyname", currencyName), TuplesKt.m122991a("total", totalFormatted))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPointsAndSubTotal(Itin itin) {
        CurrencyAmountInfo netWorthOfVirtualCurrency;
        PriceByFormOfPayment priceByFormOfPayment;
        Points points;
        PaymentDetails paymentDetails = itin.getPaymentDetails();
        Double amount = null;
        VirtualPriceInfo virtualPricePaidUsingThisPaymentType = (paymentDetails == null || (priceByFormOfPayment = paymentDetails.getPriceByFormOfPayment()) == null || (points = priceByFormOfPayment.getPoints()) == null) ? null : points.getVirtualPricePaidUsingThisPaymentType();
        String virtualCurrencyAmountLocalized = virtualPricePaidUsingThisPaymentType != null ? virtualPricePaidUsingThisPaymentType.getVirtualCurrencyAmountLocalized() : null;
        String netWorthOfVirtualCurrencyLocalized = virtualPricePaidUsingThisPaymentType != null ? virtualPricePaidUsingThisPaymentType.getNetWorthOfVirtualCurrencyLocalized() : null;
        String virtualCurrencyRewardsProgramName = virtualPricePaidUsingThisPaymentType != null ? virtualPricePaidUsingThisPaymentType.getVirtualCurrencyRewardsProgramName() : null;
        if (virtualPricePaidUsingThisPaymentType != null && (netWorthOfVirtualCurrency = virtualPricePaidUsingThisPaymentType.getNetWorthOfVirtualCurrency()) != null) {
            amount = netWorthOfVirtualCurrency.getAmount();
        }
        if (virtualCurrencyAmountLocalized == null || StringsKt.m130339n0(virtualCurrencyAmountLocalized) || netWorthOfVirtualCurrencyLocalized == null || StringsKt.m130339n0(netWorthOfVirtualCurrencyLocalized) || virtualCurrencyRewardsProgramName == null || StringsKt.m130339n0(virtualCurrencyRewardsProgramName) || amount == null || amount.doubleValue() <= MapConstants.DEFAULT_COORDINATE) {
            return;
        }
        ItinPricingRewardsPriceLineItem itinPricingRewardsPriceLineItem = new ItinPricingRewardsPriceLineItem(this.strings.fetchWithPhrase(C9867R.string.itin_price_summary_reward_points_used_lowercase_TEMPLATE, C41077t.m123594n(TuplesKt.m122991a("points", virtualCurrencyAmountLocalized), TuplesKt.m122991a("program", virtualCurrencyRewardsProgramName))), this.strings.fetchWithPhrase(C9867R.string.itin_hotel_price_summary_points_value_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("points", netWorthOfVirtualCurrencyLocalized))), C9867R.color.itin_price_summary_label_green, 0.0f, this.fontProvider.getFont(EnumC72525i.f292902e), 8, null);
        getPointsSubject().onNext(itinPricingRewardsPriceLineItem);
        getPointsContDescSubject().onNext(this.strings.fetch(C9867R.string.itin_minus_price_cont_desc) + StringsKt.m130280D0(itinPricingRewardsPriceLineItem.getPriceString(), FlightsConstants.MINUS_OPERATOR));
        setSubTotal(itin);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    @android.annotation.SuppressLint({"DefaultLocale"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setSingleEquipment(com.expedia.bookings.itin.tripstore.data.CarPriceBreakdownItem r11) {
        /*
            r10 = this;
            r0 = 0
            if (r11 == 0) goto L2a
            java.lang.String r1 = r11.getDescription()
            if (r1 == 0) goto L2a
            java.util.Locale r2 = java.util.Locale.getDefault()
            java.lang.String r3 = "getDefault(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            java.lang.String r1 = r1.toLowerCase(r2)
            java.lang.String r2 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            if (r1 == 0) goto L2a
            java.util.Locale r2 = java.util.Locale.getDefault()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            java.lang.String r1 = com.expedia.bookings.androidcommon.extensions.StringExtensionsKt.capitalizeString(r1, r2)
            r3 = r1
            goto L2b
        L2a:
            r3 = r0
        L2b:
            if (r11 == 0) goto L31
            java.lang.String r0 = r11.getPriceFormatted()
        L31:
            r4 = r0
            if (r3 == 0) goto L5e
            boolean r11 = kotlin.text.StringsKt.m130339n0(r3)
            if (r11 == 0) goto L3b
            goto L5e
        L3b:
            if (r4 == 0) goto L5e
            boolean r11 = kotlin.text.StringsKt.m130339n0(r4)
            if (r11 == 0) goto L44
            goto L5e
        L44:
            com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsPriceLineItem r2 = new com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsPriceLineItem
            int r5 = com.expedia.android.trips.C9867R.color.itin_price_summary_label_gray_light
            com.expedia.bookings.androidcommon.utils.FontProvider r11 = r10.fontProvider
            tf3.i r0 = kotlin.EnumC72525i.f292902e
            com.expediagroup.egds.tokens.l r7 = r11.getFont(r0)
            r8 = 8
            r9 = 0
            r6 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            vt3.b r10 = r10.getEquipmentBreakdownSubject()
            r10.onNext(r2)
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryViewModelImpl.setSingleEquipment(com.expedia.bookings.itin.tripstore.data.CarPriceBreakdownItem):void");
    }

    private final void setSubTotal(Itin itin) {
        PaymentSummary paymentSummary = itin.getPaymentSummary();
        setSubTotalItem(paymentSummary != null ? paymentSummary.getTotalPaidLocalizedPrice() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSubTotalItem(String subTotal) {
        if (subTotal == null || StringsKt.m130339n0(subTotal)) {
            return;
        }
        getSubTotalSubject().onNext(new ItinPricingRewardsPriceLineItem(this.strings.fetch(C9867R.string.itin_price_summary_subtotal_label), subTotal, C9867R.color.itin_price_summary_label_gray_light, 0.0f, this.fontProvider.getFont(EnumC72525i.f292902e), 8, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTaxesAndFeesCounter(ItinCar itinCar) {
        if (itinCar.getPaymentModel() == null || itinCar.getPaymentModel() != CarPaymentModel.AGENCY_COLLECT) {
            return;
        }
        CarPrice price = itinCar.getPrice();
        String taxesFormatted = price != null ? price.getTaxesFormatted() : null;
        if (taxesFormatted == null || StringsKt.m130339n0(taxesFormatted)) {
            return;
        }
        getTaxesAndFeesCounterSubject().onNext(new ItinPricingRewardsPriceLineItem(TaxesLabelProvider.DefaultImpls.getTaxesLabel$default(this.taxesLabelProvider, Integer.valueOf(C9867R.string.itin_car_taxes_and_fees), null, null, 6, null), taxesFormatted, C9867R.color.itin_price_summary_label_gray_light, 0.0f, this.fontProvider.getFont(EnumC72525i.f292902e), 8, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTaxesAndFeesSubTotalItem(String fees) {
        if (fees == null || StringsKt.m130339n0(fees)) {
            return;
        }
        getTaxesAndFeesSubTotalSubject().onNext(new ItinPricingRewardsPriceLineItem(TaxesLabelProvider.DefaultImpls.getTaxesLabel$default(this.taxesLabelProvider, Integer.valueOf(C9867R.string.itin_car_taxes_and_fees), null, null, 6, null), fees, C9867R.color.itin_price_summary_label_gray_light, 0.0f, this.fontProvider.getFont(EnumC72525i.f292902e), 8, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTotalPaidToExpedia(Itin itin, ItinCar itinCar) {
        CarPrice price;
        CarPriceBreakdownList expediaCollectPriceBreakdownList;
        CarPriceBreakdownTotalPrice totalPrice;
        CarPriceBreakdownPrice price2;
        Double amount;
        double dDoubleValue = ((itinCar.getPaymentModel() != CarPaymentModel.EXPEDIA_COLLECT || (price = itinCar.getPrice()) == null || (expediaCollectPriceBreakdownList = price.getExpediaCollectPriceBreakdownList()) == null || (totalPrice = expediaCollectPriceBreakdownList.getTotalPrice()) == null || (price2 = totalPrice.getPrice()) == null || (amount = price2.getAmount()) == null) ? 0.0d : amount.doubleValue()) + this.itinPriceUtil.getItinInsurancePriceWithRefunds(itin);
        if (dDoubleValue > MapConstants.DEFAULT_COORDINATE) {
            setTotalPaidToExpediaItem(getFormattedPrice(dDoubleValue));
        }
    }

    private final void setTotalPaidToExpediaItem(String totalFormatted) {
        getTotalPaidToExpediaSubject().onNext(new ItinPricingRewardsPriceLineItem(this.strings.fetchWithPhrase(C9867R.string.itin_car_total_paid_to_brand_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("brand", this.brandNameSource.getBrandName()))), totalFormatted, C9867R.color.itin_price_summary_label_gray_dark, 0.0f, this.fontProvider.getFont(EnumC72525i.f292907j), 8, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTotalPrice(Itin itin, ItinCar itinCar) {
        CurrencyAmountInfo netWorthOfVirtualCurrency;
        Double amount;
        PriceByFormOfPayment priceByFormOfPayment;
        Points points;
        String total;
        CarPrice price = itinCar.getPrice();
        double dDoubleValue = MapConstants.DEFAULT_COORDINATE;
        double d14 = (price == null || (total = price.getTotal()) == null) ? 0.0d : Double.parseDouble(total);
        double itinInsurancePriceWithRefunds = this.itinPriceUtil.getItinInsurancePriceWithRefunds(itin);
        PaymentDetails paymentDetails = itin.getPaymentDetails();
        VirtualPriceInfo virtualPricePaidUsingThisPaymentType = (paymentDetails == null || (priceByFormOfPayment = paymentDetails.getPriceByFormOfPayment()) == null || (points = priceByFormOfPayment.getPoints()) == null) ? null : points.getVirtualPricePaidUsingThisPaymentType();
        if (virtualPricePaidUsingThisPaymentType != null && (netWorthOfVirtualCurrency = virtualPricePaidUsingThisPaymentType.getNetWorthOfVirtualCurrency()) != null && (amount = netWorthOfVirtualCurrency.getAmount()) != null) {
            dDoubleValue = amount.doubleValue();
        }
        setTotalPriceItem(getFormattedPrice((d14 + itinInsurancePriceWithRefunds) - dDoubleValue));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTotalPriceItem(String totalFormatted) {
        if (totalFormatted == null || StringsKt.m130339n0(totalFormatted)) {
            return;
        }
        getTotalPriceSubject().onNext(new ItinPricingRewardsPriceLineItem(this.strings.fetch(C9867R.string.itin_car_total_price), totalFormatted, C9867R.color.itin_price_summary_label_gray_dark, 16.0f, this.fontProvider.getFont(EnumC72525i.f292902e)));
    }

    @Override // com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryViewModel
    @NotNull
    public C78332b<Unit> getAdditionalPricingInfoSubject() {
        return this.additionalPricingInfoSubject;
    }

    @Override // com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryViewModel
    @NotNull
    public C78332b<ItinPricingRewardsPriceLineItem> getBasePriceCounterSubject() {
        return this.basePriceCounterSubject;
    }

    @Override // com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryViewModel
    @NotNull
    public C78332b<ItinPricingRewardsPriceLineItem> getCollisionDamagePlanSubject() {
        return this.collisionDamagePlanSubject;
    }

    @Override // com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryViewModel
    @NotNull
    public C78332b<String> getCurrencyDisclaimerSubject() {
        return this.currencyDisclaimerSubject;
    }

    @Override // com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryViewModel
    @NotNull
    public C78332b<ItinPricingRewardsPriceLineItem> getEquipmentBreakdownSubject() {
        return this.equipmentBreakdownSubject;
    }

    @Override // com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryViewModel
    @NotNull
    public C78332b<ItinPricingRewardsPriceLineItem> getEstimatedTotalDueAtCounterSubject() {
        return this.estimatedTotalDueAtCounterSubject;
    }

    @Override // com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryViewModel
    @NotNull
    public C78332b<ItinPricingRewardsPriceLineItem> getExpediaCollectBreakdownSubject() {
        return this.expediaCollectBreakdownSubject;
    }

    @Override // com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryViewModel
    @NotNull
    public ItinPricingBundleDescriptionViewModel getItinPricingBundleDescriptionViewModel() {
        return this.itinPricingBundleDescriptionViewModel;
    }

    @Override // com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryViewModel
    @NotNull
    public C78332b<String> getLocalCurrencyDisclaimerSubject() {
        return this.localCurrencyDisclaimerSubject;
    }

    @Override // com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryViewModel
    @NotNull
    public C78332b<String> getPointsContDescSubject() {
        return this.pointsContDescSubject;
    }

    @Override // com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryViewModel
    @NotNull
    public C78332b<ItinPricingRewardsPriceLineItem> getPointsSubject() {
        return this.pointsSubject;
    }

    @Override // com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryViewModel
    @NotNull
    public C78332b<ItinPricingRewardsPriceLineItem> getSubTotalSubject() {
        return this.subTotalSubject;
    }

    @Override // com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryViewModel
    @NotNull
    public C78332b<ItinPricingRewardsPriceLineItem> getTaxesAndFeesCounterSubject() {
        return this.taxesAndFeesCounterSubject;
    }

    @Override // com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryViewModel
    @NotNull
    public C78332b<ItinPricingRewardsPriceLineItem> getTaxesAndFeesSubTotalSubject() {
        return this.taxesAndFeesSubTotalSubject;
    }

    @Override // com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryViewModel
    @NotNull
    public C78332b<ItinPricingRewardsPriceLineItem> getTotalPaidToExpediaSubject() {
        return this.totalPaidToExpediaSubject;
    }

    @Override // com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryViewModel
    @NotNull
    public C78332b<ItinPricingRewardsPriceLineItem> getTotalPriceSubject() {
        return this.totalPriceSubject;
    }
}
