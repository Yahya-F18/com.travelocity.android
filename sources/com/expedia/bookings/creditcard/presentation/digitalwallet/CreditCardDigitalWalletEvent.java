package com.expedia.bookings.creditcard.presentation.digitalwallet;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardDigitalWalletEvent.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/presentation/digitalwallet/CreditCardDigitalWalletEvent;", "", "ProvisionDataSuccess", "ProvisionDataError", "FetchCreditCardData", "AddToGoogleWallet", "Lcom/expedia/bookings/creditcard/presentation/digitalwallet/CreditCardDigitalWalletEvent$AddToGoogleWallet;", "Lcom/expedia/bookings/creditcard/presentation/digitalwallet/CreditCardDigitalWalletEvent$FetchCreditCardData;", "Lcom/expedia/bookings/creditcard/presentation/digitalwallet/CreditCardDigitalWalletEvent$ProvisionDataError;", "Lcom/expedia/bookings/creditcard/presentation/digitalwallet/CreditCardDigitalWalletEvent$ProvisionDataSuccess;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface CreditCardDigitalWalletEvent {

    /* compiled from: CreditCardDigitalWalletEvent.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/presentation/digitalwallet/CreditCardDigitalWalletEvent$AddToGoogleWallet;", "Lcom/expedia/bookings/creditcard/presentation/digitalwallet/CreditCardDigitalWalletEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class AddToGoogleWallet implements CreditCardDigitalWalletEvent {
        public static final int $stable = 0;

        @NotNull
        public static final AddToGoogleWallet INSTANCE = new AddToGoogleWallet();

        private AddToGoogleWallet() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof AddToGoogleWallet);
        }

        public int hashCode() {
            return 1415801995;
        }

        @NotNull
        public String toString() {
            return "AddToGoogleWallet";
        }
    }

    /* compiled from: CreditCardDigitalWalletEvent.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/presentation/digitalwallet/CreditCardDigitalWalletEvent$FetchCreditCardData;", "Lcom/expedia/bookings/creditcard/presentation/digitalwallet/CreditCardDigitalWalletEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class FetchCreditCardData implements CreditCardDigitalWalletEvent {
        public static final int $stable = 0;

        @NotNull
        public static final FetchCreditCardData INSTANCE = new FetchCreditCardData();

        private FetchCreditCardData() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof FetchCreditCardData);
        }

        public int hashCode() {
            return 1460232938;
        }

        @NotNull
        public String toString() {
            return "FetchCreditCardData";
        }
    }

    /* compiled from: CreditCardDigitalWalletEvent.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/presentation/digitalwallet/CreditCardDigitalWalletEvent$ProvisionDataError;", "Lcom/expedia/bookings/creditcard/presentation/digitalwallet/CreditCardDigitalWalletEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ProvisionDataError implements CreditCardDigitalWalletEvent {
        public static final int $stable = 0;

        @NotNull
        public static final ProvisionDataError INSTANCE = new ProvisionDataError();

        private ProvisionDataError() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ProvisionDataError);
        }

        public int hashCode() {
            return 724552428;
        }

        @NotNull
        public String toString() {
            return "ProvisionDataError";
        }
    }

    /* compiled from: CreditCardDigitalWalletEvent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/presentation/digitalwallet/CreditCardDigitalWalletEvent$ProvisionDataSuccess;", "Lcom/expedia/bookings/creditcard/presentation/digitalwallet/CreditCardDigitalWalletEvent;", "data", "", "<init>", "(Ljava/lang/String;)V", "getData", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ProvisionDataSuccess implements CreditCardDigitalWalletEvent {
        public static final int $stable = 0;

        @NotNull
        private final String data;

        public ProvisionDataSuccess(@NotNull String data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        public static /* synthetic */ ProvisionDataSuccess copy$default(ProvisionDataSuccess provisionDataSuccess, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = provisionDataSuccess.data;
            }
            return provisionDataSuccess.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getData() {
            return this.data;
        }

        @NotNull
        public final ProvisionDataSuccess copy(@NotNull String data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new ProvisionDataSuccess(data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ProvisionDataSuccess) && Intrinsics.m123810e(this.data, ((ProvisionDataSuccess) other).data);
        }

        @NotNull
        public final String getData() {
            return this.data;
        }

        public int hashCode() {
            return this.data.hashCode();
        }

        @NotNull
        public String toString() {
            return "ProvisionDataSuccess(data=" + this.data + ")";
        }
    }
}
