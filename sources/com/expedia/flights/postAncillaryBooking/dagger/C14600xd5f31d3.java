package com.expedia.flights.postAncillaryBooking.dagger;

import kotlin.Pair;
import vt3.C78331a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.postAncillaryBooking.dagger.PostAncillaryMerchModule_ProvideFareChoiceIdentifier$flights_releaseFactory */
/* loaded from: classes5.dex */
public final class C14600xd5f31d3 implements InterfaceC86007c<C78331a<Pair<Integer, String>>> {
    private final PostAncillaryMerchModule module;

    public C14600xd5f31d3(PostAncillaryMerchModule postAncillaryMerchModule) {
        this.module = postAncillaryMerchModule;
    }

    public static C14600xd5f31d3 create(PostAncillaryMerchModule postAncillaryMerchModule) {
        return new C14600xd5f31d3(postAncillaryMerchModule);
    }

    public static C78331a<Pair<Integer, String>> provideFareChoiceIdentifier$flights_release(PostAncillaryMerchModule postAncillaryMerchModule) {
        return (C78331a) C86010f.m270122e(postAncillaryMerchModule.provideFareChoiceIdentifier$flights_release());
    }

    @Override // xt3.InterfaceC83974a
    public C78331a<Pair<Integer, String>> get() {
        return provideFareChoiceIdentifier$flights_release(this.module);
    }
}
