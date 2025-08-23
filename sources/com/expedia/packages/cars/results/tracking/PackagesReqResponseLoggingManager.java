package com.expedia.packages.cars.results.tracking;

import com.expedia.cars.common.ReqResponseLoggingManager;
import com.expedia.cars.utils.ReqResponseLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.C46469e;
import ma.InterfaceC46502u0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesReqResponseLoggingManager.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\f\u001a\u00020\u000b2\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00072\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/packages/cars/results/tracking/PackagesReqResponseLoggingManager;", "Lcom/expedia/cars/common/ReqResponseLoggingManager;", "<init>", "()V", "", "isLoggingEnabled", "()Z", "Lma/u0;", ReqResponseLog.KEY_REQUEST, "Lma/e;", ReqResponseLog.KEY_RESPONSE, "", "log", "(Lma/u0;Lma/e;)V", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesReqResponseLoggingManager implements ReqResponseLoggingManager {
    public static final int $stable = 0;

    @Override // com.expedia.cars.common.ReqResponseLoggingManager
    public boolean isLoggingEnabled() {
        return false;
    }

    @Override // com.expedia.cars.common.ReqResponseLoggingManager
    public void log(@NotNull InterfaceC46502u0<?> request, @NotNull C46469e<?> response) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
    }
}
