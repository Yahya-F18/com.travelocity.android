package com.expedia.bookings.deeplink;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageWebDeepLink.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0005j\b\u0012\u0004\u0012\u00020\u0003`\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0005j\b\u0012\u0004\u0012\u00020\u0003`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/PackageWebDeepLink;", "Lcom/expedia/bookings/deeplink/DeepLink;", "url", "", "interceptWhitelist", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "<init>", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "getUrl", "()Ljava/lang/String;", "getInterceptWhitelist", "()Ljava/util/ArrayList;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PackageWebDeepLink implements DeepLink {

    @NotNull
    private final ArrayList<String> interceptWhitelist;

    @NotNull
    private final String url;

    public PackageWebDeepLink(@NotNull String url, @NotNull ArrayList<String> interceptWhitelist) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(interceptWhitelist, "interceptWhitelist");
        this.url = url;
        this.interceptWhitelist = interceptWhitelist;
    }

    @NotNull
    public final ArrayList<String> getInterceptWhitelist() {
        return this.interceptWhitelist;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public /* synthetic */ PackageWebDeepLink(String str, ArrayList arrayList, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? new ArrayList() : arrayList);
    }
}
