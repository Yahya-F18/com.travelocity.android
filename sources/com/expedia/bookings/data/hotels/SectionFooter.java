package com.expedia.bookings.data.hotels;

import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceDetailSection.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/SectionFooter;", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "mark", "Lcom/expedia/bookings/data/hotels/Icon;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/hotels/Icon;)V", "getText", "()Ljava/lang/String;", "getMark", "()Lcom/expedia/bookings/data/hotels/Icon;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SectionFooter {
    private final Icon mark;
    private final String text;

    public SectionFooter(String str, Icon icon) {
        this.text = str;
        this.mark = icon;
    }

    public static /* synthetic */ SectionFooter copy$default(SectionFooter sectionFooter, String str, Icon icon, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sectionFooter.text;
        }
        if ((i14 & 2) != 0) {
            icon = sectionFooter.mark;
        }
        return sectionFooter.copy(str, icon);
    }

    /* renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component2, reason: from getter */
    public final Icon getMark() {
        return this.mark;
    }

    @NotNull
    public final SectionFooter copy(String text, Icon mark) {
        return new SectionFooter(text, mark);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SectionFooter)) {
            return false;
        }
        SectionFooter sectionFooter = (SectionFooter) other;
        return Intrinsics.m123810e(this.text, sectionFooter.text) && Intrinsics.m123810e(this.mark, sectionFooter.mark);
    }

    public final Icon getMark() {
        return this.mark;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Icon icon = this.mark;
        return iHashCode + (icon != null ? icon.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SectionFooter(text=" + this.text + ", mark=" + this.mark + ")";
    }
}
