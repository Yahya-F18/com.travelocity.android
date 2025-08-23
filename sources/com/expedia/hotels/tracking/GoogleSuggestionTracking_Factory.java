package com.expedia.hotels.tracking;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class GoogleSuggestionTracking_Factory implements InterfaceC86007c<GoogleSuggestionTracking> {

    public static final class InstanceHolder {
        private static final GoogleSuggestionTracking_Factory INSTANCE = new GoogleSuggestionTracking_Factory();

        private InstanceHolder() {
        }
    }

    public static GoogleSuggestionTracking_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static GoogleSuggestionTracking newInstance() {
        return new GoogleSuggestionTracking();
    }

    @Override // xt3.InterfaceC83974a
    public GoogleSuggestionTracking get() {
        return newInstance();
    }
}
