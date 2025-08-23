package com.expedia.bookings.exception;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: StackModifyingRuntimeException.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\b&\u0018\u00002\u00060\u0001j\u0002`\u0002B#\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0006\"\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/exception/StackModifyingRuntimeException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", GrowthMobileProviderImpl.MESSAGE, "", "ignoreClasses", "", "<init>", "(Ljava/lang/String;[Ljava/lang/String;)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public abstract class StackModifyingRuntimeException extends RuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackModifyingRuntimeException(@NotNull String message, @NotNull String... ignoreClasses) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(ignoreClasses, "ignoreClasses");
        StackTraceElement[] stackTrace = getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
        ArrayList arrayList = new ArrayList();
        boolean z14 = false;
        for (StackTraceElement stackTraceElement : stackTrace) {
            if (z14) {
                arrayList.add(stackTraceElement);
            } else if (!ArraysKt___ArraysKt.m123221O(ignoreClasses, stackTraceElement.getClassName())) {
                arrayList.add(stackTraceElement);
                z14 = true;
            }
        }
        setStackTrace((StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]));
    }
}
