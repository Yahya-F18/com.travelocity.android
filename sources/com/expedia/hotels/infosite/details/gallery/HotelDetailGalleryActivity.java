package com.expedia.hotels.infosite.details.gallery;

import android.annotation.SuppressLint;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.Window;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSGradientToolbar;
import com.expedia.bookings.androidcommon.bitmaps.HotelMedia;
import com.expedia.bookings.androidcommon.bitmaps.IMedia;
import com.expedia.bookings.androidcommon.extensions.BoolExtensionsKt;
import com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity;
import com.expedia.bookings.data.Codes;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.systemui.WindowDecorExtensionsKt;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.deeplink.HotelExtras;
import com.expedia.hotels.infosite.details.gallery.grid.HotelGalleryGridActivity;
import com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel;
import com.expedia.hotels.infosite.gallery.content.HotelDetailGalleryView;
import com.expedia.hotels.infosite.gallery.data.HotelGalleryAnalyticsData;
import com.expedia.hotels.infosite.gallery.data.HotelGalleryConfig;
import com.expedia.hotels.infosite.gallery.data.ImageDownloadStatus;
import com.expedia.hotels.infosite.gallery.toolbar.HotelGalleryToolbar;
import com.expedia.hotels.infosite.gallery.util.DetailGalleryTracking;
import com.expedia.hotels.infosite.gallery.util.HotelGalleryManager;
import com.expedia.hotels.tracking.HotelTracking;
import com.squareup.picasso.C20383s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import xs3.C83961b;
import zs3.InterfaceC88517g;

