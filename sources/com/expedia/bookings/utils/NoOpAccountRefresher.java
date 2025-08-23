package com.expedia.bookings.utils;

import com.expedia.bookings.platformfeatures.user.INoOpAccountRefresher;
import com.expedia.bookings.platformfeatures.user.IUserAccountRefreshListener;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;

/* compiled from: NoOpAccountRefresher.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/utils/NoOpAccountRefresher;", "Lcom/expedia/bookings/platformfeatures/user/INoOpAccountRefresher;", "<init>", "()V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/expedia/bookings/platformfeatures/user/IUserAccountRefreshListener;", "setUserAccountRefreshListener", "", "ensureAccountIsRefreshed", "forceAccountRefreshForWebView", "forceAccountRefresh", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class NoOpAccountRefresher implements INoOpAccountRefresher {
    public static final int $stable = 8;
    private IUserAccountRefreshListener listener;

    @Override // com.expedia.bookings.platformfeatures.user.INoOpAccountRefresher
    public void ensureAccountIsRefreshed() {
        IUserAccountRefreshListener iUserAccountRefreshListener = this.listener;
        if (iUserAccountRefreshListener != null) {
            iUserAccountRefreshListener.onUserAccountRefreshed();
        }
    }

    @Override // com.expedia.bookings.platformfeatures.user.INoOpAccountRefresher
    public void forceAccountRefresh() {
        IUserAccountRefreshListener iUserAccountRefreshListener = this.listener;
        if (iUserAccountRefreshListener != null) {
            iUserAccountRefreshListener.onUserAccountRefreshed();
        }
    }

    @Override // com.expedia.bookings.platformfeatures.user.INoOpAccountRefresher
    public void forceAccountRefreshForWebView() {
        IUserAccountRefreshListener iUserAccountRefreshListener = this.listener;
        if (iUserAccountRefreshListener != null) {
            iUserAccountRefreshListener.onUserAccountRefreshed();
        }
    }

    @Override // com.expedia.bookings.platformfeatures.user.INoOpAccountRefresher
    public void setUserAccountRefreshListener(IUserAccountRefreshListener listener) {
        this.listener = listener;
    }
}
