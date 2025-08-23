package com.expedia.bookings.launch;

import com.expedia.bookings.androidcommon.uilistitem.StorefrontItem;
import com.expedia.bookings.storefront.StorefrontDebounceProvider;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhoneLaunchFragmentViewModel.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class PhoneLaunchFragmentViewModelImpl$storefrontItems$3 extends FunctionReferenceImpl implements Function1<List<? extends StorefrontItem>, Long> {
    public PhoneLaunchFragmentViewModelImpl$storefrontItems$3(Object obj) {
        super(1, obj, StorefrontDebounceProvider.class, "debounceTime", "debounceTime(Ljava/lang/Object;)J", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Long invoke(List<? extends StorefrontItem> p04) {
        Intrinsics.checkNotNullParameter(p04, "p0");
        return Long.valueOf(((StorefrontDebounceProvider) this.receiver).debounceTime(p04));
    }
}
