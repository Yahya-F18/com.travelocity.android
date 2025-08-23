package com.expedia.profile.transformer.upComposeElements;

import android.content.pm.PackageInfo;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import java.util.Calendar;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class CopyrightDataProvider_Factory implements InterfaceC86007c<CopyrightDataProvider> {
    private final InterfaceC83974a<String> appNameProvider;
    private final InterfaceC83974a<Calendar> calendarProvider;
    private final InterfaceC83974a<Integer> copyrightTemplateIdProvider;
    private final InterfaceC83974a<IcpInformation> icpProvider;
    private final InterfaceC83974a<String> legalEntityProvider;
    private final InterfaceC83974a<PackageInfo> packageInfoProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public CopyrightDataProvider_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<Integer> interfaceC83974a2, InterfaceC83974a<String> interfaceC83974a3, InterfaceC83974a<IcpInformation> interfaceC83974a4, InterfaceC83974a<String> interfaceC83974a5, InterfaceC83974a<Calendar> interfaceC83974a6, InterfaceC83974a<PackageInfo> interfaceC83974a7) {
        this.stringSourceProvider = interfaceC83974a;
        this.copyrightTemplateIdProvider = interfaceC83974a2;
        this.legalEntityProvider = interfaceC83974a3;
        this.icpProvider = interfaceC83974a4;
        this.appNameProvider = interfaceC83974a5;
        this.calendarProvider = interfaceC83974a6;
        this.packageInfoProvider = interfaceC83974a7;
    }

    public static CopyrightDataProvider_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<Integer> interfaceC83974a2, InterfaceC83974a<String> interfaceC83974a3, InterfaceC83974a<IcpInformation> interfaceC83974a4, InterfaceC83974a<String> interfaceC83974a5, InterfaceC83974a<Calendar> interfaceC83974a6, InterfaceC83974a<PackageInfo> interfaceC83974a7) {
        return new CopyrightDataProvider_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static CopyrightDataProvider newInstance(StringSource stringSource, int i14, String str, IcpInformation icpInformation, String str2, Calendar calendar, PackageInfo packageInfo) {
        return new CopyrightDataProvider(stringSource, i14, str, icpInformation, str2, calendar, packageInfo);
    }

    @Override // xt3.InterfaceC83974a
    public CopyrightDataProvider get() {
        return newInstance(this.stringSourceProvider.get(), this.copyrightTemplateIdProvider.get().intValue(), this.legalEntityProvider.get(), this.icpProvider.get(), this.appNameProvider.get(), this.calendarProvider.get(), this.packageInfoProvider.get());
    }
}
