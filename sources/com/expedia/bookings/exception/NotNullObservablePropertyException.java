package com.expedia.bookings.exception;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.util.NotNullObservableProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NotNullObservablePropertyException.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/exception/NotNullObservablePropertyException;", "Lcom/expedia/bookings/exception/StackModifyingRuntimeException;", GrowthMobileProviderImpl.MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class NotNullObservablePropertyException extends StackModifyingRuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotNullObservablePropertyException(@NotNull String message) {
        super(message, NotNullObservableProperty.class.getCanonicalName());
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
