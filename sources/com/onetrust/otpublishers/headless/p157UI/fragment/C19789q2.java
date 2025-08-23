package com.onetrust.otpublishers.headless.p157UI.fragment;

import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.p157UI.fragment.OTVendorListFragment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "vendorId", "", "invoke"}, m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: com.onetrust.otpublishers.headless.UI.fragment.q2 */
/* loaded from: classes11.dex */
public final class C19789q2 extends Lambda implements Function1<String, Unit> {

    /* renamed from: d */
    public final /* synthetic */ OTVendorListFragment f66104d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19789q2(OTVendorListFragment oTVendorListFragment) {
        super(1);
        this.f66104d = oTVendorListFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public Unit invoke(String str) {
        String vendorId = str;
        Intrinsics.checkNotNullParameter(vendorId, "vendorId");
        OTVendorListFragment oTVendorListFragment = this.f66104d;
        OTVendorListFragment.a aVar = OTVendorListFragment.f65998q;
        oTVendorListFragment.m55939w(vendorId, OTVendorListMode.GENERAL);
        return Unit.f159932a;
    }
}
