package com.expedia.bookings.sdui.fullscreendialog;

import androidx.view.AbstractC4086d1;
import androidx.view.AbstractC4088e0;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsFullScreenDialogFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fR*\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00048\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\bR\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R$\u0010\u001b\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00190\u00180\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0016R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/sdui/fullscreendialog/TripsFullScreenDialogFragmentViewModel;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", TypeaheadConstants.RESPONSE_FORMAT, "", "setDialogJson", "(Ljava/lang/String;)V", "", "isShown", "setToolbarTitleVisibility", "(Z)V", "value", "pageTitle", "Ljava/lang/String;", "getPageTitle", "()Ljava/lang/String;", "setPageTitle", "Landroidx/lifecycle/e0;", "Lcom/expedia/bookings/sdui/fullscreendialog/TripsFullScreenDialogButton;", "getTopNavButton", "()Landroidx/lifecycle/e0;", "topNavButton", "", "Lj23/d;", "getListItems", "listItems", "Ln0/d3;", "getShowToolbarTitle", "()Ln0/d3;", "showToolbarTitle", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class TripsFullScreenDialogFragmentViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private String pageTitle = "";

    @NotNull
    public abstract AbstractC4088e0<List<AbstractC36062d<?>>> getListItems();

    @NotNull
    public final String getPageTitle() {
        return this.pageTitle;
    }

    @NotNull
    public abstract InterfaceC53426d3<Boolean> getShowToolbarTitle();

    @NotNull
    public abstract AbstractC4088e0<TripsFullScreenDialogButton> getTopNavButton();

    public abstract void setDialogJson(@NotNull String json);

    public final void setPageTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pageTitle = str;
    }

    public abstract void setToolbarTitleVisibility(boolean isShown);
}
