package com.expedia.p125lx.infosite.gallery;

import com.expedia.bookings.androidcommon.bitmaps.IMedia;
import com.expedia.p125lx.dependency.LXDependencySource;
import com.expedia.p125lx.tracking.LXInfositeTrackingSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: FullScreenGalleryWidgetViewModel.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R1\u0010\u0017\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0015 \u0016*\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00140\u00140\u00138\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR%\u0010\u001b\u001a\u0010\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u00060\u00060\u00138\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR%\u0010\u001e\u001a\u0010\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u001d0\u001d0\u00138\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u001aR%\u0010 \u001a\u0010\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u001d0\u001d0\u00138\u0006¢\u0006\f\n\u0004\b \u0010\u0018\u001a\u0004\b!\u0010\u001a¨\u0006\""}, m122960d2 = {"Lcom/expedia/lx/infosite/gallery/FullScreenGalleryWidgetViewModel;", "", "Lcom/expedia/lx/dependency/LXDependencySource;", "lxDependencySource", "<init>", "(Lcom/expedia/lx/dependency/LXDependencySource;)V", "", "position", "", "trackLXGalleryImageScroll", "(I)V", "Lcom/expedia/lx/dependency/LXDependencySource;", "getLxDependencySource", "()Lcom/expedia/lx/dependency/LXDependencySource;", "Lcom/expedia/lx/tracking/LXInfositeTrackingSource;", "infositeTracking", "Lcom/expedia/lx/tracking/LXInfositeTrackingSource;", "getInfositeTracking", "()Lcom/expedia/lx/tracking/LXInfositeTrackingSource;", "Lvt3/b;", "", "Lcom/expedia/bookings/androidcommon/bitmaps/IMedia;", "kotlin.jvm.PlatformType", "galleryItemsStream", "Lvt3/b;", "getGalleryItemsStream", "()Lvt3/b;", "galleryItemPositionStream", "getGalleryItemPositionStream", "", "titleStream", "getTitleStream", "subTitleStream", "getSubTitleStream", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FullScreenGalleryWidgetViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Integer> galleryItemPositionStream;

    @NotNull
    private final C78332b<List<IMedia>> galleryItemsStream;

    @NotNull
    private final LXInfositeTrackingSource infositeTracking;

    @NotNull
    private final LXDependencySource lxDependencySource;

    @NotNull
    private final C78332b<String> subTitleStream;

    @NotNull
    private final C78332b<String> titleStream;

    public FullScreenGalleryWidgetViewModel(@NotNull LXDependencySource lxDependencySource) {
        Intrinsics.checkNotNullParameter(lxDependencySource, "lxDependencySource");
        this.lxDependencySource = lxDependencySource;
        this.infositeTracking = lxDependencySource.getLxInfositeTracking();
        C78332b<List<IMedia>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.galleryItemsStream = c78332bM246056c;
        C78332b<Integer> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.galleryItemPositionStream = c78332bM246056c2;
        C78332b<String> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.titleStream = c78332bM246056c3;
        C78332b<String> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.subTitleStream = c78332bM246056c4;
    }

    @NotNull
    public final C78332b<Integer> getGalleryItemPositionStream() {
        return this.galleryItemPositionStream;
    }

    @NotNull
    public final C78332b<List<IMedia>> getGalleryItemsStream() {
        return this.galleryItemsStream;
    }

    @NotNull
    public final LXInfositeTrackingSource getInfositeTracking() {
        return this.infositeTracking;
    }

    @NotNull
    public final LXDependencySource getLxDependencySource() {
        return this.lxDependencySource;
    }

    @NotNull
    public final C78332b<String> getSubTitleStream() {
        return this.subTitleStream;
    }

    @NotNull
    public final C78332b<String> getTitleStream() {
        return this.titleStream;
    }

    public final void trackLXGalleryImageScroll(int position) {
        this.infositeTracking.trackLXGalleryImageScroll(position);
    }
}
