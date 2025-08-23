package com.p063eg.clickstream.partner_central_clickstream.schema_v1.android_application;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: Privacy.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001b\u001cB)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ2\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\b\"\u0004\b\u000f\u0010\n¨\u0006\u001d"}, m122960d2 = {"Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Privacy;", "", "consentStatusBool", "", "canTrackBool", "canSellBool", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getCanSellBool", "()Ljava/lang/Boolean;", "setCanSellBool", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getCanTrackBool", "setCanTrackBool", "getConsentStatusBool", "setConsentStatusBool", "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Privacy;", "equals", "other", "hashCode", "", "toString", "", "Builder", "Companion", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final /* data */ class Privacy {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @InterfaceC55851c("can_sell_bool")
    private Boolean canSellBool;

    @InterfaceC55851c("can_track_bool")
    private Boolean canTrackBool;

    @InterfaceC55851c("consent_status_bool")
    private Boolean consentStatusBool;

    /* compiled from: Privacy.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0000¢\u0006\u0002\u0010\u0002J\u0006\u0010\b\u001a\u00020\tJ\u0015\u0010\u0003\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\nJ\u0015\u0010\u0006\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\nJ\u0015\u0010\u0007\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\nR\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0005R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0005R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0005¨\u0006\u000b"}, m122960d2 = {"Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Privacy$Builder;", "", "()V", "canSellBool", "", "Ljava/lang/Boolean;", "canTrackBool", "consentStatusBool", "build", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Privacy;", "(Ljava/lang/Boolean;)Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Privacy$Builder;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class Builder {
        private Boolean canSellBool;
        private Boolean canTrackBool;
        private Boolean consentStatusBool;

        @NotNull
        public final Privacy build() {
            return new Privacy(this.consentStatusBool, this.canTrackBool, this.canSellBool);
        }

        @NotNull
        public final Builder canSellBool(Boolean canSellBool) {
            this.canSellBool = canSellBool;
            return this;
        }

        @NotNull
        public final Builder canTrackBool(Boolean canTrackBool) {
            this.canTrackBool = canTrackBool;
            return this;
        }

        @NotNull
        public final Builder consentStatusBool(Boolean consentStatusBool) {
            this.consentStatusBool = consentStatusBool;
            return this;
        }
    }

    /* compiled from: Privacy.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, m122960d2 = {"Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Privacy$Companion;", "", "()V", "builder", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Privacy$Builder;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Builder builder() {
            return new Builder();
        }

        private Companion() {
        }
    }

    public Privacy() {
        this(null, null, null, 7, null);
    }

    @JvmStatic
    @NotNull
    public static final Builder builder() {
        return INSTANCE.builder();
    }

    public static /* synthetic */ Privacy copy$default(Privacy privacy, Boolean bool, Boolean bool2, Boolean bool3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            bool = privacy.consentStatusBool;
        }
        if ((i14 & 2) != 0) {
            bool2 = privacy.canTrackBool;
        }
        if ((i14 & 4) != 0) {
            bool3 = privacy.canSellBool;
        }
        return privacy.copy(bool, bool2, bool3);
    }

    /* renamed from: component1, reason: from getter */
    public final Boolean getConsentStatusBool() {
        return this.consentStatusBool;
    }

    /* renamed from: component2, reason: from getter */
    public final Boolean getCanTrackBool() {
        return this.canTrackBool;
    }

    /* renamed from: component3, reason: from getter */
    public final Boolean getCanSellBool() {
        return this.canSellBool;
    }

    @NotNull
    public final Privacy copy(Boolean consentStatusBool, Boolean canTrackBool, Boolean canSellBool) {
        return new Privacy(consentStatusBool, canTrackBool, canSellBool);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Privacy)) {
            return false;
        }
        Privacy privacy = (Privacy) other;
        return Intrinsics.m123810e(this.consentStatusBool, privacy.consentStatusBool) && Intrinsics.m123810e(this.canTrackBool, privacy.canTrackBool) && Intrinsics.m123810e(this.canSellBool, privacy.canSellBool);
    }

    public final Boolean getCanSellBool() {
        return this.canSellBool;
    }

    public final Boolean getCanTrackBool() {
        return this.canTrackBool;
    }

    public final Boolean getConsentStatusBool() {
        return this.consentStatusBool;
    }

    public int hashCode() {
        Boolean bool = this.consentStatusBool;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.canTrackBool;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.canSellBool;
        return iHashCode2 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final void setCanSellBool(Boolean bool) {
        this.canSellBool = bool;
    }

    public final void setCanTrackBool(Boolean bool) {
        this.canTrackBool = bool;
    }

    public final void setConsentStatusBool(Boolean bool) {
        this.consentStatusBool = bool;
    }

    @NotNull
    public String toString() {
        return "Privacy(consentStatusBool=" + this.consentStatusBool + ", canTrackBool=" + this.canTrackBool + ", canSellBool=" + this.canSellBool + ")";
    }

    public Privacy(Boolean bool, Boolean bool2, Boolean bool3) {
        this.consentStatusBool = bool;
        this.canTrackBool = bool2;
        this.canSellBool = bool3;
    }

    public /* synthetic */ Privacy(Boolean bool, Boolean bool2, Boolean bool3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : bool, (i14 & 2) != 0 ? null : bool2, (i14 & 4) != 0 ? null : bool3);
    }
}
