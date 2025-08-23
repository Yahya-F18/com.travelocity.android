package com.expedia.bookings.privacy.gdpr.consent;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expedia.bookings.privacy.gdpr.tcf.PreferencesKeys;
import com.expedia.bookings.utils.DateTimeSource;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GdprConsentRepo.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/privacy/gdpr/consent/GdprConsentRepoImpl;", "Lcom/expedia/bookings/privacy/gdpr/consent/GdprConsentRepo;", "persistenceProvider", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "dateTimeSource", "Lcom/expedia/bookings/utils/DateTimeSource;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;Lcom/expedia/bookings/utils/DateTimeSource;)V", "gdprExpirationTime", "", "hasConsented", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class GdprConsentRepoImpl implements GdprConsentRepo {
    public static final int $stable = 8;

    @NotNull
    private final DateTimeSource dateTimeSource;
    private final long gdprExpirationTime;

    @NotNull
    private final PersistenceProvider persistenceProvider;

    public GdprConsentRepoImpl(@NotNull PersistenceProvider persistenceProvider, @NotNull DateTimeSource dateTimeSource) {
        Intrinsics.checkNotNullParameter(persistenceProvider, "persistenceProvider");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        this.persistenceProvider = persistenceProvider;
        this.dateTimeSource = dateTimeSource;
        this.gdprExpirationTime = TimeUnit.DAYS.toMillis(365L);
    }

    @Override // com.expedia.bookings.privacy.gdpr.consent.GdprConsentRepo
    public boolean hasConsented() {
        return this.persistenceProvider.getLong(PreferencesKeys.GDPR_CONSENT_TIME, 0L) + this.gdprExpirationTime > this.dateTimeSource.now().getMillis();
    }
}
