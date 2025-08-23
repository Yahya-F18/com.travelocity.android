package com.expedia.hotels.infosite.gallery.content;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.bitmaps.IMedia;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewOnClickExtensionsKt;
import com.expedia.bookings.androidcommon.recycler.RecyclerGallery;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.infosite.gallery.content.dots.CarouselPagedDotsView;
import com.expedia.hotels.infosite.gallery.content.recycler.HotelDetailGalleryAdapter;
import com.expedia.hotels.infosite.gallery.content.recycler.HotelDetailGalleryRecyclerView;
import com.expedia.hotels.infosite.gallery.data.ImageDownloadStatus;
import com.expedia.p125lx.common.MapConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.android.p064ui.components.TextView;
import java.util.ArrayList;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import vt3.AbstractC78335e;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: HotelDetailGalleryView.kt */
@Metadata(m122959d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0018\u001a\u00020\n2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0017\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001e\u0010\u0010J\u000f\u0010\u001f\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001f\u0010\fJ\r\u0010 \u001a\u00020\r¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\"\u0010\u0010J\r\u0010#\u001a\u00020\n¢\u0006\u0004\b#\u0010\fJ\u0013\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$¢\u0006\u0004\b&\u0010'R%\u0010*\u001a\u0010\u0012\f\u0012\n )*\u0004\u0018\u00010\n0\n0(8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R%\u0010.\u001a\u0010\u0012\f\u0012\n )*\u0004\u0018\u00010\n0\n0(8\u0006¢\u0006\f\n\u0004\b.\u0010+\u001a\u0004\b/\u0010-R%\u00100\u001a\u0010\u0012\f\u0012\n )*\u0004\u0018\u00010\r0\r0(8\u0006¢\u0006\f\n\u0004\b0\u0010+\u001a\u0004\b1\u0010-R(\u0010\u0017\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0017\u00102\u0012\u0004\b6\u0010\f\u001a\u0004\b3\u0010\u0013\"\u0004\b4\u00105R!\u0010=\u001a\u0002078FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b8\u00109\u0012\u0004\b<\u0010\f\u001a\u0004\b:\u0010;R!\u0010C\u001a\u00020>8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b?\u00109\u0012\u0004\bB\u0010\f\u001a\u0004\b@\u0010AR!\u0010I\u001a\u00020D8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\bE\u00109\u0012\u0004\bH\u0010\f\u001a\u0004\bF\u0010GR!\u0010O\u001a\u00020J8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\bK\u00109\u0012\u0004\bN\u0010\f\u001a\u0004\bL\u0010MR!\u0010S\u001a\u00020J8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\bP\u00109\u0012\u0004\bR\u0010\f\u001a\u0004\bQ\u0010MR!\u0010W\u001a\u00020J8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\bT\u00109\u0012\u0004\bV\u0010\f\u001a\u0004\bU\u0010MR \u0010Y\u001a\u00020X8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bY\u0010Z\u0012\u0004\b]\u0010\f\u001a\u0004\b[\u0010\\R(\u0010^\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b^\u0010_\u0012\u0004\bb\u0010\f\u001a\u0004\b`\u0010!\"\u0004\ba\u0010\u0010R!\u0010h\u001a\u00020c8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\bd\u00109\u0012\u0004\bg\u0010\f\u001a\u0004\be\u0010fR\u001b\u0010m\u001a\u00020i8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bj\u00109\u001a\u0004\bk\u0010lR\u001b\u0010p\u001a\u00020J8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bn\u00109\u001a\u0004\bo\u0010MR\u001b\u0010s\u001a\u00020c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bq\u00109\u001a\u0004\br\u0010fR\u001c\u0010t\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0016\u0010v\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u00102¨\u0006w"}, m122960d2 = {"Lcom/expedia/hotels/infosite/gallery/content/HotelDetailGalleryView;", "Landroid/widget/RelativeLayout;", "Lcom/expedia/bookings/androidcommon/recycler/RecyclerGallery$GalleryItemListener;", "Lcom/expedia/bookings/androidcommon/recycler/RecyclerGallery$GalleryItemScrollListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "updateViewVisibilities", "()V", "", "position", "updateTextForPosition", "(I)V", "", "shouldShowSeeAllOverlay", "()Z", "Ljava/util/ArrayList;", "Lcom/expedia/bookings/androidcommon/bitmaps/IMedia;", "list", "limitToOverviewImages", "setGalleryItems", "(Ljava/util/ArrayList;Z)V", "", "item", "onGalleryItemClicked", "(ILjava/lang/Object;)V", "onGalleryItemScrolled", "onDetachedFromWindow", "getCurrentIndex", "()I", "scrollTo", "expand", "Lvt3/e;", "Lcom/expedia/hotels/infosite/gallery/data/ImageDownloadStatus;", "getImageDownloadStatusSubject", "()Lvt3/e;", "Lvt3/b;", "kotlin.jvm.PlatformType", "galleryImageClickedSubject", "Lvt3/b;", "getGalleryImageClickedSubject", "()Lvt3/b;", "seeAllOverlayClickedSubject", "getSeeAllOverlayClickedSubject", "galleryItemScrolledSubject", "getGalleryItemScrolledSubject", "Z", "getLimitToOverviewImages", "setLimitToOverviewImages", "(Z)V", "getLimitToOverviewImages$annotations", "Lcom/expedia/hotels/infosite/gallery/content/recycler/HotelDetailGalleryRecyclerView;", "galleryRecyclerView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getGalleryRecyclerView", "()Lcom/expedia/hotels/infosite/gallery/content/recycler/HotelDetailGalleryRecyclerView;", "getGalleryRecyclerView$annotations", "galleryRecyclerView", "Lcom/expedia/hotels/infosite/gallery/content/dots/CarouselPagedDotsView;", "carouselPagedDots$delegate", "getCarouselPagedDots", "()Lcom/expedia/hotels/infosite/gallery/content/dots/CarouselPagedDotsView;", "getCarouselPagedDots$annotations", "carouselPagedDots", "Landroid/widget/ImageView;", "gridIcon$delegate", "getGridIcon", "()Landroid/widget/ImageView;", "getGridIcon$annotations", "gridIcon", "Landroid/view/View;", "seeAllOverlay$delegate", "getSeeAllOverlay", "()Landroid/view/View;", "getSeeAllOverlay$annotations", "seeAllOverlay", "seeAllIcon$delegate", "getSeeAllIcon", "getSeeAllIcon$annotations", "seeAllIcon", "bottomGradient$delegate", "getBottomGradient", "getBottomGradient$annotations", "bottomGradient", "Lcom/expedia/hotels/infosite/gallery/content/recycler/HotelDetailGalleryAdapter;", "galleryAdapter", "Lcom/expedia/hotels/infosite/gallery/content/recycler/HotelDetailGalleryAdapter;", "getGalleryAdapter", "()Lcom/expedia/hotels/infosite/gallery/content/recycler/HotelDetailGalleryAdapter;", "getGalleryAdapter$annotations", "galleryPosition", "I", "getGalleryPosition", "setGalleryPosition", "getGalleryPosition$annotations", "Lcom/eg/android/ui/components/TextView;", "fullscreenPhotoCount$delegate", "getFullscreenPhotoCount", "()Lcom/eg/android/ui/components/TextView;", "getFullscreenPhotoCount$annotations", "fullscreenPhotoCount", "Landroid/widget/LinearLayout;", "hotelGalleryDescriptionContainer$delegate", "getHotelGalleryDescriptionContainer", "()Landroid/widget/LinearLayout;", "hotelGalleryDescriptionContainer", "hotelGalleryIndicator$delegate", "getHotelGalleryIndicator", "hotelGalleryIndicator", "hotelGalleryDescription$delegate", "getHotelGalleryDescription", "hotelGalleryDescription", "mediaList", "Ljava/util/ArrayList;", "expanded", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelDetailGalleryView extends RelativeLayout implements RecyclerGallery.GalleryItemListener, RecyclerGallery.GalleryItemScrollListener {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(HotelDetailGalleryView.class, "galleryRecyclerView", "getGalleryRecyclerView()Lcom/expedia/hotels/infosite/gallery/content/recycler/HotelDetailGalleryRecyclerView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailGalleryView.class, "carouselPagedDots", "getCarouselPagedDots()Lcom/expedia/hotels/infosite/gallery/content/dots/CarouselPagedDotsView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailGalleryView.class, "gridIcon", "getGridIcon()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailGalleryView.class, "seeAllOverlay", "getSeeAllOverlay()Landroid/view/View;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailGalleryView.class, "seeAllIcon", "getSeeAllIcon()Landroid/view/View;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailGalleryView.class, "bottomGradient", "getBottomGradient()Landroid/view/View;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailGalleryView.class, "fullscreenPhotoCount", "getFullscreenPhotoCount()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailGalleryView.class, "hotelGalleryDescriptionContainer", "getHotelGalleryDescriptionContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailGalleryView.class, "hotelGalleryIndicator", "getHotelGalleryIndicator()Landroid/view/View;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailGalleryView.class, "hotelGalleryDescription", "getHotelGalleryDescription()Lcom/eg/android/ui/components/TextView;", 0))};
    public static final int $stable = 8;

    /* renamed from: bottomGradient$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty bottomGradient;

    /* renamed from: carouselPagedDots$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty carouselPagedDots;
    private boolean expanded;

    /* renamed from: fullscreenPhotoCount$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty fullscreenPhotoCount;

    @NotNull
    private final HotelDetailGalleryAdapter galleryAdapter;

    @NotNull
    private final C78332b<Unit> galleryImageClickedSubject;

    @NotNull
    private final C78332b<Integer> galleryItemScrolledSubject;
    private int galleryPosition;

    /* renamed from: galleryRecyclerView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty galleryRecyclerView;

    /* renamed from: gridIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty gridIcon;

    /* renamed from: hotelGalleryDescription$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty hotelGalleryDescription;

    /* renamed from: hotelGalleryDescriptionContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty hotelGalleryDescriptionContainer;

    /* renamed from: hotelGalleryIndicator$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty hotelGalleryIndicator;
    private boolean limitToOverviewImages;

    @NotNull
    private ArrayList<IMedia> mediaList;

    /* renamed from: seeAllIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty seeAllIcon;

    /* renamed from: seeAllOverlay$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty seeAllOverlay;

    @NotNull
    private final C78332b<Unit> seeAllOverlayClickedSubject;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelDetailGalleryView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.galleryImageClickedSubject = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.seeAllOverlayClickedSubject = c78332bM246056c2;
        C78332b<Integer> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.galleryItemScrolledSubject = c78332bM246056c3;
        this.galleryRecyclerView = KotterKnifeKt.bindView(this, C15181R.id.images_gallery);
        this.carouselPagedDots = KotterKnifeKt.bindView(this, C15181R.id.hotel_detail_carousel_paged_dots);
        this.gridIcon = KotterKnifeKt.bindView(this, C15181R.id.hotel_gallery_grid_icon);
        this.seeAllOverlay = KotterKnifeKt.bindView(this, C15181R.id.hotel_gallery_see_all_overlay);
        this.seeAllIcon = KotterKnifeKt.bindView(this, C15181R.id.hotel_gallery_see_all_icon);
        this.bottomGradient = KotterKnifeKt.bindView(this, C15181R.id.hotel_gallery_image_bottom_gradient);
        HotelDetailGalleryAdapter hotelDetailGalleryAdapter = new HotelDetailGalleryAdapter();
        this.galleryAdapter = hotelDetailGalleryAdapter;
        this.fullscreenPhotoCount = KotterKnifeKt.bindView(this, C15181R.id.hotel_gallery_fullscreen_photo_count);
        this.hotelGalleryDescriptionContainer = KotterKnifeKt.bindView(this, C15181R.id.hotel_gallery_description_container);
        this.hotelGalleryIndicator = KotterKnifeKt.bindView(this, C15181R.id.hotel_gallery_indicator);
        this.hotelGalleryDescription = KotterKnifeKt.bindView(this, C15181R.id.hotel_gallery_description);
        this.mediaList = new ArrayList<>();
        View.inflate(context, C15181R.layout.hotel_detail_gallery_view, this);
        if (!isInEditMode()) {
            hotelDetailGalleryAdapter.getGalleryItemClickedSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.gallery.content.HotelDetailGalleryView.1
                @Override // zs3.InterfaceC88517g
                public final void accept(Unit unit) {
                    if (HotelDetailGalleryView.this.shouldShowSeeAllOverlay()) {
                        HotelDetailGalleryView.this.getSeeAllOverlayClickedSubject().onNext(Unit.f159932a);
                    } else {
                        HotelDetailGalleryView.this.getGalleryImageClickedSubject().onNext(Unit.f159932a);
                    }
                }
            });
            getGalleryRecyclerView().getGalleryScrolledSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.gallery.content.HotelDetailGalleryView.2
                @Override // zs3.InterfaceC88517g
                public final void accept(Integer num) {
                    HotelDetailGalleryView.this.setGalleryPosition(num.intValue());
                    HotelDetailGalleryView.this.getHotelGalleryIndicator().animate().translationX(num.intValue() * HotelDetailGalleryView.this.getHotelGalleryIndicator().getWidth()).setInterpolator(new LinearInterpolator()).start();
                    HotelDetailGalleryView hotelDetailGalleryView = HotelDetailGalleryView.this;
                    Intrinsics.m123812g(num);
                    hotelDetailGalleryView.updateTextForPosition(num.intValue());
                    HotelDetailGalleryView.this.updateViewVisibilities();
                }
            });
            getGalleryRecyclerView().addOnScrollListener(new RecyclerView.AbstractC4683u() { // from class: com.expedia.hotels.infosite.gallery.content.HotelDetailGalleryView$special$$inlined$onScrollPositionChanged$1
                @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4683u
                public void onScrolled(RecyclerView recyclerView, int dx4, int dy3) {
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    this.this$0.getCarouselPagedDots().setScrollPosition(recyclerView.computeHorizontalScrollOffset() / recyclerView.getWidth());
                }
            });
        }
        ViewOnClickExtensionsKt.subscribeOnClick(getGridIcon(), c78332bM246056c2);
    }

    private final TextView getHotelGalleryDescription() {
        return (TextView) this.hotelGalleryDescription.getValue(this, $$delegatedProperties[9]);
    }

    private final LinearLayout getHotelGalleryDescriptionContainer() {
        return (LinearLayout) this.hotelGalleryDescriptionContainer.getValue(this, $$delegatedProperties[7]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View getHotelGalleryIndicator() {
        return (View) this.hotelGalleryIndicator.getValue(this, $$delegatedProperties[8]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldShowSeeAllOverlay() {
        return this.galleryPosition == 5 && this.limitToOverviewImages;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateTextForPosition(int position) {
        getHotelGalleryDescription().setText(this.mediaList.get(position).getDescription());
        getFullscreenPhotoCount().setText(C37921a.m113651c(getContext(), C10001R.string.gallery_photo_count_TEMPLATE).m113662l(LocalStatePropertyMutation.JSON_PROPERTY_INDEX, String.valueOf(position + 1)).m113662l("count", String.valueOf(this.galleryAdapter.getItemCount())).m113657b().toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateViewVisibilities() {
        boolean z14 = this.expanded;
        boolean z15 = !z14;
        ViewExtensionsKt.setVisibility(getSeeAllOverlay(), shouldShowSeeAllOverlay());
        ViewExtensionsKt.setVisibility(getSeeAllIcon(), shouldShowSeeAllOverlay());
        boolean z16 = false;
        ViewExtensionsKt.setVisibility(getGridIcon(), (z14 || shouldShowSeeAllOverlay()) ? false : true);
        ViewExtensionsKt.setVisibility(getCarouselPagedDots(), z15);
        ViewExtensionsKt.setVisibility(getBottomGradient(), !this.expanded);
        TextView fullscreenPhotoCount = getFullscreenPhotoCount();
        if (!this.limitToOverviewImages && this.expanded) {
            z16 = true;
        }
        ViewExtensionsKt.setVisibility(fullscreenPhotoCount, z16);
        ViewExtensionsKt.setVisibility(getHotelGalleryDescriptionContainer(), this.expanded);
    }

    public final void expand() {
        getGalleryRecyclerView().updateAccessibility(false);
        this.galleryAdapter.setReadAsButtonA11y(false);
        this.expanded = true;
        updateViewVisibilities();
    }

    @NotNull
    public final View getBottomGradient() {
        return (View) this.bottomGradient.getValue(this, $$delegatedProperties[5]);
    }

    @NotNull
    public final CarouselPagedDotsView getCarouselPagedDots() {
        return (CarouselPagedDotsView) this.carouselPagedDots.getValue(this, $$delegatedProperties[1]);
    }

    public final int getCurrentIndex() {
        return getGalleryRecyclerView().getPosition();
    }

    @NotNull
    public final TextView getFullscreenPhotoCount() {
        return (TextView) this.fullscreenPhotoCount.getValue(this, $$delegatedProperties[6]);
    }

    @NotNull
    public final HotelDetailGalleryAdapter getGalleryAdapter() {
        return this.galleryAdapter;
    }

    @NotNull
    public final C78332b<Unit> getGalleryImageClickedSubject() {
        return this.galleryImageClickedSubject;
    }

    @NotNull
    public final C78332b<Integer> getGalleryItemScrolledSubject() {
        return this.galleryItemScrolledSubject;
    }

    public final int getGalleryPosition() {
        return this.galleryPosition;
    }

    @NotNull
    public final HotelDetailGalleryRecyclerView getGalleryRecyclerView() {
        return (HotelDetailGalleryRecyclerView) this.galleryRecyclerView.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final ImageView getGridIcon() {
        return (ImageView) this.gridIcon.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final AbstractC78335e<ImageDownloadStatus> getImageDownloadStatusSubject() {
        return this.galleryAdapter.getImageDownloadStatusSubject();
    }

    public final boolean getLimitToOverviewImages() {
        return this.limitToOverviewImages;
    }

    @NotNull
    public final View getSeeAllIcon() {
        return (View) this.seeAllIcon.getValue(this, $$delegatedProperties[4]);
    }

    @NotNull
    public final View getSeeAllOverlay() {
        return (View) this.seeAllOverlay.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final C78332b<Unit> getSeeAllOverlayClickedSubject() {
        return this.seeAllOverlayClickedSubject;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getGalleryRecyclerView().setAdapter(null);
    }

    @Override // com.expedia.bookings.androidcommon.recycler.RecyclerGallery.GalleryItemListener
    public void onGalleryItemClicked(int position, @NotNull Object item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.galleryImageClickedSubject.onNext(Unit.f159932a);
    }

    @Override // com.expedia.bookings.androidcommon.recycler.RecyclerGallery.GalleryItemScrollListener
    public void onGalleryItemScrolled(int position) {
        this.galleryItemScrolledSubject.onNext(Integer.valueOf(position));
    }

    public final void scrollTo(int position) {
        if (position < 0 || position >= this.mediaList.size()) {
            return;
        }
        getGalleryRecyclerView().scrollToPosition(position);
        updateTextForPosition(position);
    }

    public final void setGalleryItems(@NotNull ArrayList<IMedia> list, boolean limitToOverviewImages) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (limitToOverviewImages) {
            list = new ArrayList<>(list.subList(0, Math.min(6, list.size())));
        }
        this.mediaList = list;
        this.limitToOverviewImages = limitToOverviewImages;
        getGalleryRecyclerView().setAdapter(this.galleryAdapter);
        this.galleryAdapter.setMedia(this.mediaList);
        getCarouselPagedDots().setItemCount(this.mediaList.size());
        if (!this.mediaList.isEmpty()) {
            ViewExtensionsKt.setVisibility(this, true);
            this.galleryPosition = 0;
            getGalleryRecyclerView().scrollToPosition(0);
            getCarouselPagedDots().setScrollPosition(MapConstants.DEFAULT_COORDINATE);
            updateTextForPosition(0);
            int itemCount = this.galleryAdapter.getItemCount();
            if (itemCount > 0) {
                int width = getWidth() / itemCount;
                ViewGroup.LayoutParams layoutParams = getHotelGalleryIndicator().getLayoutParams();
                layoutParams.width = width;
                getHotelGalleryIndicator().setLayoutParams(layoutParams);
            }
        }
        updateViewVisibilities();
    }

    public final void setGalleryPosition(int i14) {
        this.galleryPosition = i14;
    }

    public final void setLimitToOverviewImages(boolean z14) {
        this.limitToOverviewImages = z14;
    }

    public static /* synthetic */ void getBottomGradient$annotations() {
    }

    public static /* synthetic */ void getCarouselPagedDots$annotations() {
    }

    public static /* synthetic */ void getFullscreenPhotoCount$annotations() {
    }

    public static /* synthetic */ void getGalleryAdapter$annotations() {
    }

    public static /* synthetic */ void getGalleryPosition$annotations() {
    }

    public static /* synthetic */ void getGalleryRecyclerView$annotations() {
    }

    public static /* synthetic */ void getGridIcon$annotations() {
    }

    public static /* synthetic */ void getLimitToOverviewImages$annotations() {
    }

    public static /* synthetic */ void getSeeAllIcon$annotations() {
    }

    public static /* synthetic */ void getSeeAllOverlay$annotations() {
    }
}
