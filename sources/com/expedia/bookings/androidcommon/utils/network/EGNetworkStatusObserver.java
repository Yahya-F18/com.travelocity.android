package com.expedia.bookings.androidcommon.utils.network;

import kotlin.Metadata;

/* compiled from: EGNetworkStatusObserver.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/network/EGNetworkStatusObserver;", "", "onLost", "", "onUnavailable", "onAvailable", "setIsOnline", "isOnline", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface EGNetworkStatusObserver {
    void onAvailable();

    void onLost();

    void onUnavailable();

    void setIsOnline(boolean isOnline);
}
