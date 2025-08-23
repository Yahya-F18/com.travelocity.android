package com.expedia.bookings.data.hotels;

import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceDetails.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003JE\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/LineItem;", "", "title", "", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/bookings/data/hotels/Icon;", "mark", "disclaimerText", "disclaimerIcon", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/hotels/Icon;Lcom/expedia/bookings/data/hotels/Icon;Ljava/lang/String;Lcom/expedia/bookings/data/hotels/Icon;)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getIcon", "()Lcom/expedia/bookings/data/hotels/Icon;", "setIcon", "(Lcom/expedia/bookings/data/hotels/Icon;)V", "getMark", "setMark", "getDisclaimerText", "setDisclaimerText", "getDisclaimerIcon", "setDisclaimerIcon", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class LineItem {
    private Icon disclaimerIcon;
    private String disclaimerText;
    private Icon icon;
    private Icon mark;
    private String title;

    public LineItem() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ LineItem copy$default(LineItem lineItem, String str, Icon icon, Icon icon2, String str2, Icon icon3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = lineItem.title;
        }
        if ((i14 & 2) != 0) {
            icon = lineItem.icon;
        }
        if ((i14 & 4) != 0) {
            icon2 = lineItem.mark;
        }
        if ((i14 & 8) != 0) {
            str2 = lineItem.disclaimerText;
        }
        if ((i14 & 16) != 0) {
            icon3 = lineItem.disclaimerIcon;
        }
        Icon icon4 = icon3;
        Icon icon5 = icon2;
        return lineItem.copy(str, icon, icon5, str2, icon4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    /* renamed from: component3, reason: from getter */
    public final Icon getMark() {
        return this.mark;
    }

    /* renamed from: component4, reason: from getter */
    public final String getDisclaimerText() {
        return this.disclaimerText;
    }

    /* renamed from: component5, reason: from getter */
    public final Icon getDisclaimerIcon() {
        return this.disclaimerIcon;
    }

    @NotNull
    public final LineItem copy(String title, Icon icon, Icon mark, String disclaimerText, Icon disclaimerIcon) {
        return new LineItem(title, icon, mark, disclaimerText, disclaimerIcon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LineItem)) {
            return false;
        }
        LineItem lineItem = (LineItem) other;
        return Intrinsics.m123810e(this.title, lineItem.title) && Intrinsics.m123810e(this.icon, lineItem.icon) && Intrinsics.m123810e(this.mark, lineItem.mark) && Intrinsics.m123810e(this.disclaimerText, lineItem.disclaimerText) && Intrinsics.m123810e(this.disclaimerIcon, lineItem.disclaimerIcon);
    }

    public final Icon getDisclaimerIcon() {
        return this.disclaimerIcon;
    }

    public final String getDisclaimerText() {
        return this.disclaimerText;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final Icon getMark() {
        return this.mark;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Icon icon = this.icon;
        int iHashCode2 = (iHashCode + (icon == null ? 0 : icon.hashCode())) * 31;
        Icon icon2 = this.mark;
        int iHashCode3 = (iHashCode2 + (icon2 == null ? 0 : icon2.hashCode())) * 31;
        String str2 = this.disclaimerText;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Icon icon3 = this.disclaimerIcon;
        return iHashCode4 + (icon3 != null ? icon3.hashCode() : 0);
    }

    public final void setDisclaimerIcon(Icon icon) {
        this.disclaimerIcon = icon;
    }

    public final void setDisclaimerText(String str) {
        this.disclaimerText = str;
    }

    public final void setIcon(Icon icon) {
        this.icon = icon;
    }

    public final void setMark(Icon icon) {
        this.mark = icon;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    @NotNull
    public String toString() {
        return "LineItem(title=" + this.title + ", icon=" + this.icon + ", mark=" + this.mark + ", disclaimerText=" + this.disclaimerText + ", disclaimerIcon=" + this.disclaimerIcon + ")";
    }

    public LineItem(String str, Icon icon, Icon icon2, String str2, Icon icon3) {
        this.title = str;
        this.icon = icon;
        this.mark = icon2;
        this.disclaimerText = str2;
        this.disclaimerIcon = icon3;
    }

    public /* synthetic */ LineItem(String str, Icon icon, Icon icon2, String str2, Icon icon3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : icon, (i14 & 4) != 0 ? null : icon2, (i14 & 8) != 0 ? null : str2, (i14 & 16) != 0 ? null : icon3);
    }
}
