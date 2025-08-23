package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.aiagent.chatgpt.NavigateToChatGptActionHandler;
import com.expedia.bookings.chatgpt.NavigateToChatGptActionHandlerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideNavigateToChatGptActionHandlerFactory implements InterfaceC86007c<NavigateToChatGptActionHandler> {
    private final InterfaceC83974a<NavigateToChatGptActionHandlerImpl> implProvider;

    public AppModule_ProvideNavigateToChatGptActionHandlerFactory(InterfaceC83974a<NavigateToChatGptActionHandlerImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideNavigateToChatGptActionHandlerFactory create(InterfaceC83974a<NavigateToChatGptActionHandlerImpl> interfaceC83974a) {
        return new AppModule_ProvideNavigateToChatGptActionHandlerFactory(interfaceC83974a);
    }

    public static NavigateToChatGptActionHandler provideNavigateToChatGptActionHandler(NavigateToChatGptActionHandlerImpl navigateToChatGptActionHandlerImpl) {
        return (NavigateToChatGptActionHandler) C86010f.m270122e(AppModule.INSTANCE.provideNavigateToChatGptActionHandler(navigateToChatGptActionHandlerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public NavigateToChatGptActionHandler get() {
        return provideNavigateToChatGptActionHandler(this.implProvider.get());
    }
}
