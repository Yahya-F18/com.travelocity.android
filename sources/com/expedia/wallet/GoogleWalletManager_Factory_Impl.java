package com.expedia.wallet;

import androidx.fragment.app.FragmentActivity;
import com.expedia.wallet.GoogleWalletManager;
import com.expedia.wallet.domain.utils.WalletResultCallback;
import xt3.InterfaceC83974a;
import yr3.C86008d;
import yr3.InterfaceC86011g;

/* loaded from: classes6.dex */
public final class GoogleWalletManager_Factory_Impl implements GoogleWalletManager.Factory {
    private final C90399GoogleWalletManager_Factory delegateFactory;

    public GoogleWalletManager_Factory_Impl(C90399GoogleWalletManager_Factory c90399GoogleWalletManager_Factory) {
        this.delegateFactory = c90399GoogleWalletManager_Factory;
    }

    public static InterfaceC86011g<GoogleWalletManager.Factory> createFactoryProvider(C90399GoogleWalletManager_Factory c90399GoogleWalletManager_Factory) {
        return C86008d.m270113a(new GoogleWalletManager_Factory_Impl(c90399GoogleWalletManager_Factory));
    }

    @Override // com.expedia.wallet.GoogleWalletManager.Factory
    public GoogleWalletManager create(FragmentActivity fragmentActivity, WalletResultCallback walletResultCallback) {
        return this.delegateFactory.get(fragmentActivity, walletResultCallback);
    }

    public static InterfaceC83974a<GoogleWalletManager.Factory> create(C90399GoogleWalletManager_Factory c90399GoogleWalletManager_Factory) {
        return C86008d.m270113a(new GoogleWalletManager_Factory_Impl(c90399GoogleWalletManager_Factory));
    }
}
