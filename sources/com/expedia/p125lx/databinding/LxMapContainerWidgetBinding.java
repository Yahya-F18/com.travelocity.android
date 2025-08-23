package com.expedia.p125lx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.annotation.NonNull;
import com.expedia.android.maps.view.EGMapView;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.infosite.redemption.view.LXRedemptionWidget;
import com.expedia.p125lx.infosite.view.LXDetailSectionDataWidget;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes2.dex */
public final class LxMapContainerWidgetBinding implements InterfaceC29070a {

    @NonNull
    public final LXDetailSectionDataWidget eventLocation;

    @NonNull
    public final EGMapView lxInfositeMiniEgMapView;

    @NonNull
    public final ImageButton readMore;

    @NonNull
    public final LXRedemptionWidget redemptionContainer;

    @NonNull
    private final View rootView;

    @NonNull
    public final TextView sectionContent;

    @NonNull
    public final TextView sectionTitle;

    private LxMapContainerWidgetBinding(@NonNull View view, @NonNull LXDetailSectionDataWidget lXDetailSectionDataWidget, @NonNull EGMapView eGMapView, @NonNull ImageButton imageButton, @NonNull LXRedemptionWidget lXRedemptionWidget, @NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = view;
        this.eventLocation = lXDetailSectionDataWidget;
        this.lxInfositeMiniEgMapView = eGMapView;
        this.readMore = imageButton;
        this.redemptionContainer = lXRedemptionWidget;
        this.sectionContent = textView;
        this.sectionTitle = textView2;
    }

    @NonNull
    public static LxMapContainerWidgetBinding bind(@NonNull View view) {
        int i14 = C16007R.id.event_location;
        LXDetailSectionDataWidget lXDetailSectionDataWidget = (LXDetailSectionDataWidget) C29071b.m86554a(view, i14);
        if (lXDetailSectionDataWidget != null) {
            i14 = C16007R.id.lx_infosite_mini_eg_map_view;
            EGMapView eGMapView = (EGMapView) C29071b.m86554a(view, i14);
            if (eGMapView != null) {
                i14 = C16007R.id.read_more;
                ImageButton imageButton = (ImageButton) C29071b.m86554a(view, i14);
                if (imageButton != null) {
                    i14 = C16007R.id.redemption_container;
                    LXRedemptionWidget lXRedemptionWidget = (LXRedemptionWidget) C29071b.m86554a(view, i14);
                    if (lXRedemptionWidget != null) {
                        i14 = C16007R.id.section_content;
                        TextView textView = (TextView) C29071b.m86554a(view, i14);
                        if (textView != null) {
                            i14 = C16007R.id.section_title;
                            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                            if (textView2 != null) {
                                return new LxMapContainerWidgetBinding(view, lXDetailSectionDataWidget, eGMapView, imageButton, lXRedemptionWidget, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static LxMapContainerWidgetBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C16007R.layout.lx_map_container_widget, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
