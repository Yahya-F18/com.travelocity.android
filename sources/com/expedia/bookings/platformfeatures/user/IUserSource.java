package com.expedia.bookings.platformfeatures.user;

import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import kotlin.Metadata;

/* compiled from: IUserSource.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u000e\u001a\u00020\u000fH&J\u0012\u0010\u0010\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\tH&J\b\u0010\u0011\u001a\u00020\u0012H&J\b\u0010\u0013\u001a\u00020\u0012H&R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u001a\u0010\b\u001a\u0004\u0018\u00010\tX¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/user/IUserSource;", "", "tuid", "", "getTuid", "()Ljava/lang/Long;", "expUserId", "getExpUserId", RewardsTrackingProviderFactoryKt.USER, "Lcom/expedia/bookings/platformfeatures/user/IUser;", "getUser", "()Lcom/expedia/bookings/platformfeatures/user/IUser;", "setUser", "(Lcom/expedia/bookings/platformfeatures/user/IUser;)V", "loadUser", "", "saveUser", "isUserLoggedInOnDisk", "", "deleteSavedUserInfo", "PlatformFeatures_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface IUserSource {
    boolean deleteSavedUserInfo();

    Long getExpUserId();

    Long getTuid();

    IUser getUser();

    boolean isUserLoggedInOnDisk();

    void loadUser();

    void saveUser(IUser user);

    void setUser(IUser iUser);
}
