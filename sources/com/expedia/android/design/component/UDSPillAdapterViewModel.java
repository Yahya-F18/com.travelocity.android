package com.expedia.android.design.component;

import com.expedia.bookings.data.UDSPillAttrs;
import com.expedia.bookings.utils.ViewInflaterSource;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSPillAdapterViewModel.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&R\u0012\u0010\u0007\u001a\u00020\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/android/design/component/UDSPillAdapterViewModel;", "", "getItemCount", "", "getPillDataByPosition", "Lcom/expedia/bookings/data/UDSPillAttrs;", "position", "inflater", "Lcom/expedia/bookings/utils/ViewInflaterSource;", "getInflater", "()Lcom/expedia/bookings/utils/ViewInflaterSource;", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface UDSPillAdapterViewModel {
    @NotNull
    ViewInflaterSource getInflater();

    int getItemCount();

    @NotNull
    UDSPillAttrs getPillDataByPosition(int position);
}
