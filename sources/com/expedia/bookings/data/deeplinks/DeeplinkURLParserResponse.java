package com.expedia.bookings.data.deeplinks;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeeplinkURLParserResponse.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR:\u0010\u0010\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0011j\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005`\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/data/deeplinks/DeeplinkURLParserResponse;", "", "<init>", "()V", "notificationName", "", "getNotificationName", "()Ljava/lang/String;", "setNotificationName", "(Ljava/lang/String;)V", "originalURL", "getOriginalURL", "setOriginalURL", "redirectedURL", "getRedirectedURL", "setRedirectedURL", "data", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getData", "()Ljava/util/HashMap;", "setData", "(Ljava/util/HashMap;)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class DeeplinkURLParserResponse {

    @NotNull
    private String notificationName = "";

    @NotNull
    private String originalURL = "";

    @NotNull
    private String redirectedURL = "";

    @NotNull
    private HashMap<String, String> data = new HashMap<>();

    @NotNull
    public final HashMap<String, String> getData() {
        return this.data;
    }

    @NotNull
    public final String getNotificationName() {
        return this.notificationName;
    }

    @NotNull
    public final String getOriginalURL() {
        return this.originalURL;
    }

    @NotNull
    public final String getRedirectedURL() {
        return this.redirectedURL;
    }

    public final void setData(@NotNull HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.data = map;
    }

    public final void setNotificationName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.notificationName = str;
    }

    public final void setOriginalURL(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.originalURL = str;
    }

    public final void setRedirectedURL(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.redirectedURL = str;
    }
}
