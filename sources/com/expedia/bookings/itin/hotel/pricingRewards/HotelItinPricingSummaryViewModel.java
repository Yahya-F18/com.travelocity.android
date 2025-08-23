package com.expedia.bookings.itin.hotel.pricingRewards;

import androidx.view.InterfaceC4106k0;
import androidx.view.InterfaceC4149x;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.FontProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.common.TaxesLabelProvider;
import com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsPriceLineItem;
import com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker;
import com.expedia.bookings.itin.tripstore.ItinRepoInterface;
import com.expedia.bookings.itin.tripstore.data.BookingStatus;
import com.expedia.bookings.itin.tripstore.data.HotelFeeDetails;
import com.expedia.bookings.itin.tripstore.data.HotelRoom;
import com.expedia.bookings.itin.tripstore.data.HotelRoomPriceDetails;
import com.expedia.bookings.itin.tripstore.data.Insurance;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinHotel;
import com.expedia.bookings.itin.tripstore.data.ItinPackage;
import com.expedia.bookings.itin.tripstore.data.PaymentDetails;
import com.expedia.bookings.itin.tripstore.data.PaymentModel;
import com.expedia.bookings.itin.tripstore.data.PaymentSummary;
import com.expedia.bookings.itin.tripstore.data.Points;
import com.expedia.bookings.itin.tripstore.data.Price;
import com.expedia.bookings.itin.tripstore.data.PriceByFormOfPayment;
import com.expedia.bookings.itin.tripstore.data.Rules;
import com.expedia.bookings.itin.tripstore.data.TotalPriceDetails;
import com.expedia.bookings.itin.tripstore.data.TotalTripPrice;
import com.expedia.bookings.itin.tripstore.data.extensions.TripExtensionsKt;
import com.expedia.bookings.itin.tripstore.extensions.HotelExtensionsKt;
import com.expedia.bookings.itin.utils.ItinInsuranceUtil;
import com.expedia.bookings.itin.utils.navigation.AnimationDirection;
import com.expedia.bookings.itin.utils.navigation.ItinActivityLauncher;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expedia.bookings.itin.utils.tracking.ITripsTracking;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.EnumC72525i;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: HotelItinPricingSummaryViewModel.kt */
@Metadata(m122959d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001Ba\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010%\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020 2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020+2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b,\u0010-J#\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010\u001f\u001a\u00020\u001a2\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b/\u00100J#\u00103\u001a\u00020\u001c2\b\u00102\u001a\u0004\u0018\u0001012\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b3\u00104J'\u00105\u001a\u00020\u001c2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b5\u00106J!\u00109\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u0001012\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b9\u0010:J\u0019\u0010<\u001a\u00020\u001c2\b\u0010;\u001a\u0004\u0018\u000101H\u0002¢\u0006\u0004\b<\u0010=J\u0019\u0010>\u001a\u0004\u0018\u00010.2\u0006\u0010\u001f\u001a\u00020\u001aH\u0002¢\u0006\u0004\b>\u0010?J\u001f\u0010@\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010\"2\u0006\u0010\u001f\u001a\u00020\u001aH\u0002¢\u0006\u0004\b@\u0010AJ\u0019\u0010C\u001a\u0004\u0018\u00010.2\u0006\u0010\u001f\u001a\u00020BH\u0002¢\u0006\u0004\bC\u0010DJ\u0019\u0010G\u001a\u0004\u0018\u00010.2\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bG\u0010HJ\u0017\u0010I\u001a\u00020+2\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bI\u0010JJ!\u0010L\u001a\u00020\u001c2\u0006\u0010F\u001a\u00020E2\b\u0010K\u001a\u0004\u0018\u000101H\u0002¢\u0006\u0004\bL\u0010MJ\u0019\u0010N\u001a\u00020\u001c2\b\u0010K\u001a\u0004\u0018\u000101H\u0002¢\u0006\u0004\bN\u0010=J\u0019\u0010O\u001a\u0002012\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\bO\u0010PJ\u001f\u0010S\u001a\u00020\u001c2\u0006\u0010Q\u001a\u0002012\b\u0010R\u001a\u0004\u0018\u000101¢\u0006\u0004\bS\u0010TR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010UR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010VR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010WR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010XR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010YR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010ZR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010[R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\\R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010]R \u0010_\u001a\b\u0012\u0004\u0012\u00020\u001c0^8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR \u0010c\u001a\b\u0012\u0004\u0012\u00020.0^8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bc\u0010`\u001a\u0004\bd\u0010bR \u0010e\u001a\b\u0012\u0004\u0012\u00020.0^8\u0016X\u0096\u0004¢\u0006\f\n\u0004\be\u0010`\u001a\u0004\bf\u0010bR \u0010g\u001a\b\u0012\u0004\u0012\u00020.0^8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bg\u0010`\u001a\u0004\bh\u0010bR&\u0010i\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0\"0^8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bi\u0010`\u001a\u0004\bj\u0010bR&\u0010k\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0\"0^8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bk\u0010`\u001a\u0004\bl\u0010bR \u0010m\u001a\b\u0012\u0004\u0012\u00020.0^8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bm\u0010`\u001a\u0004\bn\u0010bR \u0010o\u001a\b\u0012\u0004\u0012\u00020.0^8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bo\u0010`\u001a\u0004\bp\u0010bR \u0010q\u001a\b\u0012\u0004\u0012\u00020.0^8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bq\u0010`\u001a\u0004\br\u0010bR \u0010s\u001a\b\u0012\u0004\u0012\u00020.0^8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bs\u0010`\u001a\u0004\bt\u0010bR \u0010u\u001a\b\u0012\u0004\u0012\u00020.0^8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bu\u0010`\u001a\u0004\bv\u0010bR \u0010w\u001a\b\u0012\u0004\u0012\u00020.0^8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bw\u0010`\u001a\u0004\bx\u0010bR \u0010y\u001a\b\u0012\u0004\u0012\u00020.0^8\u0016X\u0096\u0004¢\u0006\f\n\u0004\by\u0010`\u001a\u0004\bz\u0010bR \u0010{\u001a\b\u0012\u0004\u0012\u00020.0^8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b{\u0010`\u001a\u0004\b|\u0010bR \u0010}\u001a\b\u0012\u0004\u0012\u00020.0^8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b}\u0010`\u001a\u0004\b~\u0010bR!\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020.0^8\u0016X\u0096\u0004¢\u0006\r\n\u0004\b\u007f\u0010`\u001a\u0005\b\u0080\u0001\u0010bR#\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020.0^8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010`\u001a\u0005\b\u0082\u0001\u0010bR#\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020.0^8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u0083\u0001\u0010`\u001a\u0005\b\u0084\u0001\u0010bR#\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u0002010^8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u0085\u0001\u0010`\u001a\u0005\b\u0086\u0001\u0010bR#\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020\u001c0^8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u0087\u0001\u0010`\u001a\u0005\b\u0088\u0001\u0010bR#\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020\u001c0^8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u0089\u0001\u0010`\u001a\u0005\b\u008a\u0001\u0010bR#\u0010\u008b\u0001\u001a\b\u0012\u0004\u0012\u0002010^8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u008b\u0001\u0010`\u001a\u0005\b\u008c\u0001\u0010bR.\u0010\u008f\u0001\u001a\u0014\u0012\u0004\u0012\u00020E0\u008d\u0001j\t\u0012\u0004\u0012\u00020E`\u008e\u00018\u0006¢\u0006\u0010\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001¨\u0006\u0093\u0001"}, m122960d2 = {"Lcom/expedia/bookings/itin/hotel/pricingRewards/HotelItinPricingSummaryViewModel;", "Lcom/expedia/bookings/itin/hotel/pricingRewards/IHotelItinPricingSummaryViewModel;", "Landroidx/lifecycle/x;", "lifecycleOwner", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "strings", "Lcom/expedia/bookings/itin/tripstore/ItinRepoInterface;", "itinRepo", "Lcom/expedia/bookings/itin/utils/navigation/ItinActivityLauncher;", "activityLauncher", "Lcom/expedia/bookings/itin/utils/tracking/ITripsTracking;", "tripsTracking", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Lcom/expedia/bookings/androidcommon/utils/FontProvider;", "fontProvider", "Lcom/expedia/bookings/itin/helpers/TripsFeatureEligibilityChecker;", "tripsEligibilityChecker", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "brandNameSource", "Lcom/expedia/bookings/itin/utils/ItinInsuranceUtil;", "itinInsuranceUtil", "Lcom/expedia/bookings/itin/common/TaxesLabelProvider;", "taxesLabelProvider", "<init>", "(Landroidx/lifecycle/x;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/itin/tripstore/ItinRepoInterface;Lcom/expedia/bookings/itin/utils/navigation/ItinActivityLauncher;Lcom/expedia/bookings/itin/utils/tracking/ITripsTracking;Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;Lcom/expedia/bookings/androidcommon/utils/FontProvider;Lcom/expedia/bookings/itin/helpers/TripsFeatureEligibilityChecker;Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;Lcom/expedia/bookings/itin/utils/ItinInsuranceUtil;Lcom/expedia/bookings/itin/common/TaxesLabelProvider;)V", "Lcom/expedia/bookings/itin/tripstore/data/TotalPriceDetails;", "totalPrice", "", "setEcAgencyDisclaimerIfApplicable", "(Lcom/expedia/bookings/itin/tripstore/data/TotalPriceDetails;)V", "details", "Lcom/expedia/bookings/itin/tripstore/data/PaymentModel;", "paymentModel", "", "Lcom/expedia/bookings/itin/tripstore/data/HotelFeeDetails;", "hotelFeeDetails", "setupPayNowFeesIfApplicable", "(Lcom/expedia/bookings/itin/tripstore/data/TotalPriceDetails;Lcom/expedia/bookings/itin/tripstore/data/PaymentModel;Ljava/util/List;)V", "Lcom/expedia/bookings/itin/tripstore/data/ItinHotel;", Constants.PRODUCT_HOTEL, "setCurrencyDisclaimer", "(Lcom/expedia/bookings/itin/tripstore/data/ItinHotel;)V", "", "isMultiRoom", "(Lcom/expedia/bookings/itin/tripstore/data/ItinHotel;)Z", "Lcom/expedia/bookings/itin/common/pricing/rewards/ItinPricingRewardsPriceLineItem;", "getMultiRoomTaxesAndFees", "(Lcom/expedia/bookings/itin/tripstore/data/TotalPriceDetails;Lcom/expedia/bookings/itin/tripstore/data/PaymentModel;)Lcom/expedia/bookings/itin/common/pricing/rewards/ItinPricingRewardsPriceLineItem;", "", "taxes", "setTaxes", "(Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/PaymentModel;)V", "setFees", "(Ljava/util/List;Lcom/expedia/bookings/itin/tripstore/data/PaymentModel;)V", "", "totalPriceLabel", "setTotalPrice", "(Ljava/lang/String;I)V", "subtotalPrice", "setSubtotal", "(Ljava/lang/String;)V", "getRoomTotalPriceItem", "(Lcom/expedia/bookings/itin/tripstore/data/TotalPriceDetails;)Lcom/expedia/bookings/itin/common/pricing/rewards/ItinPricingRewardsPriceLineItem;", "getRoomPricePerDayItems", "(Lcom/expedia/bookings/itin/tripstore/data/TotalPriceDetails;)Ljava/util/List;", "Lcom/expedia/bookings/itin/tripstore/data/HotelRoom;", "getRoomPropertyFeeItem", "(Lcom/expedia/bookings/itin/tripstore/data/HotelRoom;)Lcom/expedia/bookings/itin/common/pricing/rewards/ItinPricingRewardsPriceLineItem;", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "itin", "setHotelInsurance", "(Lcom/expedia/bookings/itin/tripstore/data/Itin;)Lcom/expedia/bookings/itin/common/pricing/rewards/ItinPricingRewardsPriceLineItem;", "isUserEligibleForHotelInsurance", "(Lcom/expedia/bookings/itin/tripstore/data/Itin;)Z", "totalDue", "setUpPayLaterInsurance", "(Lcom/expedia/bookings/itin/tripstore/data/Itin;Ljava/lang/String;)V", "setTotalPaidToHotel", "getTaxesString", "(Lcom/expedia/bookings/itin/tripstore/data/PaymentModel;)Ljava/lang/String;", "points", "subtotal", "updatePointsAndSubtotal", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/itin/utils/navigation/ItinActivityLauncher;", "Lcom/expedia/bookings/itin/utils/tracking/ITripsTracking;", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "Lcom/expedia/bookings/androidcommon/utils/FontProvider;", "Lcom/expedia/bookings/itin/helpers/TripsFeatureEligibilityChecker;", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "Lcom/expedia/bookings/itin/utils/ItinInsuranceUtil;", "Lcom/expedia/bookings/itin/common/TaxesLabelProvider;", "Lvt3/b;", "priceBreakdownResetSubject", "Lvt3/b;", "getPriceBreakdownResetSubject", "()Lvt3/b;", "priceBreakdownItemSubject", "getPriceBreakdownItemSubject", "multipleGuestItemSubject", "getMultipleGuestItemSubject", "taxesItemSubject", "getTaxesItemSubject", "feeItemsSubject", "getFeeItemsSubject", "nowFeeItemsSubject", "getNowFeeItemsSubject", "couponsItemSubject", "getCouponsItemSubject", "pointsItemSubject", "getPointsItemSubject", "insurancePayNowItemSubject", "getInsurancePayNowItemSubject", "insurancePayLaterItemSubject", "getInsurancePayLaterItemSubject", "totalPaidToHotelSubject", "getTotalPaidToHotelSubject", "totalPaidToBrandSubject", "getTotalPaidToBrandSubject", "subTotalItemSubject", "getSubTotalItemSubject", "totalPriceItemSubject", "getTotalPriceItemSubject", "totalPriceInPosCurrencyItemSubject", "getTotalPriceInPosCurrencyItemSubject", "nowtotalDueToHotelItemSubject", "getNowtotalDueToHotelItemSubject", "nowTotalPaidToBrandItemItemSubject", "getNowTotalPaidToBrandItemItemSubject", "nowSubTotalItemItemSubject", "getNowSubTotalItemItemSubject", "currencyDisclaimerSubject", "getCurrencyDisclaimerSubject", "additionalPricingInfoSubject", "getAdditionalPricingInfoSubject", "showFeePayNowContainer", "getShowFeePayNowContainer", "agencyDisclaimerSubject", "getAgencyDisclaimerSubject", "Landroidx/lifecycle/k0;", "Lcom/expedia/bookings/androidcommon/utils/LiveDataObserver;", "itinObserver", "Landroidx/lifecycle/k0;", "getItinObserver", "()Landroidx/lifecycle/k0;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class HotelItinPricingSummaryViewModel implements IHotelItinPricingSummaryViewModel {
    public static final int $stable = 8;

    @NotNull
    private final ItinActivityLauncher activityLauncher;

    @NotNull
    private final C78332b<Unit> additionalPricingInfoSubject;

    @NotNull
    private final C78332b<String> agencyDisclaimerSubject;

    @NotNull
    private final BrandNameSource brandNameSource;

    @NotNull
    private final C78332b<ItinPricingRewardsPriceLineItem> couponsItemSubject;

    @NotNull
    private final C78332b<String> currencyDisclaimerSubject;

    @NotNull
    private final C78332b<List<ItinPricingRewardsPriceLineItem>> feeItemsSubject;

    @NotNull
    private final FontProvider fontProvider;

    @NotNull
    private final ItinIdentifier identifier;

    @NotNull
    private final C78332b<ItinPricingRewardsPriceLineItem> insurancePayLaterItemSubject;

    @NotNull
    private final C78332b<ItinPricingRewardsPriceLineItem> insurancePayNowItemSubject;

    @NotNull
    private final ItinInsuranceUtil itinInsuranceUtil;

    @NotNull
    private final InterfaceC4106k0<Itin> itinObserver;

    @NotNull
    private final C78332b<ItinPricingRewardsPriceLineItem> multipleGuestItemSubject;

    @NotNull
    private final C78332b<List<ItinPricingRewardsPriceLineItem>> nowFeeItemsSubject;

    @NotNull
    private final C78332b<ItinPricingRewardsPriceLineItem> nowSubTotalItemItemSubject;

    @NotNull
    private final C78332b<ItinPricingRewardsPriceLineItem> nowTotalPaidToBrandItemItemSubject;

    @NotNull
    private final C78332b<ItinPricingRewardsPriceLineItem> nowtotalDueToHotelItemSubject;

    @NotNull
    private final C78332b<ItinPricingRewardsPriceLineItem> pointsItemSubject;

    @NotNull
    private final C78332b<ItinPricingRewardsPriceLineItem> priceBreakdownItemSubject;

    @NotNull
    private final C78332b<Unit> priceBreakdownResetSubject;

    @NotNull
    private final C78332b<Unit> showFeePayNowContainer;

    @NotNull
    private final StringSource strings;

    @NotNull
    private final C78332b<ItinPricingRewardsPriceLineItem> subTotalItemSubject;

    @NotNull
    private final C78332b<ItinPricingRewardsPriceLineItem> taxesItemSubject;

    @NotNull
    private final TaxesLabelProvider taxesLabelProvider;

    @NotNull
    private final C78332b<ItinPricingRewardsPriceLineItem> totalPaidToBrandSubject;

    @NotNull
    private final C78332b<ItinPricingRewardsPriceLineItem> totalPaidToHotelSubject;

    @NotNull
    private final C78332b<ItinPricingRewardsPriceLineItem> totalPriceInPosCurrencyItemSubject;

    @NotNull
    private final C78332b<ItinPricingRewardsPriceLineItem> totalPriceItemSubject;

    @NotNull
    private final TripsFeatureEligibilityChecker tripsEligibilityChecker;

    @NotNull
    private final ITripsTracking tripsTracking;

    /* compiled from: HotelItinPricingSummaryViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PaymentModel.values().length];
            try {
                iArr[PaymentModel.EXPEDIA_COLLECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PaymentModel.HOTEL_COLLECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public HotelItinPricingSummaryViewModel(@NotNull InterfaceC4149x lifecycleOwner, @NotNull StringSource strings, @NotNull ItinRepoInterface itinRepo, @NotNull ItinActivityLauncher activityLauncher, @NotNull ITripsTracking tripsTracking, @NotNull ItinIdentifier identifier, @NotNull FontProvider fontProvider, @NotNull TripsFeatureEligibilityChecker tripsEligibilityChecker, @NotNull BrandNameSource brandNameSource, @NotNull ItinInsuranceUtil itinInsuranceUtil, @NotNull TaxesLabelProvider taxesLabelProvider) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(strings, "strings");
        Intrinsics.checkNotNullParameter(itinRepo, "itinRepo");
        Intrinsics.checkNotNullParameter(activityLauncher, "activityLauncher");
        Intrinsics.checkNotNullParameter(tripsTracking, "tripsTracking");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(fontProvider, "fontProvider");
        Intrinsics.checkNotNullParameter(tripsEligibilityChecker, "tripsEligibilityChecker");
        Intrinsics.checkNotNullParameter(brandNameSource, "brandNameSource");
        Intrinsics.checkNotNullParameter(itinInsuranceUtil, "itinInsuranceUtil");
        Intrinsics.checkNotNullParameter(taxesLabelProvider, "taxesLabelProvider");
        this.strings = strings;
        this.activityLauncher = activityLauncher;
        this.tripsTracking = tripsTracking;
        this.identifier = identifier;
        this.fontProvider = fontProvider;
        this.tripsEligibilityChecker = tripsEligibilityChecker;
        this.brandNameSource = brandNameSource;
        this.itinInsuranceUtil = itinInsuranceUtil;
        this.taxesLabelProvider = taxesLabelProvider;
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.priceBreakdownResetSubject = c78332bM246056c;
        C78332b<ItinPricingRewardsPriceLineItem> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.priceBreakdownItemSubject = c78332bM246056c2;
        C78332b<ItinPricingRewardsPriceLineItem> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.multipleGuestItemSubject = c78332bM246056c3;
        C78332b<ItinPricingRewardsPriceLineItem> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.taxesItemSubject = c78332bM246056c4;
        C78332b<List<ItinPricingRewardsPriceLineItem>> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.feeItemsSubject = c78332bM246056c5;
        C78332b<List<ItinPricingRewardsPriceLineItem>> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.nowFeeItemsSubject = c78332bM246056c6;
        C78332b<ItinPricingRewardsPriceLineItem> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.couponsItemSubject = c78332bM246056c7;
        C78332b<ItinPricingRewardsPriceLineItem> c78332bM246056c8 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c8, "create(...)");
        this.pointsItemSubject = c78332bM246056c8;
        C78332b<ItinPricingRewardsPriceLineItem> c78332bM246056c9 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c9, "create(...)");
        this.insurancePayNowItemSubject = c78332bM246056c9;
        C78332b<ItinPricingRewardsPriceLineItem> c78332bM246056c10 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c10, "create(...)");
        this.insurancePayLaterItemSubject = c78332bM246056c10;
        C78332b<ItinPricingRewardsPriceLineItem> c78332bM246056c11 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c11, "create(...)");
        this.totalPaidToHotelSubject = c78332bM246056c11;
        C78332b<ItinPricingRewardsPriceLineItem> c78332bM246056c12 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c12, "create(...)");
        this.totalPaidToBrandSubject = c78332bM246056c12;
        C78332b<ItinPricingRewardsPriceLineItem> c78332bM246056c13 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c13, "create(...)");
        this.subTotalItemSubject = c78332bM246056c13;
        C78332b<ItinPricingRewardsPriceLineItem> c78332bM246056c14 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c14, "create(...)");
        this.totalPriceItemSubject = c78332bM246056c14;
        C78332b<ItinPricingRewardsPriceLineItem> c78332bM246056c15 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c15, "create(...)");
        this.totalPriceInPosCurrencyItemSubject = c78332bM246056c15;
        C78332b<ItinPricingRewardsPriceLineItem> c78332bM246056c16 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c16, "create(...)");
        this.nowtotalDueToHotelItemSubject = c78332bM246056c16;
        C78332b<ItinPricingRewardsPriceLineItem> c78332bM246056c17 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c17, "create(...)");
        this.nowTotalPaidToBrandItemItemSubject = c78332bM246056c17;
        C78332b<ItinPricingRewardsPriceLineItem> c78332bM246056c18 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c18, "create(...)");
        this.nowSubTotalItemItemSubject = c78332bM246056c18;
        C78332b<String> c78332bM246056c19 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c19, "create(...)");
        this.currencyDisclaimerSubject = c78332bM246056c19;
        C78332b<Unit> c78332bM246056c20 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c20, "create(...)");
        this.additionalPricingInfoSubject = c78332bM246056c20;
        C78332b<Unit> c78332bM246056c21 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c21, "create(...)");
        this.showFeePayNowContainer = c78332bM246056c21;
        C78332b<String> c78332bM246056c22 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c22, "create(...)");
        this.agencyDisclaimerSubject = c78332bM246056c22;
        InterfaceC4106k0<Itin> interfaceC4106k0 = new InterfaceC4106k0() { // from class: com.expedia.bookings.itin.hotel.pricingRewards.c
            @Override // androidx.view.InterfaceC4106k0
            public final void onChanged(Object obj) {
                HotelItinPricingSummaryViewModel.itinObserver$lambda$6(this.f48566d, (Itin) obj);
            }
        };
        this.itinObserver = interfaceC4106k0;
        itinRepo.getLiveDataItin().m18669j(lifecycleOwner, interfaceC4106k0);
    }

    private final ItinPricingRewardsPriceLineItem getMultiRoomTaxesAndFees(TotalPriceDetails details, PaymentModel paymentModel) {
        String taxesAndFeesFormatted = details.getTaxesAndFeesFormatted();
        if (taxesAndFeesFormatted == null) {
            return null;
        }
        return new ItinPricingRewardsPriceLineItem(getTaxesString(paymentModel), taxesAndFeesFormatted, C9867R.color.itin_price_summary_label_gray_dark, 0.0f, this.fontProvider.getFont(EnumC72525i.f292902e), 8, null);
    }

    private final List<ItinPricingRewardsPriceLineItem> getRoomPricePerDayItems(TotalPriceDetails details) {
        List<HotelRoomPriceDetails> priceDetailsPerDay = details.getPriceDetailsPerDay();
        if (priceDetailsPerDay == null) {
            return null;
        }
        List<HotelRoomPriceDetails> list = priceDetailsPerDay;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (HotelRoomPriceDetails hotelRoomPriceDetails : list) {
            HotelRoomPriceDetails.LocalizedDay localizedDay = hotelRoomPriceDetails.getLocalizedDay();
            arrayList.add(new Pair(localizedDay != null ? localizedDay.getLocalizedFullDate() : null, hotelRoomPriceDetails.getAmountFormatted()));
        }
        ArrayList<Pair> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            Pair pair = (Pair) obj;
            if (pair.m122970e() != null && pair.m122971f() != null) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(arrayList2, 10));
        for (Pair pair2 : arrayList2) {
            Object objM122970e = pair2.m122970e();
            Intrinsics.m123812g(objM122970e);
            Object objM122971f = pair2.m122971f();
            Intrinsics.m123812g(objM122971f);
            arrayList3.add(new ItinPricingRewardsPriceLineItem((String) objM122970e, (String) objM122971f, C9867R.color.itin_price_summary_label_gray_light, 0.0f, this.fontProvider.getFont(EnumC72525i.f292902e), 8, null));
        }
        return arrayList3;
    }

    private final ItinPricingRewardsPriceLineItem getRoomPropertyFeeItem(HotelRoom details) {
        String roomPropertyFeeFormatted = details.getRoomPropertyFeeFormatted();
        if (roomPropertyFeeFormatted == null) {
            return null;
        }
        return new ItinPricingRewardsPriceLineItem(this.strings.fetch(C9869R.string.itin_hotel_price_summary_property_fee_label), roomPropertyFeeFormatted, C9867R.color.itin_price_summary_label_gray_light, 0.0f, this.fontProvider.getFont(EnumC72525i.f292902e), 8, null);
    }

    private final ItinPricingRewardsPriceLineItem getRoomTotalPriceItem(TotalPriceDetails details) {
        String totalFormatted = details.getTotalFormatted();
        if (totalFormatted == null) {
            return null;
        }
        return new ItinPricingRewardsPriceLineItem(this.strings.fetch(C9869R.string.itin_hotel_details_cost_summary_room_price_text), totalFormatted, C9867R.color.itin_price_summary_label_gray_dark, 0.0f, this.fontProvider.getFont(EnumC72525i.f292902e), 8, null);
    }

    private final String getTaxesString(PaymentModel paymentModel) {
        return TaxesLabelProvider.DefaultImpls.getTaxesLabel$default(this.taxesLabelProvider, Integer.valueOf(paymentModel == PaymentModel.HOTEL_COLLECT ? C9867R.string.itin_price_summary_taxes_label : C9867R.string.itin_price_summary_taxes_and_fees_label), null, paymentModel, 2, null);
    }

    private final boolean isMultiRoom(ItinHotel hotel) {
        List<HotelRoom> rooms = hotel.getRooms();
        return (rooms != null ? rooms.size() : 0) > 1;
    }

    private final boolean isUserEligibleForHotelInsurance(Itin itin) {
        return this.tripsEligibilityChecker.isEligibleForInsurancePlayback(itin, this.identifier.getUniqueId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void itinObserver$lambda$6(final HotelItinPricingSummaryViewModel hotelItinPricingSummaryViewModel, Itin itin) {
        ItinPricingRewardsPriceLineItem hotelInsurance;
        PriceByFormOfPayment priceByFormOfPayment;
        Points points;
        ItinPricingRewardsPriceLineItem multiRoomTaxesAndFees;
        Intrinsics.checkNotNullParameter(itin, "itin");
        ItinHotel hotelMatchingUniqueIdOrFirstHotelIfPresent = TripExtensionsKt.getHotelMatchingUniqueIdOrFirstHotelIfPresent(itin, hotelItinPricingSummaryViewModel.identifier.getUniqueId());
        if (hotelMatchingUniqueIdOrFirstHotelIfPresent == null) {
            return;
        }
        if (TripExtensionsKt.isPackage(itin)) {
            hotelItinPricingSummaryViewModel.getPriceBreakdownResetSubject().onNext(Unit.f159932a);
            PaymentModel paymentModel = hotelMatchingUniqueIdOrFirstHotelIfPresent.getPaymentModel();
            TotalPriceDetails totalPriceDetails = hotelMatchingUniqueIdOrFirstHotelIfPresent.getTotalPriceDetails();
            List<HotelFeeDetails> hotelFeeDetailsList = totalPriceDetails != null ? totalPriceDetails.getHotelFeeDetailsList() : null;
            List<HotelFeeDetails> list = hotelFeeDetailsList;
            if (list == null || list.isEmpty() || paymentModel == null) {
                List<ItinPackage> packages = itin.getPackages();
                Intrinsics.m123812g(packages);
                Price price = ((ItinPackage) CollectionsKt.m123361v0(packages)).getPrice();
                hotelItinPricingSummaryViewModel.setSubtotal(price != null ? price.getSubTotalFormatted() : null);
            } else {
                hotelItinPricingSummaryViewModel.setupPayNowFeesIfApplicable(totalPriceDetails, paymentModel, hotelFeeDetailsList);
            }
            hotelItinPricingSummaryViewModel.setTotalPrice(TripExtensionsKt.packagePrice(itin), C9869R.string.itin_hotel_price_summary_total_amount_paid_label);
            hotelItinPricingSummaryViewModel.setEcAgencyDisclaimerIfApplicable(totalPriceDetails);
        } else if (TripExtensionsKt.isMultiItemCheckout(itin)) {
            hotelItinPricingSummaryViewModel.getPriceBreakdownResetSubject().onNext(Unit.f159932a);
            PaymentModel paymentModel2 = hotelMatchingUniqueIdOrFirstHotelIfPresent.getPaymentModel();
            TotalPriceDetails totalPriceDetails2 = hotelMatchingUniqueIdOrFirstHotelIfPresent.getTotalPriceDetails();
            List<HotelFeeDetails> hotelFeeDetailsList2 = totalPriceDetails2 != null ? totalPriceDetails2.getHotelFeeDetailsList() : null;
            List<HotelFeeDetails> list2 = hotelFeeDetailsList2;
            if (list2 == null || list2.isEmpty() || paymentModel2 == null) {
                PaymentSummary paymentSummary = itin.getPaymentSummary();
                hotelItinPricingSummaryViewModel.setSubtotal(paymentSummary != null ? paymentSummary.getSubTotalPaidLocalizedPrice() : null);
            } else {
                hotelItinPricingSummaryViewModel.setupPayNowFeesIfApplicable(totalPriceDetails2, paymentModel2, hotelFeeDetailsList2);
            }
            PaymentSummary paymentSummary2 = itin.getPaymentSummary();
            hotelItinPricingSummaryViewModel.setTaxes(paymentSummary2 != null ? paymentSummary2.getTotalPaidTaxAndFeesLocalizedPrice() : null, hotelMatchingUniqueIdOrFirstHotelIfPresent.getPaymentModel());
            PaymentSummary paymentSummary3 = itin.getPaymentSummary();
            hotelItinPricingSummaryViewModel.setTotalPrice(paymentSummary3 != null ? paymentSummary3.getTotalPaidLocalizedPrice() : null, C9869R.string.itin_mip_price_summary_total_amount_paid_label);
            hotelItinPricingSummaryViewModel.setEcAgencyDisclaimerIfApplicable(totalPriceDetails2);
            hotelItinPricingSummaryViewModel.setCurrencyDisclaimer(hotelMatchingUniqueIdOrFirstHotelIfPresent);
        } else {
            List<HotelRoom> rooms = hotelMatchingUniqueIdOrFirstHotelIfPresent.getRooms();
            hotelItinPricingSummaryViewModel.getPriceBreakdownResetSubject().onNext(Unit.f159932a);
            if (rooms != null) {
                ArrayList<HotelRoom> arrayList = new ArrayList();
                for (Object obj : rooms) {
                    if (((HotelRoom) obj).getBookingStatus() == BookingStatus.BOOKED) {
                        arrayList.add(obj);
                    }
                }
                for (HotelRoom hotelRoom : arrayList) {
                    TotalPriceDetails totalPriceDetails3 = hotelRoom.getTotalPriceDetails();
                    if (totalPriceDetails3 != null) {
                        ItinPricingRewardsPriceLineItem roomTotalPriceItem = hotelItinPricingSummaryViewModel.getRoomTotalPriceItem(totalPriceDetails3);
                        if (roomTotalPriceItem != null) {
                            hotelItinPricingSummaryViewModel.getPriceBreakdownItemSubject().onNext(roomTotalPriceItem);
                        }
                        List<ItinPricingRewardsPriceLineItem> roomPricePerDayItems = hotelItinPricingSummaryViewModel.getRoomPricePerDayItems(totalPriceDetails3);
                        if (roomPricePerDayItems != null) {
                            Iterator<T> it = roomPricePerDayItems.iterator();
                            while (it.hasNext()) {
                                hotelItinPricingSummaryViewModel.getPriceBreakdownItemSubject().onNext((ItinPricingRewardsPriceLineItem) it.next());
                            }
                        }
                        ItinPricingRewardsPriceLineItem roomPropertyFeeItem = hotelItinPricingSummaryViewModel.getRoomPropertyFeeItem(hotelRoom);
                        if (roomPropertyFeeItem != null) {
                            hotelItinPricingSummaryViewModel.getPriceBreakdownItemSubject().onNext(roomPropertyFeeItem);
                        }
                        if (hotelItinPricingSummaryViewModel.isMultiRoom(hotelMatchingUniqueIdOrFirstHotelIfPresent) && (multiRoomTaxesAndFees = hotelItinPricingSummaryViewModel.getMultiRoomTaxesAndFees(totalPriceDetails3, hotelMatchingUniqueIdOrFirstHotelIfPresent.getPaymentModel())) != null) {
                            hotelItinPricingSummaryViewModel.getPriceBreakdownItemSubject().onNext(multiRoomTaxesAndFees);
                        }
                    }
                }
            }
            TotalPriceDetails totalPriceDetails4 = hotelMatchingUniqueIdOrFirstHotelIfPresent.getTotalPriceDetails();
            String extraGuestChargesFormatted = totalPriceDetails4 != null ? totalPriceDetails4.getExtraGuestChargesFormatted() : null;
            if (extraGuestChargesFormatted != null && !StringsKt.m130339n0(extraGuestChargesFormatted)) {
                hotelItinPricingSummaryViewModel.getMultipleGuestItemSubject().onNext(new ItinPricingRewardsPriceLineItem(hotelItinPricingSummaryViewModel.strings.fetch(C9869R.string.itin_hotel_price_summary_multiple_guest_fees_label), extraGuestChargesFormatted, C9867R.color.itin_price_summary_label_gray_light, 0.0f, hotelItinPricingSummaryViewModel.fontProvider.getFont(EnumC72525i.f292902e), 8, null));
            }
            TotalPriceDetails totalPriceDetails5 = hotelMatchingUniqueIdOrFirstHotelIfPresent.getTotalPriceDetails();
            String adjustmentForCouponFormatted = totalPriceDetails5 != null ? totalPriceDetails5.getAdjustmentForCouponFormatted() : null;
            if (adjustmentForCouponFormatted != null && !StringsKt.m130339n0(adjustmentForCouponFormatted)) {
                hotelItinPricingSummaryViewModel.getCouponsItemSubject().onNext(new ItinPricingRewardsPriceLineItem(hotelItinPricingSummaryViewModel.strings.fetch(C9869R.string.itin_hotel_price_summary_coupons_label), adjustmentForCouponFormatted, C9867R.color.itin_price_summary_label_green, 0.0f, hotelItinPricingSummaryViewModel.fontProvider.getFont(EnumC72525i.f292902e), 8, null));
            }
            PaymentDetails paymentDetails = itin.getPaymentDetails();
            String localizedPaidPrice = (paymentDetails == null || (priceByFormOfPayment = paymentDetails.getPriceByFormOfPayment()) == null || (points = priceByFormOfPayment.getPoints()) == null) ? null : points.getLocalizedPaidPrice();
            PaymentDetails paymentDetails2 = itin.getPaymentDetails();
            String localisedTotalPriceForThisBooking = paymentDetails2 != null ? paymentDetails2.getLocalisedTotalPriceForThisBooking() : null;
            if (localizedPaidPrice != null && !StringsKt.m130339n0(localizedPaidPrice)) {
                hotelItinPricingSummaryViewModel.updatePointsAndSubtotal(localizedPaidPrice, localisedTotalPriceForThisBooking);
            }
            if (!hotelItinPricingSummaryViewModel.isMultiRoom(hotelMatchingUniqueIdOrFirstHotelIfPresent)) {
                TotalPriceDetails totalPriceDetails6 = hotelMatchingUniqueIdOrFirstHotelIfPresent.getTotalPriceDetails();
                hotelItinPricingSummaryViewModel.setTaxes(totalPriceDetails6 != null ? totalPriceDetails6.getTaxesAndFeesFormatted() : null, hotelMatchingUniqueIdOrFirstHotelIfPresent.getPaymentModel());
            }
            PaymentModel paymentModel3 = hotelMatchingUniqueIdOrFirstHotelIfPresent.getPaymentModel();
            if (paymentModel3 != null) {
                int i14 = WhenMappings.$EnumSwitchMapping$0[paymentModel3.ordinal()];
                if (i14 == 1) {
                    hotelItinPricingSummaryViewModel.setTotalPrice(TripExtensionsKt.getHotelTotalPaidToExpedia(itin, hotelMatchingUniqueIdOrFirstHotelIfPresent.getTotalPriceDetails()), C9869R.string.itin_hotel_price_summary_total_amount_paid_label);
                    if (hotelItinPricingSummaryViewModel.isUserEligibleForHotelInsurance(itin) && (hotelInsurance = hotelItinPricingSummaryViewModel.setHotelInsurance(itin)) != null) {
                        hotelItinPricingSummaryViewModel.getInsurancePayNowItemSubject().onNext(hotelInsurance);
                    }
                    TotalPriceDetails totalPriceDetails7 = hotelMatchingUniqueIdOrFirstHotelIfPresent.getTotalPriceDetails();
                    List<HotelFeeDetails> hotelFeeDetailsList3 = totalPriceDetails7 != null ? totalPriceDetails7.getHotelFeeDetailsList() : null;
                    List<HotelFeeDetails> list3 = hotelFeeDetailsList3;
                    if (list3 != null && !list3.isEmpty()) {
                        hotelItinPricingSummaryViewModel.setupPayNowFeesIfApplicable(totalPriceDetails7, paymentModel3, hotelFeeDetailsList3);
                    }
                } else {
                    if (i14 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    TotalPriceDetails totalPriceDetails8 = hotelMatchingUniqueIdOrFirstHotelIfPresent.getTotalPriceDetails();
                    String totalFormatted = totalPriceDetails8 != null ? totalPriceDetails8.getTotalFormatted() : null;
                    hotelItinPricingSummaryViewModel.setTotalPrice(totalFormatted, C10001R.string.total);
                    if (hotelItinPricingSummaryViewModel.isUserEligibleForHotelInsurance(itin)) {
                        hotelItinPricingSummaryViewModel.setUpPayLaterInsurance(itin, totalFormatted);
                    }
                    TotalPriceDetails totalPriceDetails9 = hotelMatchingUniqueIdOrFirstHotelIfPresent.getTotalPriceDetails();
                    hotelItinPricingSummaryViewModel.setFees(totalPriceDetails9 != null ? totalPriceDetails9.getHotelFeeDetailsList() : null, paymentModel3);
                }
            }
            hotelItinPricingSummaryViewModel.setEcAgencyDisclaimerIfApplicable(hotelMatchingUniqueIdOrFirstHotelIfPresent.getTotalPriceDetails());
            hotelItinPricingSummaryViewModel.setCurrencyDisclaimer(hotelMatchingUniqueIdOrFirstHotelIfPresent);
        }
        hotelItinPricingSummaryViewModel.getAdditionalPricingInfoSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.hotel.pricingRewards.HotelItinPricingSummaryViewModel$itinObserver$1$5
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                this.this$0.activityLauncher.launchActivity(HotelItinPricingAdditionalInfoActivity.INSTANCE, this.this$0.identifier, AnimationDirection.SLIDE_UP);
                this.this$0.tripsTracking.trackItinPricingAdditionalInfoClick("HOTEL");
            }
        });
    }

    private final void setCurrencyDisclaimer(ItinHotel hotel) {
        String currencyDisclaimer;
        if (!HotelExtensionsKt.isPointOfSaleDifferentFromPointOfSupply(hotel)) {
            Rules rules = hotel.getRules();
            currencyDisclaimer = rules != null ? rules.getCurrencyDisclaimer() : null;
            if (currencyDisclaimer == null || StringsKt.m130339n0(currencyDisclaimer)) {
                return;
            }
            getCurrencyDisclaimerSubject().onNext(currencyDisclaimer);
            return;
        }
        Rules rules2 = hotel.getRules();
        String dualCurrencyText = rules2 != null ? rules2.getDualCurrencyText() : null;
        if (dualCurrencyText != null && !StringsKt.m130339n0(dualCurrencyText)) {
            getCurrencyDisclaimerSubject().onNext(dualCurrencyText);
        }
        TotalPriceDetails totalPriceDetails = hotel.getTotalPriceDetails();
        String totalPOSFormatted = totalPriceDetails != null ? totalPriceDetails.getTotalPOSFormatted() : null;
        TotalPriceDetails totalPriceDetails2 = hotel.getTotalPriceDetails();
        currencyDisclaimer = totalPriceDetails2 != null ? totalPriceDetails2.getTotalPOSCurrencyCode() : null;
        if (currencyDisclaimer == null || StringsKt.m130339n0(currencyDisclaimer) || totalPOSFormatted == null || StringsKt.m130339n0(totalPOSFormatted)) {
            return;
        }
        getTotalPriceInPosCurrencyItemSubject().onNext(new ItinPricingRewardsPriceLineItem(this.strings.fetchWithPhrase(C9869R.string.itin_hotel_price_summary_total_in_pos_label_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("currencycode", currencyDisclaimer))), totalPOSFormatted, C9867R.color.itin_price_summary_label_gray_light, 0.0f, this.fontProvider.getFont(EnumC72525i.f292902e), 8, null));
    }

    private final void setEcAgencyDisclaimerIfApplicable(TotalPriceDetails totalPrice) {
        String ecAgencyDisclaimer;
        if (totalPrice == null || (ecAgencyDisclaimer = totalPrice.getEcAgencyDisclaimer()) == null) {
            return;
        }
        getAgencyDisclaimerSubject().onNext(ecAgencyDisclaimer);
    }

    private final void setFees(List<HotelFeeDetails> details, PaymentModel paymentModel) {
        List<HotelFeeDetails> list = details;
        if (list == null || list.isEmpty()) {
            return;
        }
        List<HotelFeeDetails> list2 = details;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (HotelFeeDetails hotelFeeDetails : list2) {
            arrayList.add(new ItinPricingRewardsPriceLineItem(hotelFeeDetails.getName(), hotelFeeDetails.getFormattedAmount(), C9867R.color.itin_price_summary_label_gray_light, 0.0f, this.fontProvider.getFont(EnumC72525i.f292902e), 8, null));
        }
        if (paymentModel == PaymentModel.HOTEL_COLLECT) {
            getFeeItemsSubject().onNext(arrayList);
        } else {
            getNowFeeItemsSubject().onNext(arrayList);
        }
    }

    private final ItinPricingRewardsPriceLineItem setHotelInsurance(Itin itin) {
        Insurance insurance = this.itinInsuranceUtil.getInsurance(itin, this.identifier.getUniqueId());
        if (insurance != null) {
            String displayName = insurance.getDisplayName();
            TotalTripPrice price = insurance.getPrice();
            String totalFormatted = price != null ? price.getTotalFormatted() : null;
            if (displayName != null && displayName.length() != 0 && totalFormatted != null) {
                String displayName2 = insurance.getDisplayName();
                Intrinsics.m123812g(displayName2);
                if (insurance.getBookingStatus() == BookingStatus.CANCELLED) {
                    StringSource stringSource = this.strings;
                    int i14 = C9869R.string.itin_hotel_insurance_cancelled_label_TEMPLATE;
                    String displayName3 = insurance.getDisplayName();
                    Intrinsics.m123812g(displayName3);
                    displayName2 = stringSource.fetchWithPhrase(i14, C41076s.m123584f(TuplesKt.m122991a("displayname", displayName3)));
                }
                return new ItinPricingRewardsPriceLineItem(displayName2, totalFormatted, C9867R.color.itin_price_summary_label_gray_dark, 0.0f, this.fontProvider.getFont(EnumC72525i.f292902e), 8, null);
            }
        }
        return null;
    }

    private final void setSubtotal(String subtotalPrice) {
        if (subtotalPrice == null || StringsKt.m130339n0(subtotalPrice)) {
            return;
        }
        getPriceBreakdownItemSubject().onNext(new ItinPricingRewardsPriceLineItem(this.strings.fetch(C9867R.string.itin_price_summary_subtotal_label), subtotalPrice, C9867R.color.itin_price_summary_label_gray_light, 0.0f, this.fontProvider.getFont(EnumC72525i.f292902e), 8, null));
    }

    private final void setTaxes(String taxes, PaymentModel paymentModel) {
        if (taxes == null || StringsKt.m130339n0(taxes)) {
            return;
        }
        getTaxesItemSubject().onNext(new ItinPricingRewardsPriceLineItem(getTaxesString(paymentModel), taxes, C9867R.color.itin_price_summary_label_gray_dark, 0.0f, this.fontProvider.getFont(EnumC72525i.f292902e), 8, null));
    }

    private final void setTotalPaidToHotel(String totalDue) {
        if (totalDue != null) {
            getTotalPaidToHotelSubject().onNext(new ItinPricingRewardsPriceLineItem(this.strings.fetch(C9869R.string.itin_hotel_total_due_to_hotel), totalDue, C9867R.color.itin_price_summary_label_gray_dark, 0.0f, this.fontProvider.getFont(EnumC72525i.f292907j), 8, null));
        }
    }

    private final void setTotalPrice(String totalPrice, int totalPriceLabel) {
        if (totalPrice == null || StringsKt.m130339n0(totalPrice)) {
            return;
        }
        getTotalPriceItemSubject().onNext(new ItinPricingRewardsPriceLineItem(this.strings.fetch(totalPriceLabel), totalPrice, C9867R.color.itin_price_summary_label_gray_dark, 16.0f, this.fontProvider.getFont(EnumC72525i.f292907j)));
    }

    private final void setUpPayLaterInsurance(Itin itin, String totalDue) {
        Insurance insurance = this.itinInsuranceUtil.getInsurance(itin, this.identifier.getUniqueId());
        if (insurance != null) {
            TotalTripPrice price = insurance.getPrice();
            String totalFormatted = price != null ? price.getTotalFormatted() : null;
            if (totalFormatted != null) {
                getTotalPaidToBrandSubject().onNext(new ItinPricingRewardsPriceLineItem(this.strings.fetchWithPhrase(C9869R.string.itin_hotel_total_paid_to_brand_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("brand", this.brandNameSource.getBrandName()))), totalFormatted, C9867R.color.itin_price_summary_label_gray_dark, 0.0f, this.fontProvider.getFont(EnumC72525i.f292907j), 8, null));
                ItinPricingRewardsPriceLineItem hotelInsurance = setHotelInsurance(itin);
                if (hotelInsurance != null) {
                    getInsurancePayLaterItemSubject().onNext(hotelInsurance);
                }
                setTotalPaidToHotel(totalDue);
            }
        }
    }

    private final void setupPayNowFeesIfApplicable(TotalPriceDetails details, PaymentModel paymentModel, List<HotelFeeDetails> hotelFeeDetails) {
        String mandatoryHotelFeesFormatted = details.getMandatoryHotelFeesFormatted();
        String totalExpediaCollectAmountFormatted = details.getTotalExpediaCollectAmountFormatted();
        if (mandatoryHotelFeesFormatted == null || mandatoryHotelFeesFormatted.length() == 0 || totalExpediaCollectAmountFormatted == null || totalExpediaCollectAmountFormatted.length() == 0) {
            return;
        }
        getShowFeePayNowContainer().onNext(Unit.f159932a);
        String strFetch = this.strings.fetch(C9869R.string.itin_hotel_total_due_to_hotel);
        int i14 = C9867R.color.itin_price_summary_label_gray_dark;
        FontProvider fontProvider = this.fontProvider;
        EnumC72525i enumC72525i = EnumC72525i.f292907j;
        getNowtotalDueToHotelItemSubject().onNext(new ItinPricingRewardsPriceLineItem(strFetch, mandatoryHotelFeesFormatted, i14, 16.0f, fontProvider.getFont(enumC72525i)));
        getNowTotalPaidToBrandItemItemSubject().onNext(new ItinPricingRewardsPriceLineItem(this.strings.fetchWithPhrase(C9869R.string.itin_hotel_total_paid_to_brand_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("brand", this.brandNameSource.getBrandName()))), "", C9867R.color.itin_price_summary_label_gray_light, 12.0f, this.fontProvider.getFont(EnumC72525i.f292902e)));
        getNowSubTotalItemItemSubject().onNext(new ItinPricingRewardsPriceLineItem(this.strings.fetch(C9867R.string.itin_price_summary_subtotal_label), totalExpediaCollectAmountFormatted, C9867R.color.itin_price_summary_label_gray_dark, 16.0f, this.fontProvider.getFont(enumC72525i)));
        setFees(hotelFeeDetails, paymentModel);
    }

    @Override // com.expedia.bookings.itin.hotel.pricingRewards.IHotelItinPricingSummaryViewModel
    @NotNull
    public C78332b<Unit> getAdditionalPricingInfoSubject() {
        return this.additionalPricingInfoSubject;
    }

    @Override // com.expedia.bookings.itin.hotel.pricingRewards.IHotelItinPricingSummaryViewModel
    @NotNull
    public C78332b<String> getAgencyDisclaimerSubject() {
        return this.agencyDisclaimerSubject;
    }

    @Override // com.expedia.bookings.itin.hotel.pricingRewards.IHotelItinPricingSummaryViewModel
    @NotNull
    public C78332b<ItinPricingRewardsPriceLineItem> getCouponsItemSubject() {
        return this.couponsItemSubject;
    }

    @Override // com.expedia.bookings.itin.hotel.pricingRewards.IHotelItinPricingSummaryViewModel
    @NotNull
    public C78332b<String> getCurrencyDisclaimerSubject() {
        return this.currencyDisclaimerSubject;
    }

    @Override // com.expedia.bookings.itin.hotel.pricingRewards.IHotelItinPricingSummaryViewModel
    @NotNull
    public C78332b<List<ItinPricingRewardsPriceLineItem>> getFeeItemsSubject() {
        return this.feeItemsSubject;
    }

    @Override // com.expedia.bookings.itin.hotel.pricingRewards.IHotelItinPricingSummaryViewModel
    @NotNull
    public C78332b<ItinPricingRewardsPriceLineItem> getInsurancePayLaterItemSubject() {
        return this.insurancePayLaterItemSubject;
    }

    @Override // com.expedia.bookings.itin.hotel.pricingRewards.IHotelItinPricingSummaryViewModel
    @NotNull
    public C78332b<ItinPricingRewardsPriceLineItem> getInsurancePayNowItemSubject() {
        return this.insurancePayNowItemSubject;
    }

    @NotNull
    public final InterfaceC4106k0<Itin> getItinObserver() {
        return this.itinObserver;
    }

    @Override // com.expedia.bookings.itin.hotel.pricingRewards.IHotelItinPricingSummaryViewModel
    @NotNull
    public C78332b<ItinPricingRewardsPriceLineItem> getMultipleGuestItemSubject() {
        return this.multipleGuestItemSubject;
    }

    @Override // com.expedia.bookings.itin.hotel.pricingRewards.IHotelItinPricingSummaryViewModel
    @NotNull
    public C78332b<List<ItinPricingRewardsPriceLineItem>> getNowFeeItemsSubject() {
        return this.nowFeeItemsSubject;
    }

    @Override // com.expedia.bookings.itin.hotel.pricingRewards.IHotelItinPricingSummaryViewModel
    @NotNull
    public C78332b<ItinPricingRewardsPriceLineItem> getNowSubTotalItemItemSubject() {
        return this.nowSubTotalItemItemSubject;
    }

    @Override // com.expedia.bookings.itin.hotel.pricingRewards.IHotelItinPricingSummaryViewModel
    @NotNull
    public C78332b<ItinPricingRewardsPriceLineItem> getNowTotalPaidToBrandItemItemSubject() {
        return this.nowTotalPaidToBrandItemItemSubject;
    }

    @Override // com.expedia.bookings.itin.hotel.pricingRewards.IHotelItinPricingSummaryViewModel
    @NotNull
    public C78332b<ItinPricingRewardsPriceLineItem> getNowtotalDueToHotelItemSubject() {
        return this.nowtotalDueToHotelItemSubject;
    }

    @Override // com.expedia.bookings.itin.hotel.pricingRewards.IHotelItinPricingSummaryViewModel
    @NotNull
    public C78332b<ItinPricingRewardsPriceLineItem> getPointsItemSubject() {
        return this.pointsItemSubject;
    }

    @Override // com.expedia.bookings.itin.hotel.pricingRewards.IHotelItinPricingSummaryViewModel
    @NotNull
    public C78332b<ItinPricingRewardsPriceLineItem> getPriceBreakdownItemSubject() {
        return this.priceBreakdownItemSubject;
    }

    @Override // com.expedia.bookings.itin.hotel.pricingRewards.IHotelItinPricingSummaryViewModel
    @NotNull
    public C78332b<Unit> getPriceBreakdownResetSubject() {
        return this.priceBreakdownResetSubject;
    }

    @Override // com.expedia.bookings.itin.hotel.pricingRewards.IHotelItinPricingSummaryViewModel
    @NotNull
    public C78332b<Unit> getShowFeePayNowContainer() {
        return this.showFeePayNowContainer;
    }

    @Override // com.expedia.bookings.itin.hotel.pricingRewards.IHotelItinPricingSummaryViewModel
    @NotNull
    public C78332b<ItinPricingRewardsPriceLineItem> getSubTotalItemSubject() {
        return this.subTotalItemSubject;
    }

    @Override // com.expedia.bookings.itin.hotel.pricingRewards.IHotelItinPricingSummaryViewModel
    @NotNull
    public C78332b<ItinPricingRewardsPriceLineItem> getTaxesItemSubject() {
        return this.taxesItemSubject;
    }

    @Override // com.expedia.bookings.itin.hotel.pricingRewards.IHotelItinPricingSummaryViewModel
    @NotNull
    public C78332b<ItinPricingRewardsPriceLineItem> getTotalPaidToBrandSubject() {
        return this.totalPaidToBrandSubject;
    }

    @Override // com.expedia.bookings.itin.hotel.pricingRewards.IHotelItinPricingSummaryViewModel
    @NotNull
    public C78332b<ItinPricingRewardsPriceLineItem> getTotalPaidToHotelSubject() {
        return this.totalPaidToHotelSubject;
    }

    @Override // com.expedia.bookings.itin.hotel.pricingRewards.IHotelItinPricingSummaryViewModel
    @NotNull
    public C78332b<ItinPricingRewardsPriceLineItem> getTotalPriceInPosCurrencyItemSubject() {
        return this.totalPriceInPosCurrencyItemSubject;
    }

    @Override // com.expedia.bookings.itin.hotel.pricingRewards.IHotelItinPricingSummaryViewModel
    @NotNull
    public C78332b<ItinPricingRewardsPriceLineItem> getTotalPriceItemSubject() {
        return this.totalPriceItemSubject;
    }

    public final void updatePointsAndSubtotal(@NotNull String points, String subtotal) {
        Intrinsics.checkNotNullParameter(points, "points");
        String strFetch = this.strings.fetch(C9869R.string.itin_hotel_price_summary_points_label);
        String strFetchWithPhrase = this.strings.fetchWithPhrase(C9867R.string.itin_hotel_price_summary_points_value_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("points", points)));
        int i14 = C9867R.color.itin_price_summary_label_green;
        FontProvider fontProvider = this.fontProvider;
        EnumC72525i enumC72525i = EnumC72525i.f292902e;
        getPointsItemSubject().onNext(new ItinPricingRewardsPriceLineItem(strFetch, strFetchWithPhrase, i14, 0.0f, fontProvider.getFont(enumC72525i), 8, null));
        if (subtotal == null || StringsKt.m130339n0(subtotal)) {
            return;
        }
        getSubTotalItemSubject().onNext(new ItinPricingRewardsPriceLineItem(this.strings.fetch(C9867R.string.itin_price_summary_subtotal_label), subtotal, C9867R.color.itin_price_summary_label_gray_light, 0.0f, this.fontProvider.getFont(enumC72525i), 8, null));
    }
}
