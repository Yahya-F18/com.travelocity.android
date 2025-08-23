package com.expedia.creditcard.wallet.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardHolder.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/creditcard/wallet/data/model/CreditCardHolder;", "", "firstName", "", "lastName", "localeLanguage", "localeCountry", "cardNickName", "last4CardNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFirstName", "()Ljava/lang/String;", "getLastName", "getLocaleLanguage", "getLocaleCountry", "getCardNickName", "getLast4CardNumber", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "credit-card_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class CreditCardHolder {
    public static final int $stable = 0;

    @NotNull
    private final String cardNickName;

    @NotNull
    private final String firstName;

    @NotNull
    private final String last4CardNumber;

    @NotNull
    private final String lastName;

    @NotNull
    private final String localeCountry;

    @NotNull
    private final String localeLanguage;

    public CreditCardHolder(@NotNull String firstName, @NotNull String lastName, @NotNull String localeLanguage, @NotNull String localeCountry, @NotNull String cardNickName, @NotNull String last4CardNumber) {
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        Intrinsics.checkNotNullParameter(localeLanguage, "localeLanguage");
        Intrinsics.checkNotNullParameter(localeCountry, "localeCountry");
        Intrinsics.checkNotNullParameter(cardNickName, "cardNickName");
        Intrinsics.checkNotNullParameter(last4CardNumber, "last4CardNumber");
        this.firstName = firstName;
        this.lastName = lastName;
        this.localeLanguage = localeLanguage;
        this.localeCountry = localeCountry;
        this.cardNickName = cardNickName;
        this.last4CardNumber = last4CardNumber;
    }

    public static /* synthetic */ CreditCardHolder copy$default(CreditCardHolder creditCardHolder, String str, String str2, String str3, String str4, String str5, String str6, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = creditCardHolder.firstName;
        }
        if ((i14 & 2) != 0) {
            str2 = creditCardHolder.lastName;
        }
        if ((i14 & 4) != 0) {
            str3 = creditCardHolder.localeLanguage;
        }
        if ((i14 & 8) != 0) {
            str4 = creditCardHolder.localeCountry;
        }
        if ((i14 & 16) != 0) {
            str5 = creditCardHolder.cardNickName;
        }
        if ((i14 & 32) != 0) {
            str6 = creditCardHolder.last4CardNumber;
        }
        String str7 = str5;
        String str8 = str6;
        return creditCardHolder.copy(str, str2, str3, str4, str7, str8);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getLocaleLanguage() {
        return this.localeLanguage;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getLocaleCountry() {
        return this.localeCountry;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getCardNickName() {
        return this.cardNickName;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getLast4CardNumber() {
        return this.last4CardNumber;
    }

    @NotNull
    public final CreditCardHolder copy(@NotNull String firstName, @NotNull String lastName, @NotNull String localeLanguage, @NotNull String localeCountry, @NotNull String cardNickName, @NotNull String last4CardNumber) {
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        Intrinsics.checkNotNullParameter(localeLanguage, "localeLanguage");
        Intrinsics.checkNotNullParameter(localeCountry, "localeCountry");
        Intrinsics.checkNotNullParameter(cardNickName, "cardNickName");
        Intrinsics.checkNotNullParameter(last4CardNumber, "last4CardNumber");
        return new CreditCardHolder(firstName, lastName, localeLanguage, localeCountry, cardNickName, last4CardNumber);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreditCardHolder)) {
            return false;
        }
        CreditCardHolder creditCardHolder = (CreditCardHolder) other;
        return Intrinsics.m123810e(this.firstName, creditCardHolder.firstName) && Intrinsics.m123810e(this.lastName, creditCardHolder.lastName) && Intrinsics.m123810e(this.localeLanguage, creditCardHolder.localeLanguage) && Intrinsics.m123810e(this.localeCountry, creditCardHolder.localeCountry) && Intrinsics.m123810e(this.cardNickName, creditCardHolder.cardNickName) && Intrinsics.m123810e(this.last4CardNumber, creditCardHolder.last4CardNumber);
    }

    @NotNull
    public final String getCardNickName() {
        return this.cardNickName;
    }

    @NotNull
    public final String getFirstName() {
        return this.firstName;
    }

    @NotNull
    public final String getLast4CardNumber() {
        return this.last4CardNumber;
    }

    @NotNull
    public final String getLastName() {
        return this.lastName;
    }

    @NotNull
    public final String getLocaleCountry() {
        return this.localeCountry;
    }

    @NotNull
    public final String getLocaleLanguage() {
        return this.localeLanguage;
    }

    public int hashCode() {
        return (((((((((this.firstName.hashCode() * 31) + this.lastName.hashCode()) * 31) + this.localeLanguage.hashCode()) * 31) + this.localeCountry.hashCode()) * 31) + this.cardNickName.hashCode()) * 31) + this.last4CardNumber.hashCode();
    }

    @NotNull
    public String toString() {
        return "CreditCardHolder(firstName=" + this.firstName + ", lastName=" + this.lastName + ", localeLanguage=" + this.localeLanguage + ", localeCountry=" + this.localeCountry + ", cardNickName=" + this.cardNickName + ", last4CardNumber=" + this.last4CardNumber + ")";
    }
}
