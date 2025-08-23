package com.expedia.bookings.data.hotels;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyInfoSectionAction.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/PropertyInfoSectionAction;", "Ljava/io/Serializable;", "title", "", "toolbarTitle", "contents", "", "Lcom/expedia/bookings/data/hotels/PropertyInfoSectionActionContent;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getToolbarTitle", "getContents", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PropertyInfoSectionAction implements Serializable {
    private final List<PropertyInfoSectionActionContent> contents;
    private final String title;
    private final String toolbarTitle;

    public PropertyInfoSectionAction(String str, String str2, List<PropertyInfoSectionActionContent> list) {
        this.title = str;
        this.toolbarTitle = str2;
        this.contents = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PropertyInfoSectionAction copy$default(PropertyInfoSectionAction propertyInfoSectionAction, String str, String str2, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = propertyInfoSectionAction.title;
        }
        if ((i14 & 2) != 0) {
            str2 = propertyInfoSectionAction.toolbarTitle;
        }
        if ((i14 & 4) != 0) {
            list = propertyInfoSectionAction.contents;
        }
        return propertyInfoSectionAction.copy(str, str2, list);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final String getToolbarTitle() {
        return this.toolbarTitle;
    }

    public final List<PropertyInfoSectionActionContent> component3() {
        return this.contents;
    }

    @NotNull
    public final PropertyInfoSectionAction copy(String title, String toolbarTitle, List<PropertyInfoSectionActionContent> contents) {
        return new PropertyInfoSectionAction(title, toolbarTitle, contents);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyInfoSectionAction)) {
            return false;
        }
        PropertyInfoSectionAction propertyInfoSectionAction = (PropertyInfoSectionAction) other;
        return Intrinsics.m123810e(this.title, propertyInfoSectionAction.title) && Intrinsics.m123810e(this.toolbarTitle, propertyInfoSectionAction.toolbarTitle) && Intrinsics.m123810e(this.contents, propertyInfoSectionAction.contents);
    }

    public final List<PropertyInfoSectionActionContent> getContents() {
        return this.contents;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getToolbarTitle() {
        return this.toolbarTitle;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.toolbarTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<PropertyInfoSectionActionContent> list = this.contents;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PropertyInfoSectionAction(title=" + this.title + ", toolbarTitle=" + this.toolbarTitle + ", contents=" + this.contents + ")";
    }

    public /* synthetic */ PropertyInfoSectionAction(String str, String str2, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, list);
    }
}
