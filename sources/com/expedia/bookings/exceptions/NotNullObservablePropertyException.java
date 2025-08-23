package com.expedia.bookings.exceptions;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.util.NotNullObservableProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NotNullObservablePropertyException.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/exceptions/NotNullObservablePropertyException;", "Lcom/expedia/bookings/exceptions/StackModifyingRuntimeException;", GrowthMobileProviderImpl.MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class NotNullObservablePropertyException extends StackModifyingRuntimeException {
    /* JADX WARN: Illegal instructions before constructor call */
    public NotNullObservablePropertyException(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        String canonicalName = NotNullObservableProperty.class.getCanonicalName();
        super(message, canonicalName == null ? "" : canonicalName);
    }
}
