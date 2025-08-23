package com.expedia.bookings.deeplink;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeDeepLink.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/HomeDeepLink;", "Lcom/expedia/bookings/deeplink/DeepLink;", "isSuccessfulDeeplink", "", "failureData", "", "", "<init>", "(ZLjava/util/Map;)V", "()Z", "getFailureData", "()Ljava/util/Map;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class HomeDeepLink implements DeepLink {

    @NotNull
    private final Map<String, String> failureData;
    private final boolean isSuccessfulDeeplink;

    /* JADX WARN: Multi-variable type inference failed */
    public HomeDeepLink() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    public final Map<String, String> getFailureData() {
        return this.failureData;
    }

    /* renamed from: isSuccessfulDeeplink, reason: from getter */
    public final boolean getIsSuccessfulDeeplink() {
        return this.isSuccessfulDeeplink;
    }

    public HomeDeepLink(boolean z14, @NotNull Map<String, String> failureData) {
        Intrinsics.checkNotNullParameter(failureData, "failureData");
        this.isSuccessfulDeeplink = z14;
        this.failureData = failureData;
    }

    public /* synthetic */ HomeDeepLink(boolean z14, Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? true : z14, (i14 & 2) != 0 ? C41077t.m123590j() : map);
    }
}
