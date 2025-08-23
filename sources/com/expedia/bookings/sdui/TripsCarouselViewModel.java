package com.expedia.bookings.sdui;

import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r23.InterfaceC63601c;

/* compiled from: TripsCarouselViewModel.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0010\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\f\u001a\u00020\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJh\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0012\b\u0002\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0003\u0010\f\u001a\u00020\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\"\u0010\u0019J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b&\u0010'R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010(\u001a\u0004\b*\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b,\u0010\u0015R$\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b.\u0010\u0017R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010/\u001a\u0004\b0\u00101R\u001a\u0010\f\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010/\u001a\u0004\b2\u0010\u0019R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u00103\u001a\u0004\b4\u0010\u001c¨\u00065"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsCarouselViewModel;", "Lr23/c;", "", "heading", "subHeading", "Lcom/expedia/bookings/data/DrawableResource;", "subHeadingIcon", "", "Lj23/d;", "items", "", "minHeight", "startPadding", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "tag", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lcom/expedia/bookings/data/DrawableResource;Ljava/util/List;IILcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;)V", "component1", "()Ljava/lang/CharSequence;", "component2", "component3", "()Lcom/expedia/bookings/data/DrawableResource;", "component4", "()Ljava/util/List;", "component5", "()I", "component6", "component7", "()Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "copy", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lcom/expedia/bookings/data/DrawableResource;Ljava/util/List;IILcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;)Lcom/expedia/bookings/sdui/TripsCarouselViewModel;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/CharSequence;", "getHeading", "getSubHeading", "Lcom/expedia/bookings/data/DrawableResource;", "getSubHeadingIcon", "Ljava/util/List;", "getItems", "I", "getMinHeight", "()Ljava/lang/Integer;", "getStartPadding", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "getTag", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsCarouselViewModel implements InterfaceC63601c {
    public static final int $stable = 8;
    private final CharSequence heading;

    @NotNull
    private final List<AbstractC36062d<?>> items;
    private final int minHeight;
    private final int startPadding;
    private final CharSequence subHeading;
    private final DrawableResource subHeadingIcon;
    private final SDUIImpressionAnalytics tag;

    /* JADX WARN: Multi-variable type inference failed */
    public TripsCarouselViewModel(CharSequence charSequence, CharSequence charSequence2, DrawableResource drawableResource, @NotNull List<? extends AbstractC36062d<?>> items, int i14, int i15, SDUIImpressionAnalytics sDUIImpressionAnalytics) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.heading = charSequence;
        this.subHeading = charSequence2;
        this.subHeadingIcon = drawableResource;
        this.items = items;
        this.minHeight = i14;
        this.startPadding = i15;
        this.tag = sDUIImpressionAnalytics;
    }

    public static /* synthetic */ TripsCarouselViewModel copy$default(TripsCarouselViewModel tripsCarouselViewModel, CharSequence charSequence, CharSequence charSequence2, DrawableResource drawableResource, List list, int i14, int i15, SDUIImpressionAnalytics sDUIImpressionAnalytics, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            charSequence = tripsCarouselViewModel.heading;
        }
        if ((i16 & 2) != 0) {
            charSequence2 = tripsCarouselViewModel.subHeading;
        }
        if ((i16 & 4) != 0) {
            drawableResource = tripsCarouselViewModel.subHeadingIcon;
        }
        if ((i16 & 8) != 0) {
            list = tripsCarouselViewModel.items;
        }
        if ((i16 & 16) != 0) {
            i14 = tripsCarouselViewModel.minHeight;
        }
        if ((i16 & 32) != 0) {
            i15 = tripsCarouselViewModel.startPadding;
        }
        if ((i16 & 64) != 0) {
            sDUIImpressionAnalytics = tripsCarouselViewModel.tag;
        }
        int i17 = i15;
        SDUIImpressionAnalytics sDUIImpressionAnalytics2 = sDUIImpressionAnalytics;
        int i18 = i14;
        DrawableResource drawableResource2 = drawableResource;
        return tripsCarouselViewModel.copy(charSequence, charSequence2, drawableResource2, list, i18, i17, sDUIImpressionAnalytics2);
    }

    /* renamed from: component1, reason: from getter */
    public final CharSequence getHeading() {
        return this.heading;
    }

    /* renamed from: component2, reason: from getter */
    public final CharSequence getSubHeading() {
        return this.subHeading;
    }

    /* renamed from: component3, reason: from getter */
    public final DrawableResource getSubHeadingIcon() {
        return this.subHeadingIcon;
    }

    @NotNull
    public final List<AbstractC36062d<?>> component4() {
        return this.items;
    }

    /* renamed from: component5, reason: from getter */
    public final int getMinHeight() {
        return this.minHeight;
    }

    /* renamed from: component6, reason: from getter */
    public final int getStartPadding() {
        return this.startPadding;
    }

    /* renamed from: component7, reason: from getter */
    public final SDUIImpressionAnalytics getTag() {
        return this.tag;
    }

    @NotNull
    public final TripsCarouselViewModel copy(CharSequence heading, CharSequence subHeading, DrawableResource subHeadingIcon, @NotNull List<? extends AbstractC36062d<?>> items, int minHeight, int startPadding, SDUIImpressionAnalytics tag) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new TripsCarouselViewModel(heading, subHeading, subHeadingIcon, items, minHeight, startPadding, tag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsCarouselViewModel)) {
            return false;
        }
        TripsCarouselViewModel tripsCarouselViewModel = (TripsCarouselViewModel) other;
        return Intrinsics.m123810e(this.heading, tripsCarouselViewModel.heading) && Intrinsics.m123810e(this.subHeading, tripsCarouselViewModel.subHeading) && Intrinsics.m123810e(this.subHeadingIcon, tripsCarouselViewModel.subHeadingIcon) && Intrinsics.m123810e(this.items, tripsCarouselViewModel.items) && this.minHeight == tripsCarouselViewModel.minHeight && this.startPadding == tripsCarouselViewModel.startPadding && Intrinsics.m123810e(this.tag, tripsCarouselViewModel.tag);
    }

    @Override // r23.InterfaceC63601c
    public CharSequence getHeading() {
        return this.heading;
    }

    @Override // r23.InterfaceC63601c
    @NotNull
    public List<AbstractC36062d<?>> getItems() {
        return this.items;
    }

    @Override // r23.InterfaceC63601c
    @NotNull
    public Integer getMinHeight() {
        return Integer.valueOf(this.minHeight);
    }

    @Override // r23.InterfaceC63601c
    public int getStartPadding() {
        return this.startPadding;
    }

    @Override // r23.InterfaceC63601c
    public CharSequence getSubHeading() {
        return this.subHeading;
    }

    @Override // r23.InterfaceC63601c
    public DrawableResource getSubHeadingIcon() {
        return this.subHeadingIcon;
    }

    public int hashCode() {
        CharSequence charSequence = this.heading;
        int iHashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
        CharSequence charSequence2 = this.subHeading;
        int iHashCode2 = (iHashCode + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        DrawableResource drawableResource = this.subHeadingIcon;
        int iHashCode3 = (((((((iHashCode2 + (drawableResource == null ? 0 : drawableResource.hashCode())) * 31) + this.items.hashCode()) * 31) + Integer.hashCode(this.minHeight)) * 31) + Integer.hashCode(this.startPadding)) * 31;
        SDUIImpressionAnalytics sDUIImpressionAnalytics = this.tag;
        return iHashCode3 + (sDUIImpressionAnalytics != null ? sDUIImpressionAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        CharSequence charSequence = this.heading;
        CharSequence charSequence2 = this.subHeading;
        return "TripsCarouselViewModel(heading=" + ((Object) charSequence) + ", subHeading=" + ((Object) charSequence2) + ", subHeadingIcon=" + this.subHeadingIcon + ", items=" + this.items + ", minHeight=" + this.minHeight + ", startPadding=" + this.startPadding + ", tag=" + this.tag + ")";
    }

    @Override // kotlin.InterfaceC7551p
    public SDUIImpressionAnalytics getTag() {
        return this.tag;
    }
}
