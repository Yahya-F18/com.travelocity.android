package com.expedia.cars.data.details;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0012JD\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012¨\u0006 "}, m122960d2 = {"Lcom/expedia/cars/data/details/Icon;", "", "description", "", "id", "token", "size", "withBackground", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Boolean;)V", "getDescription", "()Ljava/lang/String;", "getId", "getToken", "getSize", "()Ljava/lang/Object;", "getWithBackground", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Boolean;)Lcom/expedia/cars/data/details/Icon;", "equals", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class Icon {
    public static final int $stable = 8;

    @NotNull
    private final String description;

    @NotNull
    private final String id;
    private final Object size;

    @NotNull
    private final String token;
    private final Boolean withBackground;

    public Icon(@NotNull String description, @NotNull String id4, @NotNull String token, Object obj, Boolean bool) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(token, "token");
        this.description = description;
        this.id = id4;
        this.token = token;
        this.size = obj;
        this.withBackground = bool;
    }

    public static /* synthetic */ Icon copy$default(Icon icon, String str, String str2, String str3, Object obj, Boolean bool, int i14, Object obj2) {
        if ((i14 & 1) != 0) {
            str = icon.description;
        }
        if ((i14 & 2) != 0) {
            str2 = icon.id;
        }
        if ((i14 & 4) != 0) {
            str3 = icon.token;
        }
        if ((i14 & 8) != 0) {
            obj = icon.size;
        }
        if ((i14 & 16) != 0) {
            bool = icon.withBackground;
        }
        Boolean bool2 = bool;
        String str4 = str3;
        return icon.copy(str, str2, str4, obj, bool2);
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

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    /* renamed from: component4, reason: from getter */
    public final Object getSize() {
        return this.size;
    }

    /* renamed from: component5, reason: from getter */
    public final Boolean getWithBackground() {
        return this.withBackground;
    }

    @NotNull
    public final Icon copy(@NotNull String description, @NotNull String id4, @NotNull String token, Object size, Boolean withBackground) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(token, "token");
        return new Icon(description, id4, token, size, withBackground);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Icon)) {
            return false;
        }
        Icon icon = (Icon) other;
        return Intrinsics.m123810e(this.description, icon.description) && Intrinsics.m123810e(this.id, icon.id) && Intrinsics.m123810e(this.token, icon.token) && Intrinsics.m123810e(this.size, icon.size) && Intrinsics.m123810e(this.withBackground, icon.withBackground);
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final Object getSize() {
        return this.size;
    }

    @NotNull
    public final String getToken() {
        return this.token;
    }

    public final Boolean getWithBackground() {
        return this.withBackground;
    }

    public int hashCode() {
        int iHashCode = ((((this.description.hashCode() * 31) + this.id.hashCode()) * 31) + this.token.hashCode()) * 31;
        Object obj = this.size;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        Boolean bool = this.withBackground;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Icon(description=" + this.description + ", id=" + this.id + ", token=" + this.token + ", size=" + this.size + ", withBackground=" + this.withBackground + ")";
    }
}
