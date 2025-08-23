package com.expedia.bookings.sdui;

import android.view.View;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexItemElement;
import d33.InterfaceC21233a;
import java.util.List;
import kotlin.InterfaceC7536d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import l23.InterfaceViewOnClickListenerC42817f;
import org.jetbrains.annotations.NotNull;
import ub3.EnumC75422b;

/* compiled from: TripsAvatarGroupViewModel.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004BC\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u000fHÂ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJV\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0010\u001a\u00020\u000fHÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\u001eJ\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020\u00052\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(J \u0010-\u001a\u00020,2\u000e\u0010+\u001a\n **\u0004\u0018\u00010)0)H\u0096\u0001¢\u0006\u0004\b-\u0010.R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010/\u001a\u0004\b0\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u00101\u001a\u0004\b2\u0010\u0018R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u00103\u001a\u0004\b4\u0010\u001aR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u00105\u001a\u0004\b6\u0010\u001cR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u00107\u001a\u0004\b8\u0010\u001eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u00109¨\u0006:"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsAvatarGroupViewModel;", "Ll23/f;", "Ld33/a;", "Lc53/d;", "Landroid/view/View$OnClickListener;", "", "showBorder", "Lub3/b;", "size", "", "", "avatars", "", LayoutFlexItemElement.JSON_PROPERTY_GROW, "contentDescription", "Lcom/expedia/bookings/sdui/EGClickListener;", "clickListener", "<init>", "(ZLub3/b;Ljava/util/List;Ljava/lang/Float;Ljava/lang/String;Lcom/expedia/bookings/sdui/EGClickListener;)V", "component6", "()Lcom/expedia/bookings/sdui/EGClickListener;", "component1", "()Z", "component2", "()Lub3/b;", "component3", "()Ljava/util/List;", "component4", "()Ljava/lang/Float;", "component5", "()Ljava/lang/String;", "copy", "(ZLub3/b;Ljava/util/List;Ljava/lang/Float;Ljava/lang/String;Lcom/expedia/bookings/sdui/EGClickListener;)Lcom/expedia/bookings/sdui/TripsAvatarGroupViewModel;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroid/view/View;", "kotlin.jvm.PlatformType", "p0", "", "onClick", "(Landroid/view/View;)V", "Z", "getShowBorder", "Lub3/b;", "getSize", "Ljava/util/List;", "getAvatars", "Ljava/lang/Float;", "getGrow", "Ljava/lang/String;", "getContentDescription", "Lcom/expedia/bookings/sdui/EGClickListener;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsAvatarGroupViewModel implements InterfaceViewOnClickListenerC42817f, InterfaceC21233a, InterfaceC7536d, View.OnClickListener {
    public static final int $stable = 8;

    @NotNull
    private final List<String> avatars;

    @NotNull
    private final EGClickListener clickListener;
    private final String contentDescription;
    private final Float grow;
    private final boolean showBorder;

    @NotNull
    private final EnumC75422b size;

    public TripsAvatarGroupViewModel(boolean z14, @NotNull EnumC75422b size, @NotNull List<String> avatars, Float f14, String str, @NotNull EGClickListener clickListener) {
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(avatars, "avatars");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.showBorder = z14;
        this.size = size;
        this.avatars = avatars;
        this.grow = f14;
        this.contentDescription = str;
        this.clickListener = clickListener;
    }

    /* renamed from: component6, reason: from getter */
    private final EGClickListener getClickListener() {
        return this.clickListener;
    }

    public static /* synthetic */ TripsAvatarGroupViewModel copy$default(TripsAvatarGroupViewModel tripsAvatarGroupViewModel, boolean z14, EnumC75422b enumC75422b, List list, Float f14, String str, EGClickListener eGClickListener, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = tripsAvatarGroupViewModel.showBorder;
        }
        if ((i14 & 2) != 0) {
            enumC75422b = tripsAvatarGroupViewModel.size;
        }
        if ((i14 & 4) != 0) {
            list = tripsAvatarGroupViewModel.avatars;
        }
        if ((i14 & 8) != 0) {
            f14 = tripsAvatarGroupViewModel.grow;
        }
        if ((i14 & 16) != 0) {
            str = tripsAvatarGroupViewModel.contentDescription;
        }
        if ((i14 & 32) != 0) {
            eGClickListener = tripsAvatarGroupViewModel.clickListener;
        }
        String str2 = str;
        EGClickListener eGClickListener2 = eGClickListener;
        return tripsAvatarGroupViewModel.copy(z14, enumC75422b, list, f14, str2, eGClickListener2);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getShowBorder() {
        return this.showBorder;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final EnumC75422b getSize() {
        return this.size;
    }

    @NotNull
    public final List<String> component3() {
        return this.avatars;
    }

    /* renamed from: component4, reason: from getter */
    public final Float getGrow() {
        return this.grow;
    }

    /* renamed from: component5, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    public final TripsAvatarGroupViewModel copy(boolean showBorder, @NotNull EnumC75422b size, @NotNull List<String> avatars, Float grow, String contentDescription, @NotNull EGClickListener clickListener) {
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(avatars, "avatars");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        return new TripsAvatarGroupViewModel(showBorder, size, avatars, grow, contentDescription, clickListener);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsAvatarGroupViewModel)) {
            return false;
        }
        TripsAvatarGroupViewModel tripsAvatarGroupViewModel = (TripsAvatarGroupViewModel) other;
        return this.showBorder == tripsAvatarGroupViewModel.showBorder && this.size == tripsAvatarGroupViewModel.size && Intrinsics.m123810e(this.avatars, tripsAvatarGroupViewModel.avatars) && Intrinsics.m123810e(this.grow, tripsAvatarGroupViewModel.grow) && Intrinsics.m123810e(this.contentDescription, tripsAvatarGroupViewModel.contentDescription) && Intrinsics.m123810e(this.clickListener, tripsAvatarGroupViewModel.clickListener);
    }

    @Override // l23.InterfaceViewOnClickListenerC42817f
    @NotNull
    public List<String> getAvatars() {
        return this.avatars;
    }

    @Override // kotlin.InterfaceC7536d
    public String getContentDescription() {
        return this.contentDescription;
    }

    @Override // d33.InterfaceC21233a
    public Float getGrow() {
        return this.grow;
    }

    public boolean getShowBorder() {
        return this.showBorder;
    }

    @Override // l23.InterfaceViewOnClickListenerC42817f
    @NotNull
    public EnumC75422b getSize() {
        return this.size;
    }

    public int hashCode() {
        int iHashCode = ((((Boolean.hashCode(this.showBorder) * 31) + this.size.hashCode()) * 31) + this.avatars.hashCode()) * 31;
        Float f14 = this.grow;
        int iHashCode2 = (iHashCode + (f14 == null ? 0 : f14.hashCode())) * 31;
        String str = this.contentDescription;
        return ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.clickListener.hashCode();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View p04) {
        this.clickListener.onClick(p04);
    }

    @NotNull
    public String toString() {
        return "TripsAvatarGroupViewModel(showBorder=" + this.showBorder + ", size=" + this.size + ", avatars=" + this.avatars + ", grow=" + this.grow + ", contentDescription=" + this.contentDescription + ", clickListener=" + this.clickListener + ")";
    }

    public /* synthetic */ TripsAvatarGroupViewModel(boolean z14, EnumC75422b enumC75422b, List list, Float f14, String str, EGClickListener eGClickListener, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, enumC75422b, list, (i14 & 8) != 0 ? null : f14, str, eGClickListener);
    }
}
