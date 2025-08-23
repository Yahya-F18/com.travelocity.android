package com.expedia.util;

import com.expedia.bookings.platformfeatures.result.EGResult;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;

/* compiled from: EGResultToSharedUIEGResultMapper.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/util/EGResultToSharedUIEGResultMapper;", "", "<init>", "()V", "T", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "result", "Luz2/d;", "map", "(Lcom/expedia/bookings/platformfeatures/result/EGResult;)Luz2/d;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class EGResultToSharedUIEGResultMapper {
    public static final int $stable = 0;

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final <T> AbstractC76863d<T> map(@NotNull EGResult<? extends T> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof EGResult.Success) {
            return new AbstractC76863d.Success(((EGResult.Success) result).getData(), false, null, null, 14, null);
        }
        if (result instanceof EGResult.Loading) {
            return new AbstractC76863d.Loading(((EGResult.Loading) result).getData(), null, 2, 0 == true ? 1 : 0);
        }
        if (!(result instanceof EGResult.Error)) {
            throw new NoWhenBranchMatchedException();
        }
        EGResult.Error error = (EGResult.Error) result;
        return new AbstractC76863d.Error(error.getData(), error.getThrowable(), null, null, 12, null);
    }
}
