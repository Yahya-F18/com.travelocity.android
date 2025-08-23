package com.expedia.wallet;

import androidx.fragment.app.FragmentActivity;
import com.expedia.wallet.domain.mapper.PaymentMapper;
import com.expedia.wallet.domain.utils.Base64Encoder;
import com.expedia.wallet.domain.utils.WalletResultCallback;
import xt3.InterfaceC83974a;

/* renamed from: com.expedia.wallet.GoogleWalletManager_Factory, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C90399GoogleWalletManager_Factory {
    private final InterfaceC83974a<Base64Encoder> base64EncoderProvider;
    private final InterfaceC83974a<PaymentMapper> paymentMapperProvider;

    public C90399GoogleWalletManager_Factory(InterfaceC83974a<PaymentMapper> interfaceC83974a, InterfaceC83974a<Base64Encoder> interfaceC83974a2) {
        this.paymentMapperProvider = interfaceC83974a;
        this.base64EncoderProvider = interfaceC83974a2;
    }

    public static C90399GoogleWalletManager_Factory create(InterfaceC83974a<PaymentMapper> interfaceC83974a, InterfaceC83974a<Base64Encoder> interfaceC83974a2) {
        return new C90399GoogleWalletManager_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static GoogleWalletManager newInstance(FragmentActivity fragmentActivity, WalletResultCallback walletResultCallback, PaymentMapper paymentMapper, Base64Encoder base64Encoder) {
        return new GoogleWalletManager(fragmentActivity, walletResultCallback, paymentMapper, base64Encoder);
    }

    public GoogleWalletManager get(FragmentActivity fragmentActivity, WalletResultCallback walletResultCallback) {
        return newInstance(fragmentActivity, walletResultCallback, this.paymentMapperProvider.get(), this.base64EncoderProvider.get());
    }
}
