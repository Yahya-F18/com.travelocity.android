package com.expedia.bookings.engagement.google;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GoogleEngageSourceAttacher.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/engagement/google/GoogleEngageSourceAttacher;", "", "<init>", "()V", "attachCollectionsSourceParameter", "", "url", "Companion", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class GoogleEngageSourceAttacher {
    public static final int $stable = 0;

    @NotNull
    public static final String SOURCE_PARAM = "?source=collections";

    @NotNull
    public final String attachCollectionsSourceParameter(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return url + SOURCE_PARAM;
    }
}
