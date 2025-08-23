package com.expedia.bookings.platformfeatures.user;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: UserState.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&J\n\u0010\t\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\n\u001a\u00020\u0006H&J\n\u0010\u000b\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\f\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\r\u001a\u0004\u0018\u00010\u0003H&¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/user/UserState;", "", "getExpediaUserId", "", "getTuidString", "isUserAuthenticated", "", "getSignInType", "Lcom/expedia/bookings/platformfeatures/user/SignInType;", "getLoyaltyTierApiValue", "isMidOrTopTier", "getUserEmail", "getHASessionID", "getLoyaltyTierName", "PlatformFeatures_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface UserState {
    String getExpediaUserId();

    String getHASessionID();

    String getLoyaltyTierApiValue();

    String getLoyaltyTierName();

    @NotNull
    SignInType getSignInType();

    String getTuidString();

    String getUserEmail();

    boolean isMidOrTopTier();

    boolean isUserAuthenticated();
}
