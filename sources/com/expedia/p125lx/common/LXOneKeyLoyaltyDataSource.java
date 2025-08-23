package com.expedia.p125lx.common;

import kotlin.Metadata;
import ma.AbstractC46506w0;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import p604sw.AndroidOneKeyLoyaltyBannerQuery;
import p604sw.AndroidOneKeyLoyaltyMessagingCardQuery;
import uz2.AbstractC76863d;
import ws3.AbstractC80849q;

/* compiled from: LXOneKeyLoyaltyDataSource.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J1\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/lx/common/LXOneKeyLoyaltyDataSource;", "", "Lmd0/zl2;", "pageLocation", "Lma/w0;", "", "useLoyaltyCurrency", "Lws3/q;", "Luz2/d;", "Lsw/a$b;", "oneKeyBanner", "(Lmd0/zl2;Lma/w0;)Lws3/q;", "Lsw/b$b;", "oneKeyMessagingCard", "(Lmd0/zl2;)Lws3/q;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public interface LXOneKeyLoyaltyDataSource {
    @NotNull
    AbstractC80849q<AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> oneKeyBanner(@NotNull zl2 pageLocation, @NotNull AbstractC46506w0<Boolean> useLoyaltyCurrency);

    @NotNull
    AbstractC80849q<AbstractC76863d<AndroidOneKeyLoyaltyMessagingCardQuery.Data>> oneKeyMessagingCard(@NotNull zl2 pageLocation);
}
