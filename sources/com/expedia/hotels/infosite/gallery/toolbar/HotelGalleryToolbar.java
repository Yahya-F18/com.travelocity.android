package com.expedia.hotels.infosite.gallery.toolbar;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSGradientToolbar;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.utils.graphics.ArrowXDrawable;
import com.expedia.bookings.utils.graphics.ArrowXDrawableUtil;
import com.expedia.bookings.widget.StarRatingBar;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel;
import com.expedia.util.NotNullObservableProperty;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import vt3.C78331a;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: HotelGalleryToolbar.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR%\u0010\r\u001a\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00010\b0\b0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R+\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00178F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Lcom/expedia/hotels/infosite/gallery/toolbar/HotelGalleryToolbar;", "Lcom/expedia/android/design/component/UDSGradientToolbar;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "onDestroy", "()V", "Lvt3/b;", "kotlin.jvm.PlatformType", "navClickedSubject", "Lvt3/b;", "getNavClickedSubject", "()Lvt3/b;", "Lcom/expedia/bookings/utils/graphics/ArrowXDrawable;", "navIcon", "Lcom/expedia/bookings/utils/graphics/ArrowXDrawable;", "Lcom/expedia/bookings/widget/StarRatingBar;", "toolBarRating", "Lcom/expedia/bookings/widget/StarRatingBar;", "Lcom/expedia/hotels/infosite/details/toolbar/HotelInfoToolbarViewModel;", "<set-?>", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewModel", "()Lcom/expedia/hotels/infosite/details/toolbar/HotelInfoToolbarViewModel;", "setViewModel", "(Lcom/expedia/hotels/infosite/details/toolbar/HotelInfoToolbarViewModel;)V", "viewModel", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelGalleryToolbar extends UDSGradientToolbar {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(HotelGalleryToolbar.class, "viewModel", "getViewModel()Lcom/expedia/hotels/infosite/details/toolbar/HotelInfoToolbarViewModel;", 0))};
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Unit> navClickedSubject;

    @NotNull
    private ArrowXDrawable navIcon;
    private StarRatingBar toolBarRating;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelGalleryToolbar(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.navClickedSubject = c78332bM246056c;
        this.viewModel = new NotNullObservableProperty<HotelInfoToolbarViewModel>() { // from class: com.expedia.hotels.infosite.gallery.toolbar.HotelGalleryToolbar$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(HotelInfoToolbarViewModel newValue) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                HotelInfoToolbarViewModel hotelInfoToolbarViewModel = newValue;
                ObservableViewExtensionsKt.subscribeText(hotelInfoToolbarViewModel.getTitleObservable(), this.this$0.getToolbar().getToolbarTitle());
                C78332b<Float> hotelRatingObservable = hotelInfoToolbarViewModel.getHotelRatingObservable();
                final HotelGalleryToolbar hotelGalleryToolbar = this.this$0;
                hotelRatingObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.gallery.toolbar.HotelGalleryToolbar$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Float f14) {
                        StarRatingBar starRatingBar = hotelGalleryToolbar.toolBarRating;
                        if (starRatingBar == null) {
                            Intrinsics.m123828w("toolBarRating");
                            starRatingBar = null;
                        }
                        Intrinsics.m123812g(f14);
                        starRatingBar.setRating(f14.floatValue());
                    }
                });
                C78332b<String> hotelRatingContentDescriptionObservable = hotelInfoToolbarViewModel.getHotelRatingContentDescriptionObservable();
                StarRatingBar starRatingBar = this.this$0.toolBarRating;
                StarRatingBar starRatingBar2 = null;
                if (starRatingBar == null) {
                    Intrinsics.m123828w("toolBarRating");
                    starRatingBar = null;
                }
                ObservableViewExtensionsKt.subscribeContentDescription(hotelRatingContentDescriptionObservable, starRatingBar);
                C78331a<Boolean> hotelRatingObservableVisibility = hotelInfoToolbarViewModel.getHotelRatingObservableVisibility();
                StarRatingBar starRatingBar3 = this.this$0.toolBarRating;
                if (starRatingBar3 == null) {
                    Intrinsics.m123828w("toolBarRating");
                } else {
                    starRatingBar2 = starRatingBar3;
                }
                ObservableViewExtensionsKt.subscribeVisibility(hotelRatingObservableVisibility, starRatingBar2);
                this.this$0.getToolbar().getStarRatingBar().convertStarToCircleIfApplicable(hotelInfoToolbarViewModel.shouldShowCircleForRatings());
            }
        };
        if (!isInEditMode()) {
            StarRatingBar starRatingBar = (StarRatingBar) findViewById(C9671R.id.uds_toolbar_star_rating_bar);
            this.toolBarRating = starRatingBar;
            if (starRatingBar == null) {
                Intrinsics.m123828w("toolBarRating");
                starRatingBar = null;
            }
            starRatingBar.setVisibility(0);
        }
        this.navIcon = ArrowXDrawableUtil.getNavigationIconDrawable(getContext(), ArrowXDrawableUtil.ArrowDrawableType.CLOSE);
        getToolbar().setNavIcon(this.navIcon);
        getToolbar().setNavIconContentDescription(context.getString(C15181R.string.toolbar_nav_icon_close_gallery_cont_desc));
        getToolbar().setBackgroundColor(C0149a.getColor(context, R.color.transparent));
        getToolbar().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.hotels.infosite.gallery.toolbar.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HotelGalleryToolbar._init_$lambda$1(this.f52697d, view);
            }
        });
        getToolbar().setTransparentStyle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(HotelGalleryToolbar hotelGalleryToolbar, View view) {
        hotelGalleryToolbar.navClickedSubject.onNext(Unit.f159932a);
    }

    @NotNull
    public final C78332b<Unit> getNavClickedSubject() {
        return this.navClickedSubject;
    }

    @NotNull
    public final HotelInfoToolbarViewModel getViewModel() {
        return (HotelInfoToolbarViewModel) this.viewModel.getValue(this, $$delegatedProperties[0]);
    }

    public final void onDestroy() {
        getViewModel().onDestroy();
    }

    public final void setViewModel(@NotNull HotelInfoToolbarViewModel hotelInfoToolbarViewModel) {
        Intrinsics.checkNotNullParameter(hotelInfoToolbarViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[0], hotelInfoToolbarViewModel);
    }
}
