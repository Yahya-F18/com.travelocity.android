package com.expedia.bookings.data;

import com.expedia.bookings.featureconfig.ProductFlavorFeatureConfiguration;
import com.expedia.bookings.platformfeatures.user.LoyaltyMembershipTier;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoyaltyMembershipTierUtils.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/LoyaltyMembershipTierUtils;", "", "<init>", "()V", "fromApiValue", "Lcom/expedia/bookings/platformfeatures/user/LoyaltyMembershipTier;", "apiValue", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LoyaltyMembershipTierUtils {
    public static final int $stable = 0;

    @NotNull
    public static final LoyaltyMembershipTierUtils INSTANCE = new LoyaltyMembershipTierUtils();

    private LoyaltyMembershipTierUtils() {
    }

    @JvmStatic
    @NotNull
    public static final LoyaltyMembershipTier fromApiValue(String apiValue) {
        String[] rewardTierAPINames = ProductFlavorFeatureConfiguration.getInstance().getRewardTierAPINames();
        return (apiValue == null || rewardTierAPINames == null || rewardTierAPINames.length == 0) ? LoyaltyMembershipTier.NONE : C41405k.m130398A(apiValue, rewardTierAPINames[0], true) ? LoyaltyMembershipTier.BASE : (rewardTierAPINames.length <= 1 || !C41405k.m130398A(apiValue, rewardTierAPINames[1], true)) ? (rewardTierAPINames.length <= 2 || !C41405k.m130398A(apiValue, rewardTierAPINames[2], true)) ? LoyaltyMembershipTier.NONE : LoyaltyMembershipTier.TOP : LoyaltyMembershipTier.MIDDLE;
    }
}
