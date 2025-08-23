package com.expedia.bookings.dagger;

import android.net.ConnectivityManager;
import com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusObserver;
import com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusProvider;
import com.expedia.bookings.utils.EGNetworkCallback;
import com.expedia.bookings.utils.EGNetworkStatusSubject;
import com.expedia.bookings.utils.EGNetworkStatusSubjectImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: NetworkStatusModule.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H'J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0003H'J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH'¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/dagger/NetworkStatusModule;", "", "bindsNetworkStatusSubject", "Lcom/expedia/bookings/utils/EGNetworkStatusSubject;", "impl", "Lcom/expedia/bookings/utils/EGNetworkStatusSubjectImpl;", "bindsNetworkStatusObserver", "Lcom/expedia/bookings/androidcommon/utils/network/EGNetworkStatusObserver;", "subject", "bindsNetworkStatusProvider", "Lcom/expedia/bookings/androidcommon/utils/network/EGNetworkStatusProvider;", "bindsNetworkCallback", "Landroid/net/ConnectivityManager$NetworkCallback;", "callback", "Lcom/expedia/bookings/utils/EGNetworkCallback;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface NetworkStatusModule {
    @NotNull
    ConnectivityManager.NetworkCallback bindsNetworkCallback(@NotNull EGNetworkCallback callback);

    @NotNull
    EGNetworkStatusObserver bindsNetworkStatusObserver(@NotNull EGNetworkStatusSubject subject);

    @NotNull
    EGNetworkStatusProvider bindsNetworkStatusProvider(@NotNull EGNetworkStatusSubject subject);

    @NotNull
    EGNetworkStatusSubject bindsNetworkStatusSubject(@NotNull EGNetworkStatusSubjectImpl impl);
}
