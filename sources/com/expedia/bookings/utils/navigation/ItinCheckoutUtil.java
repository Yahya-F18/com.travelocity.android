package com.expedia.bookings.utils.navigation;

import android.content.Context;
import com.expedia.bookings.platformfeatures.utils.ItinConfirmationType;
import com.expedia.bookings.services.AcceptOrderData;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import sy.LodgingPrepareCheckoutAction;

/* compiled from: ItinCheckoutUtil.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001Je\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH&¢\u0006\u0004\b\u0011\u0010\u0012Jc\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00042\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH&¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u00188&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/utils/navigation/ItinCheckoutUtil;", "", "Landroid/content/Context;", "context", "", "tripId", "errorId", "Lcom/expedia/bookings/platformfeatures/utils/ItinConfirmationType;", "itinConfirmationType", "totalPrice", "", "isBookingFlipped", "orderId", "", "Lsy/b8$d;", "checkoutOptions", "", "launchConfirmationWithTripId", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/platformfeatures/utils/ItinConfirmationType;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;)V", "launchConfirmationActivity", "Lcom/expedia/bookings/services/AcceptOrderData;", "acceptOrderData", "acceptBookingOrder", "(Lcom/expedia/bookings/services/AcceptOrderData;)V", "Lkotlin/Function0;", "getFinishCurrentActivityCallback", "()Lkotlin/jvm/functions/Function0;", "setFinishCurrentActivityCallback", "(Lkotlin/jvm/functions/Function0;)V", "finishCurrentActivityCallback", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface ItinCheckoutUtil {

    /* compiled from: ItinCheckoutUtil.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void launchConfirmationActivity$default(ItinCheckoutUtil itinCheckoutUtil, Context context, String str, String str2, ItinConfirmationType itinConfirmationType, String str3, boolean z14, String str4, List list, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchConfirmationActivity");
            }
            if ((i14 & 16) != 0) {
                str3 = null;
            }
            if ((i14 & 32) != 0) {
                z14 = false;
            }
            if ((i14 & 64) != 0) {
                str4 = "";
            }
            if ((i14 & 128) != 0) {
                list = null;
            }
            itinCheckoutUtil.launchConfirmationActivity(context, str, str2, itinConfirmationType, str3, z14, str4, list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void launchConfirmationWithTripId$default(ItinCheckoutUtil itinCheckoutUtil, Context context, String str, String str2, ItinConfirmationType itinConfirmationType, String str3, boolean z14, String str4, List list, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchConfirmationWithTripId");
            }
            if ((i14 & 16) != 0) {
                str3 = null;
            }
            if ((i14 & 32) != 0) {
                z14 = false;
            }
            if ((i14 & 64) != 0) {
                str4 = null;
            }
            if ((i14 & 128) != 0) {
                list = null;
            }
            itinCheckoutUtil.launchConfirmationWithTripId(context, str, str2, itinConfirmationType, str3, z14, str4, list);
        }
    }

    void acceptBookingOrder(@NotNull AcceptOrderData acceptOrderData);

    @NotNull
    Function0<Unit> getFinishCurrentActivityCallback();

    void launchConfirmationActivity(@NotNull Context context, @NotNull String tripId, String errorId, @NotNull ItinConfirmationType itinConfirmationType, String totalPrice, boolean isBookingFlipped, @NotNull String orderId, List<LodgingPrepareCheckoutAction.CheckoutOption> checkoutOptions);

    void launchConfirmationWithTripId(@NotNull Context context, @NotNull String tripId, String errorId, @NotNull ItinConfirmationType itinConfirmationType, String totalPrice, boolean isBookingFlipped, String orderId, List<LodgingPrepareCheckoutAction.CheckoutOption> checkoutOptions);

    void setFinishCurrentActivityCallback(@NotNull Function0<Unit> function0);
}
