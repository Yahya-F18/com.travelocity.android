package com.expedia.bookings.androidcommon.mediagallery;

import android.view.View;
import com.expedia.bookings.androidcommon.util.NoOpOnClickListener;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import e53.AbstractC24121a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r33.InterfaceViewOnClickListenerC63619c;

/* compiled from: MediaGalleryImageViewModel.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J:\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ \u0010$\u001a\u00020#2\u000e\u0010\"\u001a\n !*\u0004\u0018\u00010 0 H\u0096\u0001¢\u0006\u0004\b$\u0010%R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b'\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b)\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b*\u0010\u000fR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b,\u0010\u0012¨\u0006-"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/mediagallery/MediaGalleryImageViewModel;", "Lr33/c;", "Landroid/view/View$OnClickListener;", "Lcom/expedia/bookings/data/DrawableResource;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Le53/a;", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "tag", "<init>", "(Lcom/expedia/bookings/data/DrawableResource;Le53/a;Le53/a;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;)V", "component1", "()Lcom/expedia/bookings/data/DrawableResource;", "component2", "()Le53/a;", "component3", "component4", "()Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "copy", "(Lcom/expedia/bookings/data/DrawableResource;Le53/a;Le53/a;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;)Lcom/expedia/bookings/androidcommon/mediagallery/MediaGalleryImageViewModel;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/view/View;", "kotlin.jvm.PlatformType", "p0", "", "onClick", "(Landroid/view/View;)V", "Lcom/expedia/bookings/data/DrawableResource;", "getImage", "Le53/a;", "getWidth", "getHeight", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "getTag", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class MediaGalleryImageViewModel implements InterfaceViewOnClickListenerC63619c, View.OnClickListener {
    public static final int $stable = 8;
    private final /* synthetic */ NoOpOnClickListener $$delegate_0;

    @NotNull
    private final AbstractC24121a height;

    @NotNull
    private final DrawableResource image;
    private final SDUIImpressionAnalytics tag;

    @NotNull
    private final AbstractC24121a width;

    public MediaGalleryImageViewModel(@NotNull DrawableResource image, @NotNull AbstractC24121a width, @NotNull AbstractC24121a height, SDUIImpressionAnalytics sDUIImpressionAnalytics) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(width, "width");
        Intrinsics.checkNotNullParameter(height, "height");
        this.$$delegate_0 = NoOpOnClickListener.INSTANCE;
        this.image = image;
        this.width = width;
        this.height = height;
        this.tag = sDUIImpressionAnalytics;
    }

    public static /* synthetic */ MediaGalleryImageViewModel copy$default(MediaGalleryImageViewModel mediaGalleryImageViewModel, DrawableResource drawableResource, AbstractC24121a abstractC24121a, AbstractC24121a abstractC24121a2, SDUIImpressionAnalytics sDUIImpressionAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            drawableResource = mediaGalleryImageViewModel.image;
        }
        if ((i14 & 2) != 0) {
            abstractC24121a = mediaGalleryImageViewModel.width;
        }
        if ((i14 & 4) != 0) {
            abstractC24121a2 = mediaGalleryImageViewModel.height;
        }
        if ((i14 & 8) != 0) {
            sDUIImpressionAnalytics = mediaGalleryImageViewModel.tag;
        }
        return mediaGalleryImageViewModel.copy(drawableResource, abstractC24121a, abstractC24121a2, sDUIImpressionAnalytics);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final DrawableResource getImage() {
        return this.image;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final AbstractC24121a getWidth() {
        return this.width;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final AbstractC24121a getHeight() {
        return this.height;
    }

    /* renamed from: component4, reason: from getter */
    public final SDUIImpressionAnalytics getTag() {
        return this.tag;
    }

    @NotNull
    public final MediaGalleryImageViewModel copy(@NotNull DrawableResource image, @NotNull AbstractC24121a width, @NotNull AbstractC24121a height, SDUIImpressionAnalytics tag) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(width, "width");
        Intrinsics.checkNotNullParameter(height, "height");
        return new MediaGalleryImageViewModel(image, width, height, tag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaGalleryImageViewModel)) {
            return false;
        }
        MediaGalleryImageViewModel mediaGalleryImageViewModel = (MediaGalleryImageViewModel) other;
        return Intrinsics.m123810e(this.image, mediaGalleryImageViewModel.image) && Intrinsics.m123810e(this.width, mediaGalleryImageViewModel.width) && Intrinsics.m123810e(this.height, mediaGalleryImageViewModel.height) && Intrinsics.m123810e(this.tag, mediaGalleryImageViewModel.tag);
    }

    @Override // r33.InterfaceViewOnClickListenerC63619c
    @NotNull
    public AbstractC24121a getHeight() {
        return this.height;
    }

    @Override // r33.InterfaceViewOnClickListenerC63619c
    @NotNull
    public DrawableResource getImage() {
        return this.image;
    }

    @Override // r33.InterfaceViewOnClickListenerC63619c
    @NotNull
    public AbstractC24121a getWidth() {
        return this.width;
    }

    public int hashCode() {
        int iHashCode = ((((this.image.hashCode() * 31) + this.width.hashCode()) * 31) + this.height.hashCode()) * 31;
        SDUIImpressionAnalytics sDUIImpressionAnalytics = this.tag;
        return iHashCode + (sDUIImpressionAnalytics == null ? 0 : sDUIImpressionAnalytics.hashCode());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View p04) {
        this.$$delegate_0.onClick(p04);
    }

    @NotNull
    public String toString() {
        return "MediaGalleryImageViewModel(image=" + this.image + ", width=" + this.width + ", height=" + this.height + ", tag=" + this.tag + ")";
    }

    @Override // kotlin.InterfaceC7551p
    public SDUIImpressionAnalytics getTag() {
        return this.tag;
    }
}
