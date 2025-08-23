package com.expedia.profile.profilecompleteness;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileCompletenessRepo.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/profile/profilecompleteness/ProfileCompletenessRepoImpl;", "Lcom/expedia/profile/profilecompleteness/ProfileCompletenessRepo;", "persistenceProvider", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;)V", "putTimestampOfDismissal", "", "cardType", "", "timestamp", "", "getDismissalTimestamp", "putNumberOfDismissal", "numberOfTimes", "", "getNumberOfDismissal", "lastDismissTimestampKey", "numberOfTimesKey", "Companion", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ProfileCompletenessRepoImpl implements ProfileCompletenessRepo {

    @NotNull
    private static final String DISMISSAL_TIMESTAMP_KEY = "DISMISSAL_TIMESTAMP";

    @NotNull
    private static final String NUMBER_OF_DISMISSAL_KEY = "NUMBER_OF_DISMISSAL";

    @NotNull
    private final PersistenceProvider persistenceProvider;
    public static final int $stable = 8;

    public ProfileCompletenessRepoImpl(@NotNull PersistenceProvider persistenceProvider) {
        Intrinsics.checkNotNullParameter(persistenceProvider, "persistenceProvider");
        this.persistenceProvider = persistenceProvider;
    }

    private final String lastDismissTimestampKey(String cardType) {
        return cardType + "_DISMISSAL_TIMESTAMP";
    }

    private final String numberOfTimesKey(String cardType) {
        return cardType + "_NUMBER_OF_DISMISSAL";
    }

    @Override // com.expedia.profile.profilecompleteness.ProfileCompletenessRepo
    public long getDismissalTimestamp(@NotNull String cardType) {
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        return this.persistenceProvider.getLong(lastDismissTimestampKey(cardType), 0L);
    }

    @Override // com.expedia.profile.profilecompleteness.ProfileCompletenessRepo
    public int getNumberOfDismissal(@NotNull String cardType) {
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        return this.persistenceProvider.getInt(numberOfTimesKey(cardType), 0);
    }

    @Override // com.expedia.profile.profilecompleteness.ProfileCompletenessRepo
    public void putNumberOfDismissal(@NotNull String cardType, int numberOfTimes) {
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        this.persistenceProvider.putInt(numberOfTimesKey(cardType), numberOfTimes);
    }

    @Override // com.expedia.profile.profilecompleteness.ProfileCompletenessRepo
    public void putTimestampOfDismissal(@NotNull String cardType, long timestamp) {
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        this.persistenceProvider.putLong(lastDismissTimestampKey(cardType), timestamp);
    }
}
