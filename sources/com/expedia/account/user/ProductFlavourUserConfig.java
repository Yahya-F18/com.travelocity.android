package com.expedia.account.user;

import android.content.Context;
import androidx.fragment.app.FragmentManager;
import com.expedia.account.AccountService;
import com.expedia.account.SignInBrandOptions;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductFlavourUserConfig.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/account/user/ProductFlavourUserConfig;", "", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "", "isAccountLoyaltyDetailsEnabledForBrand", "(Lcom/expedia/account/user/IUserStateManager;)Z", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "pointOfSale", "Lcom/expedia/account/SignInBrandOptions;", "getSigninPreferences", "(Landroid/content/Context;Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;)Lcom/expedia/account/SignInBrandOptions;", "Lcom/expedia/account/AccountService;", "accountService", "Landroidx/fragment/app/FragmentManager$l;", "getRewardFragmentCallBacks", "(Lcom/expedia/account/AccountService;)Landroidx/fragment/app/FragmentManager$l;", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface ProductFlavourUserConfig {
    FragmentManager.AbstractC3984l getRewardFragmentCallBacks(@NotNull AccountService accountService);

    @NotNull
    SignInBrandOptions getSigninPreferences(@NotNull Context context, @NotNull IPOSInfoProvider pointOfSale);

    boolean isAccountLoyaltyDetailsEnabledForBrand(@NotNull IUserStateManager userStateManager);
}
