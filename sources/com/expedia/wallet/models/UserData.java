package com.expedia.wallet.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UserData.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/wallet/models/UserData;", "", "cardholderFirstName", "", "cardholderLastName", "localeLanguage", "localeCountry", "cardNickName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCardholderFirstName", "()Ljava/lang/String;", "getCardholderLastName", "getLocaleLanguage", "getLocaleCountry", "getCardNickName", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "wallet_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class UserData {

    @NotNull
    private final String cardNickName;

    @NotNull
    private final String cardholderFirstName;

    @NotNull
    private final String cardholderLastName;

    @NotNull
    private final String localeCountry;

    @NotNull
    private final String localeLanguage;

    public UserData(@NotNull String cardholderFirstName, @NotNull String cardholderLastName, @NotNull String localeLanguage, @NotNull String localeCountry, @NotNull String cardNickName) {
        Intrinsics.checkNotNullParameter(cardholderFirstName, "cardholderFirstName");
        Intrinsics.checkNotNullParameter(cardholderLastName, "cardholderLastName");
        Intrinsics.checkNotNullParameter(localeLanguage, "localeLanguage");
        Intrinsics.checkNotNullParameter(localeCountry, "localeCountry");
        Intrinsics.checkNotNullParameter(cardNickName, "cardNickName");
        this.cardholderFirstName = cardholderFirstName;
        this.cardholderLastName = cardholderLastName;
        this.localeLanguage = localeLanguage;
        this.localeCountry = localeCountry;
        this.cardNickName = cardNickName;
    }

    public static /* synthetic */ UserData copy$default(UserData userData, String str, String str2, String str3, String str4, String str5, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = userData.cardholderFirstName;
        }
        if ((i14 & 2) != 0) {
            str2 = userData.cardholderLastName;
        }
        if ((i14 & 4) != 0) {
            str3 = userData.localeLanguage;
        }
        if ((i14 & 8) != 0) {
            str4 = userData.localeCountry;
        }
        if ((i14 & 16) != 0) {
            str5 = userData.cardNickName;
        }
        String str6 = str5;
        String str7 = str3;
        return userData.copy(str, str2, str7, str4, str6);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getCardholderFirstName() {
        return this.cardholderFirstName;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getCardholderLastName() {
        return this.cardholderLastName;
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
    public final UserData copy(@NotNull String cardholderFirstName, @NotNull String cardholderLastName, @NotNull String localeLanguage, @NotNull String localeCountry, @NotNull String cardNickName) {
        Intrinsics.checkNotNullParameter(cardholderFirstName, "cardholderFirstName");
        Intrinsics.checkNotNullParameter(cardholderLastName, "cardholderLastName");
        Intrinsics.checkNotNullParameter(localeLanguage, "localeLanguage");
        Intrinsics.checkNotNullParameter(localeCountry, "localeCountry");
        Intrinsics.checkNotNullParameter(cardNickName, "cardNickName");
        return new UserData(cardholderFirstName, cardholderLastName, localeLanguage, localeCountry, cardNickName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserData)) {
            return false;
        }
        UserData userData = (UserData) other;
        return Intrinsics.m123810e(this.cardholderFirstName, userData.cardholderFirstName) && Intrinsics.m123810e(this.cardholderLastName, userData.cardholderLastName) && Intrinsics.m123810e(this.localeLanguage, userData.localeLanguage) && Intrinsics.m123810e(this.localeCountry, userData.localeCountry) && Intrinsics.m123810e(this.cardNickName, userData.cardNickName);
    }

    @NotNull
    public final String getCardNickName() {
        return this.cardNickName;
    }

    @NotNull
    public final String getCardholderFirstName() {
        return this.cardholderFirstName;
    }

    @NotNull
    public final String getCardholderLastName() {
        return this.cardholderLastName;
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
        return (((((((this.cardholderFirstName.hashCode() * 31) + this.cardholderLastName.hashCode()) * 31) + this.localeLanguage.hashCode()) * 31) + this.localeCountry.hashCode()) * 31) + this.cardNickName.hashCode();
    }

    @NotNull
    public String toString() {
        return "UserData(cardholderFirstName=" + this.cardholderFirstName + ", cardholderLastName=" + this.cardholderLastName + ", localeLanguage=" + this.localeLanguage + ", localeCountry=" + this.localeCountry + ", cardNickName=" + this.cardNickName + ")";
    }
}
