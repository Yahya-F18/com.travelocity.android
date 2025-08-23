package com.expedia.bookings.account;

import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import kotlin.Metadata;

/* compiled from: UserLoginStateChangeNotifier.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/account/UserLoginStateChangeNotifier;", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "notifyStateChange", "", "isLoggedIn", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface UserLoginStateChangeNotifier extends UserLoginStateChangeListener {
    void notifyStateChange(boolean isLoggedIn);
}
