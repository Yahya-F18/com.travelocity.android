package com.expedia.bookings.androidcommon.utils;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliateTokenSource.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSourceConstants;", "", "<init>", "()V", "AFFILIATE_FILENAME", "", "LOCAL_AFFILIATE_FILE_SECRET_KEY", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AffiliateTokenSourceConstants {
    public static final int $stable = 0;

    @NotNull
    public static final String AFFILIATE_FILENAME = "affiliate_token.dat";

    @NotNull
    public static final AffiliateTokenSourceConstants INSTANCE = new AffiliateTokenSourceConstants();

    @NotNull
    public static final String LOCAL_AFFILIATE_FILE_SECRET_KEY = "M2MBDdEjbFTXTgNynBY2uvMPcUd8g3k9";

    private AffiliateTokenSourceConstants() {
    }
}
