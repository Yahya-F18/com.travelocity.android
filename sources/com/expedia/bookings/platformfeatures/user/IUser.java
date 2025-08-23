package com.expedia.bookings.platformfeatures.user;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* compiled from: IUser.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\n\u0010\b\u001a\u0004\u0018\u00010\u0005H&J\n\u0010\t\u001a\u0004\u0018\u00010\nH&J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH&J\n\u0010\u000e\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u000f\u001a\u00020\u0010H&J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0010H&¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/user/IUser;", "", "getPrimaryTraveler", "Lcom/expedia/bookings/platformfeatures/user/Traveler;", "getTuidString", "", "toPersistentStorageJson", "Lorg/json/JSONObject;", "getExpediaUserId", "getLoyaltyMembershipInformation", "Lcom/expedia/bookings/platformfeatures/user/UserLoyaltyMembershipInfo;", "setLoyaltyMembershipInformation", "", "loyaltyInfo", "getSupportPhoneNumberBestForUser", "getOneKeyUserInfo", "", "setOneKeyUserInfo", "isOneKeyUser", "PlatformFeatures_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface IUser {
    String getExpediaUserId();

    UserLoyaltyMembershipInfo getLoyaltyMembershipInformation();

    boolean getOneKeyUserInfo();

    @NotNull
    Traveler getPrimaryTraveler();

    String getSupportPhoneNumberBestForUser();

    @NotNull
    String getTuidString();

    void setLoyaltyMembershipInformation(@NotNull UserLoyaltyMembershipInfo loyaltyInfo);

    void setOneKeyUserInfo(boolean isOneKeyUser);

    JSONObject toPersistentStorageJson();
}
