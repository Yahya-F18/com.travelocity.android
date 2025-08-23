package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.composer.OneIdentityAnnouncementBannerComposer;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import com.expedia.bookings.utils.inflater.EGLayoutInflater;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideOKPrenotifBannerDelegateFactory */
/* loaded from: classes4.dex */
public final class C10892x65380b51 implements InterfaceC86007c<IViewAdapterDelegate> {
    private final InterfaceC83974a<OneIdentityAnnouncementBannerComposer> bannerComposerProvider;
    private final InterfaceC83974a<BrandNameSource> brandNameSourceProvider;
    private final InterfaceC83974a<EGLayoutInflater> inflaterSourceProvider;
    private final ItinConfirmationScreenModule module;
    private final InterfaceC83974a<EGWebViewLauncher> webViewLauncherProvider;

    public C10892x65380b51(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<BrandNameSource> interfaceC83974a, InterfaceC83974a<EGLayoutInflater> interfaceC83974a2, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a3, InterfaceC83974a<OneIdentityAnnouncementBannerComposer> interfaceC83974a4) {
        this.module = itinConfirmationScreenModule;
        this.brandNameSourceProvider = interfaceC83974a;
        this.inflaterSourceProvider = interfaceC83974a2;
        this.webViewLauncherProvider = interfaceC83974a3;
        this.bannerComposerProvider = interfaceC83974a4;
    }

    public static C10892x65380b51 create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<BrandNameSource> interfaceC83974a, InterfaceC83974a<EGLayoutInflater> interfaceC83974a2, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a3, InterfaceC83974a<OneIdentityAnnouncementBannerComposer> interfaceC83974a4) {
        return new C10892x65380b51(itinConfirmationScreenModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static IViewAdapterDelegate provideOKPrenotifBannerDelegate(ItinConfirmationScreenModule itinConfirmationScreenModule, BrandNameSource brandNameSource, EGLayoutInflater eGLayoutInflater, EGWebViewLauncher eGWebViewLauncher, OneIdentityAnnouncementBannerComposer oneIdentityAnnouncementBannerComposer) {
        return (IViewAdapterDelegate) C86010f.m270122e(itinConfirmationScreenModule.provideOKPrenotifBannerDelegate(brandNameSource, eGLayoutInflater, eGWebViewLauncher, oneIdentityAnnouncementBannerComposer));
    }

    @Override // xt3.InterfaceC83974a
    public IViewAdapterDelegate get() {
        return provideOKPrenotifBannerDelegate(this.module, this.brandNameSourceProvider.get(), this.inflaterSourceProvider.get(), this.webViewLauncherProvider.get(), this.bannerComposerProvider.get());
    }
}
