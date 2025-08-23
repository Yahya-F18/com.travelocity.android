package com.appsflyer.internal;

import au3.C5427b;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

@SourceDebugExtension
/* loaded from: classes12.dex */
public final class AFd1qSDK {
    @NotNull
    public static final ExceptionInfo getCurrencyIso4217Code(@NotNull Throwable th4, @NotNull String str) {
        Intrinsics.checkNotNullParameter(th4, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(th4, "");
        String name = th4.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "");
        return new ExceptionInfo(name + ": " + str, getMediationNetwork(th4), C5427b.m25158c(th4), 0, 8, null);
    }

    @NotNull
    private static String getMediationNetwork(@NotNull Throwable th4) {
        Intrinsics.checkNotNullParameter(th4, "");
        Intrinsics.checkNotNullParameter(th4, "");
        Intrinsics.checkNotNullParameter(th4, "");
        StackTraceElement[] stackTrace = th4.getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "");
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTrace) {
            String className = stackTraceElement.getClassName();
            Intrinsics.checkNotNullExpressionValue(className, "");
            if (!C41405k.m130413P(className, "com.appsflyer", false, 2, null)) {
                stackTraceElement = null;
            }
            if (stackTraceElement != null) {
                arrayList.add(stackTraceElement);
            }
        }
        String str = th4 + "\n" + CollectionsKt.m123302E0(arrayList, "\n", null, null, 0, null, new Function1<StackTraceElement, CharSequence>() { // from class: com.appsflyer.internal.AFd1qSDK.5
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: AFAdRevenueData, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(@NotNull StackTraceElement stackTraceElement2) {
                Intrinsics.checkNotNullParameter(stackTraceElement2, "");
                return "at " + stackTraceElement2;
            }
        }, 30, null);
        Intrinsics.checkNotNullParameter(str, "");
        return AFd1rSDK.getCurrencyIso4217Code(str, "SHA-256");
    }
}
