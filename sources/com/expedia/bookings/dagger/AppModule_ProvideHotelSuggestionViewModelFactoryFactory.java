package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.search.suggestion.BaseSuggestionViewModel;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import kotlin.jvm.functions.Function0;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideHotelSuggestionViewModelFactoryFactory implements InterfaceC86007c<Function0<BaseSuggestionViewModel>> {
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public AppModule_ProvideHotelSuggestionViewModelFactoryFactory(InterfaceC83974a<StringSource> interfaceC83974a) {
        this.stringSourceProvider = interfaceC83974a;
    }

    public static AppModule_ProvideHotelSuggestionViewModelFactoryFactory create(InterfaceC83974a<StringSource> interfaceC83974a) {
        return new AppModule_ProvideHotelSuggestionViewModelFactoryFactory(interfaceC83974a);
    }

    public static Function0<BaseSuggestionViewModel> provideHotelSuggestionViewModelFactory(StringSource stringSource) {
        return (Function0) C86010f.m270122e(AppModule.INSTANCE.provideHotelSuggestionViewModelFactory(stringSource));
    }

    @Override // xt3.InterfaceC83974a
    public Function0<BaseSuggestionViewModel> get() {
        return provideHotelSuggestionViewModelFactory(this.stringSourceProvider.get());
    }
}
