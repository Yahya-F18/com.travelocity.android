package com.expedia.hotels.searchresults.splitview;

import androidx.compose.material3.C2942g1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BottomSheetScaffoldExtended.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/splitview/BottomSheetScaffoldState;", "", "Lcom/expedia/hotels/searchresults/splitview/SheetState;", "bottomSheetState", "Landroidx/compose/material3/g1;", "snackbarHostState", "<init>", "(Lcom/expedia/hotels/searchresults/splitview/SheetState;Landroidx/compose/material3/g1;)V", "Lcom/expedia/hotels/searchresults/splitview/SheetState;", "getBottomSheetState", "()Lcom/expedia/hotels/searchresults/splitview/SheetState;", "Landroidx/compose/material3/g1;", "getSnackbarHostState", "()Landroidx/compose/material3/g1;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class BottomSheetScaffoldState {
    public static final int $stable = 0;

    @NotNull
    private final SheetState bottomSheetState;

    @NotNull
    private final C2942g1 snackbarHostState;

    public BottomSheetScaffoldState(@NotNull SheetState bottomSheetState, @NotNull C2942g1 snackbarHostState) {
        Intrinsics.checkNotNullParameter(bottomSheetState, "bottomSheetState");
        Intrinsics.checkNotNullParameter(snackbarHostState, "snackbarHostState");
        this.bottomSheetState = bottomSheetState;
        this.snackbarHostState = snackbarHostState;
    }

    @NotNull
    public final SheetState getBottomSheetState() {
        return this.bottomSheetState;
    }

    @NotNull
    public final C2942g1 getSnackbarHostState() {
        return this.snackbarHostState;
    }
}
