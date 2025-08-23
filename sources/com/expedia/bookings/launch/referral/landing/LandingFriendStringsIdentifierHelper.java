package com.expedia.bookings.launch.referral.landing;

import com.expedia.bookings.C9869R;
import com.expedia.bookings.launch.referral.invite.InviteFriendStringsIdentifier;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import org.jetbrains.annotations.NotNull;

/* compiled from: LandingFriendStringsIdentifierHelper.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005J\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/launch/referral/landing/LandingFriendStringsIdentifierHelper;", "", "<init>", "()V", "getLandingFriendStringsForAmount", "", "", "", "getLandingFriendStringsForPercent", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LandingFriendStringsIdentifierHelper {
    public static final int $stable = 0;

    @NotNull
    public static final LandingFriendStringsIdentifierHelper INSTANCE = new LandingFriendStringsIdentifierHelper();

    private LandingFriendStringsIdentifierHelper() {
    }

    @NotNull
    public final Map<String, Integer> getLandingFriendStringsForAmount() {
        return new InviteFriendStringsIdentifier() { // from class: com.expedia.bookings.launch.referral.landing.LandingFriendStringsIdentifierHelper.getLandingFriendStringsForAmount.1
            @Override // com.expedia.bookings.launch.referral.invite.InviteFriendStringsIdentifier
            public Map<String, Integer> getStrings() {
                return C41077t.m123594n(TuplesKt.m122991a(IdentifiersLandingPage.HEADING_TEMPLATE, Integer.valueOf(C9869R.string.lrf_headline_TEMPLATE)), TuplesKt.m122991a(IdentifiersLandingPage.GET_YOUR_CODE_HEADING, Integer.valueOf(C9869R.string.lrf_get_your_code_heading_TEMPLATE)), TuplesKt.m122991a(IdentifiersLandingPage.WE_PUT_YOUR_CODE_TXT, Integer.valueOf(C9869R.string.lrf_we_put_your_code_text_TEMPLATE)), TuplesKt.m122991a(IdentifiersLandingPage.USE_YOUR_CODE_TXT, Integer.valueOf(C9869R.string.lrf_use_your_code_text_TEMPLATE)), TuplesKt.m122991a(IdentifiersLandingPage.NEW_MEMBERS_ONLY, Integer.valueOf(C9869R.string.lrf_new_brand_name_members_only_TEMPLATE)), TuplesKt.m122991a(IdentifiersLandingPage.YOU_CAN_STILL_SAVE, Integer.valueOf(C9869R.string.lrf_but_you_can_still_save_txt_TEMPLATE)), TuplesKt.m122991a(IdentifiersLandingPage.CONFIRMATION_HEADING, Integer.valueOf(C9869R.string.lrf_your_code_is_ready_heading_TEMPLATE)), TuplesKt.m122991a(IdentifiersLandingPage.CONFIRMATION_USE_PROMOTION, Integer.valueOf(C9869R.string.lrf_use_a_coupon_code_promotion_TEMPLATE)));
            }
        }.getStrings();
    }

    @NotNull
    public final Map<String, Integer> getLandingFriendStringsForPercent() {
        return new InviteFriendStringsIdentifier() { // from class: com.expedia.bookings.launch.referral.landing.LandingFriendStringsIdentifierHelper.getLandingFriendStringsForPercent.1
            @Override // com.expedia.bookings.launch.referral.invite.InviteFriendStringsIdentifier
            public Map<String, Integer> getStrings() {
                return C41077t.m123594n(TuplesKt.m122991a(IdentifiersLandingPage.HEADING_TEMPLATE, Integer.valueOf(C9869R.string.lrf_headline_percent_TEMPLATE)), TuplesKt.m122991a(IdentifiersLandingPage.GET_YOUR_CODE_HEADING, Integer.valueOf(C9869R.string.lrf_get_your_code_heading_percent_TEMPLATE)), TuplesKt.m122991a(IdentifiersLandingPage.WE_PUT_YOUR_CODE_TXT, Integer.valueOf(C9869R.string.lrf_we_put_your_code_text_percent_TEMPLATE)), TuplesKt.m122991a(IdentifiersLandingPage.USE_YOUR_CODE_TXT, Integer.valueOf(C9869R.string.lrf_use_your_code_text_percent_TEMPLATE)), TuplesKt.m122991a(IdentifiersLandingPage.NEW_MEMBERS_ONLY, Integer.valueOf(C9869R.string.lrf_new_brand_name_members_only_TEMPLATE)), TuplesKt.m122991a(IdentifiersLandingPage.YOU_CAN_STILL_SAVE, Integer.valueOf(C9869R.string.lrf_but_you_can_still_save_txt_percent_TEMPLATE)), TuplesKt.m122991a(IdentifiersLandingPage.CONFIRMATION_HEADING, Integer.valueOf(C9869R.string.lrf_your_code_is_ready_heading_percent_TEMPLATE)), TuplesKt.m122991a(IdentifiersLandingPage.CONFIRMATION_USE_PROMOTION, Integer.valueOf(C9869R.string.lrf_use_a_coupon_code_promotion_percent_TEMPLATE)));
            }
        }.getStrings();
    }
}
