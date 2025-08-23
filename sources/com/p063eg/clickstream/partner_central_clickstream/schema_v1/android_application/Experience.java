package com.p063eg.clickstream.partner_central_clickstream.schema_v1.android_application;

import com.expedia.bookings.utils.Constants;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: Experience.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000 !2\u00020\u0001:\u0002 !B-\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J5\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\""}, m122960d2 = {"Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Experience;", "", "pageProductLine", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/PageProductLine;", "experiencePlatform", "", "appName", Constants.APP_VERSION_COOKIE, "(Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/PageProductLine;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAppName", "()Ljava/lang/String;", "setAppName", "(Ljava/lang/String;)V", "getAppVersion", "setAppVersion", "getExperiencePlatform", "setExperiencePlatform", "getPageProductLine", "()Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/PageProductLine;", "setPageProductLine", "(Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/PageProductLine;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Builder", "Companion", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final /* data */ class Experience {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @InterfaceC55851c("app_name")
    @NotNull
    private String appName;

    @InterfaceC55851c(C20314k.a.f69545q)
    @NotNull
    private String appVersion;

    @InterfaceC55851c("experience_platform")
    private String experiencePlatform;

    @InterfaceC55851c("page_product_line")
    private PageProductLine pageProductLine;

    /* compiled from: Experience.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u000e\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003J\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u0006\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\u0007\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Experience$Builder;", "", "appName", "", Constants.APP_VERSION_COOKIE, "(Ljava/lang/String;Ljava/lang/String;)V", "experiencePlatform", "pageProductLine", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/PageProductLine;", "build", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Experience;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class Builder {

        @NotNull
        private String appName;

        @NotNull
        private String appVersion;
        private String experiencePlatform;
        private PageProductLine pageProductLine;

        public Builder(@NotNull String appName, @NotNull String appVersion) {
            Intrinsics.checkNotNullParameter(appName, "appName");
            Intrinsics.checkNotNullParameter(appVersion, "appVersion");
            this.appName = appName;
            this.appVersion = appVersion;
        }

        @NotNull
        public final Builder appName(@NotNull String appName) {
            Intrinsics.checkNotNullParameter(appName, "appName");
            this.appName = appName;
            return this;
        }

        @NotNull
        public final Builder appVersion(@NotNull String appVersion) {
            Intrinsics.checkNotNullParameter(appVersion, "appVersion");
            this.appVersion = appVersion;
            return this;
        }

        @NotNull
        public final Experience build() {
            return new Experience(this.pageProductLine, this.experiencePlatform, this.appName, this.appVersion);
        }

        @NotNull
        public final Builder experiencePlatform(String experiencePlatform) {
            this.experiencePlatform = experiencePlatform;
            return this;
        }

        @NotNull
        public final Builder pageProductLine(PageProductLine pageProductLine) {
            this.pageProductLine = pageProductLine;
            return this;
        }
    }

    /* compiled from: Experience.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¨\u0006\b"}, m122960d2 = {"Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Experience$Companion;", "", "()V", "builder", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Experience$Builder;", "appName", "", Constants.APP_VERSION_COOKIE, "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Builder builder(@NotNull String appName, @NotNull String appVersion) {
            Intrinsics.checkNotNullParameter(appName, "appName");
            Intrinsics.checkNotNullParameter(appVersion, "appVersion");
            return new Builder(appName, appVersion);
        }

        private Companion() {
        }
    }

    public Experience(PageProductLine pageProductLine, String str, @NotNull String appName, @NotNull String appVersion) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        this.pageProductLine = pageProductLine;
        this.experiencePlatform = str;
        this.appName = appName;
        this.appVersion = appVersion;
    }

    @JvmStatic
    @NotNull
    public static final Builder builder(@NotNull String str, @NotNull String str2) {
        return INSTANCE.builder(str, str2);
    }

    public static /* synthetic */ Experience copy$default(Experience experience, PageProductLine pageProductLine, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            pageProductLine = experience.pageProductLine;
        }
        if ((i14 & 2) != 0) {
            str = experience.experiencePlatform;
        }
        if ((i14 & 4) != 0) {
            str2 = experience.appName;
        }
        if ((i14 & 8) != 0) {
            str3 = experience.appVersion;
        }
        return experience.copy(pageProductLine, str, str2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final PageProductLine getPageProductLine() {
        return this.pageProductLine;
    }

    /* renamed from: component2, reason: from getter */
    public final String getExperiencePlatform() {
        return this.experiencePlatform;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getAppName() {
        return this.appName;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    @NotNull
    public final Experience copy(PageProductLine pageProductLine, String experiencePlatform, @NotNull String appName, @NotNull String appVersion) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        return new Experience(pageProductLine, experiencePlatform, appName, appVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Experience)) {
            return false;
        }
        Experience experience = (Experience) other;
        return this.pageProductLine == experience.pageProductLine && Intrinsics.m123810e(this.experiencePlatform, experience.experiencePlatform) && Intrinsics.m123810e(this.appName, experience.appName) && Intrinsics.m123810e(this.appVersion, experience.appVersion);
    }

    @NotNull
    public final String getAppName() {
        return this.appName;
    }

    @NotNull
    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getExperiencePlatform() {
        return this.experiencePlatform;
    }

    public final PageProductLine getPageProductLine() {
        return this.pageProductLine;
    }

    public int hashCode() {
        PageProductLine pageProductLine = this.pageProductLine;
        int iHashCode = (pageProductLine == null ? 0 : pageProductLine.hashCode()) * 31;
        String str = this.experiencePlatform;
        return ((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.appName.hashCode()) * 31) + this.appVersion.hashCode();
    }

    public final void setAppName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.appName = str;
    }

    public final void setAppVersion(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.appVersion = str;
    }

    public final void setExperiencePlatform(String str) {
        this.experiencePlatform = str;
    }

    public final void setPageProductLine(PageProductLine pageProductLine) {
        this.pageProductLine = pageProductLine;
    }

    @NotNull
    public String toString() {
        return "Experience(pageProductLine=" + this.pageProductLine + ", experiencePlatform=" + this.experiencePlatform + ", appName=" + this.appName + ", appVersion=" + this.appVersion + ")";
    }

    public /* synthetic */ Experience(PageProductLine pageProductLine, String str, String str2, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : pageProductLine, (i14 & 2) != 0 ? null : str, str2, str3);
    }
}
