package com.expedia.bookings.marketing.salesforce;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SalesforceContentIntentBuilder_Factory implements InterfaceC86007c<SalesforceContentIntentBuilder> {
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public SalesforceContentIntentBuilder_Factory(InterfaceC83974a<StringSource> interfaceC83974a) {
        this.stringSourceProvider = interfaceC83974a;
    }

    public static SalesforceContentIntentBuilder_Factory create(InterfaceC83974a<StringSource> interfaceC83974a) {
        return new SalesforceContentIntentBuilder_Factory(interfaceC83974a);
    }

    public static SalesforceContentIntentBuilder newInstance(StringSource stringSource) {
        return new SalesforceContentIntentBuilder(stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public SalesforceContentIntentBuilder get() {
        return newInstance(this.stringSourceProvider.get());
    }
}
