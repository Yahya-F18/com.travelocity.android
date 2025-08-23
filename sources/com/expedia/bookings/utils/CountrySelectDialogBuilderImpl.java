package com.expedia.bookings.utils;

import androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.utils.AboutUtils;
import com.expedia.profile.settings.CountrySelectDialogBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CountrySelectDialogBuilderImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/utils/CountrySelectDialogBuilderImpl;", "Lcom/expedia/profile/settings/CountrySelectDialogBuilder;", "Lcom/expedia/account/user/IUserStateManager;", "userManager", "<init>", "(Lcom/expedia/account/user/IUserStateManager;)V", "Landroidx/fragment/app/l;", "build", "()Landroidx/fragment/app/l;", "Lcom/expedia/account/user/IUserStateManager;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CountrySelectDialogBuilderImpl implements CountrySelectDialogBuilder {
    public static final int $stable = 8;

    @NotNull
    private final IUserStateManager userManager;

    public CountrySelectDialogBuilderImpl(@NotNull IUserStateManager userManager) {
        Intrinsics.checkNotNullParameter(userManager, "userManager");
        this.userManager = userManager;
    }

    @Override // com.expedia.profile.settings.CountrySelectDialogBuilder
    @NotNull
    public DialogInterfaceOnCancelListenerC4017l build() {
        AboutUtils.CountrySelectDialog countrySelectDialogNewInstance = AboutUtils.CountrySelectDialog.newInstance(this.userManager.isUserAuthenticated());
        Intrinsics.checkNotNullExpressionValue(countrySelectDialogNewInstance, "newInstance(...)");
        return countrySelectDialogNewInstance;
    }
}
