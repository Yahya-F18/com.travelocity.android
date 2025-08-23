package com.expedia.account.signin.viewmodel;

import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.features.Features;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreateAccountLayoutViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\n\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/account/signin/viewmodel/CreateAccountLayoutViewModel;", "", "createAccountConsentViewModel", "Lcom/expedia/account/signin/viewmodel/CreateAccountConsentViewModel;", "featureSource", "Lcom/expedia/bookings/features/FeatureSource;", "<init>", "(Lcom/expedia/account/signin/viewmodel/CreateAccountConsentViewModel;Lcom/expedia/bookings/features/FeatureSource;)V", "getCreateAccountConsentViewModel", "()Lcom/expedia/account/signin/viewmodel/CreateAccountConsentViewModel;", "shouldShowConsentBoxes", "", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class CreateAccountLayoutViewModel {
    public static final int $stable = 8;

    @NotNull
    private final CreateAccountConsentViewModel createAccountConsentViewModel;

    @NotNull
    private final FeatureSource featureSource;

    public CreateAccountLayoutViewModel(@NotNull CreateAccountConsentViewModel createAccountConsentViewModel, @NotNull FeatureSource featureSource) {
        Intrinsics.checkNotNullParameter(createAccountConsentViewModel, "createAccountConsentViewModel");
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        this.createAccountConsentViewModel = createAccountConsentViewModel;
        this.featureSource = featureSource;
    }

    @NotNull
    public final CreateAccountConsentViewModel getCreateAccountConsentViewModel() {
        return this.createAccountConsentViewModel;
    }

    public final boolean shouldShowConsentBoxes() {
        return this.featureSource.isFeatureEnabled(Features.INSTANCE.getAll().getLegalConsentForKrPOS());
    }
}
