package com.expedia.bookings;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Request;
import org.jetbrains.annotations.NotNull;
import vx3.C78546a;

/* compiled from: Apollo4MigrationInterceptorHelper.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, m122960d2 = {"getOperationNameOrThrow", "", "Lokhttp3/Request;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class Apollo4MigrationInterceptorHelperKt {
    @NotNull
    public static final String getOperationNameOrThrow(@NotNull Request request) {
        Intrinsics.checkNotNullParameter(request, "<this>");
        String strHeader = request.header("X-APOLLO-OPERATION-NAME");
        if (StringsKt.m130301U(request.url().encodedPath(), "graphql", false, 2, null) && strHeader == null) {
            C78546a.INSTANCE.m246645k("APOLLO4").mo246638c("No operation name found for request: " + request.url(), new Object[0]);
        }
        return strHeader == null ? "" : strHeader;
    }
}
