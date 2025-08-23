package com.p063eg.clickstream.partner_central_clickstream.schema_v1.android_application;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidApplication.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u0000 62\u00020\u0001:\u000256B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0007HÆ\u0003J\t\u0010*\u001a\u00020\tHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\rHÆ\u0003JI\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u000204HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR \u0010\f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R \u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u00067"}, m122960d2 = {"Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/AndroidApplication;", "", "event", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Event;", "identifiers", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Identifiers;", "pointOfSale", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/PointOfSale;", "experience", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Experience;", "privacy", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Privacy;", "partnerCommon", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/PartnerCommon;", "(Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Event;Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Identifiers;Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/PointOfSale;Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Experience;Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Privacy;Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/PartnerCommon;)V", "getEvent", "()Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Event;", "setEvent", "(Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Event;)V", "getExperience", "()Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Experience;", "setExperience", "(Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Experience;)V", "getIdentifiers", "()Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Identifiers;", "setIdentifiers", "(Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Identifiers;)V", "getPartnerCommon", "()Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/PartnerCommon;", "setPartnerCommon", "(Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/PartnerCommon;)V", "getPointOfSale", "()Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/PointOfSale;", "setPointOfSale", "(Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/PointOfSale;)V", "getPrivacy", "()Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Privacy;", "setPrivacy", "(Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Privacy;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Builder", "Companion", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final /* data */ class AndroidApplication {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @InterfaceC55851c("event")
    @NotNull
    private Event event;

    @InterfaceC55851c("experience")
    @NotNull
    private Experience experience;

    @InterfaceC55851c("identifiers")
    @NotNull
    private Identifiers identifiers;

    @InterfaceC55851c("partner_common")
    private PartnerCommon partnerCommon;

    @InterfaceC55851c("point_of_sale")
    @NotNull
    private PointOfSale pointOfSale;

    @InterfaceC55851c("privacy")
    private Privacy privacy;

    /* compiled from: AndroidApplication.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B'\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u0010\u0010\u000b\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\r\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m122960d2 = {"Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/AndroidApplication$Builder;", "", "event", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Event;", "identifiers", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Identifiers;", "pointOfSale", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/PointOfSale;", "experience", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Experience;", "(Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Event;Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Identifiers;Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/PointOfSale;Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Experience;)V", "partnerCommon", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/PartnerCommon;", "privacy", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Privacy;", "build", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/AndroidApplication;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class Builder {

        @NotNull
        private Event event;

        @NotNull
        private Experience experience;

        @NotNull
        private Identifiers identifiers;
        private PartnerCommon partnerCommon;

        @NotNull
        private PointOfSale pointOfSale;
        private Privacy privacy;

        public Builder(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull PointOfSale pointOfSale, @NotNull Experience experience) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(identifiers, "identifiers");
            Intrinsics.checkNotNullParameter(pointOfSale, "pointOfSale");
            Intrinsics.checkNotNullParameter(experience, "experience");
            this.event = event;
            this.identifiers = identifiers;
            this.pointOfSale = pointOfSale;
            this.experience = experience;
        }

        @NotNull
        public final AndroidApplication build() {
            return new AndroidApplication(this.event, this.identifiers, this.pointOfSale, this.experience, this.privacy, this.partnerCommon);
        }

        @NotNull
        public final Builder event(@NotNull Event event) {
            Intrinsics.checkNotNullParameter(event, "event");
            this.event = event;
            return this;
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
        public final Builder partnerCommon(PartnerCommon partnerCommon) {
            this.partnerCommon = partnerCommon;
            return this;
        }

        @NotNull
        public final Builder pointOfSale(@NotNull PointOfSale pointOfSale) {
            Intrinsics.checkNotNullParameter(pointOfSale, "pointOfSale");
            this.pointOfSale = pointOfSale;
            return this;
        }

        @NotNull
        public final Builder privacy(Privacy privacy) {
            this.privacy = privacy;
            return this;
        }
    }

    /* compiled from: AndroidApplication.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007¨\u0006\r"}, m122960d2 = {"Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/AndroidApplication$Companion;", "", "()V", "builder", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/AndroidApplication$Builder;", "event", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Event;", "identifiers", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Identifiers;", "pointOfSale", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/PointOfSale;", "experience", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Experience;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Builder builder(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull PointOfSale pointOfSale, @NotNull Experience experience) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(identifiers, "identifiers");
            Intrinsics.checkNotNullParameter(pointOfSale, "pointOfSale");
            Intrinsics.checkNotNullParameter(experience, "experience");
            return new Builder(event, identifiers, pointOfSale, experience);
        }

        private Companion() {
        }
    }

    public AndroidApplication(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull PointOfSale pointOfSale, @NotNull Experience experience, Privacy privacy, PartnerCommon partnerCommon) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(identifiers, "identifiers");
        Intrinsics.checkNotNullParameter(pointOfSale, "pointOfSale");
        Intrinsics.checkNotNullParameter(experience, "experience");
        this.event = event;
        this.identifiers = identifiers;
        this.pointOfSale = pointOfSale;
        this.experience = experience;
        this.privacy = privacy;
        this.partnerCommon = partnerCommon;
    }

    @JvmStatic
    @NotNull
    public static final Builder builder(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull PointOfSale pointOfSale, @NotNull Experience experience) {
        return INSTANCE.builder(event, identifiers, pointOfSale, experience);
    }

    public static /* synthetic */ AndroidApplication copy$default(AndroidApplication androidApplication, Event event, Identifiers identifiers, PointOfSale pointOfSale, Experience experience, Privacy privacy, PartnerCommon partnerCommon, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            event = androidApplication.event;
        }
        if ((i14 & 2) != 0) {
            identifiers = androidApplication.identifiers;
        }
        if ((i14 & 4) != 0) {
            pointOfSale = androidApplication.pointOfSale;
        }
        if ((i14 & 8) != 0) {
            experience = androidApplication.experience;
        }
        if ((i14 & 16) != 0) {
            privacy = androidApplication.privacy;
        }
        if ((i14 & 32) != 0) {
            partnerCommon = androidApplication.partnerCommon;
        }
        Privacy privacy2 = privacy;
        PartnerCommon partnerCommon2 = partnerCommon;
        return androidApplication.copy(event, identifiers, pointOfSale, experience, privacy2, partnerCommon2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Event getEvent() {
        return this.event;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Identifiers getIdentifiers() {
        return this.identifiers;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final PointOfSale getPointOfSale() {
        return this.pointOfSale;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final Experience getExperience() {
        return this.experience;
    }

    /* renamed from: component5, reason: from getter */
    public final Privacy getPrivacy() {
        return this.privacy;
    }

    /* renamed from: component6, reason: from getter */
    public final PartnerCommon getPartnerCommon() {
        return this.partnerCommon;
    }

    @NotNull
    public final AndroidApplication copy(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull PointOfSale pointOfSale, @NotNull Experience experience, Privacy privacy, PartnerCommon partnerCommon) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(identifiers, "identifiers");
        Intrinsics.checkNotNullParameter(pointOfSale, "pointOfSale");
        Intrinsics.checkNotNullParameter(experience, "experience");
        return new AndroidApplication(event, identifiers, pointOfSale, experience, privacy, partnerCommon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidApplication)) {
            return false;
        }
        AndroidApplication androidApplication = (AndroidApplication) other;
        return Intrinsics.m123810e(this.event, androidApplication.event) && Intrinsics.m123810e(this.identifiers, androidApplication.identifiers) && Intrinsics.m123810e(this.pointOfSale, androidApplication.pointOfSale) && Intrinsics.m123810e(this.experience, androidApplication.experience) && Intrinsics.m123810e(this.privacy, androidApplication.privacy) && Intrinsics.m123810e(this.partnerCommon, androidApplication.partnerCommon);
    }

    @NotNull
    public final Event getEvent() {
        return this.event;
    }

    @NotNull
    public final Experience getExperience() {
        return this.experience;
    }

    @NotNull
    public final Identifiers getIdentifiers() {
        return this.identifiers;
    }

    public final PartnerCommon getPartnerCommon() {
        return this.partnerCommon;
    }

    @NotNull
    public final PointOfSale getPointOfSale() {
        return this.pointOfSale;
    }

    public final Privacy getPrivacy() {
        return this.privacy;
    }

    public int hashCode() {
        int iHashCode = ((((((this.event.hashCode() * 31) + this.identifiers.hashCode()) * 31) + this.pointOfSale.hashCode()) * 31) + this.experience.hashCode()) * 31;
        Privacy privacy = this.privacy;
        int iHashCode2 = (iHashCode + (privacy == null ? 0 : privacy.hashCode())) * 31;
        PartnerCommon partnerCommon = this.partnerCommon;
        return iHashCode2 + (partnerCommon != null ? partnerCommon.hashCode() : 0);
    }

    public final void setEvent(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, "<set-?>");
        this.event = event;
    }

    public final void setExperience(@NotNull Experience experience) {
        Intrinsics.checkNotNullParameter(experience, "<set-?>");
        this.experience = experience;
    }

    public final void setIdentifiers(@NotNull Identifiers identifiers) {
        Intrinsics.checkNotNullParameter(identifiers, "<set-?>");
        this.identifiers = identifiers;
    }

    public final void setPartnerCommon(PartnerCommon partnerCommon) {
        this.partnerCommon = partnerCommon;
    }

    public final void setPointOfSale(@NotNull PointOfSale pointOfSale) {
        Intrinsics.checkNotNullParameter(pointOfSale, "<set-?>");
        this.pointOfSale = pointOfSale;
    }

    public final void setPrivacy(Privacy privacy) {
        this.privacy = privacy;
    }

    @NotNull
    public String toString() {
        return "AndroidApplication(event=" + this.event + ", identifiers=" + this.identifiers + ", pointOfSale=" + this.pointOfSale + ", experience=" + this.experience + ", privacy=" + this.privacy + ", partnerCommon=" + this.partnerCommon + ")";
    }

    public /* synthetic */ AndroidApplication(Event event, Identifiers identifiers, PointOfSale pointOfSale, Experience experience, Privacy privacy, PartnerCommon partnerCommon, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(event, identifiers, pointOfSale, experience, (i14 & 16) != 0 ? null : privacy, (i14 & 32) != 0 ? null : partnerCommon);
    }
}
