package com.onetrust.otpublishers.headless.p157UI.fragment;

import com.onetrust.otpublishers.headless.p157UI.viewmodel.OTSDKListViewModel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"<anonymous>", "", "it", "", "invoke", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: com.onetrust.otpublishers.headless.UI.fragment.c1 */
/* loaded from: classes11.dex */
public final class C19732c1 extends Lambda implements Function1<String, Boolean> {

    /* renamed from: d */
    public final /* synthetic */ OTSDKListFragment f65820d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19732c1(OTSDKListFragment oTSDKListFragment) {
        super(1);
        this.f65820d = oTSDKListFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public Boolean invoke(String str) {
        String it = str;
        Intrinsics.checkNotNullParameter(it, "it");
        OTSDKListViewModel oTSDKListViewModelM55816Z = this.f65820d.m55816Z();
        oTSDKListViewModelM55816Z.getClass();
        return Boolean.valueOf(it == null ? false : oTSDKListViewModelM55816Z.f66337d.m55406g(it));
    }
}
