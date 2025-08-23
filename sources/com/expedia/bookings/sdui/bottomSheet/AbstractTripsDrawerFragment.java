package com.expedia.bookings.sdui.bottomSheet;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.C4095g1;
import com.expedia.android.design.component.UDSFloatingLoader;
import com.expedia.android.trips.C9867R;
import com.expedia.android.trips.databinding.TripsDrawerBinding;
import com.expedia.bookings.androidcommon.dialog.FullScreenDialogFragment;
import com.expedia.bookings.androidcommon.extensions.FragmentExtensionsKt;
import com.expedia.bookings.androidcommon.snackbar.SnackbarShower;
import com.expedia.bookings.androidcommon.util.ScreenDimensionProvider;
import com.expedia.bookings.extensions.MiscExtensionsKt;
import com.expedia.bookings.platformfeatures.result.DisplayError;
import com.expedia.bookings.sdui.TripsEGCItemSpacer;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expediagroup.egds.tokens.C18515R;
import j23.AbstractC36062d;
import j23.C36063e;
import j23.C36070l;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import x43.InterfaceC81566e;
import x43.InterfaceViewOnClickListenerC81572k;

/* compiled from: AbstractTripsDrawerFragment.kt */
@Metadata(m122959d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u0003J\u0017\u0010\u001c\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010\u0003R(\u0010$\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b$\u0010%\u0012\u0004\b*\u0010\u0003\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010.\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010?\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u0014\u0010H\u001a\u00020E8$X¤\u0004¢\u0006\u0006\u001a\u0004\bF\u0010G¨\u0006I"}, m122960d2 = {"Lcom/expedia/bookings/sdui/bottomSheet/AbstractTripsDrawerFragment;", "Lcom/expedia/bookings/androidcommon/dialog/FullScreenDialogFragment;", "<init>", "()V", "", "show", "", "displayLoading", "(Z)V", "Lcom/expedia/bookings/platformfeatures/result/DisplayError;", "error", "displayError", "(Lcom/expedia/bookings/platformfeatures/result/DisplayError;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarShower;", "snackbar", "setSnackbarShower", "(Lcom/expedia/bookings/androidcommon/snackbar/SnackbarShower;)V", "Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerDismissValue;", "dismissValue", "displayToastAndCloseSheet", "(Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerDismissValue;)V", "handleError", "Landroidx/lifecycle/g1$c;", "viewModelFactory", "Landroidx/lifecycle/g1$c;", "getViewModelFactory", "()Landroidx/lifecycle/g1$c;", "setViewModelFactory", "(Landroidx/lifecycle/g1$c;)V", "getViewModelFactory$annotations", "Lcom/expedia/android/trips/databinding/TripsDrawerBinding;", "binding", "Lcom/expedia/android/trips/databinding/TripsDrawerBinding;", "snackbarShower", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarShower;", "Lx43/e;", "egToolbarRenderer", "Lx43/e;", "getEgToolbarRenderer", "()Lx43/e;", "setEgToolbarRenderer", "(Lx43/e;)V", "Lcom/expedia/bookings/androidcommon/util/ScreenDimensionProvider;", "screenDimensionProvider", "Lcom/expedia/bookings/androidcommon/util/ScreenDimensionProvider;", "getScreenDimensionProvider", "()Lcom/expedia/bookings/androidcommon/util/ScreenDimensionProvider;", "setScreenDimensionProvider", "(Lcom/expedia/bookings/androidcommon/util/ScreenDimensionProvider;)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "setTnLEvaluator", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lcom/expedia/bookings/sdui/bottomSheet/AbstractTripsDrawerViewModel;", "getViewModel", "()Lcom/expedia/bookings/sdui/bottomSheet/AbstractTripsDrawerViewModel;", "viewModel", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public abstract class AbstractTripsDrawerFragment extends FullScreenDialogFragment {
    public static final int $stable = 8;
    private TripsDrawerBinding binding;
    public InterfaceC81566e egToolbarRenderer;
    public ScreenDimensionProvider screenDimensionProvider;
    private SnackbarShower snackbarShower;
    public TnLEvaluator tnLEvaluator;
    public C4095g1.c viewModelFactory;

    /* compiled from: AbstractTripsDrawerFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.sdui.bottomSheet.AbstractTripsDrawerFragment$onViewCreated$3 */
    public /* synthetic */ class C122043 extends FunctionReferenceImpl implements Function1<List<AbstractC36062d<?>>, Unit> {
        public C122043(Object obj) {
            super(1, obj, C36070l.class, "submitList", "submitList(Ljava/util/List;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC36062d<?>> list) {
            invoke2(list);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<AbstractC36062d<?>> list) {
            ((C36070l) this.receiver).submitList(list);
        }
    }

    /* compiled from: AbstractTripsDrawerFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.sdui.bottomSheet.AbstractTripsDrawerFragment$onViewCreated$4 */
    public /* synthetic */ class C122054 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        public C122054(Object obj) {
            super(1, obj, AbstractTripsDrawerFragment.class, "displayLoading", "displayLoading(Z)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.f159932a;
        }

        public final void invoke(boolean z14) {
            ((AbstractTripsDrawerFragment) this.receiver).displayLoading(z14);
        }
    }

    /* compiled from: AbstractTripsDrawerFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.sdui.bottomSheet.AbstractTripsDrawerFragment$onViewCreated$5 */
    public /* synthetic */ class C122065 extends FunctionReferenceImpl implements Function1<DisplayError, Unit> {
        public C122065(Object obj) {
            super(1, obj, AbstractTripsDrawerFragment.class, "displayError", "displayError(Lcom/expedia/bookings/platformfeatures/result/DisplayError;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DisplayError displayError) {
            invoke2(displayError);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(DisplayError p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((AbstractTripsDrawerFragment) this.receiver).displayError(p04);
        }
    }

    /* compiled from: AbstractTripsDrawerFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.sdui.bottomSheet.AbstractTripsDrawerFragment$onViewCreated$6 */
    public /* synthetic */ class C122076 extends FunctionReferenceImpl implements Function1<TripsDrawerDismissValue, Unit> {
        public C122076(Object obj) {
            super(1, obj, AbstractTripsDrawerFragment.class, "displayToastAndCloseSheet", "displayToastAndCloseSheet(Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerDismissValue;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TripsDrawerDismissValue tripsDrawerDismissValue) {
            invoke2(tripsDrawerDismissValue);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(TripsDrawerDismissValue tripsDrawerDismissValue) {
            ((AbstractTripsDrawerFragment) this.receiver).displayToastAndCloseSheet(tripsDrawerDismissValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void displayError(DisplayError error) {
        TripsDrawerBinding tripsDrawerBinding = null;
        if (error instanceof DisplayError.Hidden) {
            TripsDrawerBinding tripsDrawerBinding2 = this.binding;
            if (tripsDrawerBinding2 == null) {
                Intrinsics.m123828w("binding");
            } else {
                tripsDrawerBinding = tripsDrawerBinding2;
            }
            ConstraintLayout errorContainer = tripsDrawerBinding.errorLayout.errorContainer;
            Intrinsics.checkNotNullExpressionValue(errorContainer, "errorContainer");
            errorContainer.setVisibility(8);
        } else {
            if (!(error instanceof DisplayError.Visible)) {
                throw new NoWhenBranchMatchedException();
            }
            TripsDrawerBinding tripsDrawerBinding3 = this.binding;
            if (tripsDrawerBinding3 == null) {
                Intrinsics.m123828w("binding");
                tripsDrawerBinding3 = null;
            }
            tripsDrawerBinding3.errorLayout.errorTitleTextview.setText(((DisplayError.Visible) error).getMessage());
            TripsDrawerBinding tripsDrawerBinding4 = this.binding;
            if (tripsDrawerBinding4 == null) {
                Intrinsics.m123828w("binding");
            } else {
                tripsDrawerBinding = tripsDrawerBinding4;
            }
            ConstraintLayout errorContainer2 = tripsDrawerBinding.errorLayout.errorContainer;
            Intrinsics.checkNotNullExpressionValue(errorContainer2, "errorContainer");
            errorContainer2.setVisibility(0);
        }
        MiscExtensionsKt.getExhaustive(Unit.f159932a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void displayLoading(boolean show) {
        TripsDrawerBinding tripsDrawerBinding = this.binding;
        if (tripsDrawerBinding == null) {
            Intrinsics.m123828w("binding");
            tripsDrawerBinding = null;
        }
        UDSFloatingLoader uDSFloatingLoader = tripsDrawerBinding.loadingIndicator;
        Intrinsics.m123812g(uDSFloatingLoader);
        uDSFloatingLoader.setVisibility(show ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$1(AbstractTripsDrawerFragment abstractTripsDrawerFragment, int i14, int i15, InterfaceViewOnClickListenerC81572k interfaceViewOnClickListenerC81572k) {
        InterfaceC81566e egToolbarRenderer = abstractTripsDrawerFragment.getEgToolbarRenderer();
        TripsDrawerBinding tripsDrawerBinding = abstractTripsDrawerFragment.binding;
        if (tripsDrawerBinding == null) {
            Intrinsics.m123828w("binding");
            tripsDrawerBinding = null;
        }
        egToolbarRenderer.mo258259b(interfaceViewOnClickListenerC81572k, tripsDrawerBinding.toolbar);
        TripsDrawerBinding tripsDrawerBinding2 = abstractTripsDrawerFragment.binding;
        if (tripsDrawerBinding2 == null) {
            Intrinsics.m123828w("binding");
            tripsDrawerBinding2 = null;
        }
        tripsDrawerBinding2.tripsDrawerHeader.setPadding(i14, i15, i14, 0);
        TripsDrawerBinding tripsDrawerBinding3 = abstractTripsDrawerFragment.binding;
        if (tripsDrawerBinding3 == null) {
            Intrinsics.m123828w("binding");
            tripsDrawerBinding3 = null;
        }
        tripsDrawerBinding3.tripsDrawerHeaderPrimaryText.setText(interfaceViewOnClickListenerC81572k != null ? interfaceViewOnClickListenerC81572k.getPrimaryText() : null);
        TripsDrawerBinding tripsDrawerBinding4 = abstractTripsDrawerFragment.binding;
        if (tripsDrawerBinding4 == null) {
            Intrinsics.m123828w("binding");
            tripsDrawerBinding4 = null;
        }
        tripsDrawerBinding4.tripsDrawerHeaderSecondaryText.setText(interfaceViewOnClickListenerC81572k != null ? interfaceViewOnClickListenerC81572k.getSecondaryText() : null);
        return Unit.f159932a;
    }

    public void displayToastAndCloseSheet(TripsDrawerDismissValue dismissValue) {
        SnackbarShower snackbarShower;
        dismiss();
        if (dismissValue == null || (snackbarShower = this.snackbarShower) == null) {
            return;
        }
        snackbarShower.showSnackbar(dismissValue.getSnackbar());
    }

    @NotNull
    public final InterfaceC81566e getEgToolbarRenderer() {
        InterfaceC81566e interfaceC81566e = this.egToolbarRenderer;
        if (interfaceC81566e != null) {
            return interfaceC81566e;
        }
        Intrinsics.m123828w("egToolbarRenderer");
        return null;
    }

    @NotNull
    public final ScreenDimensionProvider getScreenDimensionProvider() {
        ScreenDimensionProvider screenDimensionProvider = this.screenDimensionProvider;
        if (screenDimensionProvider != null) {
            return screenDimensionProvider;
        }
        Intrinsics.m123828w("screenDimensionProvider");
        return null;
    }

    @NotNull
    public final TnLEvaluator getTnLEvaluator() {
        TnLEvaluator tnLEvaluator = this.tnLEvaluator;
        if (tnLEvaluator != null) {
            return tnLEvaluator;
        }
        Intrinsics.m123828w("tnLEvaluator");
        return null;
    }

    @NotNull
    public abstract AbstractTripsDrawerViewModel getViewModel();

    @NotNull
    public final C4095g1.c getViewModelFactory() {
        C4095g1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.m123828w("viewModelFactory");
        return null;
    }

    public final void handleError() {
        getViewModel().handleError();
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        TripsDrawerBinding tripsDrawerBindingInflate = TripsDrawerBinding.inflate(inflater, container, false);
        this.binding = tripsDrawerBindingInflate;
        if (tripsDrawerBindingInflate == null) {
            Intrinsics.m123828w("binding");
            tripsDrawerBindingInflate = null;
        }
        CoordinatorLayout root = tripsDrawerBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        FragmentExtensionsKt.addNavigateUpOnBackPressedCallback(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        C36070l c36070l = new C36070l(null, null, 3, null);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C9867R.id.recyclerView);
        recyclerView.setAdapter(c36070l);
        Resources resources = recyclerView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        recyclerView.addItemDecoration(new C36063e(new TripsEGCItemSpacer(resources, getScreenDimensionProvider(), null, null, null, false, 60, null)));
        final int dimensionPixelSize = getResources().getDimensionPixelSize(C18515R.dimen.spacing__6x);
        final int dimensionPixelSize2 = getResources().getDimensionPixelSize(getScreenDimensionProvider().getWidth() < 600 ? C18515R.dimen.standard__spacing__layout_min_page_margin_small : C18515R.dimen.standard__spacing__layout_min_page_margin_large);
        getViewModel().getHeader().m18669j(getViewLifecycleOwner(), new AbstractTripsDrawerFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.bookings.sdui.bottomSheet.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractTripsDrawerFragment.onViewCreated$lambda$1(this.f48989d, dimensionPixelSize2, dimensionPixelSize, (InterfaceViewOnClickListenerC81572k) obj);
            }
        }));
        getViewModel().getListItems().m18669j(getViewLifecycleOwner(), new AbstractTripsDrawerFragmentKt$sam$androidx_lifecycle_Observer$0(new C122043(c36070l)));
        getViewModel().getDisplayLoading().m18669j(getViewLifecycleOwner(), new AbstractTripsDrawerFragmentKt$sam$androidx_lifecycle_Observer$0(new C122054(this)));
        getViewModel().getDisplayError().m18669j(getViewLifecycleOwner(), new AbstractTripsDrawerFragmentKt$sam$androidx_lifecycle_Observer$0(new C122065(this)));
        getViewModel().getShowToastAndCloseSheet().m18669j(getViewLifecycleOwner(), new AbstractTripsDrawerFragmentKt$sam$androidx_lifecycle_Observer$0(new C122076(this)));
    }

    public final void setEgToolbarRenderer(@NotNull InterfaceC81566e interfaceC81566e) {
        Intrinsics.checkNotNullParameter(interfaceC81566e, "<set-?>");
        this.egToolbarRenderer = interfaceC81566e;
    }

    public final void setScreenDimensionProvider(@NotNull ScreenDimensionProvider screenDimensionProvider) {
        Intrinsics.checkNotNullParameter(screenDimensionProvider, "<set-?>");
        this.screenDimensionProvider = screenDimensionProvider;
    }

    public final void setSnackbarShower(SnackbarShower snackbar) {
        this.snackbarShower = snackbar;
    }

    public final void setTnLEvaluator(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "<set-?>");
        this.tnLEvaluator = tnLEvaluator;
    }

    public final void setViewModelFactory(@NotNull C4095g1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public static /* synthetic */ void getViewModelFactory$annotations() {
    }
}
