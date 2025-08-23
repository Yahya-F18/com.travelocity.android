package com.expedia.bookings.sdui.fullscreendialog;

import androidx.view.AbstractC4088e0;
import androidx.view.C4103j0;
import com.expedia.bookings.androidcommon.data.DrawableResIdHolderFactory;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.trips.SDUITripsCloseDialogButton;
import com.expedia.bookings.data.sdui.trips.SDUITripsFullScreenDialog;
import com.expedia.bookings.sdui.factory.TripsFullScreenDialogFactory;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import sw3.AbstractC70099b;

/* compiled from: TripsFullScreenDialogFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR$\u0010\u001e\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001d0\u001c0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0016R*\u0010\u001f\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001d0\u001c0\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010\u001bR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\r0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R \u0010%\u001a\b\u0012\u0004\u0012\u00020\r0$8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/sdui/fullscreendialog/TripsFullScreenDialogFragmentViewModelImpl;", "Lcom/expedia/bookings/sdui/fullscreendialog/TripsFullScreenDialogFragmentViewModel;", "Lcom/expedia/bookings/sdui/factory/TripsFullScreenDialogFactory;", "tripsFullScreenDialogViewFactory", "Lcom/expedia/bookings/androidcommon/data/DrawableResIdHolderFactory;", "iconFactory", "<init>", "(Lcom/expedia/bookings/sdui/factory/TripsFullScreenDialogFactory;Lcom/expedia/bookings/androidcommon/data/DrawableResIdHolderFactory;)V", "", TypeaheadConstants.RESPONSE_FORMAT, "", "setDialogJson", "(Ljava/lang/String;)V", "", "isShown", "setToolbarTitleVisibility", "(Z)V", "Lcom/expedia/bookings/sdui/factory/TripsFullScreenDialogFactory;", "Lcom/expedia/bookings/androidcommon/data/DrawableResIdHolderFactory;", "Landroidx/lifecycle/j0;", "Lcom/expedia/bookings/sdui/fullscreendialog/TripsFullScreenDialogButton;", "_topNavButton", "Landroidx/lifecycle/j0;", "Landroidx/lifecycle/e0;", "topNavButton", "Landroidx/lifecycle/e0;", "getTopNavButton", "()Landroidx/lifecycle/e0;", "", "Lj23/d;", "_listItems", "listItems", "getListItems", "Ln0/i1;", "_showToolbarTitle", "Ln0/i1;", "Ln0/d3;", "showToolbarTitle", "Ln0/d3;", "getShowToolbarTitle", "()Ln0/d3;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsFullScreenDialogFragmentViewModelImpl extends TripsFullScreenDialogFragmentViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C4103j0<List<AbstractC36062d<?>>> _listItems;

    @NotNull
    private final InterfaceC53449i1<Boolean> _showToolbarTitle;

    @NotNull
    private final C4103j0<TripsFullScreenDialogButton> _topNavButton;

    @NotNull
    private final DrawableResIdHolderFactory iconFactory;

    @NotNull
    private final AbstractC4088e0<List<AbstractC36062d<?>>> listItems;

    @NotNull
    private final InterfaceC53426d3<Boolean> showToolbarTitle;

    @NotNull
    private final AbstractC4088e0<TripsFullScreenDialogButton> topNavButton;

    @NotNull
    private final TripsFullScreenDialogFactory tripsFullScreenDialogViewFactory;

    public TripsFullScreenDialogFragmentViewModelImpl(@NotNull TripsFullScreenDialogFactory tripsFullScreenDialogViewFactory, @NotNull DrawableResIdHolderFactory iconFactory) {
        Intrinsics.checkNotNullParameter(tripsFullScreenDialogViewFactory, "tripsFullScreenDialogViewFactory");
        Intrinsics.checkNotNullParameter(iconFactory, "iconFactory");
        this.tripsFullScreenDialogViewFactory = tripsFullScreenDialogViewFactory;
        this.iconFactory = iconFactory;
        C4103j0<TripsFullScreenDialogButton> c4103j0 = new C4103j0<>();
        this._topNavButton = c4103j0;
        this.topNavButton = c4103j0;
        C4103j0<List<AbstractC36062d<?>>> c4103j02 = new C4103j0<>();
        this._listItems = c4103j02;
        this.listItems = c4103j02;
        InterfaceC53449i1<Boolean> interfaceC53449i1M167685f = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
        this._showToolbarTitle = interfaceC53449i1M167685f;
        this.showToolbarTitle = interfaceC53449i1M167685f;
    }

    @Override // com.expedia.bookings.sdui.fullscreendialog.TripsFullScreenDialogFragmentViewModel
    @NotNull
    public AbstractC4088e0<List<AbstractC36062d<?>>> getListItems() {
        return this.listItems;
    }

    @Override // com.expedia.bookings.sdui.fullscreendialog.TripsFullScreenDialogFragmentViewModel
    @NotNull
    public InterfaceC53426d3<Boolean> getShowToolbarTitle() {
        return this.showToolbarTitle;
    }

    @Override // com.expedia.bookings.sdui.fullscreendialog.TripsFullScreenDialogFragmentViewModel
    @NotNull
    public AbstractC4088e0<TripsFullScreenDialogButton> getTopNavButton() {
        return this.topNavButton;
    }

    @Override // com.expedia.bookings.sdui.fullscreendialog.TripsFullScreenDialogFragmentViewModel
    public void setDialogJson(@NotNull String json) {
        SDUIIcon icon;
        Intrinsics.checkNotNullParameter(json, "json");
        AbstractC70099b.Companion companion = AbstractC70099b.INSTANCE;
        companion.getSerializersModule();
        SDUITripsFullScreenDialog sDUITripsFullScreenDialog = (SDUITripsFullScreenDialog) companion.mo175548b(SDUITripsFullScreenDialog.INSTANCE.serializer(), json);
        String heading = sDUITripsFullScreenDialog.getHeading();
        if (heading == null) {
            heading = "";
        }
        setPageTitle(heading);
        C4103j0<TripsFullScreenDialogButton> c4103j0 = this._topNavButton;
        SDUITripsCloseDialogButton closeButton = sDUITripsFullScreenDialog.getCloseButton();
        String primary = closeButton != null ? closeButton.getPrimary() : null;
        SDUITripsCloseDialogButton closeButton2 = sDUITripsFullScreenDialog.getCloseButton();
        DrawableResource.ResIdHolder resIdHolderCreate = (closeButton2 == null || (icon = closeButton2.getIcon()) == null) ? null : this.iconFactory.create(icon);
        SDUITripsCloseDialogButton closeButton3 = sDUITripsFullScreenDialog.getCloseButton();
        c4103j0.mo18675p(new TripsFullScreenDialogButton(primary, resIdHolderCreate, closeButton3 != null ? closeButton3.getAction() : null));
        this._listItems.mo18675p(this.tripsFullScreenDialogViewFactory.create(sDUITripsFullScreenDialog));
    }

    @Override // com.expedia.bookings.sdui.fullscreendialog.TripsFullScreenDialogFragmentViewModel
    public void setToolbarTitleVisibility(boolean isShown) {
        this._showToolbarTitle.setValue(Boolean.valueOf(isShown));
    }
}
