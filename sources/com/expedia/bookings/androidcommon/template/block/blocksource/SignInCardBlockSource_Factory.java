package com.expedia.bookings.androidcommon.template.block.blocksource;

import com.expedia.bookings.androidcommon.signin.SignInPromptItemFactory;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.platformfeatures.user.UserState;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SignInCardBlockSource_Factory implements InterfaceC86007c<SignInCardBlockSource> {
    private final InterfaceC83974a<SignInPromptItemFactory> signInPromptItemFactoryProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<UserState> userStateProvider;

    public SignInCardBlockSource_Factory(InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2, InterfaceC83974a<SignInPromptItemFactory> interfaceC83974a3) {
        this.userLoginStateChangeListenerProvider = interfaceC83974a;
        this.userStateProvider = interfaceC83974a2;
        this.signInPromptItemFactoryProvider = interfaceC83974a3;
    }

    public static SignInCardBlockSource_Factory create(InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2, InterfaceC83974a<SignInPromptItemFactory> interfaceC83974a3) {
        return new SignInCardBlockSource_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static SignInCardBlockSource newInstance(UserLoginStateChangeListener userLoginStateChangeListener, UserState userState, SignInPromptItemFactory signInPromptItemFactory) {
        return new SignInCardBlockSource(userLoginStateChangeListener, userState, signInPromptItemFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SignInCardBlockSource get() {
        return newInstance(this.userLoginStateChangeListenerProvider.get(), this.userStateProvider.get(), this.signInPromptItemFactoryProvider.get());
    }
}
