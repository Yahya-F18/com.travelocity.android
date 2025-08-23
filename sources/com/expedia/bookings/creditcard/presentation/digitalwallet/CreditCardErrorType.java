package com.expedia.bookings.creditcard.presentation.digitalwallet;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardErrorType.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/presentation/digitalwallet/CreditCardErrorType;", "", "WalletNotInitialized", "CardExistsInWallet", "JsonFormattingError", "JsonDecodingError", "ProvisionDataError", "Lcom/expedia/bookings/creditcard/presentation/digitalwallet/CreditCardErrorType$CardExistsInWallet;", "Lcom/expedia/bookings/creditcard/presentation/digitalwallet/CreditCardErrorType$JsonDecodingError;", "Lcom/expedia/bookings/creditcard/presentation/digitalwallet/CreditCardErrorType$JsonFormattingError;", "Lcom/expedia/bookings/creditcard/presentation/digitalwallet/CreditCardErrorType$ProvisionDataError;", "Lcom/expedia/bookings/creditcard/presentation/digitalwallet/CreditCardErrorType$WalletNotInitialized;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface CreditCardErrorType {

    /* compiled from: CreditCardErrorType.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/presentation/digitalwallet/CreditCardErrorType$CardExistsInWallet;", "Lcom/expedia/bookings/creditcard/presentation/digitalwallet/CreditCardErrorType;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class CardExistsInWallet implements CreditCardErrorType {
        public static final int $stable = 0;

        @NotNull
        public static final CardExistsInWallet INSTANCE = new CardExistsInWallet();

        private CardExistsInWallet() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof CardExistsInWallet);
        }

        public int hashCode() {
            return 2015920408;
        }

        @NotNull
        public String toString() {
            return "CardExistsInWallet";
        }
    }

    /* compiled from: CreditCardErrorType.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/presentation/digitalwallet/CreditCardErrorType$JsonDecodingError;", "Lcom/expedia/bookings/creditcard/presentation/digitalwallet/CreditCardErrorType;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class JsonDecodingError implements CreditCardErrorType {
        public static final int $stable = 0;

        @NotNull
        public static final JsonDecodingError INSTANCE = new JsonDecodingError();

        private JsonDecodingError() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof JsonDecodingError);
        }

        public int hashCode() {
            return -1706490905;
        }

        @NotNull
        public String toString() {
            return "JsonDecodingError";
        }
    }

    /* compiled from: CreditCardErrorType.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/presentation/digitalwallet/CreditCardErrorType$JsonFormattingError;", "Lcom/expedia/bookings/creditcard/presentation/digitalwallet/CreditCardErrorType;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class JsonFormattingError implements CreditCardErrorType {
        public static final int $stable = 0;

        @NotNull
        public static final JsonFormattingError INSTANCE = new JsonFormattingError();

        private JsonFormattingError() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof JsonFormattingError);
        }

        public int hashCode() {
            return 171614573;
        }

        @NotNull
        public String toString() {
            return "JsonFormattingError";
        }
    }

    /* compiled from: CreditCardErrorType.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/presentation/digitalwallet/CreditCardErrorType$WalletNotInitialized;", "Lcom/expedia/bookings/creditcard/presentation/digitalwallet/CreditCardErrorType;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class WalletNotInitialized implements CreditCardErrorType {
        public static final int $stable = 0;

        @NotNull
        public static final WalletNotInitialized INSTANCE = new WalletNotInitialized();

        private WalletNotInitialized() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof WalletNotInitialized);
        }

        public int hashCode() {
            return -1515904312;
        }

        @NotNull
        public String toString() {
            return "WalletNotInitialized";
        }
    }

    /* compiled from: CreditCardErrorType.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/presentation/digitalwallet/CreditCardErrorType$ProvisionDataError;", "Lcom/expedia/bookings/creditcard/presentation/digitalwallet/CreditCardErrorType;", GrowthMobileProviderImpl.MESSAGE, "", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/String;Ljava/lang/Exception;)V", "getMessage", "()Ljava/lang/String;", "getException", "()Ljava/lang/Exception;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ProvisionDataError implements CreditCardErrorType {
        public static final int $stable = 0;
        private final Exception exception;

        @NotNull
        private final String message;

        public ProvisionDataError(@NotNull String message, Exception exc) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
            this.exception = exc;
        }

        public static /* synthetic */ ProvisionDataError copy$default(ProvisionDataError provisionDataError, String str, Exception exc, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = provisionDataError.message;
            }
            if ((i14 & 2) != 0) {
                exc = provisionDataError.exception;
            }
            return provisionDataError.copy(str, exc);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* renamed from: component2, reason: from getter */
        public final Exception getException() {
            return this.exception;
        }

        @NotNull
        public final ProvisionDataError copy(@NotNull String message, Exception exception) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new ProvisionDataError(message, exception);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProvisionDataError)) {
                return false;
            }
            ProvisionDataError provisionDataError = (ProvisionDataError) other;
            return Intrinsics.m123810e(this.message, provisionDataError.message) && Intrinsics.m123810e(this.exception, provisionDataError.exception);
        }

        public final Exception getException() {
            return this.exception;
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            int iHashCode = this.message.hashCode() * 31;
            Exception exc = this.exception;
            return iHashCode + (exc == null ? 0 : exc.hashCode());
        }

        @NotNull
        public String toString() {
            return "ProvisionDataError(message=" + this.message + ", exception=" + this.exception + ")";
        }

        public /* synthetic */ ProvisionDataError(String str, Exception exc, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i14 & 2) != 0 ? null : exc);
        }
    }
}
