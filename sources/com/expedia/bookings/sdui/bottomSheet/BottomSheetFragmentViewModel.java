package com.expedia.bookings.sdui.bottomSheet;

import androidx.view.AbstractC4086d1;
import androidx.view.AbstractC4088e0;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: BottomSheetFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bR$\u0010\u000e\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\n0\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/sdui/bottomSheet/BottomSheetFragmentViewModel;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "bottomSheetJson", "", "setupBottomSheet", "(Ljava/lang/String;)V", "Landroidx/lifecycle/e0;", "", "Lj23/d;", "getListItems", "()Landroidx/lifecycle/e0;", "listItems", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class BottomSheetFragmentViewModel extends AbstractC4086d1 {
    public static final int $stable = 0;

    @NotNull
    public abstract AbstractC4088e0<List<AbstractC36062d<?>>> getListItems();

    public abstract void setupBottomSheet(@NotNull String bottomSheetJson);
}
