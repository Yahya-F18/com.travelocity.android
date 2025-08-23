package com.expedia.bookings.itin.common;

import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SpacingViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/itin/common/SpacingViewModel;", "", "fetchResources", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "dimen", "", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;I)V", "marginTop", "getMarginTop", "()I", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SpacingViewModel {
    public static final int $stable = 0;
    private final int marginTop;

    public SpacingViewModel(@NotNull IFetchResources fetchResources, int i14) {
        Intrinsics.checkNotNullParameter(fetchResources, "fetchResources");
        this.marginTop = fetchResources.dimenPixelSize(i14);
    }

    public final int getMarginTop() {
        return this.marginTop;
    }
}
