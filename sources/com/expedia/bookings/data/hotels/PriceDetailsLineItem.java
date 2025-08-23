package com.expedia.bookings.data.hotels;

import com.expedia.bookings.data.SuggestionResultType;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceDetailsLineItem.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\fHÆ\u0003Ji\u0010-\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\t\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001cR\u001c\u0010\n\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u00064"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/PriceDetailsLineItem;", "", "title", "", "titleSubText", "value", "valueSubText", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/bookings/data/hotels/Icon;", "mark", "disclaimerIcon", "informationPopover", "Lcom/expedia/bookings/data/hotels/InformationPopover;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/hotels/Icon;Lcom/expedia/bookings/data/hotels/Icon;Lcom/expedia/bookings/data/hotels/Icon;Lcom/expedia/bookings/data/hotels/InformationPopover;)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getTitleSubText", "setTitleSubText", "getValue", "setValue", "getValueSubText", "setValueSubText", "getIcon", "()Lcom/expedia/bookings/data/hotels/Icon;", "setIcon", "(Lcom/expedia/bookings/data/hotels/Icon;)V", "getMark", "setMark", "getDisclaimerIcon", "setDisclaimerIcon", "getInformationPopover", "()Lcom/expedia/bookings/data/hotels/InformationPopover;", "setInformationPopover", "(Lcom/expedia/bookings/data/hotels/InformationPopover;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PriceDetailsLineItem {
    private Icon disclaimerIcon;
    private Icon icon;
    private InformationPopover informationPopover;
    private Icon mark;
    private String title;
    private String titleSubText;
    private String value;
    private String valueSubText;

    public PriceDetailsLineItem() {
        this(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null);
    }

    public static /* synthetic */ PriceDetailsLineItem copy$default(PriceDetailsLineItem priceDetailsLineItem, String str, String str2, String str3, String str4, Icon icon, Icon icon2, Icon icon3, InformationPopover informationPopover, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = priceDetailsLineItem.title;
        }
        if ((i14 & 2) != 0) {
            str2 = priceDetailsLineItem.titleSubText;
        }
        if ((i14 & 4) != 0) {
            str3 = priceDetailsLineItem.value;
        }
        if ((i14 & 8) != 0) {
            str4 = priceDetailsLineItem.valueSubText;
        }
        if ((i14 & 16) != 0) {
            icon = priceDetailsLineItem.icon;
        }
        if ((i14 & 32) != 0) {
            icon2 = priceDetailsLineItem.mark;
        }
        if ((i14 & 64) != 0) {
            icon3 = priceDetailsLineItem.disclaimerIcon;
        }
        if ((i14 & 128) != 0) {
            informationPopover = priceDetailsLineItem.informationPopover;
        }
        Icon icon4 = icon3;
        InformationPopover informationPopover2 = informationPopover;
        Icon icon5 = icon;
        Icon icon6 = icon2;
        return priceDetailsLineItem.copy(str, str2, str3, str4, icon5, icon6, icon4, informationPopover2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitleSubText() {
        return this.titleSubText;
    }

    /* renamed from: component3, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* renamed from: component4, reason: from getter */
    public final String getValueSubText() {
        return this.valueSubText;
    }

    /* renamed from: component5, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    /* renamed from: component6, reason: from getter */
    public final Icon getMark() {
        return this.mark;
    }

    /* renamed from: component7, reason: from getter */
    public final Icon getDisclaimerIcon() {
        return this.disclaimerIcon;
    }

    /* renamed from: component8, reason: from getter */
    public final InformationPopover getInformationPopover() {
        return this.informationPopover;
    }

    @NotNull
    public final PriceDetailsLineItem copy(String title, String titleSubText, String value, String valueSubText, Icon icon, Icon mark, Icon disclaimerIcon, InformationPopover informationPopover) {
        return new PriceDetailsLineItem(title, titleSubText, value, valueSubText, icon, mark, disclaimerIcon, informationPopover);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceDetailsLineItem)) {
            return false;
        }
        PriceDetailsLineItem priceDetailsLineItem = (PriceDetailsLineItem) other;
        return Intrinsics.m123810e(this.title, priceDetailsLineItem.title) && Intrinsics.m123810e(this.titleSubText, priceDetailsLineItem.titleSubText) && Intrinsics.m123810e(this.value, priceDetailsLineItem.value) && Intrinsics.m123810e(this.valueSubText, priceDetailsLineItem.valueSubText) && Intrinsics.m123810e(this.icon, priceDetailsLineItem.icon) && Intrinsics.m123810e(this.mark, priceDetailsLineItem.mark) && Intrinsics.m123810e(this.disclaimerIcon, priceDetailsLineItem.disclaimerIcon) && Intrinsics.m123810e(this.informationPopover, priceDetailsLineItem.informationPopover);
    }

    public final Icon getDisclaimerIcon() {
        return this.disclaimerIcon;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final InformationPopover getInformationPopover() {
        return this.informationPopover;
    }

    public final Icon getMark() {
        return this.mark;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTitleSubText() {
        return this.titleSubText;
    }

    public final String getValue() {
        return this.value;
    }

    public final String getValueSubText() {
        return this.valueSubText;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.titleSubText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.value;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.valueSubText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Icon icon = this.icon;
        int iHashCode5 = (iHashCode4 + (icon == null ? 0 : icon.hashCode())) * 31;
        Icon icon2 = this.mark;
        int iHashCode6 = (iHashCode5 + (icon2 == null ? 0 : icon2.hashCode())) * 31;
        Icon icon3 = this.disclaimerIcon;
        int iHashCode7 = (iHashCode6 + (icon3 == null ? 0 : icon3.hashCode())) * 31;
        InformationPopover informationPopover = this.informationPopover;
        return iHashCode7 + (informationPopover != null ? informationPopover.hashCode() : 0);
    }

    public final void setDisclaimerIcon(Icon icon) {
        this.disclaimerIcon = icon;
    }

    public final void setIcon(Icon icon) {
        this.icon = icon;
    }

    public final void setInformationPopover(InformationPopover informationPopover) {
        this.informationPopover = informationPopover;
    }

    public final void setMark(Icon icon) {
        this.mark = icon;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTitleSubText(String str) {
        this.titleSubText = str;
    }

    public final void setValue(String str) {
        this.value = str;
    }

    public final void setValueSubText(String str) {
        this.valueSubText = str;
    }

    @NotNull
    public String toString() {
        return "PriceDetailsLineItem(title=" + this.title + ", titleSubText=" + this.titleSubText + ", value=" + this.value + ", valueSubText=" + this.valueSubText + ", icon=" + this.icon + ", mark=" + this.mark + ", disclaimerIcon=" + this.disclaimerIcon + ", informationPopover=" + this.informationPopover + ")";
    }

    public PriceDetailsLineItem(String str, String str2, String str3, String str4, Icon icon, Icon icon2, Icon icon3, InformationPopover informationPopover) {
        this.title = str;
        this.titleSubText = str2;
        this.value = str3;
        this.valueSubText = str4;
        this.icon = icon;
        this.mark = icon2;
        this.disclaimerIcon = icon3;
        this.informationPopover = informationPopover;
    }

    public /* synthetic */ PriceDetailsLineItem(String str, String str2, String str3, String str4, Icon icon, Icon icon2, Icon icon3, InformationPopover informationPopover, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : str4, (i14 & 16) != 0 ? null : icon, (i14 & 32) != 0 ? null : icon2, (i14 & 64) != 0 ? null : icon3, (i14 & 128) != 0 ? null : informationPopover);
    }
}
