package com.expedia.bookings.dagger;

import android.content.Intent;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifierGsonParserInterface;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideItinIdentifier$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10933xba43629c implements InterfaceC86007c<ItinIdentifier> {
    private final InterfaceC83974a<Intent> intentProvider;
    private final ItinScreenModule module;
    private final InterfaceC83974a<ItinIdentifierGsonParserInterface> parserProvider;

    public C10933xba43629c(ItinScreenModule itinScreenModule, InterfaceC83974a<ItinIdentifierGsonParserInterface> interfaceC83974a, InterfaceC83974a<Intent> interfaceC83974a2) {
        this.module = itinScreenModule;
        this.parserProvider = interfaceC83974a;
        this.intentProvider = interfaceC83974a2;
    }

    public static C10933xba43629c create(ItinScreenModule itinScreenModule, InterfaceC83974a<ItinIdentifierGsonParserInterface> interfaceC83974a, InterfaceC83974a<Intent> interfaceC83974a2) {
        return new C10933xba43629c(itinScreenModule, interfaceC83974a, interfaceC83974a2);
    }

    public static ItinIdentifier provideItinIdentifier$project_travelocityRelease(ItinScreenModule itinScreenModule, ItinIdentifierGsonParserInterface itinIdentifierGsonParserInterface, Intent intent) {
        return (ItinIdentifier) C86010f.m270122e(itinScreenModule.provideItinIdentifier$project_travelocityRelease(itinIdentifierGsonParserInterface, intent));
    }

    @Override // xt3.InterfaceC83974a
    public ItinIdentifier get() {
        return provideItinIdentifier$project_travelocityRelease(this.module, this.parserProvider.get(), this.intentProvider.get());
    }
}
