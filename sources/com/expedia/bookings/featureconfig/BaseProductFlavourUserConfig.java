package com.expedia.bookings.featureconfig;

import android.content.Context;
import androidx.fragment.app.FragmentManager;
import com.expedia.account.AccountService;
import com.expedia.account.SignInBrandOptions;
import com.expedia.account.user.IUserStateManager;
import com.expedia.account.user.ProductFlavourUserConfig;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.utils.LegalClickableSpan;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaseProductFlavourUserConfig.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/featureconfig/BaseProductFlavourUserConfig;", "Lcom/expedia/account/user/ProductFlavourUserConfig;", "Lcom/expedia/bookings/featureconfig/BaseFeatureConfiguration;", "featureConfiguration", "<init>", "(Lcom/expedia/bookings/featureconfig/BaseFeatureConfiguration;)V", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "", "isAccountLoyaltyDetailsEnabledForBrand", "(Lcom/expedia/account/user/IUserStateManager;)Z", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "pointOfSale", "Lcom/expedia/account/SignInBrandOptions;", "getSigninPreferences", "(Landroid/content/Context;Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;)Lcom/expedia/account/SignInBrandOptions;", "Lcom/expedia/account/AccountService;", "accountService", "Landroidx/fragment/app/FragmentManager$l;", "getRewardFragmentCallBacks", "(Lcom/expedia/account/AccountService;)Landroidx/fragment/app/FragmentManager$l;", "Lcom/expedia/bookings/featureconfig/BaseFeatureConfiguration;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public class BaseProductFlavourUserConfig implements ProductFlavourUserConfig {
    public static final int $stable = 8;

    @NotNull
    private final BaseFeatureConfiguration featureConfiguration;

    public BaseProductFlavourUserConfig(@NotNull BaseFeatureConfiguration featureConfiguration) {
        Intrinsics.checkNotNullParameter(featureConfiguration, "featureConfiguration");
        this.featureConfiguration = featureConfiguration;
    }

    @Override // com.expedia.account.user.ProductFlavourUserConfig
    public FragmentManager.AbstractC3984l getRewardFragmentCallBacks(@NotNull AccountService accountService) {
        Intrinsics.checkNotNullParameter(accountService, "accountService");
        return null;
    }

    @Override // com.expedia.account.user.ProductFlavourUserConfig
    @NotNull
    public SignInBrandOptions getSigninPreferences(@NotNull Context context, @NotNull IPOSInfoProvider pointOfSale) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pointOfSale, "pointOfSale");
        String string = context.getString(C9869R.string.brand_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new SignInBrandOptions(C37921a.m113651c(context, C9869R.string.create_account_marketing_text_TEMPLATE).m113662l("brand", string).m113657b().toString(), this.featureConfiguration.showUserRewardsEnrollmentCheck() ? LegalClickableSpan.INSTANCE.generateRewardCombinedTextWithLegalLink(context, pointOfSale) : LegalClickableSpan.INSTANCE.generateNonRewardTextWithLegalLink(context, pointOfSale), false, false, 12, null);
    }

    @Override // com.expedia.account.user.ProductFlavourUserConfig
    public boolean isAccountLoyaltyDetailsEnabledForBrand(@NotNull IUserStateManager userStateManager) {
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        return false;
    }
}
