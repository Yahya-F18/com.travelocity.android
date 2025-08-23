package com.expedia.bookings.utils;

import com.expedia.bookings.platformfeatures.result.EGResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import uz2.EGError;

/* compiled from: EGResultExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a#\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a%\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"T", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Luz2/d;", "toSharedUIEGResult", "(Lcom/expedia/bookings/platformfeatures/result/EGResult;)Luz2/d;", "toNotNullData", "(Luz2/d;)Luz2/d;", "toPlatformEGResult", "(Luz2/d;)Lcom/expedia/bookings/platformfeatures/result/EGResult;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class EGResultExtensionsKt {
    @NotNull
    public static final <T> AbstractC76863d<T> toNotNullData(@NotNull AbstractC76863d<? extends T> abstractC76863d) {
        AbstractC76863d.Success success;
        List<EGError> listM240760e;
        Object objMo240752a;
        Intrinsics.checkNotNullParameter(abstractC76863d, "<this>");
        AbstractC76863d.Error error = new AbstractC76863d.Error(null, new Throwable(), null, null, C41077t.m123590j(), 12, null);
        if (abstractC76863d instanceof AbstractC76863d.Error) {
            AbstractC76863d.Error error2 = (AbstractC76863d.Error) abstractC76863d;
            return new AbstractC76863d.Error(error2.mo240752a(), error2.getThrowable(), error2.m240754c(), error2.m240755d(), error2.mo240753b());
        }
        if (!(abstractC76863d instanceof AbstractC76863d.Loading)) {
            return (!(abstractC76863d instanceof AbstractC76863d.Success) || !((listM240760e = (success = (AbstractC76863d.Success) abstractC76863d).m240760e()) == null || listM240760e.isEmpty()) || (objMo240752a = success.mo240752a()) == null) ? error : new AbstractC76863d.Success(objMo240752a, success.getCached(), success.m240760e(), success.m240759d(), success.mo240753b());
        }
        AbstractC76863d.Loading loading = (AbstractC76863d.Loading) abstractC76863d;
        return new AbstractC76863d.Loading(loading.mo240752a(), loading.m240757c());
    }

    @NotNull
    public static final <T> EGResult<T> toPlatformEGResult(@NotNull AbstractC76863d<? extends T> abstractC76863d) {
        Intrinsics.checkNotNullParameter(abstractC76863d, "<this>");
        if (abstractC76863d instanceof AbstractC76863d.Success) {
            return new EGResult.Success(((AbstractC76863d.Success) abstractC76863d).mo240752a());
        }
        if (abstractC76863d instanceof AbstractC76863d.Loading) {
            return new EGResult.Loading(((AbstractC76863d.Loading) abstractC76863d).mo240752a());
        }
        if (!(abstractC76863d instanceof AbstractC76863d.Error)) {
            throw new NoWhenBranchMatchedException();
        }
        AbstractC76863d.Error error = (AbstractC76863d.Error) abstractC76863d;
        return new EGResult.Error(error.mo240752a(), error.getThrowable());
    }

    @NotNull
    public static final <T> AbstractC76863d<T> toSharedUIEGResult(@NotNull EGResult<? extends T> eGResult) {
        Intrinsics.checkNotNullParameter(eGResult, "<this>");
        if (eGResult instanceof EGResult.Success) {
            return new AbstractC76863d.Success(((EGResult.Success) eGResult).getData(), false, null, null, C41077t.m123590j(), 14, null);
        }
        if (eGResult instanceof EGResult.Loading) {
            return new AbstractC76863d.Loading(((EGResult.Loading) eGResult).getData(), null, 2, null);
        }
        if (!(eGResult instanceof EGResult.Error)) {
            throw new NoWhenBranchMatchedException();
        }
        EGResult.Error error = (EGResult.Error) eGResult;
        return new AbstractC76863d.Error(error.getData(), error.getThrowable(), null, null, C41077t.m123590j(), 12, null);
    }
}
