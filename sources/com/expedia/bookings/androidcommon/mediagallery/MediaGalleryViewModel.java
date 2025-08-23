package com.expedia.bookings.androidcommon.mediagallery;

import androidx.view.AbstractC4086d1;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MediaGalleryViewModel.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0015\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/mediagallery/MediaGalleryViewModel;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "sanitizeIndex", "(I)I", "Lcom/expedia/bookings/androidcommon/mediagallery/MediaGalleryData;", "getMediaData", "()Lcom/expedia/bookings/androidcommon/mediagallery/MediaGalleryData;", "", "isMediaDataInitialized", "()Z", "mediaGalleryData", "", "setMediaGalleryData", "(Lcom/expedia/bookings/androidcommon/mediagallery/MediaGalleryData;)V", "newPos", "updateCurrentPos", "(I)V", "mediaData", "Lcom/expedia/bookings/androidcommon/mediagallery/MediaGalleryData;", "mediaDataInitialized", "Z", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class MediaGalleryViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private MediaGalleryData mediaData = new MediaGalleryData(C41063f.m123527n(), 0, null, null);
    private boolean mediaDataInitialized;

    private final int sanitizeIndex(int index) {
        return index % this.mediaData.getImages().size();
    }

    @NotNull
    public final MediaGalleryData getMediaData() {
        return this.mediaData;
    }

    /* renamed from: isMediaDataInitialized, reason: from getter */
    public final boolean getMediaDataInitialized() {
        return this.mediaDataInitialized;
    }

    public final void setMediaGalleryData(@NotNull MediaGalleryData mediaGalleryData) {
        Intrinsics.checkNotNullParameter(mediaGalleryData, "mediaGalleryData");
        this.mediaData = mediaGalleryData;
        mediaGalleryData.setStartIndex(sanitizeIndex(mediaGalleryData.getStartIndex()));
        this.mediaDataInitialized = true;
    }

    public final void updateCurrentPos(int newPos) {
        this.mediaData.setStartIndex(sanitizeIndex(newPos));
    }
}
