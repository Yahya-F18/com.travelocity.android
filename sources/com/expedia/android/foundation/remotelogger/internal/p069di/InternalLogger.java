package com.expedia.android.foundation.remotelogger.internal.p069di;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InternalLogger.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\nH\u0086\bø\u0001\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/internal/di/InternalLogger;", "", "logToConsole", "", "(Z)V", "getLogToConsole", "()Z", "log", "", "block", "Lkotlin/Function0;", "Companion", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class InternalLogger {

    @NotNull
    public static final String prefix = "RemoteLogger";
    private final boolean logToConsole;

    public InternalLogger(boolean z14) {
        this.logToConsole = z14;
    }

    public final boolean getLogToConsole() {
        return this.logToConsole;
    }

    public final void log(@NotNull Function0<? extends Object> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (getLogToConsole()) {
            System.out.println((Object) Intrinsics.m123821p("RemoteLogger: ", block.invoke()));
        }
    }
}
