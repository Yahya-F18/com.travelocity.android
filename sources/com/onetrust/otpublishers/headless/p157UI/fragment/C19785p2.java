package com.onetrust.otpublishers.headless.p157UI.fragment;

import android.content.res.Resources;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, m122960d2 = {"<anonymous>", "", "id", "", "isChecked", "", "invoke"}, m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: com.onetrust.otpublishers.headless.UI.fragment.p2 */
/* loaded from: classes11.dex */
public final class C19785p2 extends Lambda implements Function2<String, Boolean, Unit> {

    /* renamed from: d */
    public final /* synthetic */ OTVendorListFragment f66082d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19785p2(OTVendorListFragment oTVendorListFragment) {
        super(2);
        this.f66082d = oTVendorListFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public Unit invoke(String str, Boolean bool) throws Resources.NotFoundException {
        String id4 = str;
        boolean zBooleanValue = bool.booleanValue();
        Intrinsics.checkNotNullParameter(id4, "id");
        OTVendorListFragment.m55917s(this.f66082d, id4, zBooleanValue, OTVendorListMode.GENERAL);
        return Unit.f159932a;
    }
}
