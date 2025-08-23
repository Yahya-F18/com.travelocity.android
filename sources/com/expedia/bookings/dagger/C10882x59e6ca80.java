package com.expedia.bookings.dagger;

import androidx.appcompat.app.AppCompatActivity;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifierGsonParserInterface;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideItinIdentifier$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10882x59e6ca80 implements InterfaceC86007c<ItinIdentifier> {
    private final InterfaceC83974a<AppCompatActivity> appCompatActivityProvider;
    private final ItinConfirmationScreenModule module;
    private final InterfaceC83974a<ItinIdentifierGsonParserInterface> parserProvider;

    public C10882x59e6ca80(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinIdentifierGsonParserInterface> interfaceC83974a, InterfaceC83974a<AppCompatActivity> interfaceC83974a2) {
        this.module = itinConfirmationScreenModule;
        this.parserProvider = interfaceC83974a;
        this.appCompatActivityProvider = interfaceC83974a2;
    }

    public static C10882x59e6ca80 create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinIdentifierGsonParserInterface> interfaceC83974a, InterfaceC83974a<AppCompatActivity> interfaceC83974a2) {
        return new C10882x59e6ca80(itinConfirmationScreenModule, interfaceC83974a, interfaceC83974a2);
    }

    public static ItinIdentifier provideItinIdentifier$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, ItinIdentifierGsonParserInterface itinIdentifierGsonParserInterface, AppCompatActivity appCompatActivity) {
        return (ItinIdentifier) C86010f.m270122e(itinConfirmationScreenModule.provideItinIdentifier$trips_release(itinIdentifierGsonParserInterface, appCompatActivity));
    }

    @Override // xt3.InterfaceC83974a
    public ItinIdentifier get() {
        return provideItinIdentifier$trips_release(this.module, this.parserProvider.get(), this.appCompatActivityProvider.get());
    }
}
