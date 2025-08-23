package com.expedia.bookings.androidcommon.download;

import android.app.DownloadManager;
import android.content.Context;
import android.net.Uri;
import com.expedia.bookings.androidcommon.utils.UriProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.utils.ICookieManager;
import java.io.File;
import kotlin.jvm.functions.Function2;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class DownloadFileHelper_Factory implements InterfaceC86007c<DownloadFileHelper> {
    private final InterfaceC83974a<ICookieManager> androidCookiesProvider;
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<DownloadManager> downloadManagerProvider;
    private final InterfaceC83974a<Function2<String, File, Uri>> fileProvider;
    private final InterfaceC83974a<StringSource> stringProvider;
    private final InterfaceC83974a<UriProvider> uriProvider;

    public DownloadFileHelper_Factory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<UriProvider> interfaceC83974a2, InterfaceC83974a<DownloadManager> interfaceC83974a3, InterfaceC83974a<Function2<String, File, Uri>> interfaceC83974a4, InterfaceC83974a<StringSource> interfaceC83974a5, InterfaceC83974a<ICookieManager> interfaceC83974a6) {
        this.contextProvider = interfaceC83974a;
        this.uriProvider = interfaceC83974a2;
        this.downloadManagerProvider = interfaceC83974a3;
        this.fileProvider = interfaceC83974a4;
        this.stringProvider = interfaceC83974a5;
        this.androidCookiesProvider = interfaceC83974a6;
    }

    public static DownloadFileHelper_Factory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<UriProvider> interfaceC83974a2, InterfaceC83974a<DownloadManager> interfaceC83974a3, InterfaceC83974a<Function2<String, File, Uri>> interfaceC83974a4, InterfaceC83974a<StringSource> interfaceC83974a5, InterfaceC83974a<ICookieManager> interfaceC83974a6) {
        return new DownloadFileHelper_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static DownloadFileHelper newInstance(Context context, UriProvider uriProvider, DownloadManager downloadManager, Function2<String, File, Uri> function2, StringSource stringSource, ICookieManager iCookieManager) {
        return new DownloadFileHelper(context, uriProvider, downloadManager, function2, stringSource, iCookieManager);
    }

    @Override // xt3.InterfaceC83974a
    public DownloadFileHelper get() {
        return newInstance(this.contextProvider.get(), this.uriProvider.get(), this.downloadManagerProvider.get(), this.fileProvider.get(), this.stringProvider.get(), this.androidCookiesProvider.get());
    }
}
