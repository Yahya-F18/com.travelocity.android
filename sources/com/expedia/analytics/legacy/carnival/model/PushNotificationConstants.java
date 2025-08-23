package com.expedia.analytics.legacy.carnival.model;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarnivalAttributes.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/analytics/legacy/carnival/model/PushNotificationConstants;", "", "<init>", "()V", "KEY_PAYLOAD_DEEPLINK", "", "KEY_PAYLOAD_SFMC_DEEPLINK", "KEY_PAYLOAD_MARKETING", "IN_APP_KEY_PAYLOAD_MARKETING", "KEY_PAYLOAD_MARKETING_DETAIL", "KEY_PUSH_SFMC_PROVIDER", "KEY_PUSH_SFMC_PROVIDER_VALUE", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class PushNotificationConstants {

    @NotNull
    public static final PushNotificationConstants INSTANCE = new PushNotificationConstants();

    @NotNull
    public static final String IN_APP_KEY_PAYLOAD_MARKETING = "marketingCode";

    @NotNull
    public static final String KEY_PAYLOAD_DEEPLINK = "deeplink";

    @NotNull
    public static final String KEY_PAYLOAD_MARKETING = "mkt_code";

    @NotNull
    public static final String KEY_PAYLOAD_MARKETING_DETAIL = "mkt_code_detail";

    @NotNull
    public static final String KEY_PAYLOAD_SFMC_DEEPLINK = "_od";

    @NotNull
    public static final String KEY_PUSH_SFMC_PROVIDER = "_sid";

    @NotNull
    public static final String KEY_PUSH_SFMC_PROVIDER_VALUE = "SFMC";

    private PushNotificationConstants() {
    }
}
