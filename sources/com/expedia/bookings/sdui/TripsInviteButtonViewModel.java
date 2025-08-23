package com.expedia.bookings.sdui;

import android.view.View;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.utils.Constants;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q23.EnumC61882d;
import q23.InterfaceViewOnClickListenerC61881c;

/* compiled from: TripsInviteButtonViewModel.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002BM\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0010HÂ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b%\u0010\u001cJ\u0010\u0010&\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b&\u0010'Jf\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010HÆ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b*\u0010$J\u0010\u0010+\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b+\u0010'J\u001a\u0010.\u001a\u00020\u00072\b\u0010-\u001a\u0004\u0018\u00010,HÖ\u0003¢\u0006\u0004\b.\u0010/R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u00100\u001a\u0004\b1\u0010\u001cR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u00102\u001a\u0004\b3\u0010\u001eR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u00104\u001a\u0004\b5\u0010 R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u00106\u001a\u0004\b7\u0010\"R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u00108\u001a\u0004\b9\u0010$R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u00100\u001a\u0004\b:\u0010\u001cR\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010;\u001a\u0004\b<\u0010'R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010=¨\u0006>"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsInviteButtonViewModel;", "Landroid/view/View$OnClickListener;", "Lq23/c;", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "", "enabled", "Lq23/d;", OTUXParamsKeys.OT_UX_WIDTH, "", "badge", Constants.HOTEL_FILTER_ACCESSIBILITY, "", "horizontalAlignment", "Lcom/expedia/bookings/sdui/EGClickListener;", "clickListener", "<init>", "(Ljava/lang/CharSequence;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;ZLq23/d;Ljava/lang/String;Ljava/lang/CharSequence;ILcom/expedia/bookings/sdui/EGClickListener;)V", "component8", "()Lcom/expedia/bookings/sdui/EGClickListener;", "Landroid/view/View;", Defaults.ABLY_VERSION_PARAM, "", "onClick", "(Landroid/view/View;)V", "component1", "()Ljava/lang/CharSequence;", "component2", "()Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "component3", "()Z", "component4", "()Lq23/d;", "component5", "()Ljava/lang/String;", "component6", "component7", "()I", "copy", "(Ljava/lang/CharSequence;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;ZLq23/d;Ljava/lang/String;Ljava/lang/CharSequence;ILcom/expedia/bookings/sdui/EGClickListener;)Lcom/expedia/bookings/sdui/TripsInviteButtonViewModel;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/CharSequence;", "getText", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "getImage", "Z", "getEnabled", "Lq23/d;", "getWidth", "Ljava/lang/String;", "getBadge", "getAccessibility", "I", "getHorizontalAlignment", "Lcom/expedia/bookings/sdui/EGClickListener;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsInviteButtonViewModel implements View.OnClickListener, InterfaceViewOnClickListenerC61881c {
    public static final int $stable = 8;
    private final CharSequence accessibility;
    private final String badge;

    @NotNull
    private final EGClickListener clickListener;
    private final boolean enabled;
    private final int horizontalAlignment;
    private final DrawableResource.ResIdHolder image;

    @NotNull
    private final CharSequence text;

    @NotNull
    private final EnumC61882d width;

    public TripsInviteButtonViewModel(@NotNull CharSequence text, DrawableResource.ResIdHolder resIdHolder, boolean z14, @NotNull EnumC61882d width, String str, CharSequence charSequence, int i14, @NotNull EGClickListener clickListener) {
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
        this.clickListener = clickListener;
    }

    /* renamed from: component8, reason: from getter */
    private final EGClickListener getClickListener() {
        return this.clickListener;
    }

    public static /* synthetic */ TripsInviteButtonViewModel copy$default(TripsInviteButtonViewModel tripsInviteButtonViewModel, CharSequence charSequence, DrawableResource.ResIdHolder resIdHolder, boolean z14, EnumC61882d enumC61882d, String str, CharSequence charSequence2, int i14, EGClickListener eGClickListener, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            charSequence = tripsInviteButtonViewModel.text;
        }
        if ((i15 & 2) != 0) {
            resIdHolder = tripsInviteButtonViewModel.image;
        }
        if ((i15 & 4) != 0) {
            z14 = tripsInviteButtonViewModel.enabled;
        }
        if ((i15 & 8) != 0) {
            enumC61882d = tripsInviteButtonViewModel.width;
        }
        if ((i15 & 16) != 0) {
            str = tripsInviteButtonViewModel.badge;
        }
        if ((i15 & 32) != 0) {
            charSequence2 = tripsInviteButtonViewModel.accessibility;
        }
        if ((i15 & 64) != 0) {
            i14 = tripsInviteButtonViewModel.horizontalAlignment;
        }
        if ((i15 & 128) != 0) {
            eGClickListener = tripsInviteButtonViewModel.clickListener;
        }
        int i16 = i14;
        EGClickListener eGClickListener2 = eGClickListener;
        String str2 = str;
        CharSequence charSequence3 = charSequence2;
        return tripsInviteButtonViewModel.copy(charSequence, resIdHolder, z14, enumC61882d, str2, charSequence3, i16, eGClickListener2);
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

    @NotNull
    public final TripsInviteButtonViewModel copy(@NotNull CharSequence text, DrawableResource.ResIdHolder image, boolean enabled, @NotNull EnumC61882d width, String badge, CharSequence accessibility, int horizontalAlignment, @NotNull EGClickListener clickListener) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(width, "width");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        return new TripsInviteButtonViewModel(text, image, enabled, width, badge, accessibility, horizontalAlignment, clickListener);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsInviteButtonViewModel)) {
            return false;
        }
        TripsInviteButtonViewModel tripsInviteButtonViewModel = (TripsInviteButtonViewModel) other;
        return Intrinsics.m123810e(this.text, tripsInviteButtonViewModel.text) && Intrinsics.m123810e(this.image, tripsInviteButtonViewModel.image) && this.enabled == tripsInviteButtonViewModel.enabled && this.width == tripsInviteButtonViewModel.width && Intrinsics.m123810e(this.badge, tripsInviteButtonViewModel.badge) && Intrinsics.m123810e(this.accessibility, tripsInviteButtonViewModel.accessibility) && this.horizontalAlignment == tripsInviteButtonViewModel.horizontalAlignment && Intrinsics.m123810e(this.clickListener, tripsInviteButtonViewModel.clickListener);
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
        return ((((iHashCode3 + (charSequence != null ? charSequence.hashCode() : 0)) * 31) + Integer.hashCode(this.horizontalAlignment)) * 31) + this.clickListener.hashCode();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v14) {
        Intrinsics.checkNotNullParameter(v14, "v");
        this.clickListener.onClick(v14);
    }

    @NotNull
    public String toString() {
        CharSequence charSequence = this.text;
        DrawableResource.ResIdHolder resIdHolder = this.image;
        boolean z14 = this.enabled;
        EnumC61882d enumC61882d = this.width;
        String str = this.badge;
        CharSequence charSequence2 = this.accessibility;
        return "TripsInviteButtonViewModel(text=" + ((Object) charSequence) + ", image=" + resIdHolder + ", enabled=" + z14 + ", width=" + enumC61882d + ", badge=" + str + ", accessibility=" + ((Object) charSequence2) + ", horizontalAlignment=" + this.horizontalAlignment + ", clickListener=" + this.clickListener + ")";
    }
}
