package com.expedia.bookings.platformfeatures.user;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: IUserAccountRefresher.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\b\u001a\u00020\u0003H&J\u001c\u0010\t\u001a\u00020\u00032\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000bH&¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/user/IUserAccountRefresher;", "", "addUserAccountRefreshListener", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/expedia/bookings/platformfeatures/user/IUserAccountRefreshListener;", "removeUserAccountRefreshListener", "", "fetchAccountInfo", "performAuthRefresh", "refreshStatusCallback", "Lkotlin/Function1;", "Lcom/expedia/bookings/platformfeatures/user/AuthRefreshStatus;", "PlatformFeatures_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface IUserAccountRefresher {
    void addUserAccountRefreshListener(@NotNull IUserAccountRefreshListener listener);

    void fetchAccountInfo();

    void performAuthRefresh(@NotNull Function1<? super AuthRefreshStatus, Unit> refreshStatusCallback);

    boolean removeUserAccountRefreshListener(@NotNull IUserAccountRefreshListener listener);
}
