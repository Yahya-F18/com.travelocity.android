package com.expedia.account.signin.viewmodel;

import com.expedia.account.util.ClickableSpanUtil;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class CreateAccountConsentViewModel_Factory implements InterfaceC86007c<CreateAccountConsentViewModel> {
    private final InterfaceC83974a<BrandNameSource> brandNameSourceProvider;
    private final InterfaceC83974a<ClickableSpanUtil> clickableSpanUtilProvider;
    private final InterfaceC83974a<IPOSInfoProvider> posIPOSInfoProvider;

    public CreateAccountConsentViewModel_Factory(InterfaceC83974a<IPOSInfoProvider> interfaceC83974a, InterfaceC83974a<ClickableSpanUtil> interfaceC83974a2, InterfaceC83974a<BrandNameSource> interfaceC83974a3) {
        this.posIPOSInfoProvider = interfaceC83974a;
        this.clickableSpanUtilProvider = interfaceC83974a2;
        this.brandNameSourceProvider = interfaceC83974a3;
    }

    public static CreateAccountConsentViewModel_Factory create(InterfaceC83974a<IPOSInfoProvider> interfaceC83974a, InterfaceC83974a<ClickableSpanUtil> interfaceC83974a2, InterfaceC83974a<BrandNameSource> interfaceC83974a3) {
        return new CreateAccountConsentViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static CreateAccountConsentViewModel newInstance(IPOSInfoProvider iPOSInfoProvider, ClickableSpanUtil clickableSpanUtil, BrandNameSource brandNameSource) {
        return new CreateAccountConsentViewModel(iPOSInfoProvider, clickableSpanUtil, brandNameSource);
    }

    @Override // xt3.InterfaceC83974a
    public CreateAccountConsentViewModel get() {
        return newInstance(this.posIPOSInfoProvider.get(), this.clickableSpanUtilProvider.get(), this.brandNameSourceProvider.get());
    }
}
