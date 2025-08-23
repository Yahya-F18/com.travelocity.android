package com.expedia.bookings.sdui;

import android.view.View;
import b53.EnumC6044a;
import b53.InterfaceViewOnClickListenerC6054k;
import com.expedia.bookings.data.DrawableResource;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsTypographyLinkViewModel.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B?\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\fHÂ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJP\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\fHÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\nHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&J \u0010+\u001a\u00020*2\u000e\u0010)\u001a\n (*\u0004\u0018\u00010'0'H\u0096\u0001¢\u0006\u0004\b+\u0010,R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010-\u001a\u0004\b.\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010/\u001a\u0004\b0\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010/\u001a\u0004\b1\u0010\u0015R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u00102\u001a\u0004\b3\u0010\u0018R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u00104\u001a\u0004\b5\u0010\u001aR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00106¨\u00067"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsTypographyLinkViewModel;", "Lb53/k;", "Landroid/view/View$OnClickListener;", "Lb53/a;", "baseStyle", "", TextNodeElement.JSON_PROPERTY_TEXT, "contentDescription", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", IconElement.JSON_PROPERTY_ICON, "", "listPosition", "Lcom/expedia/bookings/sdui/EGClickListener;", "clickListener", "<init>", "(Lb53/a;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;Ljava/lang/Integer;Lcom/expedia/bookings/sdui/EGClickListener;)V", "component6", "()Lcom/expedia/bookings/sdui/EGClickListener;", "component1", "()Lb53/a;", "component2", "()Ljava/lang/CharSequence;", "component3", "component4", "()Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "component5", "()Ljava/lang/Integer;", "copy", "(Lb53/a;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;Ljava/lang/Integer;Lcom/expedia/bookings/sdui/EGClickListener;)Lcom/expedia/bookings/sdui/TripsTypographyLinkViewModel;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/view/View;", "kotlin.jvm.PlatformType", "p0", "", "onClick", "(Landroid/view/View;)V", "Lb53/a;", "getBaseStyle", "Ljava/lang/CharSequence;", "getText", "getContentDescription", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "getIcon", "Ljava/lang/Integer;", "getListPosition", "Lcom/expedia/bookings/sdui/EGClickListener;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsTypographyLinkViewModel implements InterfaceViewOnClickListenerC6054k, View.OnClickListener {
    public static final int $stable = 8;

    @NotNull
    private final EnumC6044a baseStyle;

    @NotNull
    private final EGClickListener clickListener;

    @NotNull
    private final CharSequence contentDescription;
    private final DrawableResource.ResIdHolder icon;
    private final Integer listPosition;

    @NotNull
    private final CharSequence text;

    public TripsTypographyLinkViewModel(@NotNull EnumC6044a baseStyle, @NotNull CharSequence text, @NotNull CharSequence contentDescription, DrawableResource.ResIdHolder resIdHolder, Integer num, @NotNull EGClickListener clickListener) {
        Intrinsics.checkNotNullParameter(baseStyle, "baseStyle");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.baseStyle = baseStyle;
        this.text = text;
        this.contentDescription = contentDescription;
        this.icon = resIdHolder;
        this.listPosition = num;
        this.clickListener = clickListener;
    }

    /* renamed from: component6, reason: from getter */
    private final EGClickListener getClickListener() {
        return this.clickListener;
    }

    public static /* synthetic */ TripsTypographyLinkViewModel copy$default(TripsTypographyLinkViewModel tripsTypographyLinkViewModel, EnumC6044a enumC6044a, CharSequence charSequence, CharSequence charSequence2, DrawableResource.ResIdHolder resIdHolder, Integer num, EGClickListener eGClickListener, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            enumC6044a = tripsTypographyLinkViewModel.baseStyle;
        }
        if ((i14 & 2) != 0) {
            charSequence = tripsTypographyLinkViewModel.text;
        }
        if ((i14 & 4) != 0) {
            charSequence2 = tripsTypographyLinkViewModel.contentDescription;
        }
        if ((i14 & 8) != 0) {
            resIdHolder = tripsTypographyLinkViewModel.icon;
        }
        if ((i14 & 16) != 0) {
            num = tripsTypographyLinkViewModel.listPosition;
        }
        if ((i14 & 32) != 0) {
            eGClickListener = tripsTypographyLinkViewModel.clickListener;
        }
        Integer num2 = num;
        EGClickListener eGClickListener2 = eGClickListener;
        return tripsTypographyLinkViewModel.copy(enumC6044a, charSequence, charSequence2, resIdHolder, num2, eGClickListener2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final EnumC6044a getBaseStyle() {
        return this.baseStyle;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final CharSequence getText() {
        return this.text;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final CharSequence getContentDescription() {
        return this.contentDescription;
    }

    /* renamed from: component4, reason: from getter */
    public final DrawableResource.ResIdHolder getIcon() {
        return this.icon;
    }

    /* renamed from: component5, reason: from getter */
    public final Integer getListPosition() {
        return this.listPosition;
    }

    @NotNull
    public final TripsTypographyLinkViewModel copy(@NotNull EnumC6044a baseStyle, @NotNull CharSequence text, @NotNull CharSequence contentDescription, DrawableResource.ResIdHolder icon, Integer listPosition, @NotNull EGClickListener clickListener) {
        Intrinsics.checkNotNullParameter(baseStyle, "baseStyle");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        return new TripsTypographyLinkViewModel(baseStyle, text, contentDescription, icon, listPosition, clickListener);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsTypographyLinkViewModel)) {
            return false;
        }
        TripsTypographyLinkViewModel tripsTypographyLinkViewModel = (TripsTypographyLinkViewModel) other;
        return this.baseStyle == tripsTypographyLinkViewModel.baseStyle && Intrinsics.m123810e(this.text, tripsTypographyLinkViewModel.text) && Intrinsics.m123810e(this.contentDescription, tripsTypographyLinkViewModel.contentDescription) && Intrinsics.m123810e(this.icon, tripsTypographyLinkViewModel.icon) && Intrinsics.m123810e(this.listPosition, tripsTypographyLinkViewModel.listPosition) && Intrinsics.m123810e(this.clickListener, tripsTypographyLinkViewModel.clickListener);
    }

    @Override // b53.InterfaceViewOnClickListenerC6054k
    @NotNull
    public EnumC6044a getBaseStyle() {
        return this.baseStyle;
    }

    @Override // b53.InterfaceViewOnClickListenerC6054k
    @NotNull
    public CharSequence getContentDescription() {
        return this.contentDescription;
    }

    @Override // b53.InterfaceViewOnClickListenerC6054k
    public DrawableResource.ResIdHolder getIcon() {
        return this.icon;
    }

    @Override // b53.InterfaceViewOnClickListenerC6054k
    public Integer getListPosition() {
        return this.listPosition;
    }

    @Override // b53.InterfaceViewOnClickListenerC6054k
    @NotNull
    public CharSequence getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = ((((this.baseStyle.hashCode() * 31) + this.text.hashCode()) * 31) + this.contentDescription.hashCode()) * 31;
        DrawableResource.ResIdHolder resIdHolder = this.icon;
        int iHashCode2 = (iHashCode + (resIdHolder == null ? 0 : resIdHolder.hashCode())) * 31;
        Integer num = this.listPosition;
        return ((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31) + this.clickListener.hashCode();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View p04) {
        this.clickListener.onClick(p04);
    }

    @NotNull
    public String toString() {
        EnumC6044a enumC6044a = this.baseStyle;
        CharSequence charSequence = this.text;
        CharSequence charSequence2 = this.contentDescription;
        return "TripsTypographyLinkViewModel(baseStyle=" + enumC6044a + ", text=" + ((Object) charSequence) + ", contentDescription=" + ((Object) charSequence2) + ", icon=" + this.icon + ", listPosition=" + this.listPosition + ", clickListener=" + this.clickListener + ")";
    }

    public /* synthetic */ TripsTypographyLinkViewModel(EnumC6044a enumC6044a, CharSequence charSequence, CharSequence charSequence2, DrawableResource.ResIdHolder resIdHolder, Integer num, EGClickListener eGClickListener, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC6044a, charSequence, charSequence2, (i14 & 8) != 0 ? null : resIdHolder, (i14 & 16) != 0 ? null : num, eGClickListener);
    }
}
