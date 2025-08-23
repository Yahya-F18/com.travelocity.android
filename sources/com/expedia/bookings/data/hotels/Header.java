package com.expedia.bookings.data.hotels;

import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CleanlinessAndSafetyPractices.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/Header;", "Ljava/io/Serializable;", "title", "", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/bookings/data/hotels/HeaderIcon;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/hotels/HeaderIcon;)V", "getTitle", "()Ljava/lang/String;", "getIcon", "()Lcom/expedia/bookings/data/hotels/HeaderIcon;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Header implements Serializable {
    private final HeaderIcon icon;
    private final String title;

    public Header(String str, HeaderIcon headerIcon) {
        this.title = str;
        this.icon = headerIcon;
    }

    public static /* synthetic */ Header copy$default(Header header, String str, HeaderIcon headerIcon, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = header.title;
        }
        if ((i14 & 2) != 0) {
            headerIcon = header.icon;
        }
        return header.copy(str, headerIcon);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final HeaderIcon getIcon() {
        return this.icon;
    }

    @NotNull
    public final Header copy(String title, HeaderIcon icon) {
        return new Header(title, icon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Header)) {
            return false;
        }
        Header header = (Header) other;
        return Intrinsics.m123810e(this.title, header.title) && Intrinsics.m123810e(this.icon, header.icon);
    }

    public final HeaderIcon getIcon() {
        return this.icon;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        HeaderIcon headerIcon = this.icon;
        return iHashCode + (headerIcon != null ? headerIcon.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Header(title=" + this.title + ", icon=" + this.icon + ")";
    }
}
