package com.expedia.bookings.androidcommon.utils;

import android.net.Uri;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: UriBuilder.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003JB\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\"\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\nj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u000bH\u0016¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/UriBuilderImpl;", "Lcom/expedia/bookings/androidcommon/utils/UriBuilder;", "<init>", "()V", "getUrl", "", "baseUrl", "paths", "", "queryParams", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class UriBuilderImpl implements UriBuilder {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.androidcommon.utils.UriBuilder
    @NotNull
    public String getUrl(@NotNull String baseUrl, @NotNull List<String> paths, @NotNull LinkedHashMap<String, String> queryParams) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(paths, "paths");
        Intrinsics.checkNotNullParameter(queryParams, "queryParams");
        Uri.Builder builderAuthority = new Uri.Builder().scheme(CarSearchUrlQueryParams.SCHEME_HTTPS).authority(baseUrl);
        Iterator<T> it = paths.iterator();
        while (it.hasNext()) {
            builderAuthority = builderAuthority.appendEncodedPath((String) it.next());
        }
        for (Map.Entry<String, String> entry : queryParams.entrySet()) {
            builderAuthority = builderAuthority.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        String string = builderAuthority.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
