package com.expedia.profile.repo;

import android.accounts.NetworkErrorException;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.profile.utils.ProfileException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ResultProvider.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u000f2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\f¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/profile/repo/ResultProvider;", "", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "systemEvent", "<init>", "(Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;)V", "Lma/m0;", "profileComponent", "", "logKey", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "getSuccessResult", "(Lma/m0;Ljava/lang/String;)Lcom/expedia/bookings/platformfeatures/result/EGResult;", "", "errorMessages", "Lcom/expedia/profile/utils/ProfileException$ShowErrorScreenType;", "errorScreenType", "getResponseErrorResult", "(Ljava/util/List;Ljava/lang/String;Lcom/expedia/profile/utils/ProfileException$ShowErrorScreenType;)Lcom/expedia/bookings/platformfeatures/result/EGResult;", "", "throwable", "getExceptionResult", "(Ljava/lang/Throwable;Ljava/lang/String;)Lcom/expedia/bookings/platformfeatures/result/EGResult;", "getNetworkOffline", "()Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ResultProvider {
    public static final int $stable = 8;

    @NotNull
    private final SystemEvent systemEvent;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    public ResultProvider(@NotNull SystemEventLogger systemEventLogger, @NotNull SystemEvent systemEvent) {
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(systemEvent, "systemEvent");
        this.systemEventLogger = systemEventLogger;
        this.systemEvent = systemEvent;
    }

    public static /* synthetic */ EGResult getResponseErrorResult$default(ResultProvider resultProvider, List list, String str, ProfileException.ShowErrorScreenType showErrorScreenType, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            showErrorScreenType = ProfileException.ShowErrorScreenType.EMBEDDED;
        }
        return resultProvider.getResponseErrorResult(list, str, showErrorScreenType);
    }

    @NotNull
    public final EGResult<InterfaceC46486m0> getExceptionResult(@NotNull Throwable throwable, @NotNull String logKey) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(logKey, "logKey");
        SystemEventLogger systemEventLogger = this.systemEventLogger;
        SystemEvent systemEvent = this.systemEvent;
        String localizedMessage = throwable.getLocalizedMessage();
        if (localizedMessage == null) {
            localizedMessage = "";
        }
        SystemEventLogger.DefaultImpls.log$default(systemEventLogger, systemEvent, C41076s.m123584f(TuplesKt.m122991a(logKey, localizedMessage)), null, 4, null);
        return new EGResult.Error(null, throwable);
    }

    @NotNull
    public final EGResult<InterfaceC46486m0> getNetworkOffline() {
        return new EGResult.Error(null, new NetworkErrorException());
    }

    @NotNull
    public final EGResult<InterfaceC46486m0> getResponseErrorResult(@NotNull List<String> errorMessages, @NotNull String logKey, @NotNull ProfileException.ShowErrorScreenType errorScreenType) {
        Intrinsics.checkNotNullParameter(errorMessages, "errorMessages");
        Intrinsics.checkNotNullParameter(logKey, "logKey");
        Intrinsics.checkNotNullParameter(errorScreenType, "errorScreenType");
        SystemEventLogger systemEventLogger = this.systemEventLogger;
        SystemEvent systemEvent = this.systemEvent;
        List<String> list = errorMessages;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(list, 10)), 16));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            linkedHashMap.put(logKey, (String) it.next());
        }
        SystemEventLogger.DefaultImpls.log$default(systemEventLogger, systemEvent, linkedHashMap, null, 4, null);
        return new EGResult.Error(null, new ProfileException((String) CollectionsKt.m123361v0(errorMessages), errorScreenType));
    }

    @NotNull
    public final EGResult<InterfaceC46486m0> getSuccessResult(@NotNull InterfaceC46486m0 profileComponent, @NotNull String logKey) {
        Intrinsics.checkNotNullParameter(profileComponent, "profileComponent");
        Intrinsics.checkNotNullParameter(logKey, "logKey");
        SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, this.systemEvent, C41076s.m123584f(TuplesKt.m122991a(logKey, "Success!")), null, 4, null);
        return new EGResult.Success(profileComponent);
    }
}
