package com.expedia.p125lx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.component.UDSFloatingLoader;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.searchresults.filterfloatingbutton.FilterButtonWithCountWidget;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes2.dex */
public final class LxSearchResultsWidgetBinding implements InterfaceC29070a {

    @NonNull
    public final ComposeView compactSrpGridView;

    @NonNull
    public final UDSFloatingLoader lxSearchProgressView;

    @NonNull
    public final RecyclerView lxSearchResultsList;

    @NonNull
    private final View rootView;

    @NonNull
    public final ComposeView sortAndFilterWithMapButtonContainer;

    @NonNull
    public final FilterButtonWithCountWidget sortFilterButtonContainer;

    private LxSearchResultsWidgetBinding(@NonNull View view, @NonNull ComposeView composeView, @NonNull UDSFloatingLoader uDSFloatingLoader, @NonNull RecyclerView recyclerView, @NonNull ComposeView composeView2, @NonNull FilterButtonWithCountWidget filterButtonWithCountWidget) {
        this.rootView = view;
        this.compactSrpGridView = composeView;
        this.lxSearchProgressView = uDSFloatingLoader;
        this.lxSearchResultsList = recyclerView;
        this.sortAndFilterWithMapButtonContainer = composeView2;
        this.sortFilterButtonContainer = filterButtonWithCountWidget;
    }

    @NonNull
    public static LxSearchResultsWidgetBinding bind(@NonNull View view) {
        int i14 = C16007R.id.compact_srp_gridView;
        ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
        if (composeView != null) {
            i14 = C16007R.id.lx_search_progress_view;
            UDSFloatingLoader uDSFloatingLoader = (UDSFloatingLoader) C29071b.m86554a(view, i14);
            if (uDSFloatingLoader != null) {
                i14 = C16007R.id.lx_search_results_list;
                RecyclerView recyclerView = (RecyclerView) C29071b.m86554a(view, i14);
                if (recyclerView != null) {
                    i14 = C16007R.id.sort_and_filter_with_map_button_container;
                    ComposeView composeView2 = (ComposeView) C29071b.m86554a(view, i14);
                    if (composeView2 != null) {
                        i14 = C16007R.id.sort_filter_button_container;
                        FilterButtonWithCountWidget filterButtonWithCountWidget = (FilterButtonWithCountWidget) C29071b.m86554a(view, i14);
                        if (filterButtonWithCountWidget != null) {
                            return new LxSearchResultsWidgetBinding(view, composeView, uDSFloatingLoader, recyclerView, composeView2, filterButtonWithCountWidget);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static LxSearchResultsWidgetBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C16007R.layout.lx_search_results_widget, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
