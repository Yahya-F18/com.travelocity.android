package com.expedia.bookings.data;

import com.expedia.bookings.featureconfig.ProductFlavorFeatureConfiguration;
import com.expedia.bookings.platformfeatures.user.LoyaltyMembershipTier;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoyaltyMembershipTierUtils.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0002¨\u0006\u0005"}, m122960d2 = {"toApiValue", "", "Lcom/expedia/bookings/platformfeatures/user/LoyaltyMembershipTier;", "isMidOrTopTier", "", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LoyaltyMembershipTierUtilsKt {

    /* compiled from: LoyaltyMembershipTierUtils.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LoyaltyMembershipTier.values().length];
            try {
                iArr[LoyaltyMembershipTier.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LoyaltyMembershipTier.BASE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LoyaltyMembershipTier.MIDDLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LoyaltyMembershipTier.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final boolean isMidOrTopTier(@NotNull LoyaltyMembershipTier loyaltyMembershipTier) {
        Intrinsics.checkNotNullParameter(loyaltyMembershipTier, "<this>");
        return loyaltyMembershipTier == LoyaltyMembershipTier.MIDDLE || loyaltyMembershipTier == LoyaltyMembershipTier.TOP;
    }

    public static final String toApiValue(LoyaltyMembershipTier loyaltyMembershipTier) {
        String[] rewardTierAPINames;
        if (loyaltyMembershipTier != null && (rewardTierAPINames = ProductFlavorFeatureConfiguration.getInstance().getRewardTierAPINames()) != null) {
            int i14 = WhenMappings.$EnumSwitchMapping$0[loyaltyMembershipTier.ordinal()];
            if (i14 != 1) {
                if (i14 != 2) {
                    if (i14 == 3) {
                        if (rewardTierAPINames.length > 1) {
                            return rewardTierAPINames[1];
                        }
                        return null;
                    }
                    if (i14 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (rewardTierAPINames.length > 2) {
                        return rewardTierAPINames[2];
                    }
                    return null;
                }
                if (!(rewardTierAPINames.length == 0)) {
                    return rewardTierAPINames[0];
                }
            }
        }
        return null;
    }
}
