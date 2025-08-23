package tk0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import jm1.AbstractC37224f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutScreenAction.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0006\b\t\n\u000b\f\r¨\u0006\u000e"}, m122960d2 = {"Ltk0/s;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", PhoneLaunchActivity.TAG, "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ltk0/s$a;", "Ltk0/s$b;", "Ltk0/s$c;", "Ltk0/s$d;", "Ltk0/s$e;", "Ltk0/s$f;", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tk0.s */
/* loaded from: classes17.dex */
public interface InterfaceC72886s {

    /* compiled from: CheckoutScreenAction.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Ltk0/s$a;", "Ltk0/s;", "", "checkoutSessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "<init>", "(Ljava/lang/String;Lmd0/xx1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/xx1;", "()Lmd0/xx1;", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tk0.s$a, reason: from toString */
    public static final /* data */ class SessionInitiated implements InterfaceC72886s {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String checkoutSessionId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final xx1 lineOfBusiness;

        public SessionInitiated(@NotNull String checkoutSessionId, @NotNull xx1 lineOfBusiness) {
            Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
            Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
            this.checkoutSessionId = checkoutSessionId;
            this.lineOfBusiness = lineOfBusiness;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getCheckoutSessionId() {
            return this.checkoutSessionId;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final xx1 getLineOfBusiness() {
            return this.lineOfBusiness;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SessionInitiated)) {
                return false;
            }
            SessionInitiated sessionInitiated = (SessionInitiated) other;
            return Intrinsics.m123810e(this.checkoutSessionId, sessionInitiated.checkoutSessionId) && this.lineOfBusiness == sessionInitiated.lineOfBusiness;
        }

        public int hashCode() {
            return (this.checkoutSessionId.hashCode() * 31) + this.lineOfBusiness.hashCode();
        }

        @NotNull
        public String toString() {
            return "SessionInitiated(checkoutSessionId=" + this.checkoutSessionId + ", lineOfBusiness=" + this.lineOfBusiness + ")";
        }
    }

    /* compiled from: CheckoutScreenAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Ltk0/s$b;", "Ltk0/s;", "Ljm1/f;", "signal", "<init>", "(Ljm1/f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljm1/f;", "()Ljm1/f;", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tk0.s$b, reason: from toString */
    public static final /* data */ class SignalReceived implements InterfaceC72886s {

        /* renamed from: b */
        public static final int f294184b = AbstractC37224f.f143070c;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC37224f signal;

        public SignalReceived(@NotNull AbstractC37224f signal) {
            Intrinsics.checkNotNullParameter(signal, "signal");
            this.signal = signal;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AbstractC37224f getSignal() {
            return this.signal;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SignalReceived) && Intrinsics.m123810e(this.signal, ((SignalReceived) other).signal);
        }

        public int hashCode() {
            return this.signal.hashCode();
        }

        @NotNull
        public String toString() {
            return "SignalReceived(signal=" + this.signal + ")";
        }
    }

    /* compiled from: CheckoutScreenAction.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ltk0/s$c;", "Ltk0/s;", "", "bookingLoaderState", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tk0.s$c, reason: from toString */
    public static final /* data */ class ToggleBookingLoader implements InterfaceC72886s {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean bookingLoaderState;

        public ToggleBookingLoader(boolean z14) {
            this.bookingLoaderState = z14;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getBookingLoaderState() {
            return this.bookingLoaderState;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ToggleBookingLoader) && this.bookingLoaderState == ((ToggleBookingLoader) other).bookingLoaderState;
        }

        public int hashCode() {
            return Boolean.hashCode(this.bookingLoaderState);
        }

        @NotNull
        public String toString() {
            return "ToggleBookingLoader(bookingLoaderState=" + this.bookingLoaderState + ")";
        }
    }

    /* compiled from: CheckoutScreenAction.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ltk0/s$d;", "Ltk0/s;", "", "loadingSpinnerState", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tk0.s$d, reason: from toString */
    public static final /* data */ class ToggleCenterLoadingSpinner implements InterfaceC72886s {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean loadingSpinnerState;

        public ToggleCenterLoadingSpinner(boolean z14) {
            this.loadingSpinnerState = z14;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getLoadingSpinnerState() {
            return this.loadingSpinnerState;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ToggleCenterLoadingSpinner) && this.loadingSpinnerState == ((ToggleCenterLoadingSpinner) other).loadingSpinnerState;
        }

        public int hashCode() {
            return Boolean.hashCode(this.loadingSpinnerState);
        }

        @NotNull
        public String toString() {
            return "ToggleCenterLoadingSpinner(loadingSpinnerState=" + this.loadingSpinnerState + ")";
        }
    }

    /* compiled from: CheckoutScreenAction.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ltk0/s$e;", "Ltk0/s;", "", "loadingSpinnerState", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tk0.s$e, reason: from toString */
    public static final /* data */ class ToggleLoadingSpinner implements InterfaceC72886s {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean loadingSpinnerState;

        public ToggleLoadingSpinner(boolean z14) {
            this.loadingSpinnerState = z14;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getLoadingSpinnerState() {
            return this.loadingSpinnerState;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ToggleLoadingSpinner) && this.loadingSpinnerState == ((ToggleLoadingSpinner) other).loadingSpinnerState;
        }

        public int hashCode() {
            return Boolean.hashCode(this.loadingSpinnerState);
        }

        @NotNull
        public String toString() {
            return "ToggleLoadingSpinner(loadingSpinnerState=" + this.loadingSpinnerState + ")";
        }
    }

    /* compiled from: CheckoutScreenAction.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ltk0/s$f;", "Ltk0/s;", "", "isUserLoggedIn", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tk0.s$f, reason: from toString */
    public static final /* data */ class UserLoginStateChanged implements InterfaceC72886s {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean isUserLoggedIn;

        public UserLoginStateChanged(boolean z14) {
            this.isUserLoggedIn = z14;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getIsUserLoggedIn() {
            return this.isUserLoggedIn;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UserLoginStateChanged) && this.isUserLoggedIn == ((UserLoginStateChanged) other).isUserLoggedIn;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isUserLoggedIn);
        }

        @NotNull
        public String toString() {
            return "UserLoginStateChanged(isUserLoggedIn=" + this.isUserLoggedIn + ")";
        }
    }
}
