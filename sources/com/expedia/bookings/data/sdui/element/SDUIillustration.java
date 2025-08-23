package com.expedia.bookings.data.sdui.element;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIillustration.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/element/SDUIillustration;", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "url", "", "description", "id", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getDescription", "getId", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SDUIillustration implements SDUIElement {

    @NotNull
    private final String description;

    @NotNull
    private final String id;

    @NotNull
    private final String url;

    public SDUIillustration(@NotNull String url, @NotNull String description, @NotNull String id4) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(id4, "id");
        this.url = url;
        this.description = description;
        this.id = id4;
    }

    public static /* synthetic */ SDUIillustration copy$default(SDUIillustration sDUIillustration, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUIillustration.url;
        }
        if ((i14 & 2) != 0) {
            str2 = sDUIillustration.description;
        }
        if ((i14 & 4) != 0) {
            str3 = sDUIillustration.id;
        }
        return sDUIillustration.copy(str, str2, str3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final SDUIillustration copy(@NotNull String url, @NotNull String description, @NotNull String id4) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(id4, "id");
        return new SDUIillustration(url, description, id4);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIillustration)) {
            return false;
        }
        SDUIillustration sDUIillustration = (SDUIillustration) other;
        return Intrinsics.m123810e(this.url, sDUIillustration.url) && Intrinsics.m123810e(this.description, sDUIillustration.description) && Intrinsics.m123810e(this.id, sDUIillustration.id);
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (((this.url.hashCode() * 31) + this.description.hashCode()) * 31) + this.id.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUIillustration(url=" + this.url + ", description=" + this.description + ", id=" + this.id + ")";
    }
}
