package com.expedia.bookings.itin.flight.pricingRewards.additionalInfo;

import com.expedia.bookings.androidcommon.utils.WebViewLauncher;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import vt3.C78331a;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.itin.flight.pricingRewards.additionalInfo.FlightItinPricingRewardsAdditionalInfoDialogFragmentViewModelImpl_Factory */
/* loaded from: classes4.dex */
public final class C11499xae7623a4 implements InterfaceC86007c<C11498x15aebcf9> {
    private final InterfaceC83974a<ItinIdentifier> identifierProvider;
    private final InterfaceC83974a<C78331a<Itin>> itinSubjectProvider;
    private final InterfaceC83974a<StringSource> stringProvider;
    private final InterfaceC83974a<WebViewLauncher> webViewLauncherProvider;

    public C11499xae7623a4(InterfaceC83974a<C78331a<Itin>> interfaceC83974a, InterfaceC83974a<ItinIdentifier> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<WebViewLauncher> interfaceC83974a4) {
        this.itinSubjectProvider = interfaceC83974a;
        this.identifierProvider = interfaceC83974a2;
        this.stringProvider = interfaceC83974a3;
        this.webViewLauncherProvider = interfaceC83974a4;
    }

    public static C11499xae7623a4 create(InterfaceC83974a<C78331a<Itin>> interfaceC83974a, InterfaceC83974a<ItinIdentifier> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<WebViewLauncher> interfaceC83974a4) {
        return new C11499xae7623a4(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static C11498x15aebcf9 newInstance(C78331a<Itin> c78331a, ItinIdentifier itinIdentifier, StringSource stringSource, WebViewLauncher webViewLauncher) {
        return new C11498x15aebcf9(c78331a, itinIdentifier, stringSource, webViewLauncher);
    }

    @Override // xt3.InterfaceC83974a
    public C11498x15aebcf9 get() {
        return newInstance(this.itinSubjectProvider.get(), this.identifierProvider.get(), this.stringProvider.get(), this.webViewLauncherProvider.get());
    }
}
