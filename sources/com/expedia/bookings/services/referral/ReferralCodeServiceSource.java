package com.expedia.bookings.services.referral;

import com.expedia.bookings.data.referral.ReferralCodeParams;
import com.expedia.bookings.data.referral.ReferralCodeResponse;
import com.expedia.bookings.data.referral.ReferralConfigResponse;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ReferralCodeServiceSource.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J%\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\b\u0010\tJ%\u0010\r\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\f0\u0004H&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/services/referral/ReferralCodeServiceSource;", "", "Lcom/expedia/bookings/data/referral/ReferralCodeParams;", "referralCodeParams", "Lws3/x;", "Lcom/expedia/bookings/data/referral/ReferralCodeResponse;", "observer", "Lxs3/c;", "getReferralCode", "(Lcom/expedia/bookings/data/referral/ReferralCodeParams;Lws3/x;)Lxs3/c;", "", "siteId", "Lcom/expedia/bookings/data/referral/ReferralConfigResponse;", "getReferralConfiguration", "(Ljava/lang/String;Lws3/x;)Lxs3/c;", "", "dispose", "()V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface ReferralCodeServiceSource {
    void dispose();

    @NotNull
    InterfaceC83962c getReferralCode(@NotNull ReferralCodeParams referralCodeParams, @NotNull InterfaceC80856x<ReferralCodeResponse> observer);

    @NotNull
    InterfaceC83962c getReferralConfiguration(@NotNull String siteId, @NotNull InterfaceC80856x<ReferralConfigResponse> observer);
}
