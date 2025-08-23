package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.filters.viewmodel.FilterSearchSuggestionViewModel;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LXFilterModule_ProvideFilterSearchSuggestionViewModelFactory implements InterfaceC86007c<FilterSearchSuggestionViewModel> {

    public static final class InstanceHolder {
        private static final LXFilterModule_ProvideFilterSearchSuggestionViewModelFactory INSTANCE = new LXFilterModule_ProvideFilterSearchSuggestionViewModelFactory();

        private InstanceHolder() {
        }
    }

    public static LXFilterModule_ProvideFilterSearchSuggestionViewModelFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FilterSearchSuggestionViewModel provideFilterSearchSuggestionViewModel() {
        return (FilterSearchSuggestionViewModel) C86010f.m270122e(LXFilterModule.INSTANCE.provideFilterSearchSuggestionViewModel());
    }

    @Override // xt3.InterfaceC83974a
    public FilterSearchSuggestionViewModel get() {
        return provideFilterSearchSuggestionViewModel();
    }
}
