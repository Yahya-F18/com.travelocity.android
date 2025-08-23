package com.expedia.bookings.androidcommon.utils;

import java.io.InputStream;
import java.io.InputStreamReader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InputStreamReaderProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/InputStreamReaderProvider;", "", "<init>", "()V", "make", "Ljava/io/InputStreamReader;", "input", "Ljava/io/InputStream;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class InputStreamReaderProvider {
    public static final int $stable = 0;

    @NotNull
    public final InputStreamReader make(@NotNull InputStream input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return new InputStreamReader(input);
    }
}
