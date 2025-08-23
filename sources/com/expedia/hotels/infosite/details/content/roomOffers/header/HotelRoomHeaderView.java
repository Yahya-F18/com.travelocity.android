package com.expedia.hotels.infosite.details.content.roomOffers.header;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.expedia.android.design.component.UDSImageMissingDrawable;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.bitmaps.HotelMedia;
import com.expedia.bookings.androidcommon.bitmaps.PicassoHelper;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewOnClickExtensionsKt;
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.ViewInflaterSource;
import com.expedia.hotels.C15181R;
import com.p063eg.android.p064ui.components.TextView;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: HotelRoomHeaderView.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J5\u0010\u0016\u001a\u00020\u000e2\u001c\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u000e¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001cR%\u0010\u001f\u001a\u0010\u0012\f\u0012\n \u001e*\u0004\u0018\u00010\u000e0\u000e0\u001d8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R%\u0010#\u001a\u0010\u0012\f\u0012\n \u001e*\u0004\u0018\u00010\u000e0\u000e0\u001d8\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R%\u0010%\u001a\u0010\u0012\f\u0012\n \u001e*\u0004\u0018\u00010\u000e0\u000e0\u001d8\u0006¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"R!\u0010-\u001a\u00020'8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b(\u0010)\u0012\u0004\b,\u0010\u001b\u001a\u0004\b*\u0010+R!\u00101\u001a\u00020'8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b.\u0010)\u0012\u0004\b0\u0010\u001b\u001a\u0004\b/\u0010+R!\u00107\u001a\u0002028FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b3\u0010)\u0012\u0004\b6\u0010\u001b\u001a\u0004\b4\u00105R!\u0010;\u001a\u00020'8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b8\u0010)\u0012\u0004\b:\u0010\u001b\u001a\u0004\b9\u0010+R\u001b\u0010>\u001a\u0002028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b<\u0010)\u001a\u0004\b=\u00105R\u001b\u0010C\u001a\u00020?8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b@\u0010)\u001a\u0004\bA\u0010BR\u0014\u0010E\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010H\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010I¨\u0006J"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/content/roomOffers/header/HotelRoomHeaderView;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/utils/ViewInflaterSource;", "viewInflaterSource", "Lcom/expedia/bookings/androidcommon/bitmaps/PicassoHelper$Builder;", "picassoBuilder", "Lcom/expedia/hotels/infosite/details/content/roomOffers/header/HotelRoomHeaderViewModel;", "viewModel", "<init>", "(Landroid/content/Context;Lcom/expedia/bookings/utils/ViewInflaterSource;Lcom/expedia/bookings/androidcommon/bitmaps/PicassoHelper$Builder;Lcom/expedia/hotels/infosite/details/content/roomOffers/header/HotelRoomHeaderViewModel;)V", "Lcom/expedia/bookings/androidcommon/bitmaps/HotelMedia;", "imageHotelMedia", "", "loadImageOnGlobalLayout", "(Lcom/expedia/bookings/androidcommon/bitmaps/HotelMedia;)V", "Lkotlin/Triple;", "", "triple", "Landroid/view/ViewGroup;", "viewGroup", "createFeatureContent", "(Lkotlin/Triple;Landroid/view/ViewGroup;)V", "bindViewModel", "(Lcom/expedia/hotels/infosite/details/content/roomOffers/header/HotelRoomHeaderViewModel;)V", "recycleImageView", "()V", "Lcom/expedia/hotels/infosite/details/content/roomOffers/header/HotelRoomHeaderViewModel;", "Lvt3/b;", "kotlin.jvm.PlatformType", "roomImageClickedSubject", "Lvt3/b;", "getRoomImageClickedSubject", "()Lvt3/b;", "roomInfoClickedSubject", "getRoomInfoClickedSubject", "roomViewDetailsClickedSubject", "getRoomViewDetailsClickedSubject", "Landroid/widget/ImageView;", "headerImageView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getHeaderImageView", "()Landroid/widget/ImageView;", "getHeaderImageView$annotations", "headerImageView", "roomPhotoCountView$delegate", "getRoomPhotoCountView", "getRoomPhotoCountView$annotations", "roomPhotoCountView", "Lcom/eg/android/ui/components/TextView;", "roomTypeTextView$delegate", "getRoomTypeTextView", "()Lcom/eg/android/ui/components/TextView;", "getRoomTypeTextView$annotations", "roomTypeTextView", "roomInfoIcon$delegate", "getRoomInfoIcon", "getRoomInfoIcon$annotations", "roomInfoIcon", "viewDetailsTextView$delegate", "getViewDetailsTextView", "viewDetailsTextView", "Landroid/widget/LinearLayout;", "featuresContainer$delegate", "getFeaturesContainer", "()Landroid/widget/LinearLayout;", "featuresContainer", "Lcom/expedia/bookings/androidcommon/bitmaps/PicassoHelper;", "picassoHelper", "Lcom/expedia/bookings/androidcommon/bitmaps/PicassoHelper;", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "namedDrawableFinder", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelRoomHeaderView extends RelativeLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(HotelRoomHeaderView.class, "headerImageView", "getHeaderImageView()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomHeaderView.class, "roomPhotoCountView", "getRoomPhotoCountView()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomHeaderView.class, "roomTypeTextView", "getRoomTypeTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomHeaderView.class, "roomInfoIcon", "getRoomInfoIcon()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomHeaderView.class, "viewDetailsTextView", "getViewDetailsTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomHeaderView.class, "featuresContainer", "getFeaturesContainer()Landroid/widget/LinearLayout;", 0))};
    public static final int $stable = 8;

    /* renamed from: featuresContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty featuresContainer;

    /* renamed from: headerImageView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty headerImageView;

    @NotNull
    private final NamedDrawableFinder namedDrawableFinder;

    @NotNull
    private final PicassoHelper picassoHelper;

    @NotNull
    private final C78332b<Unit> roomImageClickedSubject;

    @NotNull
    private final C78332b<Unit> roomInfoClickedSubject;

    /* renamed from: roomInfoIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty roomInfoIcon;

    /* renamed from: roomPhotoCountView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty roomPhotoCountView;

    /* renamed from: roomTypeTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty roomTypeTextView;

    @NotNull
    private final C78332b<Unit> roomViewDetailsClickedSubject;

    /* renamed from: viewDetailsTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty viewDetailsTextView;

    @NotNull
    private final HotelRoomHeaderViewModel viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelRoomHeaderView(@NotNull Context context, @NotNull ViewInflaterSource viewInflaterSource, @NotNull PicassoHelper.Builder picassoBuilder, @NotNull HotelRoomHeaderViewModel viewModel) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewInflaterSource, "viewInflaterSource");
        Intrinsics.checkNotNullParameter(picassoBuilder, "picassoBuilder");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.roomImageClickedSubject = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.roomInfoClickedSubject = c78332bM246056c2;
        C78332b<Unit> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.roomViewDetailsClickedSubject = c78332bM246056c3;
        this.headerImageView = KotterKnifeKt.bindView(this, C15181R.id.header_image_view);
        this.roomPhotoCountView = KotterKnifeKt.bindView(this, C15181R.id.room_photo_indicator);
        this.roomTypeTextView = KotterKnifeKt.bindView(this, C15181R.id.room_type_text_view);
        this.roomInfoIcon = KotterKnifeKt.bindView(this, C15181R.id.room_info_icon);
        this.viewDetailsTextView = KotterKnifeKt.bindView(this, C15181R.id.view_details_text);
        this.featuresContainer = KotterKnifeKt.bindView(this, C15181R.id.room_features_container);
        viewInflaterSource.inflate(viewModel.getLayoutResource(), this);
        UDSImageMissingDrawable uDSImageMissingDrawable = new UDSImageMissingDrawable(context);
        getHeaderImageView().setImageDrawable(uDSImageMissingDrawable);
        this.picassoHelper = picassoBuilder.setImageView(getHeaderImageView()).setPlaceholder(uDSImageMissingDrawable).build();
        this.namedDrawableFinder = new NamedDrawableFinder(context);
        bindViewModel(viewModel);
    }

    private final void createFeatureContent(Triple<String, String, String> triple, ViewGroup viewGroup) {
        LinearLayout linearLayout = (LinearLayout) C10637Ui.inflate(this.viewModel.getFeatureRowLayout(), viewGroup, false);
        TextView textView = (TextView) linearLayout.findViewById(C15181R.id.feature_name);
        ImageView imageView = (ImageView) linearLayout.findViewById(C15181R.id.feature_icon);
        textView.setText(triple.m122988d());
        String strM122990f = triple.m122990f();
        if (strM122990f == null || strM122990f.length() == 0) {
            imageView.setImageDrawable(this.namedDrawableFinder.getIconDrawableFromName(triple.m122989e()));
        } else {
            imageView.setImageDrawable(this.namedDrawableFinder.getIconDrawableFromName(triple.m122990f()));
        }
        viewGroup.addView(linearLayout);
    }

    private final void loadImageOnGlobalLayout(final HotelMedia imageHotelMedia) {
        getHeaderImageView().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.expedia.hotels.infosite.details.content.roomOffers.header.HotelRoomHeaderView.loadImageOnGlobalLayout.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                HotelRoomHeaderView.this.getHeaderImageView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
                HotelRoomHeaderView.this.picassoHelper.load(imageHotelMedia.getBestUrls(HotelRoomHeaderView.this.getHeaderImageView().getWidth() / 2));
            }
        });
    }

    public final void bindViewModel(@NotNull HotelRoomHeaderViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        HotelMedia imageHotelMedia = viewModel.getImageHotelMedia();
        if (imageHotelMedia == null) {
            getHeaderImageView().setVisibility(8);
        } else {
            getHeaderImageView().setVisibility(0);
            getHeaderImageView().setContentDescription(viewModel.getRoomImageDescription());
            loadImageOnGlobalLayout(imageHotelMedia);
        }
        getRoomTypeTextView().setText(viewModel.getRoomTypeString());
        ViewOnClickExtensionsKt.subscribeOnClick(getRoomInfoIcon(), this.roomInfoClickedSubject);
        ViewExtensionsKt.setVisibility(getRoomInfoIcon(), viewModel.getRoomInfoIconVisibility());
        getRoomInfoIcon().setContentDescription(viewModel.getRoomInfoIconContentDescription());
        AccessibilityUtil.appendRoleContDesc(getViewDetailsTextView(), viewModel.getRoomDetailsContentDescription(), C10001R.string.accessibility_cont_desc_role_button);
        ViewExtensionsKt.setVisibility(getViewDetailsTextView(), viewModel.getShowImprovedRoomSelection());
        ViewOnClickExtensionsKt.subscribeOnClick(getViewDetailsTextView(), this.roomViewDetailsClickedSubject);
        ViewExtensionsKt.setVisibility(getFeaturesContainer(), viewModel.getRoomFeaturesVisibility());
        ViewExtensionsKt.setVisibility(getRoomPhotoCountView(), viewModel.hasRoomImages());
        if (!viewModel.getShowImprovedRoomSelection()) {
            if (viewModel.hasRoomImages()) {
                ViewOnClickExtensionsKt.subscribeOnClick(getHeaderImageView(), this.roomImageClickedSubject);
                return;
            }
            return;
        }
        getFeaturesContainer().removeAllViews();
        LinearLayout featuresContainer = getFeaturesContainer();
        Iterator<T> it = viewModel.getRoomFeatures().iterator();
        while (it.hasNext()) {
            createFeatureContent((Triple) it.next(), featuresContainer);
        }
        ViewOnClickExtensionsKt.subscribeOnClick(getHeaderImageView(), this.roomViewDetailsClickedSubject);
        ViewOnClickExtensionsKt.subscribeOnClick(getRoomPhotoCountView(), this.roomImageClickedSubject);
    }

    @NotNull
    public final LinearLayout getFeaturesContainer() {
        return (LinearLayout) this.featuresContainer.getValue(this, $$delegatedProperties[5]);
    }

    @NotNull
    public final ImageView getHeaderImageView() {
        return (ImageView) this.headerImageView.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final C78332b<Unit> getRoomImageClickedSubject() {
        return this.roomImageClickedSubject;
    }

    @NotNull
    public final C78332b<Unit> getRoomInfoClickedSubject() {
        return this.roomInfoClickedSubject;
    }

    @NotNull
    public final ImageView getRoomInfoIcon() {
        return (ImageView) this.roomInfoIcon.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final ImageView getRoomPhotoCountView() {
        return (ImageView) this.roomPhotoCountView.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final TextView getRoomTypeTextView() {
        return (TextView) this.roomTypeTextView.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final C78332b<Unit> getRoomViewDetailsClickedSubject() {
        return this.roomViewDetailsClickedSubject;
    }

    @NotNull
    public final TextView getViewDetailsTextView() {
        return (TextView) this.viewDetailsTextView.getValue(this, $$delegatedProperties[4]);
    }

    public final void recycleImageView() {
        Drawable drawable = getHeaderImageView().getDrawable();
        if (drawable != null) {
            drawable.setCallback(null);
        }
        getHeaderImageView().setImageDrawable(null);
    }

    public static /* synthetic */ void getHeaderImageView$annotations() {
    }

    public static /* synthetic */ void getRoomInfoIcon$annotations() {
    }

    public static /* synthetic */ void getRoomPhotoCountView$annotations() {
    }

    public static /* synthetic */ void getRoomTypeTextView$annotations() {
    }
}
