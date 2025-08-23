package com.expedia.profile.affiliates;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliateAccountDashBoardRepository.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\b\nJ\r\u0010\u000b\u001a\u00020\tH\u0000¢\u0006\u0002\b\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/profile/affiliates/AffiliateAccountDashBoardRepository;", "", "persistenceProvider", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;)V", "setDashBoardQualtricsSurveyValue", "", "value", "", "setDashBoardQualtricsSurveyValue$profile_release", "getDashBoardQualtricsSurveyValue", "getDashBoardQualtricsSurveyValue$profile_release", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class AffiliateAccountDashBoardRepository {
    public static final int $stable = 8;

    @NotNull
    private PersistenceProvider persistenceProvider;

    public AffiliateAccountDashBoardRepository(@NotNull PersistenceProvider persistenceProvider) {
        Intrinsics.checkNotNullParameter(persistenceProvider, "persistenceProvider");
        this.persistenceProvider = persistenceProvider;
    }

    public final boolean getDashBoardQualtricsSurveyValue$profile_release() {
        return this.persistenceProvider.getBoolean(ConstantKt.DASHBOARD_QUALTRICS_SURVEY, false);
    }

    public final void setDashBoardQualtricsSurveyValue$profile_release(boolean value) {
        this.persistenceProvider.putBoolean(ConstantKt.DASHBOARD_QUALTRICS_SURVEY, value);
    }
}
