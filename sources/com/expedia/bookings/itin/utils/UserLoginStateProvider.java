package com.expedia.bookings.itin.utils;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.platformfeatures.user.IUser;
import com.expedia.bookings.platformfeatures.user.Traveler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UserLoginStateProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/UserLoginStateProvider;", "Lcom/expedia/bookings/itin/utils/IUserLoginStateProvider;", "userStateManager", "Lcom/expedia/account/user/IUserStateManager;", "<init>", "(Lcom/expedia/account/user/IUserStateManager;)V", "isUserAuthenticated", "", "getUsersFirstName", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class UserLoginStateProvider implements IUserLoginStateProvider {
    public static final int $stable = 8;

    @NotNull
    private final IUserStateManager userStateManager;

    public UserLoginStateProvider(@NotNull IUserStateManager userStateManager) {
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        this.userStateManager = userStateManager;
    }

    @Override // com.expedia.bookings.itin.utils.IUserLoginStateProvider
    public String getUsersFirstName() {
        Traveler primaryTraveler;
        IUser user = this.userStateManager.getUserSource().getUser();
        if (user == null || (primaryTraveler = user.getPrimaryTraveler()) == null) {
            return null;
        }
        return primaryTraveler.getFirstName();
    }

    @Override // com.expedia.bookings.itin.utils.IUserLoginStateProvider
    public boolean isUserAuthenticated() {
        return this.userStateManager.isUserAuthenticated();
    }
}
