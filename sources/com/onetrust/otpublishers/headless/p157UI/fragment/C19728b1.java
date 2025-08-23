package com.onetrust.otpublishers.headless.p157UI.fragment;

import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.p157UI.viewmodel.OTSDKListViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, m122960d2 = {"<anonymous>", "", "id", "", "isChecked", "", "invoke"}, m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: com.onetrust.otpublishers.headless.UI.fragment.b1 */
/* loaded from: classes11.dex */
public final class C19728b1 extends Lambda implements Function2<String, Boolean, Unit> {

    /* renamed from: d */
    public final /* synthetic */ OTSDKListFragment f65801d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19728b1(OTSDKListFragment oTSDKListFragment) {
        super(2);
        this.f65801d = oTSDKListFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public Unit invoke(String str, Boolean bool) {
        String id4 = str;
        boolean zBooleanValue = bool.booleanValue();
        Intrinsics.checkNotNullParameter(id4, "id");
        OTSDKListViewModel oTSDKListViewModelM55816Z = this.f65801d.m55816Z();
        oTSDKListViewModelM55816Z.getClass();
        Intrinsics.checkNotNullParameter(id4, "id");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = oTSDKListViewModelM55816Z.f66338e;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.updateSDKConsentStatus(id4, zBooleanValue);
        }
        oTSDKListViewModelM55816Z.f66348o.add(id4);
        String strM55091c = oTSDKListViewModelM55816Z.f66346m.m55091c(id4);
        if (strM55091c != null) {
            oTSDKListViewModelM55816Z.f66349p.put(strM55091c, oTSDKListViewModelM55816Z.f66348o);
        }
        oTSDKListViewModelM55816Z.m56088r3();
        if (zBooleanValue) {
            oTSDKListViewModelM55816Z.m56091u3();
        } else {
            oTSDKListViewModelM55816Z.f66354u.mo18675p(Boolean.FALSE);
        }
        return Unit.f159932a;
    }
}
