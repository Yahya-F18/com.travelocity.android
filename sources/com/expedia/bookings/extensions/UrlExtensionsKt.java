package com.expedia.bookings.extensions;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: UrlExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m122960d2 = {"pathMatches", "", "Lokhttp3/HttpUrl;", "pattern", "", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class UrlExtensionsKt {
    public static final boolean pathMatches(@NotNull HttpUrl httpUrl, @NotNull String pattern) {
        Intrinsics.checkNotNullParameter(httpUrl, "<this>");
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        List<String> listPathSegments = httpUrl.pathSegments();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listPathSegments, 10));
        for (String str : listPathSegments) {
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            String lowerCase = str.toLowerCase(US);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            arrayList.add(lowerCase);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!StringsKt.m130339n0((CharSequence) obj)) {
                arrayList2.add(obj);
            }
        }
        Locale US2 = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US2, "US");
        String lowerCase2 = pattern.toLowerCase(US2);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        List listS0 = StringsKt.m130298S0(lowerCase2, new char[]{'/'}, false, 0, 6, null);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listS0) {
            if (!StringsKt.m130339n0((CharSequence) obj2)) {
                arrayList3.add(obj2);
            }
        }
        if (arrayList2.size() != arrayList3.size()) {
            return false;
        }
        int size = arrayList2.size();
        for (int i14 = 0; i14 < size; i14++) {
            if (!Intrinsics.m123810e(arrayList3.get(i14), "*") && !Intrinsics.m123810e(arrayList3.get(i14), arrayList2.get(i14))) {
                return false;
            }
        }
        return true;
    }
}
