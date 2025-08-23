package com.expedia.bookings.androidcommon.utils.stringFetcher;

import com.expedia.bookings.androidcommon.utils.stringFetcher.HtmlCompat;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class HtmlCompat_HtmlCompatNougat_Factory implements InterfaceC86007c<HtmlCompat.HtmlCompatNougat> {

    public static final class InstanceHolder {
        private static final HtmlCompat_HtmlCompatNougat_Factory INSTANCE = new HtmlCompat_HtmlCompatNougat_Factory();

        private InstanceHolder() {
        }
    }

    public static HtmlCompat_HtmlCompatNougat_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static HtmlCompat.HtmlCompatNougat newInstance() {
        return new HtmlCompat.HtmlCompatNougat();
    }

    @Override // xt3.InterfaceC83974a
    public HtmlCompat.HtmlCompatNougat get() {
        return newInstance();
    }
}
