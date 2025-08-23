package com.expedia.bookings.sdui;

import android.view.View;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import e53.AbstractC24121a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r33.InterfaceViewOnClickListenerC63619c;

/* compiled from: TripsCarouselImageViewModel.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JD\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"J \u0010'\u001a\u00020&2\u000e\u0010%\u001a\n $*\u0004\u0018\u00010#0#H\u0096\u0001¢\u0006\u0004\b'\u0010(R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b*\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b,\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b-\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010.\u001a\u0004\b/\u0010\u0015R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00100¨\u00061"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsCarouselImageViewModel;", "Lr33/c;", "Landroid/view/View$OnClickListener;", "Lcom/expedia/bookings/data/DrawableResource;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Le53/a;", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "tag", "clickListener", "<init>", "(Lcom/expedia/bookings/data/DrawableResource;Le53/a;Le53/a;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;Landroid/view/View$OnClickListener;)V", "component5", "()Landroid/view/View$OnClickListener;", "component1", "()Lcom/expedia/bookings/data/DrawableResource;", "component2", "()Le53/a;", "component3", "component4", "()Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "copy", "(Lcom/expedia/bookings/data/DrawableResource;Le53/a;Le53/a;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;Landroid/view/View$OnClickListener;)Lcom/expedia/bookings/sdui/TripsCarouselImageViewModel;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/view/View;", "kotlin.jvm.PlatformType", "p0", "", "onClick", "(Landroid/view/View;)V", "Lcom/expedia/bookings/data/DrawableResource;", "getImage", "Le53/a;", "getWidth", "getHeight", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "getTag", "Landroid/view/View$OnClickListener;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsCarouselImageViewModel implements InterfaceViewOnClickListenerC63619c, View.OnClickListener {
    public static final int $stable = 8;

    @NotNull
    private final View.OnClickListener clickListener;

    @NotNull
    private final AbstractC24121a height;

    @NotNull
    private final DrawableResource image;
    private final SDUIImpressionAnalytics tag;

    @NotNull
    private final AbstractC24121a width;

    public TripsCarouselImageViewModel(@NotNull DrawableResource image, @NotNull AbstractC24121a width, @NotNull AbstractC24121a height, SDUIImpressionAnalytics sDUIImpressionAnalytics, @NotNull View.OnClickListener clickListener) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(width, "width");
        Intrinsics.checkNotNullParameter(height, "height");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.image = image;
        this.width = width;
        this.height = height;
        this.tag = sDUIImpressionAnalytics;
        this.clickListener = clickListener;
    }

    /* renamed from: component5, reason: from getter */
    private final View.OnClickListener getClickListener() {
        return this.clickListener;
    }

    public static /* synthetic */ TripsCarouselImageViewModel copy$default(TripsCarouselImageViewModel tripsCarouselImageViewModel, DrawableResource drawableResource, AbstractC24121a abstractC24121a, AbstractC24121a abstractC24121a2, SDUIImpressionAnalytics sDUIImpressionAnalytics, View.OnClickListener onClickListener, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            drawableResource = tripsCarouselImageViewModel.image;
        }
        if ((i14 & 2) != 0) {
            abstractC24121a = tripsCarouselImageViewModel.width;
        }
        if ((i14 & 4) != 0) {
            abstractC24121a2 = tripsCarouselImageViewModel.height;
        }
        if ((i14 & 8) != 0) {
            sDUIImpressionAnalytics = tripsCarouselImageViewModel.tag;
        }
        if ((i14 & 16) != 0) {
            onClickListener = tripsCarouselImageViewModel.clickListener;
        }
        View.OnClickListener onClickListener2 = onClickListener;
        AbstractC24121a abstractC24121a3 = abstractC24121a2;
        return tripsCarouselImageViewModel.copy(drawableResource, abstractC24121a, abstractC24121a3, sDUIImpressionAnalytics, onClickListener2);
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
    public final TripsCarouselImageViewModel copy(@NotNull DrawableResource image, @NotNull AbstractC24121a width, @NotNull AbstractC24121a height, SDUIImpressionAnalytics tag, @NotNull View.OnClickListener clickListener) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(width, "width");
        Intrinsics.checkNotNullParameter(height, "height");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        return new TripsCarouselImageViewModel(image, width, height, tag, clickListener);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsCarouselImageViewModel)) {
            return false;
        }
        TripsCarouselImageViewModel tripsCarouselImageViewModel = (TripsCarouselImageViewModel) other;
        return Intrinsics.m123810e(this.image, tripsCarouselImageViewModel.image) && Intrinsics.m123810e(this.width, tripsCarouselImageViewModel.width) && Intrinsics.m123810e(this.height, tripsCarouselImageViewModel.height) && Intrinsics.m123810e(this.tag, tripsCarouselImageViewModel.tag) && Intrinsics.m123810e(this.clickListener, tripsCarouselImageViewModel.clickListener);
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
        return ((iHashCode + (sDUIImpressionAnalytics == null ? 0 : sDUIImpressionAnalytics.hashCode())) * 31) + this.clickListener.hashCode();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View p04) {
        this.clickListener.onClick(p04);
    }

    @NotNull
    public String toString() {
        return "TripsCarouselImageViewModel(image=" + this.image + ", width=" + this.width + ", height=" + this.height + ", tag=" + this.tag + ", clickListener=" + this.clickListener + ")";
    }

    @Override // kotlin.InterfaceC7551p
    public SDUIImpressionAnalytics getTag() {
        return this.tag;
    }

    public /* synthetic */ TripsCarouselImageViewModel(DrawableResource drawableResource, AbstractC24121a abstractC24121a, AbstractC24121a abstractC24121a2, SDUIImpressionAnalytics sDUIImpressionAnalytics, View.OnClickListener onClickListener, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(drawableResource, abstractC24121a, abstractC24121a2, (i14 & 8) != 0 ? null : sDUIImpressionAnalytics, onClickListener);
    }
}
