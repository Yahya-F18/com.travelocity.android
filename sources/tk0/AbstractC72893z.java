package tk0;

import com.expedia.bookings.androidcommon.checkout.CheckoutFlow;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: ErrorReason.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001B#\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\t\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\f\u0082\u0001\u0007\u0011\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, m122960d2 = {"Ltk0/z;", "", "", "reason", "Lcom/expedia/bookings/androidcommon/checkout/CheckoutFlow;", CancelUrlParams.flow, "errorModule", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/androidcommon/checkout/CheckoutFlow;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Lcom/expedia/bookings/androidcommon/checkout/CheckoutFlow;", "()Lcom/expedia/bookings/androidcommon/checkout/CheckoutFlow;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getErrorModule", "Ltk0/a;", "Ltk0/a0;", "Ltk0/c0;", "Ltk0/d0;", "Ltk0/e0;", "Ltk0/g0;", "Ltk0/i0;", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tk0.z */
/* loaded from: classes17.dex */
public abstract class AbstractC72893z {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String reason;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CheckoutFlow flow;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String errorModule;

    public /* synthetic */ AbstractC72893z(String str, CheckoutFlow checkoutFlow, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, checkoutFlow, str2);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final CheckoutFlow getFlow() {
        return this.flow;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    public AbstractC72893z(String str, CheckoutFlow checkoutFlow, String str2) {
        this.reason = str;
        this.flow = checkoutFlow;
        this.errorModule = str2;
    }

    public /* synthetic */ AbstractC72893z(String str, CheckoutFlow checkoutFlow, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, checkoutFlow, (i14 & 4) != 0 ? "" : str2, null);
    }
}
