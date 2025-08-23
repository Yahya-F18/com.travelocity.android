package com.expedia.bookings.sdui.triplist;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.component.UDSAspectRatio;
import com.expedia.bookings.sdui.TripsFullBleedImageCardViewModel;
import com.expedia.bookings.sdui.extensions.RecyclerViewExtensionsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import e53.EnumC24123c;
import j23.AbstractC36062d;
import j23.C36070l;
import j23.EnumC36065g;
import j33.C36108a;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecyclerViewChildViewManager.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookings/sdui/triplist/RecyclerViewChildViewManager;", "", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lj23/l;", "recyclerViewAdapter", "", "isLargeScreen", "<init>", "(Landroidx/recyclerview/widget/RecyclerView;Lj23/l;Z)V", "", "enableAdaptiveLayout", "()V", "disableAdaptiveLayout", "Landroid/view/View;", "view", "handleChildViewAttached", "(Landroid/view/View;)V", "Landroidx/recyclerview/widget/RecyclerView$e0;", "vh", "", "position", "handleAspectRatioLogic", "(Landroidx/recyclerview/widget/RecyclerView$e0;I)V", "Lcom/expedia/android/design/component/UDSAspectRatio;", ImageElement.JSON_PROPERTY_ASPECT_RATIO, "setAspectRatioIfNeeded", "(Landroidx/recyclerview/widget/RecyclerView$e0;Lcom/expedia/android/design/component/UDSAspectRatio;I)V", "Landroidx/recyclerview/widget/RecyclerView;", "Lj23/l;", "Z", "Landroidx/recyclerview/widget/RecyclerView$r;", "childAttachListener", "Landroidx/recyclerview/widget/RecyclerView$r;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class RecyclerViewChildViewManager {
    public static final int $stable = 8;
    private RecyclerView.InterfaceC4680r childAttachListener;
    private final boolean isLargeScreen;

    @NotNull
    private final RecyclerView recyclerView;

    @NotNull
    private final C36070l recyclerViewAdapter;

    public RecyclerViewChildViewManager(@NotNull RecyclerView recyclerView, @NotNull C36070l recyclerViewAdapter, boolean z14) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(recyclerViewAdapter, "recyclerViewAdapter");
        this.recyclerView = recyclerView;
        this.recyclerViewAdapter = recyclerViewAdapter;
        this.isLargeScreen = z14;
    }

    public final void disableAdaptiveLayout() {
        RecyclerView.InterfaceC4680r interfaceC4680r = this.childAttachListener;
        if (interfaceC4680r != null) {
            this.recyclerView.removeOnChildAttachStateChangeListener(interfaceC4680r);
            this.childAttachListener = null;
        }
    }

    public final void enableAdaptiveLayout() {
        if (this.childAttachListener == null) {
            RecyclerView.InterfaceC4680r interfaceC4680r = new RecyclerView.InterfaceC4680r() { // from class: com.expedia.bookings.sdui.triplist.RecyclerViewChildViewManager.enableAdaptiveLayout.1
                @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC4680r
                public void onChildViewAttachedToWindow(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    RecyclerViewChildViewManager.this.handleChildViewAttached(view);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC4680r
                public void onChildViewDetachedFromWindow(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                }
            };
            this.childAttachListener = interfaceC4680r;
            this.recyclerView.addOnChildAttachStateChangeListener(interfaceC4680r);
        }
    }

    public final void handleAspectRatioLogic(@NotNull RecyclerView.AbstractC4667e0 vh4, int position) {
        Intrinsics.checkNotNullParameter(vh4, "vh");
        EnumC36065g eGComponentViewTypeAtPosition$default = RecyclerViewExtensionsKt.getEGComponentViewTypeAtPosition$default(this.recyclerViewAdapter, position, 0, 2, null);
        if (eGComponentViewTypeAtPosition$default != null) {
            setAspectRatioIfNeeded(vh4, ComponentAspectRatio.INSTANCE.getAspectRatioForComponent(eGComponentViewTypeAtPosition$default, RecyclerViewExtensionsKt.isStandaloneComponent(this.recyclerViewAdapter, eGComponentViewTypeAtPosition$default, position), this.isLargeScreen), position);
        }
    }

    public final void handleChildViewAttached(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        RecyclerView.AbstractC4667e0 childViewHolder = this.recyclerView.getChildViewHolder(view);
        int absoluteAdapterPosition = childViewHolder.getAbsoluteAdapterPosition();
        if (absoluteAdapterPosition != -1) {
            Intrinsics.m123812g(childViewHolder);
            handleAspectRatioLogic(childViewHolder, absoluteAdapterPosition);
        }
    }

    public final void setAspectRatioIfNeeded(@NotNull RecyclerView.AbstractC4667e0 vh4, UDSAspectRatio aspectRatio, int position) {
        Intrinsics.checkNotNullParameter(vh4, "vh");
        if (aspectRatio == null || !(vh4 instanceof C36108a)) {
            return;
        }
        List<AbstractC36062d<?>> currentList = this.recyclerViewAdapter.getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        AbstractC36062d abstractC36062d = (AbstractC36062d) CollectionsKt.m123365x0(currentList, position);
        Object viewModel = abstractC36062d != null ? abstractC36062d.getViewModel() : null;
        TripsFullBleedImageCardViewModel tripsFullBleedImageCardViewModel = viewModel instanceof TripsFullBleedImageCardViewModel ? (TripsFullBleedImageCardViewModel) viewModel : null;
        if ((tripsFullBleedImageCardViewModel != null ? tripsFullBleedImageCardViewModel.getContainerTheme() : null) == EnumC24123c.f85172e) {
            ((C36108a) vh4).m108073m(aspectRatio);
        }
    }
}
