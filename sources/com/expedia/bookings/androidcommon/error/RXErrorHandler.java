package com.expedia.bookings.androidcommon.error;

import io.reactivex.rxjava3.exceptions.UndeliverableException;
import java.io.IOException;
import java.lang.Thread;
import java.net.SocketException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zs3.InterfaceC88517g;

/* compiled from: RXErrorHandler.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/error/RXErrorHandler;", "Lzs3/g;", "", "<init>", "()V", "t", "", "accept", "(Ljava/lang/Throwable;)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class RXErrorHandler implements InterfaceC88517g<Throwable> {
    public static final int $stable = 0;

    @Override // zs3.InterfaceC88517g
    public void accept(@NotNull Throwable t14) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        Intrinsics.checkNotNullParameter(t14, "t");
        if (t14 instanceof UndeliverableException) {
            t14 = ((UndeliverableException) t14).getCause();
        }
        if ((t14 instanceof IOException) || (t14 instanceof SocketException) || (t14 instanceof InterruptedException) || t14 == null || (uncaughtExceptionHandler = Thread.currentThread().getUncaughtExceptionHandler()) == null) {
            return;
        }
        uncaughtExceptionHandler.uncaughtException(Thread.currentThread(), t14);
    }
}
