package com.onetrust.otpublishers.headless.p157UI.adapter;

import androidx.recyclerview.widget.C4702h;
import com.onetrust.otpublishers.headless.p157UI.DataModels.VendorItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorDiffCallBack;", "Landroidx/recyclerview/widget/h$f;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorItem;", "<init>", "()V", "oldItem", "newItem", "", "areContentsTheSame", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorItem;Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorItem;)Z", "areItemsTheSame", "OTPublishersHeadlessSDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: com.onetrust.otpublishers.headless.UI.adapter.k0, reason: from Kotlin metadata */
/* loaded from: classes11.dex */
public final class OTVendorDiffCallBack extends C4702h.f<VendorItem> {
    @Override // androidx.recyclerview.widget.C4702h.f
    public boolean areContentsTheSame(VendorItem vendorItem, VendorItem vendorItem2) {
        VendorItem oldItem = vendorItem;
        VendorItem newItem = vendorItem2;
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return Intrinsics.m123810e(oldItem.name, newItem.name) && oldItem.consentState == newItem.consentState;
    }

    @Override // androidx.recyclerview.widget.C4702h.f
    public boolean areItemsTheSame(VendorItem vendorItem, VendorItem vendorItem2) {
        VendorItem oldItem = vendorItem;
        VendorItem newItem = vendorItem2;
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return Intrinsics.m123810e(oldItem.id, newItem.id);
    }
}
