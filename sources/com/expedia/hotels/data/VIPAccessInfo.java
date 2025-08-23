package com.expedia.hotels.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VIPAccessInfo.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/hotels/data/VIPAccessInfo;", "", "flavour", "", "title", "content", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFlavour", "()Ljava/lang/String;", "getTitle", "getContent", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class VIPAccessInfo {
    public static final int $stable = 0;

    @NotNull
    private final String content;

    @NotNull
    private final String flavour;

    @NotNull
    private final String title;

    public VIPAccessInfo(@NotNull String flavour, @NotNull String title, @NotNull String content) {
        Intrinsics.checkNotNullParameter(flavour, "flavour");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        this.flavour = flavour;
        this.title = title;
        this.content = content;
    }

    public static /* synthetic */ VIPAccessInfo copy$default(VIPAccessInfo vIPAccessInfo, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = vIPAccessInfo.flavour;
        }
        if ((i14 & 2) != 0) {
            str2 = vIPAccessInfo.title;
        }
        if ((i14 & 4) != 0) {
            str3 = vIPAccessInfo.content;
        }
        return vIPAccessInfo.copy(str, str2, str3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getFlavour() {
        return this.flavour;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @NotNull
    public final VIPAccessInfo copy(@NotNull String flavour, @NotNull String title, @NotNull String content) {
        Intrinsics.checkNotNullParameter(flavour, "flavour");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        return new VIPAccessInfo(flavour, title, content);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VIPAccessInfo)) {
            return false;
        }
        VIPAccessInfo vIPAccessInfo = (VIPAccessInfo) other;
        return Intrinsics.m123810e(this.flavour, vIPAccessInfo.flavour) && Intrinsics.m123810e(this.title, vIPAccessInfo.title) && Intrinsics.m123810e(this.content, vIPAccessInfo.content);
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    @NotNull
    public final String getFlavour() {
        return this.flavour;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((this.flavour.hashCode() * 31) + this.title.hashCode()) * 31) + this.content.hashCode();
    }

    @NotNull
    public String toString() {
        return "VIPAccessInfo(flavour=" + this.flavour + ", title=" + this.title + ", content=" + this.content + ")";
    }
}
