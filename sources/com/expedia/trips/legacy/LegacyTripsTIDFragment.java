package com.expedia.trips.legacy;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.trips.databinding.LegacyTripsTidFragmentBinding;
import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModel;
import com.expedia.bookings.androidcommon.util.ScreenDimensionSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.sdui.TripsEGCItemSpacer;
import com.expedia.bookings.sdui.factory.EGComponentsRecyclerViewAdapterFactory;
import com.expediagroup.egds.tokens.C18515R;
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

/* compiled from: LegacyTripsTIDFragment.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u001a\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000¨\u0006#"}, m122960d2 = {"Lcom/expedia/trips/legacy/LegacyTripsTIDFragment;", "Lcom/expedia/trips/legacy/AbstractLegacyTripsFragment;", "<init>", "()V", "recyclerViewAdapterFactory", "Lcom/expedia/bookings/sdui/factory/EGComponentsRecyclerViewAdapterFactory;", "getRecyclerViewAdapterFactory", "()Lcom/expedia/bookings/sdui/factory/EGComponentsRecyclerViewAdapterFactory;", "setRecyclerViewAdapterFactory", "(Lcom/expedia/bookings/sdui/factory/EGComponentsRecyclerViewAdapterFactory;)V", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "setStringSource", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "screenDimensionSource", "Lcom/expedia/bookings/androidcommon/util/ScreenDimensionSource;", "getScreenDimensionSource", "()Lcom/expedia/bookings/androidcommon/util/ScreenDimensionSource;", "setScreenDimensionSource", "(Lcom/expedia/bookings/androidcommon/util/ScreenDimensionSource;)V", "binding", "Lcom/expedia/android/trips/databinding/LegacyTripsTidFragmentBinding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LegacyTripsTIDFragment extends AbstractLegacyTripsFragment {
    public static final int $stable = 8;
    private LegacyTripsTidFragmentBinding binding;
    public EGComponentsRecyclerViewAdapterFactory recyclerViewAdapterFactory;
    public ScreenDimensionSource screenDimensionSource;
    public StringSource stringSource;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$1(C36070l c36070l, List list) {
        c36070l.submitList(list);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$3(LegacyTripsTIDFragment legacyTripsTIDFragment, SnackbarViewModel snackbarViewModel) {
        if (snackbarViewModel != null) {
            legacyTripsTIDFragment.showSnackbar(snackbarViewModel);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$5(LegacyTripsTIDFragment legacyTripsTIDFragment, Boolean bool) {
        Iterator<T> it = legacyTripsTIDFragment.getOnChangeListeners().iterator();
        while (it.hasNext()) {
            ((Function3) it.next()).invoke(legacyTripsTIDFragment.getLegacyTripsFragmentBlockId(), bool.booleanValue() ? LegacyTripTemplateLoadingState.REFRESHING : LegacyTripTemplateLoadingState.SUCCESS, Boolean.valueOf(legacyTripsTIDFragment.getState().getRequired()));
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
        LegacyTripsTidFragmentBinding legacyTripsTidFragmentBindingInflate = LegacyTripsTidFragmentBinding.inflate(inflater, container, false);
        this.binding = legacyTripsTidFragmentBindingInflate;
        if (legacyTripsTidFragmentBindingInflate == null) {
            Intrinsics.m123828w("binding");
            legacyTripsTidFragmentBindingInflate = null;
        }
        LinearLayout root = legacyTripsTidFragmentBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.expedia.trips.legacy.AbstractLegacyTripsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getViewModel().onViewCreated();
        final C36070l c36070lCreate = getRecyclerViewAdapterFactory().create(getViewModel());
        LegacyTripsTidFragmentBinding legacyTripsTidFragmentBinding = this.binding;
        if (legacyTripsTidFragmentBinding == null) {
            Intrinsics.m123828w("binding");
            legacyTripsTidFragmentBinding = null;
        }
        RecyclerView recyclerView = legacyTripsTidFragmentBinding.recyclerView;
        recyclerView.setAdapter(c36070lCreate);
        Resources resources = recyclerView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        recyclerView.addItemDecoration(new C36063e(new TripsEGCItemSpacer(resources, getScreenDimensionSource(), Integer.valueOf(recyclerView.getResources().getDimensionPixelSize(C18515R.dimen.spacing__2x)), null, null, false, 56, null)));
        getViewModel().getListItems().m18669j(getViewLifecycleOwner(), new LegacyTripsTIDFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.trips.legacy.k0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LegacyTripsTIDFragment.onViewCreated$lambda$1(c36070lCreate, (List) obj);
            }
        }));
        getViewModel().getToast().m18669j(getViewLifecycleOwner(), new LegacyTripsTIDFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.trips.legacy.l0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LegacyTripsTIDFragment.onViewCreated$lambda$3(this.f55104d, (SnackbarViewModel) obj);
            }
        }));
        getViewModel().getDisplayMutationLoading().m18669j(getViewLifecycleOwner(), new LegacyTripsTIDFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.trips.legacy.m0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LegacyTripsTIDFragment.onViewCreated$lambda$5(this.f55106d, (Boolean) obj);
            }
        }));
    }

    public final void setRecyclerViewAdapterFactory(@NotNull EGComponentsRecyclerViewAdapterFactory eGComponentsRecyclerViewAdapterFactory) {
        Intrinsics.checkNotNullParameter(eGComponentsRecyclerViewAdapterFactory, "<set-?>");
        this.recyclerViewAdapterFactory = eGComponentsRecyclerViewAdapterFactory;
    }

    public final void setScreenDimensionSource(@NotNull ScreenDimensionSource screenDimensionSource) {
        Intrinsics.checkNotNullParameter(screenDimensionSource, "<set-?>");
        this.screenDimensionSource = screenDimensionSource;
    }

    public final void setStringSource(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "<set-?>");
        this.stringSource = stringSource;
    }
}
