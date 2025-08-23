package com.p063eg.clickstream.schema_v5.map_choose_room_selected_v1_0_0;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: Experience.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00172\u00020\u0001:\u0002\u0016\u0017B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0018"}, m122960d2 = {"Lcom/eg/clickstream/schema_v5/map_choose_room_selected_v1_0_0/Experience;", "", "pageName", "", "pageNameDetailed", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPageName", "()Ljava/lang/String;", "setPageName", "(Ljava/lang/String;)V", "getPageNameDetailed", "setPageNameDetailed", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Builder", "Companion", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final /* data */ class Experience {

    @InterfaceC55851c("page_name")
    @NotNull
    private String pageName;

    @InterfaceC55851c("page_name_detailed")
    private String pageNameDetailed;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: Experience.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003J\u0010\u0010\u0006\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003J\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, m122960d2 = {"Lcom/eg/clickstream/schema_v5/map_choose_room_selected_v1_0_0/Experience$Builder;", "", "pageName", "", "<init>", "(Ljava/lang/String;)V", "pageNameDetailed", "build", "Lcom/eg/clickstream/schema_v5/map_choose_room_selected_v1_0_0/Experience;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Builder {
        public static final int $stable = 8;

        @NotNull
        private String pageName;
        private String pageNameDetailed;

        public Builder(@NotNull String pageName) {
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            this.pageName = pageName;
        }

        @NotNull
        public final Experience build() {
            return new Experience(this.pageName, this.pageNameDetailed);
        }

        @NotNull
        public final Builder pageName(@NotNull String pageName) {
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            this.pageName = pageName;
            return this;
        }

        @NotNull
        public final Builder pageNameDetailed(String pageNameDetailed) {
            this.pageNameDetailed = pageNameDetailed;
            return this;
        }
    }

    /* compiled from: Experience.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, m122960d2 = {"Lcom/eg/clickstream/schema_v5/map_choose_room_selected_v1_0_0/Experience$Companion;", "", "<init>", "()V", "builder", "Lcom/eg/clickstream/schema_v5/map_choose_room_selected_v1_0_0/Experience$Builder;", "pageName", "", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Builder builder(@NotNull String pageName) {
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            return new Builder(pageName);
        }

        private Companion() {
        }
    }

    public Experience(@NotNull String pageName, String str) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.pageName = pageName;
        this.pageNameDetailed = str;
    }

    @JvmStatic
    @NotNull
    public static final Builder builder(@NotNull String str) {
        return INSTANCE.builder(str);
    }

    public static /* synthetic */ Experience copy$default(Experience experience, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = experience.pageName;
        }
        if ((i14 & 2) != 0) {
            str2 = experience.pageNameDetailed;
        }
        return experience.copy(str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getPageName() {
        return this.pageName;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPageNameDetailed() {
        return this.pageNameDetailed;
    }

    @NotNull
    public final Experience copy(@NotNull String pageName, String pageNameDetailed) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        return new Experience(pageName, pageNameDetailed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Experience)) {
            return false;
        }
        Experience experience = (Experience) other;
        return Intrinsics.m123810e(this.pageName, experience.pageName) && Intrinsics.m123810e(this.pageNameDetailed, experience.pageNameDetailed);
    }

    @NotNull
    public final String getPageName() {
        return this.pageName;
    }

    public final String getPageNameDetailed() {
        return this.pageNameDetailed;
    }

    public int hashCode() {
        int iHashCode = this.pageName.hashCode() * 31;
        String str = this.pageNameDetailed;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final void setPageName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pageName = str;
    }

    public final void setPageNameDetailed(String str) {
        this.pageNameDetailed = str;
    }

    @NotNull
    public String toString() {
        return "Experience(pageName=" + this.pageName + ", pageNameDetailed=" + this.pageNameDetailed + ")";
    }

    public /* synthetic */ Experience(String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : str2);
    }
}
