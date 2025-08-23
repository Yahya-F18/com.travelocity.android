package com.expedia.bookings.itin.confirmation.utils;

import android.content.Context;
import androidx.core.app.C3733c;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifierGsonParserInterface;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifierImpl;
import com.expedia.bookings.platformfeatures.utils.ItinConfirmationType;
import com.expedia.bookings.services.AcceptOrderData;
import com.expedia.bookings.services.AcceptOrderService;
import com.expedia.bookings.services.TripFolderService;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.navigation.ItinCheckoutUtil;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import sy.LodgingPrepareCheckoutAction;

/* compiled from: ItinCheckoutUtilImpl.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ=\u0010\u0015\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0014\u0010\u0014\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J]\u0010!\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\f2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001eH\u0016¢\u0006\u0004\b!\u0010\"J[\u0010#\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\f2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001eH\u0016¢\u0006\u0004\b#\u0010\"J\u0017\u0010&\u001a\u00020\u00132\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010)R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010*R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010+R(\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00130,8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u00063"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/utils/ItinCheckoutUtilImpl;", "Lcom/expedia/bookings/utils/navigation/ItinCheckoutUtil;", "Lcom/expedia/bookings/services/TripFolderService;", "tripFolderService", "Lcom/expedia/bookings/services/AcceptOrderService;", "acceptOrderService", "Lcom/expedia/bookings/itin/confirmation/utils/ItinFolderDetailsResponseStorageUtil;", "folderDetailsUtil", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifierGsonParserInterface;", "itinIdentifierGsonParser", "<init>", "(Lcom/expedia/bookings/services/TripFolderService;Lcom/expedia/bookings/services/AcceptOrderService;Lcom/expedia/bookings/itin/confirmation/utils/ItinFolderDetailsResponseStorageUtil;Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifierGsonParserInterface;)V", "", "tripId", "pageId", "Lcom/expedia/bookings/platformfeatures/utils/ItinConfirmationType;", "itinConfirmationType", "Lkotlin/Function1;", "Lcom/expedia/bookings/itin/confirmation/utils/BookingConsent;", "", "completion", "makeTripFolderDetailsCall", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/platformfeatures/utils/ItinConfirmationType;Lkotlin/jvm/functions/Function1;)V", "Landroid/content/Context;", "context", "errorId", "totalPrice", "", "isBookingFlipped", "orderId", "", "Lsy/b8$d;", "checkoutOptions", "launchConfirmationWithTripId", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/platformfeatures/utils/ItinConfirmationType;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;)V", "launchConfirmationActivity", "Lcom/expedia/bookings/services/AcceptOrderData;", "acceptOrderData", "acceptBookingOrder", "(Lcom/expedia/bookings/services/AcceptOrderData;)V", "Lcom/expedia/bookings/services/TripFolderService;", "Lcom/expedia/bookings/services/AcceptOrderService;", "Lcom/expedia/bookings/itin/confirmation/utils/ItinFolderDetailsResponseStorageUtil;", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifierGsonParserInterface;", "Lkotlin/Function0;", "finishCurrentActivityCallback", "Lkotlin/jvm/functions/Function0;", "getFinishCurrentActivityCallback", "()Lkotlin/jvm/functions/Function0;", "setFinishCurrentActivityCallback", "(Lkotlin/jvm/functions/Function0;)V", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinCheckoutUtilImpl implements ItinCheckoutUtil {
    public static final int $stable = 8;

    @NotNull
    private final AcceptOrderService acceptOrderService;

    @NotNull
    private Function0<Unit> finishCurrentActivityCallback;

    @NotNull
    private final ItinFolderDetailsResponseStorageUtil folderDetailsUtil;

    @NotNull
    private final ItinIdentifierGsonParserInterface itinIdentifierGsonParser;

    @NotNull
    private final TripFolderService tripFolderService;

    /* compiled from: ItinCheckoutUtilImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ItinConfirmationType.values().length];
            try {
                iArr[ItinConfirmationType.HOTEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ItinConfirmationType.FLIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ItinConfirmationType.CAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ItinConfirmationType.f48941LX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ItinConfirmationType.BUNDLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ItinCheckoutUtilImpl(@NotNull TripFolderService tripFolderService, @NotNull AcceptOrderService acceptOrderService, @NotNull ItinFolderDetailsResponseStorageUtil folderDetailsUtil, @NotNull ItinIdentifierGsonParserInterface itinIdentifierGsonParser) {
        Intrinsics.checkNotNullParameter(tripFolderService, "tripFolderService");
        Intrinsics.checkNotNullParameter(acceptOrderService, "acceptOrderService");
        Intrinsics.checkNotNullParameter(folderDetailsUtil, "folderDetailsUtil");
        Intrinsics.checkNotNullParameter(itinIdentifierGsonParser, "itinIdentifierGsonParser");
        this.tripFolderService = tripFolderService;
        this.acceptOrderService = acceptOrderService;
        this.folderDetailsUtil = folderDetailsUtil;
        this.itinIdentifierGsonParser = itinIdentifierGsonParser;
        this.finishCurrentActivityCallback = new Function0() { // from class: com.expedia.bookings.itin.confirmation.utils.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.f159932a;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit launchConfirmationWithTripId$lambda$1(ItinCheckoutUtilImpl itinCheckoutUtilImpl, Context context, String str, String str2, ItinConfirmationType itinConfirmationType, List list, BookingConsent bookingConsent) {
        String orderId;
        String totalPrice = bookingConsent != null ? bookingConsent.getTotalPrice() : null;
        boolean zIsBookingFlipped = bookingConsent != null ? bookingConsent.isBookingFlipped() : false;
        if (bookingConsent == null || (orderId = bookingConsent.getOrderId()) == null) {
            orderId = "";
        }
        itinCheckoutUtilImpl.launchConfirmationActivity(context, str, str2, itinConfirmationType, totalPrice, zIsBookingFlipped, orderId, list);
        return Unit.f159932a;
    }

    private final void makeTripFolderDetailsCall(String tripId, String pageId, ItinConfirmationType itinConfirmationType, Function1<? super BookingConsent, Unit> completion) {
        this.tripFolderService.getTripFolderDetailsWithTripId(tripId, pageId, true).subscribe(this.folderDetailsUtil.getTripFolderDetailsJsonObjectObserver(tripId, itinConfirmationType, completion));
    }

    @Override // com.expedia.bookings.utils.navigation.ItinCheckoutUtil
    public void acceptBookingOrder(@NotNull AcceptOrderData acceptOrderData) {
        Intrinsics.checkNotNullParameter(acceptOrderData, "acceptOrderData");
        this.acceptOrderService.acceptBookingOrder(acceptOrderData).subscribe(new AbstractC35179c<Response<ResponseBody>>() { // from class: com.expedia.bookings.itin.confirmation.utils.ItinCheckoutUtilImpl$acceptBookingOrder$acceptOrderObserver$1
            @Override // ws3.InterfaceC80856x
            public void onComplete() {
                dispose();
            }

            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
                Log.m40551d("javaClassAccept API Failed");
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(Response<ResponseBody> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                if (response.isSuccessful()) {
                    Log.m40551d("javaClassAccept API Success");
                } else {
                    Log.m40551d("javaClassAccept API Failed");
                }
            }
        });
    }

    @Override // com.expedia.bookings.utils.navigation.ItinCheckoutUtil
    @NotNull
    public Function0<Unit> getFinishCurrentActivityCallback() {
        return this.finishCurrentActivityCallback;
    }

    @Override // com.expedia.bookings.utils.navigation.ItinCheckoutUtil
    public void launchConfirmationActivity(@NotNull Context context, @NotNull String tripId, String errorId, @NotNull ItinConfirmationType itinConfirmationType, String totalPrice, boolean isBookingFlipped, @NotNull String orderId, List<LodgingPrepareCheckoutAction.CheckoutOption> checkoutOptions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(itinConfirmationType, "itinConfirmationType");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        ItinIdentifierImpl itinIdentifierImpl = new ItinIdentifierImpl(tripId, null, null);
        context.startActivity(ItinConfirmationActivity.INSTANCE.createIntent(context, itinIdentifierImpl, itinConfirmationType, this.itinIdentifierGsonParser, errorId, totalPrice, isBookingFlipped, orderId, tripId, ItinCheckoutUtilImplKt.toCheckoutUpsellData(checkoutOptions)), C3733c.m16230a(context, C10001R.anim.slide_up_partially, C10001R.anim.slide_down_partially).mo16232c());
        getFinishCurrentActivityCallback().invoke();
    }

    @Override // com.expedia.bookings.utils.navigation.ItinCheckoutUtil
    public void launchConfirmationWithTripId(@NotNull final Context context, @NotNull final String tripId, final String errorId, @NotNull final ItinConfirmationType itinConfirmationType, String totalPrice, boolean isBookingFlipped, String orderId, final List<LodgingPrepareCheckoutAction.CheckoutOption> checkoutOptions) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(itinConfirmationType, "itinConfirmationType");
        int i14 = WhenMappings.$EnumSwitchMapping$0[itinConfirmationType.ordinal()];
        if (i14 == 1) {
            str = Constants.HOTELS_CONFIRMATION_HEADER_PAGE_ID;
        } else if (i14 == 2) {
            str = Constants.FLIGHTS_CONFIRMATION_HEADER_PAGE_ID;
        } else if (i14 == 3) {
            str = Constants.CAR_CONFIRMATION_HEADER_PAGE_ID;
        } else if (i14 == 4) {
            str = Constants.LX_CONFIRMATION_HEADER_PAGE_ID;
        } else {
            if (i14 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str = Constants.PACKAGE_CONFIRMATION_HEADER_PAGE_ID;
        }
        makeTripFolderDetailsCall(tripId, str, itinConfirmationType, new Function1() { // from class: com.expedia.bookings.itin.confirmation.utils.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ItinCheckoutUtilImpl.launchConfirmationWithTripId$lambda$1(this.f48552d, context, tripId, errorId, itinConfirmationType, checkoutOptions, (BookingConsent) obj);
            }
        });
    }

    @Override // com.expedia.bookings.utils.navigation.ItinCheckoutUtil
    public void setFinishCurrentActivityCallback(@NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.finishCurrentActivityCallback = function0;
    }
}