/* compiled from: HotelDetailGalleryActivity.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u000f\u0010\u0004J\u0017\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0014\u0010\u0004J\u0017\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0016\u0010\u000eJ\u000f\u0010\u0017\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\u0017\u0010\u0004R\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010'\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010.\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0016\u00105\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R$\u00108\u001a\u0004\u0018\u0001078\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001b\u0010C\u001a\u00020>8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001b\u0010H\u001a\u00020D8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bE\u0010@\u001a\u0004\bF\u0010GR(\u0010I\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bI\u0010J\u0012\u0004\bN\u0010\u0004\u001a\u0004\bK\u0010L\"\u0004\bM\u0010\u0013R\u0017\u0010P\u001a\u00020O8\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S¨\u0006T"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/gallery/HotelDetailGalleryActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "Landroid/content/ComponentCallbacks2;", "<init>", "()V", "", "initToolbar", "", "fromPackage", "goToGrid", "(Z)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "", BranchConstants.BRANCH_EVENT_LEVEL, "onTrimMemory", "(I)V", "onDestroy", "outState", "onSaveInstanceState", "onBackPressed", "Lcom/expedia/hotels/infosite/gallery/util/HotelGalleryManager;", "galleryManager", "Lcom/expedia/hotels/infosite/gallery/util/HotelGalleryManager;", "getGalleryManager", "()Lcom/expedia/hotels/infosite/gallery/util/HotelGalleryManager;", "setGalleryManager", "(Lcom/expedia/hotels/infosite/gallery/util/HotelGalleryManager;)V", "Lcom/expedia/hotels/infosite/details/toolbar/HotelInfoToolbarViewModel;", "hotelInfoToolbarViewModel", "Lcom/expedia/hotels/infosite/details/toolbar/HotelInfoToolbarViewModel;", "getHotelInfoToolbarViewModel", "()Lcom/expedia/hotels/infosite/details/toolbar/HotelInfoToolbarViewModel;", "setHotelInfoToolbarViewModel", "(Lcom/expedia/hotels/infosite/details/toolbar/HotelInfoToolbarViewModel;)V", "Lcom/expedia/hotels/tracking/HotelTracking;", "hotelTracking", "Lcom/expedia/hotels/tracking/HotelTracking;", "getHotelTracking", "()Lcom/expedia/hotels/tracking/HotelTracking;", "setHotelTracking", "(Lcom/expedia/hotels/tracking/HotelTracking;)V", "Lcom/expedia/hotels/infosite/gallery/util/DetailGalleryTracking;", "detailGalleryTracking", "Lcom/expedia/hotels/infosite/gallery/util/DetailGalleryTracking;", "getDetailGalleryTracking", "()Lcom/expedia/hotels/infosite/gallery/util/DetailGalleryTracking;", "setDetailGalleryTracking", "(Lcom/expedia/hotels/infosite/gallery/util/DetailGalleryTracking;)V", "Lcom/expedia/hotels/infosite/gallery/data/HotelGalleryConfig;", "galleryConfig", "Lcom/expedia/hotels/infosite/gallery/data/HotelGalleryConfig;", "Lcom/expedia/hotels/infosite/gallery/data/HotelGalleryAnalyticsData;", HotelExtras.GALLERY_ANALYTICS_DATA, "Lcom/expedia/hotels/infosite/gallery/data/HotelGalleryAnalyticsData;", "getGalleryAnalyticsData", "()Lcom/expedia/hotels/infosite/gallery/data/HotelGalleryAnalyticsData;", "setGalleryAnalyticsData", "(Lcom/expedia/hotels/infosite/gallery/data/HotelGalleryAnalyticsData;)V", "Lcom/expedia/hotels/infosite/gallery/toolbar/HotelGalleryToolbar;", "toolbar$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getToolbar", "()Lcom/expedia/hotels/infosite/gallery/toolbar/HotelGalleryToolbar;", "toolbar", "Lcom/expedia/hotels/infosite/gallery/content/HotelDetailGalleryView;", "galleryView$delegate", "getGalleryView", "()Lcom/expedia/hotels/infosite/gallery/content/HotelDetailGalleryView;", "galleryView", "scrollPosition", "I", "getScrollPosition", "()I", "setScrollPosition", "getScrollPosition$annotations", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelDetailGalleryActivity extends AbstractAppCompatActivity implements ComponentCallbacks2 {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(HotelDetailGalleryActivity.class, "toolbar", "getToolbar()Lcom/expedia/hotels/infosite/gallery/toolbar/HotelGalleryToolbar;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailGalleryActivity.class, "galleryView", "getGalleryView()Lcom/expedia/hotels/infosite/gallery/content/HotelDetailGalleryView;", 0))};
    public static final int $stable = 8;
    public DetailGalleryTracking detailGalleryTracking;
    private HotelGalleryAnalyticsData galleryAnalyticsData;
    private HotelGalleryConfig galleryConfig;
    public HotelGalleryManager galleryManager;
    public HotelInfoToolbarViewModel hotelInfoToolbarViewModel;
    public HotelTracking hotelTracking;
    private int scrollPosition;

    /* renamed from: toolbar$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty toolbar = KotterKnifeKt.bindView(this, C15181R.id.hotel_gallery_toolbar);

    /* renamed from: galleryView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty galleryView = KotterKnifeKt.bindView(this, C15181R.id.fullscreen_hotel_gallery);

    @NotNull
    private final C83961b compositeDisposable = new C83961b();

    /* JADX INFO: Access modifiers changed from: private */
    public final void goToGrid(boolean fromPackage) {
        finish();
        Intent intent = new Intent(this, (Class<?>) HotelGalleryGridActivity.class);
        HotelGalleryConfig hotelGalleryConfig = this.galleryConfig;
        if (hotelGalleryConfig == null) {
            Intrinsics.m123828w("galleryConfig");
            hotelGalleryConfig = null;
        }
        Intent intentPutExtra = intent.putExtra(HotelExtras.GALLERY_CONFIG, hotelGalleryConfig);
        HotelGalleryAnalyticsData hotelGalleryAnalyticsData = this.galleryAnalyticsData;
        Intent intentPutExtra2 = intentPutExtra.putExtra(HotelExtras.GALLERY_ANALYTICS_DATA, hotelGalleryAnalyticsData != null ? HotelGalleryAnalyticsData.copy$default(hotelGalleryAnalyticsData, System.currentTimeMillis(), false, null, null, false, 30, null) : null);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra2, "putExtra(...)");
        intentPutExtra2.putExtra(Codes.ARG_IS_FROM_PACKAGE, fromPackage);
        startActivity(intentPutExtra2);
    }

    private final void initToolbar() {
        HotelInfoToolbarViewModel hotelInfoToolbarViewModel = getHotelInfoToolbarViewModel();
        HotelGalleryConfig hotelGalleryConfig = this.galleryConfig;
        HotelGalleryConfig hotelGalleryConfig2 = null;
        if (hotelGalleryConfig == null) {
            Intrinsics.m123828w("galleryConfig");
            hotelGalleryConfig = null;
        }
        String hotelName = hotelGalleryConfig.getHotelName();
        HotelGalleryConfig hotelGalleryConfig3 = this.galleryConfig;
        if (hotelGalleryConfig3 == null) {
            Intrinsics.m123828w("galleryConfig");
        } else {
            hotelGalleryConfig2 = hotelGalleryConfig3;
        }
        HotelInfoToolbarViewModel.bind$default(hotelInfoToolbarViewModel, hotelName, hotelGalleryConfig2.getHotelStarRating(), false, null, 8, null);
        getToolbar().setViewModel(getHotelInfoToolbarViewModel());
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @NotNull
    public final DetailGalleryTracking getDetailGalleryTracking() {
        DetailGalleryTracking detailGalleryTracking = this.detailGalleryTracking;
        if (detailGalleryTracking != null) {
            return detailGalleryTracking;
        }
        Intrinsics.m123828w("detailGalleryTracking");
        return null;
    }

    public final HotelGalleryAnalyticsData getGalleryAnalyticsData() {
        return this.galleryAnalyticsData;
    }

    @NotNull
    public final HotelGalleryManager getGalleryManager() {
        HotelGalleryManager hotelGalleryManager = this.galleryManager;
        if (hotelGalleryManager != null) {
            return hotelGalleryManager;
        }
        Intrinsics.m123828w("galleryManager");
        return null;
    }

    @NotNull
    public final HotelDetailGalleryView getGalleryView() {
        return (HotelDetailGalleryView) this.galleryView.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final HotelInfoToolbarViewModel getHotelInfoToolbarViewModel() {
        HotelInfoToolbarViewModel hotelInfoToolbarViewModel = this.hotelInfoToolbarViewModel;
        if (hotelInfoToolbarViewModel != null) {
            return hotelInfoToolbarViewModel;
        }
        Intrinsics.m123828w("hotelInfoToolbarViewModel");
        return null;
    }

    @NotNull
    public final HotelTracking getHotelTracking() {
        HotelTracking hotelTracking = this.hotelTracking;
        if (hotelTracking != null) {
            return hotelTracking;
        }
        Intrinsics.m123828w("hotelTracking");
        return null;
    }

    public final int getScrollPosition() {
        return this.scrollPosition;
    }

    @NotNull
    public final HotelGalleryToolbar getToolbar() {
        return (HotelGalleryToolbar) this.toolbar.getValue(this, $$delegatedProperties[0]);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    @Deprecated
    @SuppressLint({"MissingSuperCall"})
    public void onBackPressed() {
        Intent intentPutExtra = new Intent().putExtra(Constants.HOTEL_GALLERY_SCROLL_POSITION_INTENT_KEY, getGalleryView().getCurrentIndex());
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        setResult(1, intentPutExtra);
        getOnBackPressedDispatcher().m4808l();
    }

    @Override // com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Parcelable parcelable;
        Parcelable parcelable2;
        super.onCreate(savedInstanceState);
        setContentView(C15181R.layout.hotel_gallery_activity);
        Window window = getWindow();
        window.setStatusBarColor(0);
        Intrinsics.m123812g(window);
        WindowDecorExtensionsKt.setDarkStatusBar(window);
        WindowDecorExtensionsKt.setDecorFullScreenMode(window);
        getToolbar().getNavClickedSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.gallery.HotelDetailGalleryActivity.onCreate.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                HotelDetailGalleryActivity.this.getOnBackPressedDispatcher().m4808l();
            }
        });
        getToolbar().getToolbar().findViewById(C9671R.id.uds_toolbar_center_container).setVisibility(8);
        UDSGradientToolbar.setTransparentStyle$default(getToolbar(), false, 1, null);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        int i14 = Build.VERSION.SDK_INT;
        if (i14 >= 33) {
            parcelable = (Parcelable) intent.getParcelableExtra(HotelExtras.GALLERY_CONFIG, HotelGalleryConfig.class);
        } else {
            Parcelable parcelableExtra = intent.getParcelableExtra(HotelExtras.GALLERY_CONFIG);
            if (!(parcelableExtra instanceof HotelGalleryConfig)) {
                parcelableExtra = null;
            }
            parcelable = (HotelGalleryConfig) parcelableExtra;
        }
        if (parcelable == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.galleryConfig = (HotelGalleryConfig) parcelable;
        Intent intent2 = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
        if (i14 >= 33) {
            parcelable2 = (Parcelable) intent2.getParcelableExtra(HotelExtras.GALLERY_ANALYTICS_DATA, HotelGalleryAnalyticsData.class);
        } else {
            Parcelable parcelableExtra2 = intent2.getParcelableExtra(HotelExtras.GALLERY_ANALYTICS_DATA);
            if (!(parcelableExtra2 instanceof HotelGalleryAnalyticsData)) {
                parcelableExtra2 = null;
            }
            parcelable2 = (HotelGalleryAnalyticsData) parcelableExtra2;
        }
        this.galleryAnalyticsData = (HotelGalleryAnalyticsData) parcelable2;
        initToolbar();
        if (savedInstanceState != null) {
            this.scrollPosition = savedInstanceState.getInt(HotelExtras.GALLERY_SCROLL_POSITION);
        } else {
            HotelGalleryConfig hotelGalleryConfig = this.galleryConfig;
            if (hotelGalleryConfig == null) {
                Intrinsics.m123828w("galleryConfig");
                hotelGalleryConfig = null;
            }
            this.scrollPosition = hotelGalleryConfig.getStartIndex();
        }
        this.compositeDisposable.mo25118a(getGalleryView().getSeeAllOverlayClickedSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.gallery.HotelDetailGalleryActivity.onCreate.3
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                HotelDetailGalleryActivity hotelDetailGalleryActivity = HotelDetailGalleryActivity.this;
                hotelDetailGalleryActivity.goToGrid(hotelDetailGalleryActivity.getIntent().getBooleanExtra(Codes.ARG_IS_FROM_PACKAGE, false));
            }
        }));
        HotelGalleryAnalyticsData hotelGalleryAnalyticsData = this.galleryAnalyticsData;
        if ((hotelGalleryAnalyticsData != null ? hotelGalleryAnalyticsData.getGalleryScrollDepth() : null) != null) {
            HotelTracking hotelTracking = getHotelTracking();
            HotelGalleryAnalyticsData hotelGalleryAnalyticsData2 = this.galleryAnalyticsData;
            hotelTracking.trackInfositeGalleryScrollDepth(hotelGalleryAnalyticsData2 != null ? hotelGalleryAnalyticsData2.getGalleryScrollDepth() : null);
        }
        this.compositeDisposable.mo25118a(getGalleryView().getImageDownloadStatusSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.gallery.HotelDetailGalleryActivity.onCreate.4
            @Override // zs3.InterfaceC88517g
            public final void accept(ImageDownloadStatus it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.getSucceeded()) {
                    DetailGalleryTracking detailGalleryTracking = HotelDetailGalleryActivity.this.getDetailGalleryTracking();
                    HotelGalleryAnalyticsData galleryAnalyticsData = HotelDetailGalleryActivity.this.getGalleryAnalyticsData();
                    detailGalleryTracking.track(it, BoolExtensionsKt.orFalse(galleryAnalyticsData != null ? Boolean.valueOf(galleryAnalyticsData.getFromRoomDetails()) : null));
                }
            }
        }));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        getToolbar().onDestroy();
        this.compositeDisposable.m264282e();
        super.onDestroy();
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putInt(HotelExtras.GALLERY_SCROLL_POSITION, getGalleryView().getCurrentIndex());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        HotelGalleryManager galleryManager = getGalleryManager();
        HotelGalleryConfig hotelGalleryConfig = this.galleryConfig;
        HotelGalleryConfig hotelGalleryConfig2 = null;
        if (hotelGalleryConfig == null) {
            Intrinsics.m123828w("galleryConfig");
            hotelGalleryConfig = null;
        }
        ArrayList<HotelMedia> arrayListFetchMediaList = galleryManager.fetchMediaList(hotelGalleryConfig.getRoomCode());
        if (arrayListFetchMediaList.isEmpty()) {
            finish();
            return;
        }
        HotelDetailGalleryView galleryView = getGalleryView();
        ArrayList<IMedia> arrayList = new ArrayList<>(arrayListFetchMediaList);
        HotelGalleryConfig hotelGalleryConfig3 = this.galleryConfig;
        if (hotelGalleryConfig3 == null) {
            Intrinsics.m123828w("galleryConfig");
        } else {
            hotelGalleryConfig2 = hotelGalleryConfig3;
        }
        galleryView.setGalleryItems(arrayList, hotelGalleryConfig2.getLimitToOverviewImages());
        getGalleryView().scrollTo(this.scrollPosition);
        getGalleryView().expand();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int level) {
        super.onTrimMemory(level);
        if (level == 5 || level == 10 || level == 15) {
            HotelGalleryManager galleryManager = getGalleryManager();
            HotelGalleryConfig hotelGalleryConfig = this.galleryConfig;
            if (hotelGalleryConfig == null) {
                Intrinsics.m123828w("galleryConfig");
                hotelGalleryConfig = null;
            }
            ArrayList<HotelMedia> arrayListFetchMediaList = galleryManager.fetchMediaList(hotelGalleryConfig.getRoomCode());
            C20383s c20383sM59227y = C20383s.m59227y(this);
            Iterator<T> it = arrayListFetchMediaList.iterator();
            while (it.hasNext()) {
                List<String> bestUrls = ((HotelMedia) it.next()).getBestUrls(getGalleryView().getWidth() / 2);
                Intrinsics.m123812g(bestUrls);
                Iterator<T> it4 = bestUrls.iterator();
                while (it4.hasNext()) {
                    c20383sM59227y.m59238l((String) it4.next());
                }
            }
        }
    }

    public final void setDetailGalleryTracking(@NotNull DetailGalleryTracking detailGalleryTracking) {
        Intrinsics.checkNotNullParameter(detailGalleryTracking, "<set-?>");
        this.detailGalleryTracking = detailGalleryTracking;
    }

    public final void setGalleryAnalyticsData(HotelGalleryAnalyticsData hotelGalleryAnalyticsData) {
        this.galleryAnalyticsData = hotelGalleryAnalyticsData;
    }

    public final void setGalleryManager(@NotNull HotelGalleryManager hotelGalleryManager) {
        Intrinsics.checkNotNullParameter(hotelGalleryManager, "<set-?>");
        this.galleryManager = hotelGalleryManager;
    }

    public final void setHotelInfoToolbarViewModel(@NotNull HotelInfoToolbarViewModel hotelInfoToolbarViewModel) {
        Intrinsics.checkNotNullParameter(hotelInfoToolbarViewModel, "<set-?>");
        this.hotelInfoToolbarViewModel = hotelInfoToolbarViewModel;
    }

    public final void setHotelTracking(@NotNull HotelTracking hotelTracking) {
        Intrinsics.checkNotNullParameter(hotelTracking, "<set-?>");
        this.hotelTracking = hotelTracking;
    }

    public final void setScrollPosition(int i14) {
        this.scrollPosition = i14;
    }

    public static /* synthetic */ void getScrollPosition$annotations() {
    }
}
