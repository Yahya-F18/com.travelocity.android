package com.expedia.bookings.apollographql.fragment;

import com.expedia.bookings.apollographql.type.IconSize;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ApiLodgingIcon.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ0\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\r¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ApiLodgingIcon;", "Lma/m0;", "", "description", "id", "Lcom/expedia/bookings/apollographql/type/IconSize;", "size", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/apollographql/type/IconSize;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/expedia/bookings/apollographql/type/IconSize;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/apollographql/type/IconSize;)Lcom/expedia/bookings/apollographql/fragment/ApiLodgingIcon;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDescription", "getId", "Lcom/expedia/bookings/apollographql/type/IconSize;", "getSize", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ApiLodgingIcon implements InterfaceC46486m0 {

    @NotNull
    private final String description;

    @NotNull
    private final String id;
    private final IconSize size;

    public ApiLodgingIcon(@NotNull String description, @NotNull String id4, IconSize iconSize) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(id4, "id");
        this.description = description;
        this.id = id4;
        this.size = iconSize;
    }

    public static /* synthetic */ ApiLodgingIcon copy$default(ApiLodgingIcon apiLodgingIcon, String str, String str2, IconSize iconSize, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = apiLodgingIcon.description;
        }
        if ((i14 & 2) != 0) {
            str2 = apiLodgingIcon.id;
        }
        if ((i14 & 4) != 0) {
            iconSize = apiLodgingIcon.size;
        }
        return apiLodgingIcon.copy(str, str2, iconSize);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component3, reason: from getter */
    public final IconSize getSize() {
        return this.size;
    }

    @NotNull
    public final ApiLodgingIcon copy(@NotNull String description, @NotNull String id4, IconSize size) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(id4, "id");
        return new ApiLodgingIcon(description, id4, size);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiLodgingIcon)) {
            return false;
        }
        ApiLodgingIcon apiLodgingIcon = (ApiLodgingIcon) other;
        return Intrinsics.m123810e(this.description, apiLodgingIcon.description) && Intrinsics.m123810e(this.id, apiLodgingIcon.id) && this.size == apiLodgingIcon.size;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final IconSize getSize() {
        return this.size;
    }

    public int hashCode() {
        int iHashCode = ((this.description.hashCode() * 31) + this.id.hashCode()) * 31;
        IconSize iconSize = this.size;
        return iHashCode + (iconSize == null ? 0 : iconSize.hashCode());
    }

    @NotNull
    public String toString() {
        return "ApiLodgingIcon(description=" + this.description + ", id=" + this.id + ", size=" + this.size + ")";
    }
}
