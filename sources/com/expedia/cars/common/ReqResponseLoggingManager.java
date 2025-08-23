package com.expedia.cars.common;

import com.expedia.cars.utils.ReqResponseLog;
import kotlin.Metadata;
import ma.C46469e;
import ma.InterfaceC46502u0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReqResponseLoggingManager.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\n\u001a\u00020\t2\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/cars/common/ReqResponseLoggingManager;", "", "", "isLoggingEnabled", "()Z", "Lma/u0;", ReqResponseLog.KEY_REQUEST, "Lma/e;", ReqResponseLog.KEY_RESPONSE, "", "log", "(Lma/u0;Lma/e;)V", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface ReqResponseLoggingManager {
    boolean isLoggingEnabled();

    void log(@NotNull InterfaceC46502u0<?> request, @NotNull C46469e<?> response);
}
