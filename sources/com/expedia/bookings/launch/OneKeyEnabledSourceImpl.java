package com.expedia.bookings.launch;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.user.IUser;
import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneKeyEnabledSource.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/launch/OneKeyEnabledSourceImpl;", "Lcom/expedia/bookings/launch/OneKeyEnabledSource;", "tnlEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "userStateManager", "Lcom/expedia/account/user/IUserStateManager;", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/account/user/IUserStateManager;)V", "isOneKeyEnabled", "", "()Z", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class OneKeyEnabledSourceImpl implements OneKeyEnabledSource {
    public static final int $stable = 8;

    @NotNull
    private final TnLEvaluator tnlEvaluator;

    @NotNull
    private final IUserStateManager userStateManager;

    public OneKeyEnabledSourceImpl(@NotNull TnLEvaluator tnlEvaluator, @NotNull IUserStateManager userStateManager) {
        Intrinsics.checkNotNullParameter(tnlEvaluator, "tnlEvaluator");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        this.tnlEvaluator = tnlEvaluator;
        this.userStateManager = userStateManager;
    }

    @Override // com.expedia.bookings.launch.OneKeyEnabledSource
    public boolean isOneKeyEnabled() {
        if (TnLEvaluator.DefaultImpls.isControl$default(this.tnlEvaluator, TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null)) {
            return false;
        }
        if (!this.userStateManager.isUserAuthenticated()) {
            return TnLEvaluator.DefaultImpls.isVariantOne$default(this.tnlEvaluator, TnLMVTValue.ONE_KEY_ANONYMOUS_BEX_ANDROID, false, 2, null);
        }
        IUser user = this.userStateManager.getUserSource().getUser();
        if (user != null) {
            return user.getOneKeyUserInfo();
        }
        return false;
    }
}
