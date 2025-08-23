package com.expedia.bookings.androidcommon.sponsoredcontent;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expedia.bookings.privacy.gdpr.tcf.PreferencesKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PrivacyTrackingAllowedProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\u0007H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/sponsoredcontent/PrivacyTrackingAllowedProviderImpl;", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/PrivacyTrackingAllowedProvider;", "persistenceProvider", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;)V", "isAllowed", "", "privacyTrackingAllowed", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class PrivacyTrackingAllowedProviderImpl implements PrivacyTrackingAllowedProvider {
    public static final int $stable = 0;
    private final boolean isAllowed;

    public PrivacyTrackingAllowedProviderImpl(@NotNull PersistenceProvider persistenceProvider) {
        Intrinsics.checkNotNullParameter(persistenceProvider, "persistenceProvider");
        this.isAllowed = persistenceProvider.getBoolean(PreferencesKeys.LEGACY_ADS_ENABLED, true);
    }

    @Override // com.expedia.bookings.androidcommon.sponsoredcontent.PrivacyTrackingAllowedProvider
    /* renamed from: privacyTrackingAllowed, reason: from getter */
    public boolean getIsAllowed() {
        return this.isAllowed;
    }
}
