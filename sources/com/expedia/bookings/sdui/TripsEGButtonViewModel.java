package com.expedia.bookings.sdui;

import android.view.View;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.utils.Constants;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexItemElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import d33.InterfaceC21233a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q23.EnumC61882d;
import q23.InterfaceViewOnClickListenerC61881c;

/* compiled from: TripsEGButtonViewModel.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B_\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0013HÂ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b#\u0010\u001aJ\u0010\u0010$\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b&\u0010'Jr\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u0013HÆ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b*\u0010\"J\u0010\u0010+\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b+\u0010%J\u001a\u0010.\u001a\u00020\b2\b\u0010-\u001a\u0004\u0018\u00010,HÖ\u0003¢\u0006\u0004\b.\u0010/J \u00104\u001a\u0002032\u000e\u00102\u001a\n 1*\u0004\u0018\u00010000H\u0096\u0001¢\u0006\u0004\b4\u00105R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u00106\u001a\u0004\b7\u0010\u001aR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u00108\u001a\u0004\b9\u0010\u001cR\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010:\u001a\u0004\b;\u0010\u001eR\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010<\u001a\u0004\b=\u0010 R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010>\u001a\u0004\b?\u0010\"R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u00106\u001a\u0004\b@\u0010\u001aR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010A\u001a\u0004\bB\u0010%R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010C\u001a\u0004\bD\u0010'R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010E¨\u0006F"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsEGButtonViewModel;", "Lq23/c;", "Ld33/a;", "Landroid/view/View$OnClickListener;", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "", "enabled", "Lq23/d;", OTUXParamsKeys.OT_UX_WIDTH, "", "badge", Constants.HOTEL_FILTER_ACCESSIBILITY, "", "horizontalAlignment", "", LayoutFlexItemElement.JSON_PROPERTY_GROW, "Lcom/expedia/bookings/sdui/EGClickListener;", "clickListener", "<init>", "(Ljava/lang/CharSequence;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;ZLq23/d;Ljava/lang/String;Ljava/lang/CharSequence;ILjava/lang/Float;Lcom/expedia/bookings/sdui/EGClickListener;)V", "component9", "()Lcom/expedia/bookings/sdui/EGClickListener;", "component1", "()Ljava/lang/CharSequence;", "component2", "()Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "component3", "()Z", "component4", "()Lq23/d;", "component5", "()Ljava/lang/String;", "component6", "component7", "()I", "component8", "()Ljava/lang/Float;", "copy", "(Ljava/lang/CharSequence;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;ZLq23/d;Ljava/lang/String;Ljava/lang/CharSequence;ILjava/lang/Float;Lcom/expedia/bookings/sdui/EGClickListener;)Lcom/expedia/bookings/sdui/TripsEGButtonViewModel;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroid/view/View;", "kotlin.jvm.PlatformType", "p0", "", "onClick", "(Landroid/view/View;)V", "Ljava/lang/CharSequence;", "getText", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "getImage", "Z", "getEnabled", "Lq23/d;", "getWidth", "Ljava/lang/String;", "getBadge", "getAccessibility", "I", "getHorizontalAlignment", "Ljava/lang/Float;", "getGrow", "Lcom/expedia/bookings/sdui/EGClickListener;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsEGButtonViewModel implements InterfaceViewOnClickListenerC61881c, InterfaceC21233a, View.OnClickListener {
    public static final int $stable = 8;
    private final CharSequence accessibility;
    private final String badge;

    @NotNull
    private final EGClickListener clickListener;
    private final boolean enabled;
    private final Float grow;
    private final int horizontalAlignment;
    private final DrawableResource.ResIdHolder image;

    @NotNull
    private final CharSequence text;

    @NotNull
    private final EnumC61882d width;

    public TripsEGButtonViewModel(@NotNull CharSequence text, DrawableResource.ResIdHolder resIdHolder, boolean z14, @NotNull EnumC61882d width, String str, CharSequence charSequence, int i14, Float f14, @NotNull EGClickListener clickListener) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(width, "width");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.text = text;
        this.image = resIdHolder;
        this.enabled = z14;
        this.width = width;
        this.badge = str;
        this.accessibility = charSequence;
        this.horizontalAlignment = i14;
        this.grow = f14;
        this.clickListener = clickListener;
    }

    /* renamed from: component9, reason: from getter */
    private final EGClickListener getClickListener() {
        return this.clickListener;
    }

    public static /* synthetic */ TripsEGButtonViewModel copy$default(TripsEGButtonViewModel tripsEGButtonViewModel, CharSequence charSequence, DrawableResource.ResIdHolder resIdHolder, boolean z14, EnumC61882d enumC61882d, String str, CharSequence charSequence2, int i14, Float f14, EGClickListener eGClickListener, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            charSequence = tripsEGButtonViewModel.text;
        }
        if ((i15 & 2) != 0) {
            resIdHolder = tripsEGButtonViewModel.image;
        }
        if ((i15 & 4) != 0) {
            z14 = tripsEGButtonViewModel.enabled;
        }
        if ((i15 & 8) != 0) {
            enumC61882d = tripsEGButtonViewModel.width;
        }
        if ((i15 & 16) != 0) {
            str = tripsEGButtonViewModel.badge;
        }
        if ((i15 & 32) != 0) {
            charSequence2 = tripsEGButtonViewModel.accessibility;
        }
        if ((i15 & 64) != 0) {
            i14 = tripsEGButtonViewModel.horizontalAlignment;
        }
        if ((i15 & 128) != 0) {
            f14 = tripsEGButtonViewModel.grow;
        }
        if ((i15 & 256) != 0) {
            eGClickListener = tripsEGButtonViewModel.clickListener;
        }
        Float f15 = f14;
        EGClickListener eGClickListener2 = eGClickListener;
        CharSequence charSequence3 = charSequence2;
        int i16 = i14;
        String str2 = str;
        boolean z15 = z14;
        return tripsEGButtonViewModel.copy(charSequence, resIdHolder, z15, enumC61882d, str2, charSequence3, i16, f15, eGClickListener2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final CharSequence getText() {
        return this.text;
    }

    /* renamed from: component2, reason: from getter */
    public final DrawableResource.ResIdHolder getImage() {
        return this.image;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final EnumC61882d getWidth() {
        return this.width;
    }

    /* renamed from: component5, reason: from getter */
    public final String getBadge() {
        return this.badge;
    }

    /* renamed from: component6, reason: from getter */
    public final CharSequence getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: component7, reason: from getter */
    public final int getHorizontalAlignment() {
        return this.horizontalAlignment;
    }

    /* renamed from: component8, reason: from getter */
    public final Float getGrow() {
        return this.grow;
    }

    @NotNull
    public final TripsEGButtonViewModel copy(@NotNull CharSequence text, DrawableResource.ResIdHolder image, boolean enabled, @NotNull EnumC61882d width, String badge, CharSequence accessibility, int horizontalAlignment, Float grow, @NotNull EGClickListener clickListener) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(width, "width");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        return new TripsEGButtonViewModel(text, image, enabled, width, badge, accessibility, horizontalAlignment, grow, clickListener);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsEGButtonViewModel)) {
            return false;
        }
        TripsEGButtonViewModel tripsEGButtonViewModel = (TripsEGButtonViewModel) other;
        return Intrinsics.m123810e(this.text, tripsEGButtonViewModel.text) && Intrinsics.m123810e(this.image, tripsEGButtonViewModel.image) && this.enabled == tripsEGButtonViewModel.enabled && this.width == tripsEGButtonViewModel.width && Intrinsics.m123810e(this.badge, tripsEGButtonViewModel.badge) && Intrinsics.m123810e(this.accessibility, tripsEGButtonViewModel.accessibility) && this.horizontalAlignment == tripsEGButtonViewModel.horizontalAlignment && Intrinsics.m123810e(this.grow, tripsEGButtonViewModel.grow) && Intrinsics.m123810e(this.clickListener, tripsEGButtonViewModel.clickListener);
    }

    @Override // q23.InterfaceViewOnClickListenerC61881c
    public CharSequence getAccessibility() {
        return this.accessibility;
    }

    public String getBadge() {
        return this.badge;
    }

    @Override // q23.InterfaceViewOnClickListenerC61881c
    public boolean getEnabled() {
        return this.enabled;
    }

    @Override // d33.InterfaceC21233a
    public Float getGrow() {
        return this.grow;
    }

    @Override // q23.InterfaceViewOnClickListenerC61881c
    public int getHorizontalAlignment() {
        return this.horizontalAlignment;
    }

    @Override // q23.InterfaceViewOnClickListenerC61881c
    public DrawableResource.ResIdHolder getImage() {
        return this.image;
    }

    @Override // q23.InterfaceViewOnClickListenerC61881c
    @NotNull
    public CharSequence getText() {
        return this.text;
    }

    @Override // q23.InterfaceViewOnClickListenerC61881c
    @NotNull
    public EnumC61882d getWidth() {
        return this.width;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        DrawableResource.ResIdHolder resIdHolder = this.image;
        int iHashCode2 = (((((iHashCode + (resIdHolder == null ? 0 : resIdHolder.hashCode())) * 31) + Boolean.hashCode(this.enabled)) * 31) + this.width.hashCode()) * 31;
        String str = this.badge;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        CharSequence charSequence = this.accessibility;
        int iHashCode4 = (((iHashCode3 + (charSequence == null ? 0 : charSequence.hashCode())) * 31) + Integer.hashCode(this.horizontalAlignment)) * 31;
        Float f14 = this.grow;
        return ((iHashCode4 + (f14 != null ? f14.hashCode() : 0)) * 31) + this.clickListener.hashCode();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View p04) {
        this.clickListener.onClick(p04);
    }

    @NotNull
    public String toString() {
        CharSequence charSequence = this.text;
        DrawableResource.ResIdHolder resIdHolder = this.image;
        boolean z14 = this.enabled;
        EnumC61882d enumC61882d = this.width;
        String str = this.badge;
        CharSequence charSequence2 = this.accessibility;
        return "TripsEGButtonViewModel(text=" + ((Object) charSequence) + ", image=" + resIdHolder + ", enabled=" + z14 + ", width=" + enumC61882d + ", badge=" + str + ", accessibility=" + ((Object) charSequence2) + ", horizontalAlignment=" + this.horizontalAlignment + ", grow=" + this.grow + ", clickListener=" + this.clickListener + ")";
    }

    public /* synthetic */ TripsEGButtonViewModel(CharSequence charSequence, DrawableResource.ResIdHolder resIdHolder, boolean z14, EnumC61882d enumC61882d, String str, CharSequence charSequence2, int i14, Float f14, EGClickListener eGClickListener, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(charSequence, resIdHolder, z14, enumC61882d, (i15 & 16) != 0 ? null : str, (i15 & 32) != 0 ? null : charSequence2, (i15 & 64) != 0 ? 8388611 : i14, (i15 & 128) != 0 ? null : f14, eGClickListener);
    }
}
