package com.expedia.bookings.server;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: NetworkConnectivityDispatcher.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0006R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/server/NetworkConnectivityDispatcher;", "", "<init>", "()V", "networkConnectivityListeners", "", "Lcom/expedia/bookings/server/ConnectivityListener;", "networkConnectivityChange", "", "isOnline", "", "addListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class NetworkConnectivityDispatcher {
    public static final int $stable = 8;

    @NotNull
    private final List<ConnectivityListener> networkConnectivityListeners = new ArrayList();

    public final void addListener(@NotNull ConnectivityListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.networkConnectivityListeners.add(listener);
    }

    public final void networkConnectivityChange(boolean isOnline) {
        ConnectivityState connectivityState = ConnectivityState.INSTANCE.getConnectivityState(isOnline);
        Iterator<T> it = this.networkConnectivityListeners.iterator();
        while (it.hasNext()) {
            ((ConnectivityListener) it.next()).networkConnectivityChange(connectivityState);
        }
    }
}
