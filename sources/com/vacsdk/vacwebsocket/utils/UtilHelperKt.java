package com.vacsdk.vacwebsocket.utils;

import au3.C5427b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UtilHelper.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u00012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¨\u0006\u0005"}, m122960d2 = {"getPartialStackTraceMessage", "", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "vacwebsocket"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class UtilHelperKt {
    @NotNull
    public static final String getPartialStackTraceMessage(@NotNull Exception e14) {
        Intrinsics.checkNotNullParameter(e14, "e");
        String strM25158c = C5427b.m25158c(e14);
        StringBuilder sb4 = new StringBuilder();
        String strSubstring = strM25158c.substring(0, strM25158c.length() / 2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        sb4.append(strSubstring);
        sb4.append((char) 8230);
        return sb4.toString();
    }
}
