package com.expedia.bookings.sdui.dialog;

import androidx.view.AbstractC4086d1;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5625s0;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsDialogFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bR$\u0010\u000e\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\n0\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\rR\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/sdui/dialog/TripsDialogFragmentViewModel;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", TypeaheadConstants.RESPONSE_FORMAT, "", "setDialogJson", "(Ljava/lang/String;)V", "Law3/s0;", "", "Lj23/d;", "getItems", "()Law3/s0;", "items", "Law3/i0;", "getCloseDialog", "()Law3/i0;", "closeDialog", "", "isLoaderVisible", "getCloseDialogAndDisplaySnackbar", "closeDialogAndDisplaySnackbar", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class TripsDialogFragmentViewModel extends AbstractC4086d1 {
    public static final int $stable = 0;

    @NotNull
    public abstract InterfaceC5605i0<Unit> getCloseDialog();

    @NotNull
    public abstract InterfaceC5605i0<String> getCloseDialogAndDisplaySnackbar();

    @NotNull
    public abstract InterfaceC5625s0<List<AbstractC36062d<?>>> getItems();

    @NotNull
    public abstract InterfaceC5625s0<Boolean> isLoaderVisible();

    public abstract void setDialogJson(@NotNull String json);
}
