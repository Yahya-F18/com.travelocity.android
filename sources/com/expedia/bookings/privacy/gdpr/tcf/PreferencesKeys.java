package com.expedia.bookings.privacy.gdpr.tcf;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p278h4.AbstractC31320d;
import p278h4.C31322f;

/* compiled from: GdprConsentManagerImpl.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\tR\u0014\u0010\r\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/privacy/gdpr/tcf/PreferencesKeys;", "", "<init>", "()V", "Lh4/d$a;", "", "TC_STRING", "Lh4/d$a;", "getTC_STRING", "()Lh4/d$a;", "", "ADS_ENABLED", "getADS_ENABLED", "LEGACY_ADS_ENABLED", "Ljava/lang/String;", PreferencesKeys.GDPR_CONSENT_TIME, "TARGETING_ENABLED", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
final class PreferencesKeys {

    @NotNull
    public static final String GDPR_CONSENT_TIME = "GDPR_CONSENT_TIME";

    @NotNull
    public static final String LEGACY_ADS_ENABLED = "ADVERTISING_ALLOWED";

    @NotNull
    public static final String TARGETING_ENABLED = "TARGETING_ENABLED";

    @NotNull
    public static final PreferencesKeys INSTANCE = new PreferencesKeys();

    @NotNull
    private static final AbstractC31320d.a<String> TC_STRING = C31322f.m93334f("TC_STRING");

    @NotNull
    private static final AbstractC31320d.a<Boolean> ADS_ENABLED = C31322f.m93329a("ADS_ENABLED");

    private PreferencesKeys() {
    }

    @NotNull
    public final AbstractC31320d.a<Boolean> getADS_ENABLED() {
        return ADS_ENABLED;
    }

    @NotNull
    public final AbstractC31320d.a<String> getTC_STRING() {
        return TC_STRING;
    }
}
