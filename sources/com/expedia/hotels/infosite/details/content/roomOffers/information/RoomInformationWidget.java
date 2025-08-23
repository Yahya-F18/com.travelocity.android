package com.expedia.hotels.infosite.details.content.roomOffers.information;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.view.C1525t;
import androidx.view.ComponentActivity;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.androidcommon.extensions.TextViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.stringFetcher.HtmlCompat;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.infosite.gallery.content.HotelDetailGalleryView;
import com.expediagroup.egds.tokens.C18515R;
import com.p063eg.android.p064ui.components.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: RoomInformationWidget.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+J$\u0010,\u001a\u00020)2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/0.2\u0006\u00100\u001a\u00020\u000fH\u0002R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\r\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\r\u001a\u0004\b\u001e\u0010\u001bR\u001b\u0010 \u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\r\u001a\u0004\b\"\u0010#R\u001b\u0010%\u001a\u00020!8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\r\u001a\u0004\b&\u0010#¨\u00061"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/content/roomOffers/information/RoomInformationWidget;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "toolbar", "Lcom/expedia/android/design/component/UDSToolbar;", "getToolbar", "()Lcom/expedia/android/design/component/UDSToolbar;", "toolbar$delegate", "Lkotlin/properties/ReadOnlyProperty;", "container", "Landroid/view/ViewGroup;", "getContainer", "()Landroid/view/ViewGroup;", "container$delegate", "gallery", "Lcom/expedia/hotels/infosite/gallery/content/HotelDetailGalleryView;", "getGallery", "()Lcom/expedia/hotels/infosite/gallery/content/HotelDetailGalleryView;", "gallery$delegate", "heading", "Lcom/eg/android/ui/components/TextView;", "getHeading", "()Lcom/eg/android/ui/components/TextView;", "heading$delegate", "subHeading", "getSubHeading", "subHeading$delegate", "contentContainer", "Landroid/widget/LinearLayout;", "getContentContainer", "()Landroid/widget/LinearLayout;", "contentContainer$delegate", "roomContainer", "getRoomContainer", "roomContainer$delegate", "bindViewModel", "", "viewModel", "Lcom/expedia/hotels/infosite/details/content/roomOffers/information/RoomInformationWidgetViewModel;", "createRoomDetailContent", "pair", "Lkotlin/Pair;", "", "viewGroup", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class RoomInformationWidget extends FrameLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(RoomInformationWidget.class, "toolbar", "getToolbar()Lcom/expedia/android/design/component/UDSToolbar;", 0)), Reflection.m123848l(new PropertyReference1Impl(RoomInformationWidget.class, "container", "getContainer()Landroid/view/ViewGroup;", 0)), Reflection.m123848l(new PropertyReference1Impl(RoomInformationWidget.class, "gallery", "getGallery()Lcom/expedia/hotels/infosite/gallery/content/HotelDetailGalleryView;", 0)), Reflection.m123848l(new PropertyReference1Impl(RoomInformationWidget.class, "heading", "getHeading()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(RoomInformationWidget.class, "subHeading", "getSubHeading()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(RoomInformationWidget.class, "contentContainer", "getContentContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(RoomInformationWidget.class, "roomContainer", "getRoomContainer()Landroid/widget/LinearLayout;", 0))};
    public static final int $stable = 8;

    /* renamed from: container$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty container;

    /* renamed from: contentContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty contentContainer;

    /* renamed from: gallery$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty gallery;

    /* renamed from: heading$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty heading;

    /* renamed from: roomContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty roomContainer;

    /* renamed from: subHeading$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty subHeading;

    /* renamed from: toolbar$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty toolbar;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoomInformationWidget(@NotNull final Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.toolbar = KotterKnifeKt.bindView(this, C15181R.id.toolbar);
        this.container = KotterKnifeKt.bindView(this, C15181R.id.container);
        this.gallery = KotterKnifeKt.bindView(this, C15181R.id.gallery);
        this.heading = KotterKnifeKt.bindView(this, C15181R.id.room_heading);
        this.subHeading = KotterKnifeKt.bindView(this, C15181R.id.room_sub_heading);
        this.contentContainer = KotterKnifeKt.bindView(this, C15181R.id.room_detail_content_container);
        this.roomContainer = KotterKnifeKt.bindView(this, C15181R.id.room_offers_container);
        View.inflate(context, C15181R.layout.room_information_widget, this);
        getToolbar().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.hotels.infosite.details.content.roomOffers.information.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RoomInformationWidget._init_$lambda$0(context, view);
            }
        });
        addView(C10637Ui.setUpStatusBar(context, getToolbar(), getContainer()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(Context context, View view) {
        C1525t onBackPressedDispatcher;
        ComponentActivity componentActivity = context instanceof ComponentActivity ? (ComponentActivity) context : null;
        if (componentActivity == null || (onBackPressedDispatcher = componentActivity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.m4808l();
    }

    private final void createRoomDetailContent(Pair<String, String> pair, ViewGroup viewGroup) {
        LinearLayout linearLayout = (LinearLayout) C10637Ui.inflate(C15181R.layout.room_detail_content_row, viewGroup, false);
        TextView textView = (TextView) linearLayout.findViewById(C15181R.id.room_content_heading);
        TextView textView2 = (TextView) linearLayout.findViewById(C15181R.id.room_content_item);
        textView.setText(pair.m122970e());
        textView2.setText(HtmlCompat.INSTANCE.fromHtml(pair.m122971f()));
        viewGroup.addView(linearLayout);
    }

    private final ViewGroup getContainer() {
        return (ViewGroup) this.container.getValue(this, $$delegatedProperties[1]);
    }

    private final LinearLayout getContentContainer() {
        return (LinearLayout) this.contentContainer.getValue(this, $$delegatedProperties[5]);
    }

    private final TextView getHeading() {
        return (TextView) this.heading.getValue(this, $$delegatedProperties[3]);
    }

    private final TextView getSubHeading() {
        return (TextView) this.subHeading.getValue(this, $$delegatedProperties[4]);
    }

    private final UDSToolbar getToolbar() {
        return (UDSToolbar) this.toolbar.getValue(this, $$delegatedProperties[0]);
    }

    public final void bindViewModel(@NotNull RoomInformationWidgetViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        getToolbar().setToolbarTitle(viewModel.getToolbarTitle());
        getToolbar().setNavIcon(getContext().getDrawable(C18515R.drawable.icon__close));
        getToolbar().setNavigationContentDescription(C9671R.string.toolbar_nav_icon_close_cont_desc);
        getGallery().setGalleryItems(new ArrayList<>(viewModel.getGallery()), true);
        TextViewExtensionsKt.setTextAndVisibility(getHeading(), viewModel.getRoomHeading());
        TextViewExtensionsKt.setTextAndVisibility(getSubHeading(), viewModel.getRoomSubHeading());
        ViewExtensionsKt.setVisibility(getContentContainer(), !viewModel.getRoomDetailContent().isEmpty());
        getContentContainer().removeAllViews();
        LinearLayout contentContainer = getContentContainer();
        Iterator<T> it = viewModel.getRoomDetailContent().iterator();
        while (it.hasNext()) {
            createRoomDetailContent((Pair) it.next(), contentContainer);
        }
    }

    @NotNull
    public final HotelDetailGalleryView getGallery() {
        return (HotelDetailGalleryView) this.gallery.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final LinearLayout getRoomContainer() {
        return (LinearLayout) this.roomContainer.getValue(this, $$delegatedProperties[6]);
    }
}
