package com.expedia.account.user;

import android.app.Activity;
import android.os.Bundle;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: IUserStateManager.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/account/user/IUserStateManager;", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "signIn", "", "activity", "Landroid/app/Activity;", UrlParamsAndKeys.optionsParam, "Landroid/os/Bundle;", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface IUserStateManager extends IBaseUserStateManager {
    void signIn(@NotNull Activity activity, Bundle options);
}
