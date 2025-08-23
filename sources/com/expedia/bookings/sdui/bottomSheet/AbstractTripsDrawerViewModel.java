package com.expedia.bookings.sdui.bottomSheet;

import androidx.view.AbstractC4086d1;
import androidx.view.AbstractC4088e0;
import com.expedia.bookings.androidcommon.utils.Event;
import com.expedia.bookings.platformfeatures.result.DisplayError;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import x43.InterfaceViewOnClickListenerC81572k;

/* compiled from: AbstractTripsDrawerViewModel.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H&¢\u0006\u0004\b\n\u0010\u0003R\u001c\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR$\u0010\u0013\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00110\u00100\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000eR\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000eR\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u000eR\u001c\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u000eR \u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u001d0\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u000e¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/sdui/bottomSheet/AbstractTripsDrawerViewModel;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "serializedRequestObject", "", "setupTripsDrawer", "(Ljava/lang/String;)V", "clear", "handleError", "Landroidx/lifecycle/e0;", "Lx43/k;", "getHeader", "()Landroidx/lifecycle/e0;", "header", "", "Lj23/d;", "getListItems", "listItems", "", "getDisplayLoading", "displayLoading", "Lcom/expedia/bookings/platformfeatures/result/DisplayError;", "getDisplayError", "displayError", "Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerDismissValue;", "getShowToastAndCloseSheet", "showToastAndCloseSheet", "Lcom/expedia/bookings/androidcommon/utils/Event;", "getLoginStateChanged", "loginStateChanged", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class AbstractTripsDrawerViewModel extends AbstractC4086d1 {
    public static final int $stable = 0;

    public abstract void clear();

    @NotNull
    public abstract AbstractC4088e0<DisplayError> getDisplayError();

    @NotNull
    public abstract AbstractC4088e0<Boolean> getDisplayLoading();

    @NotNull
    public abstract AbstractC4088e0<InterfaceViewOnClickListenerC81572k> getHeader();

    @NotNull
    public abstract AbstractC4088e0<List<AbstractC36062d<?>>> getListItems();

    @NotNull
    public abstract AbstractC4088e0<Event<Boolean>> getLoginStateChanged();

    @NotNull
    public abstract AbstractC4088e0<TripsDrawerDismissValue> getShowToastAndCloseSheet();

    public abstract void handleError();

    public abstract void setupTripsDrawer(@NotNull String serializedRequestObject);
}
