package com.expedia.bookings.launch.referral.invite;

import com.expedia.bookings.C9869R;
import com.expedia.bookings.launch.referral.landing.IdentifiersLandingPage;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import org.jetbrains.annotations.NotNull;

/* compiled from: InviteFriendStringsIdentifierHelper.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005J\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/launch/referral/invite/InviteFriendStringsIdentifierHelper;", "", "<init>", "()V", "getInviteFriendStringsForAmount", "", "", "", "getInviteFriendStringsForPercent", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class InviteFriendStringsIdentifierHelper {
    public static final int $stable = 0;

    @NotNull
    public static final InviteFriendStringsIdentifierHelper INSTANCE = new InviteFriendStringsIdentifierHelper();

    private InviteFriendStringsIdentifierHelper() {
    }

    @NotNull
    public final Map<String, Integer> getInviteFriendStringsForAmount() {
        return new InviteFriendStringsIdentifier() { // from class: com.expedia.bookings.launch.referral.invite.InviteFriendStringsIdentifierHelper.getInviteFriendStringsForAmount.1
            @Override // com.expedia.bookings.launch.referral.invite.InviteFriendStringsIdentifier
            public Map<String, Integer> getStrings() {
                return C41077t.m123594n(TuplesKt.m122991a(IdentifiersLandingPage.HEADING_TEMPLATE, Integer.valueOf(C9869R.string.iaf_headline_Amount_TEMPLATE)), TuplesKt.m122991a("you_save_template", Integer.valueOf(C9869R.string.you_save_coupon_Amount_TEMPLATE)), TuplesKt.m122991a("once_your_template", Integer.valueOf(C9869R.string.once_your_friend_completes_tnc_Amount_TEMPLATE)), TuplesKt.m122991a("share_message_template", Integer.valueOf(C9869R.string.share_app_referral_message_amount_TEMPLATE)), TuplesKt.m122991a("share_message_subject_template", Integer.valueOf(C9869R.string.share_app_referral_subject_Amount_TEMPLATE)), TuplesKt.m122991a("book_hotel_template", Integer.valueOf(C9869R.string.book_hotel_template)));
            }
        }.getStrings();
    }

    @NotNull
    public final Map<String, Integer> getInviteFriendStringsForPercent() {
        return new InviteFriendStringsIdentifier() { // from class: com.expedia.bookings.launch.referral.invite.InviteFriendStringsIdentifierHelper.getInviteFriendStringsForPercent.1
            @Override // com.expedia.bookings.launch.referral.invite.InviteFriendStringsIdentifier
            public Map<String, Integer> getStrings() {
                return C41077t.m123594n(TuplesKt.m122991a(IdentifiersLandingPage.HEADING_TEMPLATE, Integer.valueOf(C9869R.string.iaf_headline__TEMPLATE)), TuplesKt.m122991a("you_save_template", Integer.valueOf(C9869R.string.you_save_coupon_TEMPLATE)), TuplesKt.m122991a("once_your_template", Integer.valueOf(C9869R.string.once_your_friend_completes_tnc_TEMPLATE)), TuplesKt.m122991a("share_message_template", Integer.valueOf(C9869R.string.share_app_referral_message_TEMPLATE)), TuplesKt.m122991a("share_message_subject_template", Integer.valueOf(C9869R.string.share_app_referral_subject_TEMPLATE)));
            }
        }.getStrings();
    }
}
