package com.expedia.flights.fdo.p115di;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.androidcommon.dagger.ViewModelKey;
import com.expedia.flights.fdo.data.JourneySummaryDetailsRepositoryImpl;
import com.expedia.flights.fdo.domain.JourneySummaryDetailsRepository;
import com.expedia.flights.fdo.presentation.JourneySummaryDetailsViewModel;
import com.expedia.flights.fdo.presentation.JourneySummaryDetailsViewModelImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q32.C61915b;

/* compiled from: JourneySummaryDetailsModule.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/flights/fdo/di/JourneySummaryDetailsModule;", "", "<init>", "()V", "Lcom/expedia/flights/fdo/presentation/JourneySummaryDetailsViewModelImpl;", "impl", "Landroidx/lifecycle/d1;", "provideJourneySummaryDetailsViewModel", "(Lcom/expedia/flights/fdo/presentation/JourneySummaryDetailsViewModelImpl;)Landroidx/lifecycle/d1;", "Lcom/expedia/flights/fdo/data/JourneySummaryDetailsRepositoryImpl;", "journeySummaryRepositoryImpl", "Lcom/expedia/flights/fdo/domain/JourneySummaryDetailsRepository;", "flightJourneySummaryRepository", "(Lcom/expedia/flights/fdo/data/JourneySummaryDetailsRepositoryImpl;)Lcom/expedia/flights/fdo/domain/JourneySummaryDetailsRepository;", "Lq32/b;", "flightDetailFISMapper", "()Lq32/b;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class JourneySummaryDetailsModule {
    public static final int $stable = 0;

    @NotNull
    public final C61915b flightDetailFISMapper() {
        return new C61915b();
    }

    @NotNull
    public final JourneySummaryDetailsRepository flightJourneySummaryRepository(@NotNull JourneySummaryDetailsRepositoryImpl journeySummaryRepositoryImpl) {
        Intrinsics.checkNotNullParameter(journeySummaryRepositoryImpl, "journeySummaryRepositoryImpl");
        return journeySummaryRepositoryImpl;
    }

    @ViewModelKey(JourneySummaryDetailsViewModel.class)
    @NotNull
    public final AbstractC4086d1 provideJourneySummaryDetailsViewModel(@NotNull JourneySummaryDetailsViewModelImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
