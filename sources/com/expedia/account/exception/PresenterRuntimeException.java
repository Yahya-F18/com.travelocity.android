package com.expedia.account.exception;

import com.expedia.account.presenter.Presenter;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: PresenterRuntimeException.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\u00040\u00040\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/account/exception/PresenterRuntimeException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", GrowthMobileProviderImpl.MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "ignoreClasses", "", "kotlin.jvm.PlatformType", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class PresenterRuntimeException extends RuntimeException {
    public static final int $stable = 8;

    @NotNull
    private final List<String> ignoreClasses;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PresenterRuntimeException(@NotNull String message) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
        this.ignoreClasses = C41062e.m123518e(Presenter.class.getCanonicalName());
        StackTraceElement[] stackTrace = getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
        ArrayList arrayList = new ArrayList();
        boolean z14 = false;
        for (StackTraceElement stackTraceElement : stackTrace) {
            if (z14) {
                arrayList.add(stackTraceElement);
            } else if (!this.ignoreClasses.contains(stackTraceElement.getClassName())) {
                arrayList.add(stackTraceElement);
                z14 = true;
            }
        }
        setStackTrace((StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]));
    }
}
