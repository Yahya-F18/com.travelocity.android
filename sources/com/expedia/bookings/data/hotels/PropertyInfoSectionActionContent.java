package com.expedia.bookings.data.hotels;

import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyInfoSectionAction.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/PropertyInfoSectionActionContent;", "Ljava/io/Serializable;", TextNodeElement.JSON_PROPERTY_TEXT, "", "style", "link", "Lcom/expedia/bookings/data/hotels/PropertyInfoSectionActionContentLink;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/hotels/PropertyInfoSectionActionContentLink;)V", "getText", "()Ljava/lang/String;", "getStyle", "getLink", "()Lcom/expedia/bookings/data/hotels/PropertyInfoSectionActionContentLink;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PropertyInfoSectionActionContent implements Serializable {
    private final PropertyInfoSectionActionContentLink link;
    private final String style;
    private final String text;

    public PropertyInfoSectionActionContent() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ PropertyInfoSectionActionContent copy$default(PropertyInfoSectionActionContent propertyInfoSectionActionContent, String str, String str2, PropertyInfoSectionActionContentLink propertyInfoSectionActionContentLink, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = propertyInfoSectionActionContent.text;
        }
        if ((i14 & 2) != 0) {
            str2 = propertyInfoSectionActionContent.style;
        }
        if ((i14 & 4) != 0) {
            propertyInfoSectionActionContentLink = propertyInfoSectionActionContent.link;
        }
        return propertyInfoSectionActionContent.copy(str, str2, propertyInfoSectionActionContentLink);
    }

    /* renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component2, reason: from getter */
    public final String getStyle() {
        return this.style;
    }

    /* renamed from: component3, reason: from getter */
    public final PropertyInfoSectionActionContentLink getLink() {
        return this.link;
    }

    @NotNull
    public final PropertyInfoSectionActionContent copy(String text, String style, PropertyInfoSectionActionContentLink link) {
        return new PropertyInfoSectionActionContent(text, style, link);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyInfoSectionActionContent)) {
            return false;
        }
        PropertyInfoSectionActionContent propertyInfoSectionActionContent = (PropertyInfoSectionActionContent) other;
        return Intrinsics.m123810e(this.text, propertyInfoSectionActionContent.text) && Intrinsics.m123810e(this.style, propertyInfoSectionActionContent.style) && Intrinsics.m123810e(this.link, propertyInfoSectionActionContent.link);
    }

    public final PropertyInfoSectionActionContentLink getLink() {
        return this.link;
    }

    public final String getStyle() {
        return this.style;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.style;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        PropertyInfoSectionActionContentLink propertyInfoSectionActionContentLink = this.link;
        return iHashCode2 + (propertyInfoSectionActionContentLink != null ? propertyInfoSectionActionContentLink.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PropertyInfoSectionActionContent(text=" + this.text + ", style=" + this.style + ", link=" + this.link + ")";
    }

    public PropertyInfoSectionActionContent(String str, String str2, PropertyInfoSectionActionContentLink propertyInfoSectionActionContentLink) {
        this.text = str;
        this.style = str2;
        this.link = propertyInfoSectionActionContentLink;
    }

    public /* synthetic */ PropertyInfoSectionActionContent(String str, String str2, PropertyInfoSectionActionContentLink propertyInfoSectionActionContentLink, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : propertyInfoSectionActionContentLink);
    }
}
