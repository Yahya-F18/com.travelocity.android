package com.expedia.bookings.platformfeatures.user;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;

/* compiled from: INoOpAccountRefresher.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/user/INoOpAccountRefresher;", "", "setUserAccountRefreshListener", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/expedia/bookings/platformfeatures/user/IUserAccountRefreshListener;", "ensureAccountIsRefreshed", "forceAccountRefreshForWebView", "forceAccountRefresh", "PlatformFeatures_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface INoOpAccountRefresher {
    void ensureAccountIsRefreshed();

    void forceAccountRefresh();

    void forceAccountRefreshForWebView();

    void setUserAccountRefreshListener(IUserAccountRefreshListener listener);
}
