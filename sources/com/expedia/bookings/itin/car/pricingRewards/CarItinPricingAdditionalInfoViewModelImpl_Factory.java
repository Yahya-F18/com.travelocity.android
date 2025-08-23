package com.expedia.bookings.itin.car.pricingRewards;

import androidx.view.InterfaceC4149x;
import com.expedia.bookings.androidcommon.utils.WebViewLauncher;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.helpers.GuestAndSharedHelper;
import com.expedia.bookings.itin.tripstore.ItinRepoInterface;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.utils.ITripTextUtil;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import vt3.C78331a;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CarItinPricingAdditionalInfoViewModelImpl_Factory implements InterfaceC86007c<CarItinPricingAdditionalInfoViewModelImpl> {
    private final InterfaceC83974a<GuestAndSharedHelper> guestAndSharedHelperProvider;
    private final InterfaceC83974a<ItinIdentifier> identifierProvider;
    private final InterfaceC83974a<ItinRepoInterface> itinRepoProvider;
    private final InterfaceC83974a<C78331a<Itin>> itinSubjectProvider;
    private final InterfaceC83974a<InterfaceC4149x> lifecycleOwnerProvider;
    private final InterfaceC83974a<StringSource> stringsProvider;
    private final InterfaceC83974a<ITripTextUtil> tripTextUtilProvider;
    private final InterfaceC83974a<WebViewLauncher> webViewLauncherProvider;

    public CarItinPricingAdditionalInfoViewModelImpl_Factory(InterfaceC83974a<InterfaceC4149x> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<ItinRepoInterface> interfaceC83974a3, InterfaceC83974a<ItinIdentifier> interfaceC83974a4, InterfaceC83974a<C78331a<Itin>> interfaceC83974a5, InterfaceC83974a<WebViewLauncher> interfaceC83974a6, InterfaceC83974a<GuestAndSharedHelper> interfaceC83974a7, InterfaceC83974a<ITripTextUtil> interfaceC83974a8) {
        this.lifecycleOwnerProvider = interfaceC83974a;
        this.stringsProvider = interfaceC83974a2;
        this.itinRepoProvider = interfaceC83974a3;
        this.identifierProvider = interfaceC83974a4;
        this.itinSubjectProvider = interfaceC83974a5;
        this.webViewLauncherProvider = interfaceC83974a6;
        this.guestAndSharedHelperProvider = interfaceC83974a7;
        this.tripTextUtilProvider = interfaceC83974a8;
    }

    public static CarItinPricingAdditionalInfoViewModelImpl_Factory create(InterfaceC83974a<InterfaceC4149x> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<ItinRepoInterface> interfaceC83974a3, InterfaceC83974a<ItinIdentifier> interfaceC83974a4, InterfaceC83974a<C78331a<Itin>> interfaceC83974a5, InterfaceC83974a<WebViewLauncher> interfaceC83974a6, InterfaceC83974a<GuestAndSharedHelper> interfaceC83974a7, InterfaceC83974a<ITripTextUtil> interfaceC83974a8) {
        return new CarItinPricingAdditionalInfoViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static CarItinPricingAdditionalInfoViewModelImpl newInstance(InterfaceC4149x interfaceC4149x, StringSource stringSource, ItinRepoInterface itinRepoInterface, ItinIdentifier itinIdentifier, C78331a<Itin> c78331a, WebViewLauncher webViewLauncher, GuestAndSharedHelper guestAndSharedHelper, ITripTextUtil iTripTextUtil) {
        return new CarItinPricingAdditionalInfoViewModelImpl(interfaceC4149x, stringSource, itinRepoInterface, itinIdentifier, c78331a, webViewLauncher, guestAndSharedHelper, iTripTextUtil);
    }

    @Override // xt3.InterfaceC83974a
    public CarItinPricingAdditionalInfoViewModelImpl get() {
        return newInstance(this.lifecycleOwnerProvider.get(), this.stringsProvider.get(), this.itinRepoProvider.get(), this.identifierProvider.get(), this.itinSubjectProvider.get(), this.webViewLauncherProvider.get(), this.guestAndSharedHelperProvider.get(), this.tripTextUtilProvider.get());
    }
}
