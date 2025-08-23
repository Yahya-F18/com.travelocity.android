package com.expedia.profile.profilecompleteness;

import com.expedia.util.SystemTimeSource;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qw1.InterfaceC63254a;

/* compiled from: ProfileCompletenessCardDismissManagerImpl.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/profile/profilecompleteness/ProfileCompletenessCardDismissManagerImpl;", "Lqw1/a;", "Lcom/expedia/profile/profilecompleteness/ProfileCompletenessRepo;", "repo", "Lcom/expedia/util/SystemTimeSource;", "systemTimeSource", "<init>", "(Lcom/expedia/profile/profilecompleteness/ProfileCompletenessRepo;Lcom/expedia/util/SystemTimeSource;)V", "", "cardType", "", "dismiss", "(Ljava/lang/String;)V", "", "isDismissed", "(Ljava/lang/String;)Z", "Lcom/expedia/profile/profilecompleteness/ProfileCompletenessRepo;", "Lcom/expedia/util/SystemTimeSource;", "Companion", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ProfileCompletenessCardDismissManagerImpl implements InterfaceC63254a {
    private static final int DISMISSAL_THRESHOLD = 2;

    @NotNull
    private final ProfileCompletenessRepo repo;

    @NotNull
    private final SystemTimeSource systemTimeSource;
    public static final int $stable = 8;
    private static final long DISMISSAL_MILLIS = TimeUnit.DAYS.toMillis(14);

    public ProfileCompletenessCardDismissManagerImpl(@NotNull ProfileCompletenessRepo repo, @NotNull SystemTimeSource systemTimeSource) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(systemTimeSource, "systemTimeSource");
        this.repo = repo;
        this.systemTimeSource = systemTimeSource;
    }

    @Override // qw1.InterfaceC63254a
    public void dismiss(@NotNull String cardType) {
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        long jCurrentTimeMillis = this.systemTimeSource.currentTimeMillis();
        int numberOfDismissal = this.repo.getNumberOfDismissal(cardType) + 1;
        this.repo.putTimestampOfDismissal(cardType, jCurrentTimeMillis);
        this.repo.putNumberOfDismissal(cardType, numberOfDismissal);
    }

    @Override // qw1.InterfaceC63254a
    public boolean isDismissed(@NotNull String cardType) {
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        long dismissalTimestamp = this.repo.getDismissalTimestamp(cardType);
        return (this.repo.getNumberOfDismissal(cardType) >= 2) || ((this.systemTimeSource.currentTimeMillis() > (dismissalTimestamp + DISMISSAL_MILLIS) ? 1 : (this.systemTimeSource.currentTimeMillis() == (dismissalTimestamp + DISMISSAL_MILLIS) ? 0 : -1)) < 0);
    }
}
