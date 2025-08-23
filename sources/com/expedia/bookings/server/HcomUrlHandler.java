package com.expedia.bookings.server;

import com.expedia.bookings.androidcommon.server.ServerConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: HcomUrlHandler.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0007J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/server/HcomUrlHandler;", "", "<init>", "()V", "extendDomainWithStagingUrl", "", "url", "shouldExtendDomain", "", "endPoint", "Lcom/expedia/bookings/server/EndPoint;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class HcomUrlHandler {
    public static final int $stable = 0;

    @NotNull
    public static final HcomUrlHandler INSTANCE = new HcomUrlHandler();

    private HcomUrlHandler() {
    }

    @JvmStatic
    @NotNull
    public static final String extendDomainWithStagingUrl(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return StringsKt.m130336l1(url, '.', null, 2, null) + ".staging1-" + StringsKt.m130320d1(url, '.', null, 2, null);
    }

    @JvmStatic
    public static final boolean shouldExtendDomain(@NotNull EndPoint endPoint, @NotNull String url) {
        Intrinsics.checkNotNullParameter(endPoint, "endPoint");
        Intrinsics.checkNotNullParameter(url, "url");
        return endPoint == EndPoint.INTEGRATION && new Regex(ServerConstants.HCOM_URL_REGEX).m130253h(url);
    }
}
