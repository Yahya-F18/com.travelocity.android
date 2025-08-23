package com.expedia.bookings.androidcommon.utils;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: UriBuilder.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001JB\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\"\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\bj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\tH&¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/UriBuilder;", "", "getUrl", "", "baseUrl", "paths", "", "queryParams", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface UriBuilder {
    @NotNull
    String getUrl(@NotNull String baseUrl, @NotNull List<String> paths, @NotNull LinkedHashMap<String, String> queryParams);
}
