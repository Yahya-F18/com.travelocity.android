package com.expedia.creditcard.analytics;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardTrackingConstants.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/creditcard/analytics/CreditCardTrackingConstants;", "", "<init>", "()V", "LANDING_EVENT_CATEGORY", "", "LANDING_PAGE_NAME", "WALLET_COMPONENT_NAME", "WALLET_APPLICATION_PAGE_NAME", "WALLET_CHECKOUT_PAGE_NAME", "credit-card_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CreditCardTrackingConstants {
    public static final int $stable = 0;

    @NotNull
    public static final CreditCardTrackingConstants INSTANCE = new CreditCardTrackingConstants();

    @NotNull
    public static final String LANDING_EVENT_CATEGORY = "landing";

    @NotNull
    public static final String LANDING_PAGE_NAME = "One Key Credit Card Landing";

    @NotNull
    public static final String WALLET_APPLICATION_PAGE_NAME = "Pillar Page";

    @NotNull
    public static final String WALLET_CHECKOUT_PAGE_NAME = "Booking Form";

    @NotNull
    public static final String WALLET_COMPONENT_NAME = "Google Pay";

    private CreditCardTrackingConstants() {
    }
}
