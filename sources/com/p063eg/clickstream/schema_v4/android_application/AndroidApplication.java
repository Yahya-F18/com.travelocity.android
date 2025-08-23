package com.p063eg.clickstream.schema_v4.android_application;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidApplication.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u0000 !2\u00020\u0001:\u0002 !B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J'\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\""}, m122960d2 = {"Lcom/eg/clickstream/schema_v4/android_application/AndroidApplication;", "", "identifiers", "Lcom/eg/clickstream/schema_v4/android_application/Identifiers;", "pointOfSale", "Lcom/eg/clickstream/schema_v4/android_application/PointOfSale;", "experience", "Lcom/eg/clickstream/schema_v4/android_application/Experience;", "(Lcom/eg/clickstream/schema_v4/android_application/Identifiers;Lcom/eg/clickstream/schema_v4/android_application/PointOfSale;Lcom/eg/clickstream/schema_v4/android_application/Experience;)V", "getExperience", "()Lcom/eg/clickstream/schema_v4/android_application/Experience;", "setExperience", "(Lcom/eg/clickstream/schema_v4/android_application/Experience;)V", "getIdentifiers", "()Lcom/eg/clickstream/schema_v4/android_application/Identifiers;", "setIdentifiers", "(Lcom/eg/clickstream/schema_v4/android_application/Identifiers;)V", "getPointOfSale", "()Lcom/eg/clickstream/schema_v4/android_application/PointOfSale;", "setPointOfSale", "(Lcom/eg/clickstream/schema_v4/android_application/PointOfSale;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Builder", "Companion", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final /* data */ class AndroidApplication {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @InterfaceC55851c("experience")
    @NotNull
    private Experience experience;

    @InterfaceC55851c("identifiers")
    @NotNull
    private Identifiers identifiers;

    @InterfaceC55851c("point_of_sale")
    @NotNull
    private PointOfSale pointOfSale;

    /* compiled from: AndroidApplication.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"Lcom/eg/clickstream/schema_v4/android_application/AndroidApplication$Builder;", "", "identifiers", "Lcom/eg/clickstream/schema_v4/android_application/Identifiers;", "pointOfSale", "Lcom/eg/clickstream/schema_v4/android_application/PointOfSale;", "experience", "Lcom/eg/clickstream/schema_v4/android_application/Experience;", "(Lcom/eg/clickstream/schema_v4/android_application/Identifiers;Lcom/eg/clickstream/schema_v4/android_application/PointOfSale;Lcom/eg/clickstream/schema_v4/android_application/Experience;)V", "build", "Lcom/eg/clickstream/schema_v4/android_application/AndroidApplication;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class Builder {

        @NotNull
        private Experience experience;

        @NotNull
        private Identifiers identifiers;

        @NotNull
        private PointOfSale pointOfSale;

        public Builder(@NotNull Identifiers identifiers, @NotNull PointOfSale pointOfSale, @NotNull Experience experience) {
            Intrinsics.checkNotNullParameter(identifiers, "identifiers");
            Intrinsics.checkNotNullParameter(pointOfSale, "pointOfSale");
            Intrinsics.checkNotNullParameter(experience, "experience");
            this.identifiers = identifiers;
            this.pointOfSale = pointOfSale;
            this.experience = experience;
        }

        @NotNull
        public final AndroidApplication build() {
            return new AndroidApplication(this.identifiers, this.pointOfSale, this.experience);
        }

        @NotNull
        public final Builder experience(@NotNull Experience experience) {
            Intrinsics.checkNotNullParameter(experience, "experience");
            this.experience = experience;
            return this;
        }

        @NotNull
        public final Builder identifiers(@NotNull Identifiers identifiers) {
            Intrinsics.checkNotNullParameter(identifiers, "identifiers");
            this.identifiers = identifiers;
            return this;
        }

        @NotNull
        public final Builder pointOfSale(@NotNull PointOfSale pointOfSale) {
            Intrinsics.checkNotNullParameter(pointOfSale, "pointOfSale");
            this.pointOfSale = pointOfSale;
            return this;
        }
    }

    /* compiled from: AndroidApplication.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007¨\u0006\u000b"}, m122960d2 = {"Lcom/eg/clickstream/schema_v4/android_application/AndroidApplication$Companion;", "", "()V", "builder", "Lcom/eg/clickstream/schema_v4/android_application/AndroidApplication$Builder;", "identifiers", "Lcom/eg/clickstream/schema_v4/android_application/Identifiers;", "pointOfSale", "Lcom/eg/clickstream/schema_v4/android_application/PointOfSale;", "experience", "Lcom/eg/clickstream/schema_v4/android_application/Experience;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Builder builder(@NotNull Identifiers identifiers, @NotNull PointOfSale pointOfSale, @NotNull Experience experience) {
            Intrinsics.checkNotNullParameter(identifiers, "identifiers");
            Intrinsics.checkNotNullParameter(pointOfSale, "pointOfSale");
            Intrinsics.checkNotNullParameter(experience, "experience");
            return new Builder(identifiers, pointOfSale, experience);
        }

        private Companion() {
        }
    }

    public AndroidApplication(@NotNull Identifiers identifiers, @NotNull PointOfSale pointOfSale, @NotNull Experience experience) {
        Intrinsics.checkNotNullParameter(identifiers, "identifiers");
        Intrinsics.checkNotNullParameter(pointOfSale, "pointOfSale");
        Intrinsics.checkNotNullParameter(experience, "experience");
        this.identifiers = identifiers;
        this.pointOfSale = pointOfSale;
        this.experience = experience;
    }

    @JvmStatic
    @NotNull
    public static final Builder builder(@NotNull Identifiers identifiers, @NotNull PointOfSale pointOfSale, @NotNull Experience experience) {
        return INSTANCE.builder(identifiers, pointOfSale, experience);
    }

    public static /* synthetic */ AndroidApplication copy$default(AndroidApplication androidApplication, Identifiers identifiers, PointOfSale pointOfSale, Experience experience, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            identifiers = androidApplication.identifiers;
        }
        if ((i14 & 2) != 0) {
            pointOfSale = androidApplication.pointOfSale;
        }
        if ((i14 & 4) != 0) {
            experience = androidApplication.experience;
        }
        return androidApplication.copy(identifiers, pointOfSale, experience);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Identifiers getIdentifiers() {
        return this.identifiers;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final PointOfSale getPointOfSale() {
        return this.pointOfSale;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final Experience getExperience() {
        return this.experience;
    }

    @NotNull
    public final AndroidApplication copy(@NotNull Identifiers identifiers, @NotNull PointOfSale pointOfSale, @NotNull Experience experience) {
        Intrinsics.checkNotNullParameter(identifiers, "identifiers");
        Intrinsics.checkNotNullParameter(pointOfSale, "pointOfSale");
        Intrinsics.checkNotNullParameter(experience, "experience");
        return new AndroidApplication(identifiers, pointOfSale, experience);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidApplication)) {
            return false;
        }
        AndroidApplication androidApplication = (AndroidApplication) other;
        return Intrinsics.m123810e(this.identifiers, androidApplication.identifiers) && Intrinsics.m123810e(this.pointOfSale, androidApplication.pointOfSale) && Intrinsics.m123810e(this.experience, androidApplication.experience);
    }

    @NotNull
    public final Experience getExperience() {
        return this.experience;
    }

    @NotNull
    public final Identifiers getIdentifiers() {
        return this.identifiers;
    }

    @NotNull
    public final PointOfSale getPointOfSale() {
        return this.pointOfSale;
    }

    public int hashCode() {
        return (((this.identifiers.hashCode() * 31) + this.pointOfSale.hashCode()) * 31) + this.experience.hashCode();
    }

    public final void setExperience(@NotNull Experience experience) {
        Intrinsics.checkNotNullParameter(experience, "<set-?>");
        this.experience = experience;
    }

    public final void setIdentifiers(@NotNull Identifiers identifiers) {
        Intrinsics.checkNotNullParameter(identifiers, "<set-?>");
        this.identifiers = identifiers;
    }

    public final void setPointOfSale(@NotNull PointOfSale pointOfSale) {
        Intrinsics.checkNotNullParameter(pointOfSale, "<set-?>");
        this.pointOfSale = pointOfSale;
    }

    @NotNull
    public String toString() {
        return "AndroidApplication(identifiers=" + this.identifiers + ", pointOfSale=" + this.pointOfSale + ", experience=" + this.experience + ")";
    }
}
