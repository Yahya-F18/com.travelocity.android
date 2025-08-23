package com.expedia.bookings.platformfeatures.user;

import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: IBaseUserStateManager.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u00012\u00020\u0002J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\fH&J\u0012\u0010\r\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH&J\u0012\u0010\u0010\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH&R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "Lcom/expedia/bookings/platformfeatures/user/UserSignOutManager;", "userSource", "Lcom/expedia/bookings/platformfeatures/user/IUserSource;", "getUserSource", "()Lcom/expedia/bookings/platformfeatures/user/IUserSource;", "isUserLoggedInToAccountManager", "", "onLoginAccountsChanged", "", "getCurrentUserLoyaltyTier", "Lcom/expedia/bookings/platformfeatures/user/LoyaltyMembershipTier;", "addUserToAccountManager", RewardsTrackingProviderFactoryKt.USER, "Lcom/expedia/bookings/platformfeatures/user/IUser;", "removeUserFromAccountManager", "PlatformFeatures_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface IBaseUserStateManager extends UserState, UserSignOutManager {
    void addUserToAccountManager(IUser user);

    @NotNull
    LoyaltyMembershipTier getCurrentUserLoyaltyTier();

    @NotNull
    IUserSource getUserSource();

    boolean isUserLoggedInToAccountManager();

    void onLoginAccountsChanged();

    void removeUserFromAccountManager(IUser user);
}
