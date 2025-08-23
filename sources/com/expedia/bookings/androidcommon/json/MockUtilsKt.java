package com.expedia.bookings.androidcommon.json;

import android.content.Context;
import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.C46466c0;
import ma.C46504v0;
import ma.InterfaceC46510y0;
import okio.Okio;
import org.jetbrains.annotations.NotNull;
import qa.C62142d;

/* compiled from: MockUtils.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001aC\u0010\t\u001a\u0004\u0018\u00018\u0001\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u0000\"\b\b\u0001\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lma/y0;", "QUERY", "Lma/y0$a;", "DATA", "Landroid/content/Context;", "context", "query", "", "jsonPath", "convertJsonToApolloData", "(Landroid/content/Context;Lma/y0;Ljava/lang/String;)Lma/y0$a;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class MockUtilsKt {
    @NoTestCoverageGenerated
    public static final <QUERY extends InterfaceC46510y0<DATA>, DATA extends InterfaceC46510y0.a> DATA convertJsonToApolloData(@NotNull Context context, @NotNull QUERY query, @NotNull String jsonPath) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(jsonPath, "jsonPath");
        InputStream inputStreamOpen = context.getAssets().open(jsonPath);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
        return (DATA) C46504v0.m146508f(query, new C62142d(Okio.buffer(Okio.source(inputStreamOpen))), C46466c0.f186428i, null, 4, null).data;
    }
}
