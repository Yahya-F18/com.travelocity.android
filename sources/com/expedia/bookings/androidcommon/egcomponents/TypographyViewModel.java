package com.expedia.bookings.androidcommon.egcomponents;

import b53.EnumC6044a;
import b53.InterfaceC6057n;
import com.expedia.bookings.data.DrawableResource;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexItemElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import d33.InterfaceC21233a;
import kotlin.InterfaceC7548m;
import kotlin.Metadata;
import kotlin.Signal;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypographyViewModel.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B_\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b!\u0010\u001eJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b\"\u0010#Jl\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b&\u0010\u001eJ\u0010\u0010'\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b,\u0010-R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b/\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u00100\u001a\u0004\b1\u0010\u0018R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u00102\u001a\u0004\b3\u0010\u001aR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u00104\u001a\u0004\b5\u0010\u001cR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u00106\u001a\u0004\b7\u0010\u001eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u00108\u001a\u0004\b9\u0010 R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u00106\u001a\u0004\b:\u0010\u001eR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010;\u001a\u0004\b<\u0010#¨\u0006="}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/egcomponents/TypographyViewModel;", "Lb53/n;", "Ld33/a;", "Lc53/m;", "Lb53/a;", "baseStyle", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", IconElement.JSON_PROPERTY_ICON, "", "listPosition", "", "contentDescription", "Lc53/x;", "signal", "tag", "", LayoutFlexItemElement.JSON_PROPERTY_GROW, "<init>", "(Lb53/a;Ljava/lang/CharSequence;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;Ljava/lang/Integer;Ljava/lang/String;Lc53/x;Ljava/lang/String;Ljava/lang/Float;)V", "component1", "()Lb53/a;", "component2", "()Ljava/lang/CharSequence;", "component3", "()Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "component4", "()Ljava/lang/Integer;", "component5", "()Ljava/lang/String;", "component6", "()Lc53/x;", "component7", "component8", "()Ljava/lang/Float;", "copy", "(Lb53/a;Ljava/lang/CharSequence;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;Ljava/lang/Integer;Ljava/lang/String;Lc53/x;Ljava/lang/String;Ljava/lang/Float;)Lcom/expedia/bookings/androidcommon/egcomponents/TypographyViewModel;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lb53/a;", "getBaseStyle", "Ljava/lang/CharSequence;", "getText", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "getIcon", "Ljava/lang/Integer;", "getListPosition", "Ljava/lang/String;", "getContentDescription", "Lc53/x;", "getSignal", "getTag", "Ljava/lang/Float;", "getGrow", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TypographyViewModel implements InterfaceC6057n, InterfaceC21233a, InterfaceC7548m {
    public static final int $stable = 8;

    @NotNull
    private final EnumC6044a baseStyle;
    private final String contentDescription;
    private final Float grow;
    private final DrawableResource.ResIdHolder icon;
    private final Integer listPosition;
    private final Signal signal;
    private final String tag;

    @NotNull
    private final CharSequence text;

    public TypographyViewModel(@NotNull EnumC6044a baseStyle, @NotNull CharSequence text, DrawableResource.ResIdHolder resIdHolder, Integer num, String str, Signal signal, String str2, Float f14) {
        Intrinsics.checkNotNullParameter(baseStyle, "baseStyle");
        Intrinsics.checkNotNullParameter(text, "text");
        this.baseStyle = baseStyle;
        this.text = text;
        this.icon = resIdHolder;
        this.listPosition = num;
        this.contentDescription = str;
        this.signal = signal;
        this.tag = str2;
        this.grow = f14;
    }

    public static /* synthetic */ TypographyViewModel copy$default(TypographyViewModel typographyViewModel, EnumC6044a enumC6044a, CharSequence charSequence, DrawableResource.ResIdHolder resIdHolder, Integer num, String str, Signal signal, String str2, Float f14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            enumC6044a = typographyViewModel.baseStyle;
        }
        if ((i14 & 2) != 0) {
            charSequence = typographyViewModel.text;
        }
        if ((i14 & 4) != 0) {
            resIdHolder = typographyViewModel.icon;
        }
        if ((i14 & 8) != 0) {
            num = typographyViewModel.listPosition;
        }
        if ((i14 & 16) != 0) {
            str = typographyViewModel.contentDescription;
        }
        if ((i14 & 32) != 0) {
            signal = typographyViewModel.signal;
        }
        if ((i14 & 64) != 0) {
            str2 = typographyViewModel.tag;
        }
        if ((i14 & 128) != 0) {
            f14 = typographyViewModel.grow;
        }
        String str3 = str2;
        Float f15 = f14;
        String str4 = str;
        Signal signal2 = signal;
        return typographyViewModel.copy(enumC6044a, charSequence, resIdHolder, num, str4, signal2, str3, f15);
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

    /* renamed from: component3, reason: from getter */
    public final DrawableResource.ResIdHolder getIcon() {
        return this.icon;
    }

    /* renamed from: component4, reason: from getter */
    public final Integer getListPosition() {
        return this.listPosition;
    }

    /* renamed from: component5, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    /* renamed from: component6, reason: from getter */
    public final Signal getSignal() {
        return this.signal;
    }

    /* renamed from: component7, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    /* renamed from: component8, reason: from getter */
    public final Float getGrow() {
        return this.grow;
    }

    @NotNull
    public final TypographyViewModel copy(@NotNull EnumC6044a baseStyle, @NotNull CharSequence text, DrawableResource.ResIdHolder icon, Integer listPosition, String contentDescription, Signal signal, String tag, Float grow) {
        Intrinsics.checkNotNullParameter(baseStyle, "baseStyle");
        Intrinsics.checkNotNullParameter(text, "text");
        return new TypographyViewModel(baseStyle, text, icon, listPosition, contentDescription, signal, tag, grow);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TypographyViewModel)) {
            return false;
        }
        TypographyViewModel typographyViewModel = (TypographyViewModel) other;
        return this.baseStyle == typographyViewModel.baseStyle && Intrinsics.m123810e(this.text, typographyViewModel.text) && Intrinsics.m123810e(this.icon, typographyViewModel.icon) && Intrinsics.m123810e(this.listPosition, typographyViewModel.listPosition) && Intrinsics.m123810e(this.contentDescription, typographyViewModel.contentDescription) && Intrinsics.m123810e(this.signal, typographyViewModel.signal) && Intrinsics.m123810e(this.tag, typographyViewModel.tag) && Intrinsics.m123810e(this.grow, typographyViewModel.grow);
    }

    @Override // b53.InterfaceC6057n
    @NotNull
    public EnumC6044a getBaseStyle() {
        return this.baseStyle;
    }

    @Override // b53.InterfaceC6057n
    public String getContentDescription() {
        return this.contentDescription;
    }

    @Override // d33.InterfaceC21233a
    public Float getGrow() {
        return this.grow;
    }

    @Override // b53.InterfaceC6057n
    /* renamed from: getIcon */
    public DrawableResource.ResIdHolder getCom.expediagroup.ui.platform.mojo.protocol.model.IconElement.JSON_PROPERTY_ICON java.lang.String() {
        return this.icon;
    }

    @Override // b53.InterfaceC6057n
    public Integer getListPosition() {
        return this.listPosition;
    }

    @Override // kotlin.InterfaceC7548m
    public Signal getSignal() {
        return this.signal;
    }

    @Override // b53.InterfaceC6057n
    @NotNull
    public CharSequence getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = ((this.baseStyle.hashCode() * 31) + this.text.hashCode()) * 31;
        DrawableResource.ResIdHolder resIdHolder = this.icon;
        int iHashCode2 = (iHashCode + (resIdHolder == null ? 0 : resIdHolder.hashCode())) * 31;
        Integer num = this.listPosition;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.contentDescription;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Signal signal = this.signal;
        int iHashCode5 = (iHashCode4 + (signal == null ? 0 : signal.hashCode())) * 31;
        String str2 = this.tag;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f14 = this.grow;
        return iHashCode6 + (f14 != null ? f14.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        EnumC6044a enumC6044a = this.baseStyle;
        CharSequence charSequence = this.text;
        return "TypographyViewModel(baseStyle=" + enumC6044a + ", text=" + ((Object) charSequence) + ", icon=" + this.icon + ", listPosition=" + this.listPosition + ", contentDescription=" + this.contentDescription + ", signal=" + this.signal + ", tag=" + this.tag + ", grow=" + this.grow + ")";
    }

    @Override // kotlin.InterfaceC7551p
    public String getTag() {
        return this.tag;
    }

    public /* synthetic */ TypographyViewModel(EnumC6044a enumC6044a, CharSequence charSequence, DrawableResource.ResIdHolder resIdHolder, Integer num, String str, Signal signal, String str2, Float f14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC6044a, charSequence, (i14 & 4) != 0 ? null : resIdHolder, (i14 & 8) != 0 ? null : num, (i14 & 16) != 0 ? null : str, (i14 & 32) != 0 ? null : signal, (i14 & 64) != 0 ? null : str2, (i14 & 128) != 0 ? null : f14);
    }
}
