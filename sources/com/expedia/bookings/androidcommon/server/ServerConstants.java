package com.expedia.bookings.androidcommon.server;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ServerConstants.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/server/ServerConstants;", "", "<init>", "()V", "HCOM_URL_REGEX", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ServerConstants {
    public static final int $stable = 0;

    @NotNull
    public static final String HCOM_URL_REGEX = ".*hote(ls|les|is).*";

    @NotNull
    public static final ServerConstants INSTANCE = new ServerConstants();

    private ServerConstants() {
    }
}
