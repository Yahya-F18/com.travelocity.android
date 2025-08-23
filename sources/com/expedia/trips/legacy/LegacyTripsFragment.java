package com.expedia.trips.legacy;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.trips.databinding.LegacyTripsFragmentBinding;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModel;
import com.expedia.bookings.androidcommon.util.ScreenDimensionSource;
import com.expedia.bookings.androidcommon.utils.DeviceUtils;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.sdui.TripsEGCItemSpacer;
import com.expedia.bookings.sdui.TripsFullBleedImageCardViewModel;
import com.expedia.bookings.sdui.factory.EGComponentsRecyclerViewAdapterFactory;
import com.expedia.bookings.sdui.triplist.AdaptiveSpanSizeLookup;
import com.expedia.bookings.sdui.triplist.RecyclerViewChildViewManager;
import com.expediagroup.egds.tokens.C18515R;
import e53.EnumC24123c;
import j23.AbstractC36062d;
import j23.C36063e;
import j23.C36070l;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import x43.InterfaceViewOnClickListenerC81572k;

/* compiled from: LegacyTripsFragment.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\u0010\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0003J+\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u0003R\"\u0010\u001b\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\"\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R*\u00103\u001a\u0004\u0018\u0001028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b3\u00104\u0012\u0004\b9\u0010\u0003\u001a\u0004\b5\u00106\"\u0004\b7\u00108¨\u0006:"}, m122960d2 = {"Lcom/expedia/trips/legacy/LegacyTripsFragment;", "Lcom/expedia/trips/legacy/AbstractLegacyTripsFragment;", "<init>", "()V", "", "Lj23/d;", "items", "Lj23/l;", "recyclerViewAdapter", "", "handleAdaptiveLayout", "(Ljava/util/List;Lj23/l;)V", "setTopPadding", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Lcom/expedia/bookings/sdui/factory/EGComponentsRecyclerViewAdapterFactory;", "recyclerViewAdapterFactory", "Lcom/expedia/bookings/sdui/factory/EGComponentsRecyclerViewAdapterFactory;", "getRecyclerViewAdapterFactory", "()Lcom/expedia/bookings/sdui/factory/EGComponentsRecyclerViewAdapterFactory;", "setRecyclerViewAdapterFactory", "(Lcom/expedia/bookings/sdui/factory/EGComponentsRecyclerViewAdapterFactory;)V", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "setStringSource", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "Lcom/expedia/bookings/androidcommon/util/ScreenDimensionSource;", "screenDimensionSource", "Lcom/expedia/bookings/androidcommon/util/ScreenDimensionSource;", "getScreenDimensionSource", "()Lcom/expedia/bookings/androidcommon/util/ScreenDimensionSource;", "setScreenDimensionSource", "(Lcom/expedia/bookings/androidcommon/util/ScreenDimensionSource;)V", "Lcom/expedia/android/trips/databinding/LegacyTripsFragmentBinding;", "binding", "Lcom/expedia/android/trips/databinding/LegacyTripsFragmentBinding;", "Lcom/expedia/bookings/sdui/triplist/RecyclerViewChildViewManager;", "recyclerViewChildViewManager", "Lcom/expedia/bookings/sdui/triplist/RecyclerViewChildViewManager;", "getRecyclerViewChildViewManager", "()Lcom/expedia/bookings/sdui/triplist/RecyclerViewChildViewManager;", "setRecyclerViewChildViewManager", "(Lcom/expedia/bookings/sdui/triplist/RecyclerViewChildViewManager;)V", "getRecyclerViewChildViewManager$annotations", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LegacyTripsFragment extends AbstractLegacyTripsFragment {
    public static final int $stable = 8;
    private LegacyTripsFragmentBinding binding;
    public EGComponentsRecyclerViewAdapterFactory recyclerViewAdapterFactory;
    private RecyclerViewChildViewManager recyclerViewChildViewManager;
    public ScreenDimensionSource screenDimensionSource;
    public StringSource stringSource;

    private final void handleAdaptiveLayout(List<? extends AbstractC36062d<?>> items, C36070l recyclerViewAdapter) {
        LegacyTripsFragmentBinding legacyTripsFragmentBinding;
        Object next;
        LinearLayoutManager linearLayoutManager;
        boolean z14 = (getTripsViewArgs() instanceof TripsViewArgs.Trips) || (getTripsViewArgs() instanceof TripsViewArgs.Filtered);
        boolean z15 = getScreenDimensionSource().getWidth() > 600;
        Iterator<T> it = items.iterator();
        while (true) {
            legacyTripsFragmentBinding = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Object objMo107865b = ((AbstractC36062d) next).getViewModel();
            TripsFullBleedImageCardViewModel tripsFullBleedImageCardViewModel = objMo107865b instanceof TripsFullBleedImageCardViewModel ? (TripsFullBleedImageCardViewModel) objMo107865b : null;
            if ((tripsFullBleedImageCardViewModel != null ? tripsFullBleedImageCardViewModel.getContainerTheme() : null) == EnumC24123c.f85172e) {
                break;
            }
        }
        boolean z16 = next != null;
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        C36063e c36063e = new C36063e(new TripsEGCItemSpacer(resources, getScreenDimensionSource(), Integer.valueOf(getResources().getDimensionPixelSize(C18515R.dimen.spacing__2x)), recyclerViewAdapter, Boolean.valueOf(z14 && z15), z16));
        if (z16 && z14 && z15) {
            GridLayoutManager gridLayoutManager = new GridLayoutManager(requireContext(), 2);
            gridLayoutManager.m22160D(new AdaptiveSpanSizeLookup(recyclerViewAdapter));
            linearLayoutManager = gridLayoutManager;
        } else {
            linearLayoutManager = new LinearLayoutManager(requireContext());
        }
        if (z16 && z14) {
            RecyclerViewChildViewManager recyclerViewChildViewManager = this.recyclerViewChildViewManager;
            if (recyclerViewChildViewManager == null) {
                LegacyTripsFragmentBinding legacyTripsFragmentBinding2 = this.binding;
                if (legacyTripsFragmentBinding2 == null) {
                    Intrinsics.m123828w("binding");
                    legacyTripsFragmentBinding2 = null;
                }
                RecyclerView recyclerView = legacyTripsFragmentBinding2.recyclerView;
                Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
                recyclerViewChildViewManager = new RecyclerViewChildViewManager(recyclerView, recyclerViewAdapter, z15);
            }
            this.recyclerViewChildViewManager = recyclerViewChildViewManager;
            recyclerViewChildViewManager.enableAdaptiveLayout();
        } else {
            RecyclerViewChildViewManager recyclerViewChildViewManager2 = this.recyclerViewChildViewManager;
            if (recyclerViewChildViewManager2 != null) {
                recyclerViewChildViewManager2.disableAdaptiveLayout();
            }
        }
        LegacyTripsFragmentBinding legacyTripsFragmentBinding3 = this.binding;
        if (legacyTripsFragmentBinding3 == null) {
            Intrinsics.m123828w("binding");
        } else {
            legacyTripsFragmentBinding = legacyTripsFragmentBinding3;
        }
        RecyclerView recyclerView2 = legacyTripsFragmentBinding.recyclerView;
        if (!Intrinsics.m123810e(recyclerView2.getLayoutManager(), linearLayoutManager)) {
            recyclerView2.setLayoutManager(linearLayoutManager);
        }
        if (recyclerView2.getItemDecorationCount() > 0) {
            recyclerView2.removeItemDecorationAt(0);
        }
        recyclerView2.addItemDecoration(c36063e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$3(C36070l c36070l, final LegacyTripsFragment legacyTripsFragment, final List list) {
        c36070l.submitList(list);
        Iterator<T> it = legacyTripsFragment.getOnChangeListeners().iterator();
        while (it.hasNext()) {
            final Function3 function3 = (Function3) it.next();
            LegacyTripsFragmentBinding legacyTripsFragmentBinding = legacyTripsFragment.binding;
            if (legacyTripsFragmentBinding == null) {
                Intrinsics.m123828w("binding");
                legacyTripsFragmentBinding = null;
            }
            legacyTripsFragmentBinding.recyclerView.post(new Runnable() { // from class: com.expedia.trips.legacy.i0
                @Override // java.lang.Runnable
                public final void run() {
                    LegacyTripsFragment.onViewCreated$lambda$3$lambda$2$lambda$1(list, function3, legacyTripsFragment);
                }
            });
        }
        Intrinsics.m123812g(list);
        legacyTripsFragment.handleAdaptiveLayout(list, c36070l);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$3$lambda$2$lambda$1(List list, Function3 function3, LegacyTripsFragment legacyTripsFragment) {
        Intrinsics.m123812g(list);
        if (list.isEmpty()) {
            return;
        }
        function3.invoke(legacyTripsFragment.getLegacyTripsFragmentBlockId(), LegacyTripTemplateLoadingState.LOADED_AND_RENDERED, Boolean.valueOf(legacyTripsFragment.getState().getRequired()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$5(LegacyTripsFragment legacyTripsFragment, SnackbarViewModel snackbarViewModel) {
        if (snackbarViewModel != null) {
            legacyTripsFragment.showSnackbar(snackbarViewModel);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$7(LegacyTripsFragment legacyTripsFragment, Boolean bool) {
        Iterator<T> it = legacyTripsFragment.getOnChangeListeners().iterator();
        while (it.hasNext()) {
            ((Function3) it.next()).invoke(legacyTripsFragment.getLegacyTripsFragmentBlockId(), bool.booleanValue() ? LegacyTripTemplateLoadingState.REFRESHING : LegacyTripTemplateLoadingState.SUCCESS, Boolean.valueOf(legacyTripsFragment.getState().getRequired()));
        }
        return Unit.f159932a;
    }

    private final void setTopPadding() {
        getViewModel().getToolbar().m18669j(getViewLifecycleOwner(), new LegacyTripsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.trips.legacy.e0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LegacyTripsFragment.setTopPadding$lambda$12(this.f55086d, (InterfaceViewOnClickListenerC81572k) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setTopPadding$lambda$12(LegacyTripsFragment legacyTripsFragment, InterfaceViewOnClickListenerC81572k interfaceViewOnClickListenerC81572k) {
        TripsViewArgs tripsViewArgs = legacyTripsFragment.getTripsViewArgs();
        LegacyTripsFragmentBinding legacyTripsFragmentBinding = null;
        TripsViewArgs.Trips trips = tripsViewArgs instanceof TripsViewArgs.Trips ? (TripsViewArgs.Trips) tripsViewArgs : null;
        if (trips != null && !trips.isInModalActivity()) {
            String primaryText = interfaceViewOnClickListenerC81572k != null ? interfaceViewOnClickListenerC81572k.getPrimaryText() : null;
            if (primaryText != null && primaryText.length() != 0) {
                LegacyTripsFragmentBinding legacyTripsFragmentBinding2 = legacyTripsFragment.binding;
                if (legacyTripsFragmentBinding2 == null) {
                    Intrinsics.m123828w("binding");
                } else {
                    legacyTripsFragmentBinding = legacyTripsFragmentBinding2;
                }
                RecyclerView recyclerView = legacyTripsFragmentBinding.recyclerView;
                recyclerView.setClipToPadding(false);
                recyclerView.setPadding(recyclerView.getPaddingLeft(), DeviceUtils.dpToPx(recyclerView.getContext(), 56), recyclerView.getPaddingRight(), recyclerView.getPaddingBottom());
            }
        }
        return Unit.f159932a;
    }

    @NotNull
    public final EGComponentsRecyclerViewAdapterFactory getRecyclerViewAdapterFactory() {
        EGComponentsRecyclerViewAdapterFactory eGComponentsRecyclerViewAdapterFactory = this.recyclerViewAdapterFactory;
        if (eGComponentsRecyclerViewAdapterFactory != null) {
            return eGComponentsRecyclerViewAdapterFactory;
        }
        Intrinsics.m123828w("recyclerViewAdapterFactory");
        return null;
    }

    public final RecyclerViewChildViewManager getRecyclerViewChildViewManager() {
        return this.recyclerViewChildViewManager;
    }

    @NotNull
    public final ScreenDimensionSource getScreenDimensionSource() {
        ScreenDimensionSource screenDimensionSource = this.screenDimensionSource;
        if (screenDimensionSource != null) {
            return screenDimensionSource;
        }
        Intrinsics.m123828w("screenDimensionSource");
        return null;
    }

    @NotNull
    public final StringSource getStringSource() {
        StringSource stringSource = this.stringSource;
        if (stringSource != null) {
            return stringSource;
        }
        Intrinsics.m123828w("stringSource");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LegacyTripsFragmentBinding legacyTripsFragmentBindingInflate = LegacyTripsFragmentBinding.inflate(inflater, container, false);
        this.binding = legacyTripsFragmentBindingInflate;
        if (legacyTripsFragmentBindingInflate == null) {
            Intrinsics.m123828w("binding");
            legacyTripsFragmentBindingInflate = null;
        }
        LinearLayout root = legacyTripsFragmentBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.expedia.trips.legacy.AbstractLegacyTripsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        RecyclerViewChildViewManager recyclerViewChildViewManager = this.recyclerViewChildViewManager;
        if (recyclerViewChildViewManager != null) {
            recyclerViewChildViewManager.disableAdaptiveLayout();
        }
        this.recyclerViewChildViewManager = null;
    }

    @Override // com.expedia.trips.legacy.AbstractLegacyTripsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getViewModel().onViewCreated();
        final C36070l c36070lCreate = getRecyclerViewAdapterFactory().create(getViewModel());
        LegacyTripsFragmentBinding legacyTripsFragmentBinding = this.binding;
        if (legacyTripsFragmentBinding == null) {
            Intrinsics.m123828w("binding");
            legacyTripsFragmentBinding = null;
        }
        legacyTripsFragmentBinding.recyclerView.setAdapter(c36070lCreate);
        setTopPadding();
        getViewModel().getListItems().m18669j(getViewLifecycleOwner(), new LegacyTripsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.trips.legacy.f0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LegacyTripsFragment.onViewCreated$lambda$3(c36070lCreate, this, (List) obj);
            }
        }));
        getViewModel().getToast().m18669j(getViewLifecycleOwner(), new LegacyTripsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.trips.legacy.g0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LegacyTripsFragment.onViewCreated$lambda$5(this.f55091d, (SnackbarViewModel) obj);
            }
        }));
        getViewModel().getDisplayMutationLoading().m18669j(getViewLifecycleOwner(), new LegacyTripsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.trips.legacy.h0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LegacyTripsFragment.onViewCreated$lambda$7(this.f55093d, (Boolean) obj);
            }
        }));
    }

    public final void setRecyclerViewAdapterFactory(@NotNull EGComponentsRecyclerViewAdapterFactory eGComponentsRecyclerViewAdapterFactory) {
        Intrinsics.checkNotNullParameter(eGComponentsRecyclerViewAdapterFactory, "<set-?>");
        this.recyclerViewAdapterFactory = eGComponentsRecyclerViewAdapterFactory;
    }

    public final void setRecyclerViewChildViewManager(RecyclerViewChildViewManager recyclerViewChildViewManager) {
        this.recyclerViewChildViewManager = recyclerViewChildViewManager;
    }

    public final void setScreenDimensionSource(@NotNull ScreenDimensionSource screenDimensionSource) {
        Intrinsics.checkNotNullParameter(screenDimensionSource, "<set-?>");
        this.screenDimensionSource = screenDimensionSource;
    }

    public final void setStringSource(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "<set-?>");
        this.stringSource = stringSource;
    }

    public static /* synthetic */ void getRecyclerViewChildViewManager$annotations() {
    }
}
