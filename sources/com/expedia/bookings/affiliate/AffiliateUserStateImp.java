package com.expedia.bookings.affiliate;

import com.expedia.bookings.androidcommon.utils.AffiliateTokenSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliateUserState.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/affiliate/AffiliateUserStateImp;", "Lcom/expedia/bookings/affiliate/AffiliateUserState;", "affiliateTokenSource", "Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;)V", "updateAffiliateTokenState", "", "token", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AffiliateUserStateImp implements AffiliateUserState {
    public static final int $stable = 8;

    @NotNull
    private final AffiliateTokenSource affiliateTokenSource;

    public AffiliateUserStateImp(@NotNull AffiliateTokenSource affiliateTokenSource) {
        Intrinsics.checkNotNullParameter(affiliateTokenSource, "affiliateTokenSource");
        this.affiliateTokenSource = affiliateTokenSource;
    }

    @Override // com.expedia.bookings.affiliate.AffiliateUserState
    public void updateAffiliateTokenState(String token) {
        if (token == null || token.length() == 0) {
            return;
        }
        this.affiliateTokenSource.setToken(token);
    }
}
