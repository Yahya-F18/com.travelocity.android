package com.expedia.profile.transformer;

import com.expedia.bookings.androidcommon.utils.ResourceFinder;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class IllustrationToItems_Factory implements InterfaceC86007c<IllustrationToItems> {
    private final InterfaceC83974a<ResourceFinder> resourceFinderProvider;

    public IllustrationToItems_Factory(InterfaceC83974a<ResourceFinder> interfaceC83974a) {
        this.resourceFinderProvider = interfaceC83974a;
    }

    public static IllustrationToItems_Factory create(InterfaceC83974a<ResourceFinder> interfaceC83974a) {
        return new IllustrationToItems_Factory(interfaceC83974a);
    }

    public static IllustrationToItems newInstance(ResourceFinder resourceFinder) {
        return new IllustrationToItems(resourceFinder);
    }

    @Override // xt3.InterfaceC83974a
    public IllustrationToItems get() {
        return newInstance(this.resourceFinderProvider.get());
    }
}
