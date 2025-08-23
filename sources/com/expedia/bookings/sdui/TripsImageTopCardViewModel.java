package com.expedia.bookings.sdui;

import android.view.View;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import java.util.List;
import kotlin.InterfaceC7536d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q33.InterfaceViewOnClickListenerC61919c;

/* compiled from: TripsImageTopCardViewModel.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BC\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\nHÂ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJX\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\fHÖ\u0001¢\u0006\u0004\b \u0010\u001bJ\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b&\u0010'J \u0010,\u001a\u00020+2\u000e\u0010*\u001a\n )*\u0004\u0018\u00010(0(H\u0096\u0001¢\u0006\u0004\b,\u0010-R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b/\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u00100\u001a\u0004\b1\u0010\u0017R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u00102\u001a\u0004\b3\u0010\u0019R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00104R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u00105\u001a\u0004\b6\u0010\u001bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u00107\u001a\u0004\b8\u0010\u001d¨\u00069"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsImageTopCardViewModel;", "Lq33/c;", "Lc53/d;", "Landroid/view/View$OnClickListener;", "Lcom/expedia/bookings/data/DrawableResource;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "", "primary", "", "secondaries", "Lcom/expedia/bookings/sdui/EGClickListener;", "clickListener", "", "contentDescription", "", "tag", "<init>", "(Lcom/expedia/bookings/data/DrawableResource;Ljava/lang/CharSequence;Ljava/util/List;Lcom/expedia/bookings/sdui/EGClickListener;Ljava/lang/String;Ljava/lang/Object;)V", "component4", "()Lcom/expedia/bookings/sdui/EGClickListener;", "component1", "()Lcom/expedia/bookings/data/DrawableResource;", "component2", "()Ljava/lang/CharSequence;", "component3", "()Ljava/util/List;", "component5", "()Ljava/lang/String;", "component6", "()Ljava/lang/Object;", "copy", "(Lcom/expedia/bookings/data/DrawableResource;Ljava/lang/CharSequence;Ljava/util/List;Lcom/expedia/bookings/sdui/EGClickListener;Ljava/lang/String;Ljava/lang/Object;)Lcom/expedia/bookings/sdui/TripsImageTopCardViewModel;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/view/View;", "kotlin.jvm.PlatformType", "p0", "", "onClick", "(Landroid/view/View;)V", "Lcom/expedia/bookings/data/DrawableResource;", "getImage", "Ljava/lang/CharSequence;", "getPrimary", "Ljava/util/List;", "getSecondaries", "Lcom/expedia/bookings/sdui/EGClickListener;", "Ljava/lang/String;", "getContentDescription", "Ljava/lang/Object;", "getTag", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsImageTopCardViewModel implements InterfaceViewOnClickListenerC61919c, InterfaceC7536d, View.OnClickListener {
    public static final int $stable = 8;

    @NotNull
    private final EGClickListener clickListener;
    private final String contentDescription;

    @NotNull
    private final DrawableResource image;
    private final CharSequence primary;

    @NotNull
    private final List<CharSequence> secondaries;
    private final Object tag;

    /* JADX WARN: Multi-variable type inference failed */
    public TripsImageTopCardViewModel(@NotNull DrawableResource image, CharSequence charSequence, @NotNull List<? extends CharSequence> secondaries, @NotNull EGClickListener clickListener, String str, Object obj) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(secondaries, "secondaries");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.image = image;
        this.primary = charSequence;
        this.secondaries = secondaries;
        this.clickListener = clickListener;
        this.contentDescription = str;
        this.tag = obj;
    }

    /* renamed from: component4, reason: from getter */
    private final EGClickListener getClickListener() {
        return this.clickListener;
    }

    public static /* synthetic */ TripsImageTopCardViewModel copy$default(TripsImageTopCardViewModel tripsImageTopCardViewModel, DrawableResource drawableResource, CharSequence charSequence, List list, EGClickListener eGClickListener, String str, Object obj, int i14, Object obj2) {
        if ((i14 & 1) != 0) {
            drawableResource = tripsImageTopCardViewModel.image;
        }
        if ((i14 & 2) != 0) {
            charSequence = tripsImageTopCardViewModel.primary;
        }
        if ((i14 & 4) != 0) {
            list = tripsImageTopCardViewModel.secondaries;
        }
        if ((i14 & 8) != 0) {
            eGClickListener = tripsImageTopCardViewModel.clickListener;
        }
        if ((i14 & 16) != 0) {
            str = tripsImageTopCardViewModel.contentDescription;
        }
        if ((i14 & 32) != 0) {
            obj = tripsImageTopCardViewModel.tag;
        }
        String str2 = str;
        Object obj3 = obj;
        return tripsImageTopCardViewModel.copy(drawableResource, charSequence, list, eGClickListener, str2, obj3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final DrawableResource getImage() {
        return this.image;
    }

    /* renamed from: component2, reason: from getter */
    public final CharSequence getPrimary() {
        return this.primary;
    }

    @NotNull
    public final List<CharSequence> component3() {
        return this.secondaries;
    }

    /* renamed from: component5, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    /* renamed from: component6, reason: from getter */
    public final Object getTag() {
        return this.tag;
    }

    @NotNull
    public final TripsImageTopCardViewModel copy(@NotNull DrawableResource image, CharSequence primary, @NotNull List<? extends CharSequence> secondaries, @NotNull EGClickListener clickListener, String contentDescription, Object tag) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(secondaries, "secondaries");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        return new TripsImageTopCardViewModel(image, primary, secondaries, clickListener, contentDescription, tag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsImageTopCardViewModel)) {
            return false;
        }
        TripsImageTopCardViewModel tripsImageTopCardViewModel = (TripsImageTopCardViewModel) other;
        return Intrinsics.m123810e(this.image, tripsImageTopCardViewModel.image) && Intrinsics.m123810e(this.primary, tripsImageTopCardViewModel.primary) && Intrinsics.m123810e(this.secondaries, tripsImageTopCardViewModel.secondaries) && Intrinsics.m123810e(this.clickListener, tripsImageTopCardViewModel.clickListener) && Intrinsics.m123810e(this.contentDescription, tripsImageTopCardViewModel.contentDescription) && Intrinsics.m123810e(this.tag, tripsImageTopCardViewModel.tag);
    }

    @Override // kotlin.InterfaceC7536d
    public String getContentDescription() {
        return this.contentDescription;
    }

    @Override // q33.InterfaceViewOnClickListenerC61919c
    @NotNull
    public DrawableResource getImage() {
        return this.image;
    }

    @Override // q33.InterfaceViewOnClickListenerC61919c
    public CharSequence getPrimary() {
        return this.primary;
    }

    @Override // q33.InterfaceViewOnClickListenerC61919c
    @NotNull
    public List<CharSequence> getSecondaries() {
        return this.secondaries;
    }

    @Override // kotlin.InterfaceC7551p
    public Object getTag() {
        return this.tag;
    }

    public int hashCode() {
        int iHashCode = this.image.hashCode() * 31;
        CharSequence charSequence = this.primary;
        int iHashCode2 = (((((iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31) + this.secondaries.hashCode()) * 31) + this.clickListener.hashCode()) * 31;
        String str = this.contentDescription;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Object obj = this.tag;
        return iHashCode3 + (obj != null ? obj.hashCode() : 0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View p04) {
        this.clickListener.onClick(p04);
    }

    @NotNull
    public String toString() {
        DrawableResource drawableResource = this.image;
        CharSequence charSequence = this.primary;
        return "TripsImageTopCardViewModel(image=" + drawableResource + ", primary=" + ((Object) charSequence) + ", secondaries=" + this.secondaries + ", clickListener=" + this.clickListener + ", contentDescription=" + this.contentDescription + ", tag=" + this.tag + ")";
    }
}
