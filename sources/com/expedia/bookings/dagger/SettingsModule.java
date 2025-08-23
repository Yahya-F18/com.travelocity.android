package com.expedia.bookings.dagger;

import androidx.appcompat.app.AbstractC1565g;
import androidx.view.AbstractC4086d1;
import com.expedia.bookings.account.ClearSearchAndSavedData;
import com.expedia.bookings.analytics.UISPrimeUserTraceIdFetcher;
import com.expedia.bookings.analytics.UISPrimeUserTraceIdFetcherImpl;
import com.expedia.bookings.androidcommon.Clearable;
import com.expedia.bookings.androidcommon.dagger.ViewModelKey;
import com.expedia.bookings.tracking.ClearRecentSearchesTracking;
import com.expedia.bookings.utils.CountrySelectDialogBuilderImpl;
import com.expedia.profile.settings.CountrySelectDialogBuilder;
import com.expedia.profile.settings.IClearRecentSearchesTracking;
import com.expedia.profile.settings.SettingsActivityViewModel;
import com.expedia.profile.settings.SettingsFragmentViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: SettingsModule.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J\u0019\u0010\u0006\u001a\u0013\u0012\t\u0012\u00070\b¢\u0006\u0002\b\t\u0012\u0004\u0012\u00020\n0\u0007H\u0007¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/dagger/SettingsModule;", "", "<init>", "()V", "provide", "Lcom/expedia/profile/settings/IClearRecentSearchesTracking;", "provideThemeDelegate", "Lkotlin/Function1;", "", "Lkotlin/jvm/JvmSuppressWildcards;", "", "Declarations", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SettingsModule {
    public static final int $stable = 0;

    /* compiled from: SettingsModule.kt */
    @Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0007H'¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH'¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0010H'¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0014H'¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/dagger/SettingsModule$Declarations;", "", "Lcom/expedia/bookings/account/ClearSearchAndSavedData;", "impl", "Lcom/expedia/bookings/androidcommon/Clearable;", "bindsClearSearchAndSavedDataSource", "(Lcom/expedia/bookings/account/ClearSearchAndSavedData;)Lcom/expedia/bookings/androidcommon/Clearable;", "Lcom/expedia/bookings/analytics/UISPrimeUserTraceIdFetcherImpl;", "Lcom/expedia/bookings/analytics/UISPrimeUserTraceIdFetcher;", "bindsUISPrimeUserTraceIdFetcherSource", "(Lcom/expedia/bookings/analytics/UISPrimeUserTraceIdFetcherImpl;)Lcom/expedia/bookings/analytics/UISPrimeUserTraceIdFetcher;", "Lcom/expedia/bookings/utils/CountrySelectDialogBuilderImpl;", "provider", "Lcom/expedia/profile/settings/CountrySelectDialogBuilder;", "bindsCountrySelectorDialogBuilder", "(Lcom/expedia/bookings/utils/CountrySelectDialogBuilderImpl;)Lcom/expedia/profile/settings/CountrySelectDialogBuilder;", "Lcom/expedia/profile/settings/SettingsActivityViewModel;", "Landroidx/lifecycle/d1;", "provideSettingsActivityViewModel", "(Lcom/expedia/profile/settings/SettingsActivityViewModel;)Landroidx/lifecycle/d1;", "Lcom/expedia/profile/settings/SettingsFragmentViewModel;", "provideSettingsFragmentViewModel", "(Lcom/expedia/profile/settings/SettingsFragmentViewModel;)Landroidx/lifecycle/d1;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Declarations {
        @NotNull
        Clearable bindsClearSearchAndSavedDataSource(@NotNull ClearSearchAndSavedData impl);

        @NotNull
        CountrySelectDialogBuilder bindsCountrySelectorDialogBuilder(@NotNull CountrySelectDialogBuilderImpl provider);

        @NotNull
        UISPrimeUserTraceIdFetcher bindsUISPrimeUserTraceIdFetcherSource(@NotNull UISPrimeUserTraceIdFetcherImpl impl);

        @ViewModelKey(SettingsActivityViewModel.class)
        @NotNull
        AbstractC4086d1 provideSettingsActivityViewModel(@NotNull SettingsActivityViewModel impl);

        @ViewModelKey(SettingsFragmentViewModel.class)
        @NotNull
        AbstractC4086d1 provideSettingsFragmentViewModel(@NotNull SettingsFragmentViewModel impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit provideThemeDelegate$lambda$0(int i14) {
        AbstractC1565g.m5039S(i14);
        return Unit.f159932a;
    }

    @NotNull
    public final IClearRecentSearchesTracking provide() {
        return ClearRecentSearchesTracking.INSTANCE;
    }

    @NotNull
    public final Function1<Integer, Unit> provideThemeDelegate() {
        return new Function1() { // from class: com.expedia.bookings.dagger.x
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SettingsModule.provideThemeDelegate$lambda$0(((Integer) obj).intValue());
            }
        };
    }
}
