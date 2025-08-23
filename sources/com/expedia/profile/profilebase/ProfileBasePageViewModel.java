package com.expedia.profile.profilebase;

import androidx.view.AbstractC4086d1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileBasePageViewModel.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u0003J\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\u0003R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00118F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/profile/profilebase/ProfileBasePageViewModel;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", GrowthMobileProviderImpl.MESSAGE, "", "postToastMessage", "(Ljava/lang/String;)V", "toastConsumed", "refreshProfile", "refreshConsumed", "Law3/e0;", "_toast", "Law3/e0;", "", "_shouldRefreshProfile", "Law3/s0;", "getToast", "()Law3/s0;", "toast", "getShouldRefreshProfile", "shouldRefreshProfile", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ProfileBasePageViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<String> _toast = C5629u0.m25784a("");

    @NotNull
    private final InterfaceC5597e0<Boolean> _shouldRefreshProfile = C5629u0.m25784a(Boolean.FALSE);

    @NotNull
    public final InterfaceC5625s0<Boolean> getShouldRefreshProfile() {
        return this._shouldRefreshProfile;
    }

    @NotNull
    public final InterfaceC5625s0<String> getToast() {
        return this._toast;
    }

    public final void postToastMessage(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this._toast.setValue(message);
    }

    public final void refreshConsumed() {
        this._shouldRefreshProfile.setValue(Boolean.FALSE);
    }

    public final void refreshProfile() {
        this._shouldRefreshProfile.setValue(Boolean.TRUE);
    }

    public final void toastConsumed() {
        this._toast.setValue("");
    }
}
