package com.expedia.profile.personalinfo;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileErrorScreenBuilder_Factory implements InterfaceC86007c<ProfileErrorScreenBuilder> {
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public ProfileErrorScreenBuilder_Factory(InterfaceC83974a<StringSource> interfaceC83974a) {
        this.stringSourceProvider = interfaceC83974a;
    }

    public static ProfileErrorScreenBuilder_Factory create(InterfaceC83974a<StringSource> interfaceC83974a) {
        return new ProfileErrorScreenBuilder_Factory(interfaceC83974a);
    }

    public static ProfileErrorScreenBuilder newInstance(StringSource stringSource) {
        return new ProfileErrorScreenBuilder(stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public ProfileErrorScreenBuilder get() {
        return newInstance(this.stringSourceProvider.get());
    }
}
