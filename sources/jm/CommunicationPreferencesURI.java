package jm;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.GeoURI;
import ke.HttpURI;
import ke.MailToURI;
import ke.SelfReferencedURI;
import ke.TelURI;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommunicationPreferencesURI.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u0012R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b\u001e\u0010,R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b\u001b\u0010/¨\u00060"}, m122960d2 = {"Ljm/c0;", "Lma/m0;", "", "__typename", "value", "Lke/x1;", "httpURI", "Lke/v1;", "geoURI", "Lke/l2;", "mailToURI", "Lke/w2;", "telURI", "Lke/s2;", "selfReferencedURI", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lke/x1;Lke/v1;Lke/l2;Lke/w2;Lke/s2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "g", "e", PhoneLaunchActivity.TAG, "Lke/x1;", "b", "()Lke/x1;", "Lke/v1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lke/v1;", "h", "Lke/l2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lke/l2;", "i", "Lke/w2;", "()Lke/w2;", "j", "Lke/s2;", "()Lke/s2;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jm.c0, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class CommunicationPreferencesURI implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String value;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final HttpURI httpURI;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final GeoURI geoURI;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final MailToURI mailToURI;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final TelURI telURI;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final SelfReferencedURI selfReferencedURI;

    public CommunicationPreferencesURI(@NotNull String __typename, @NotNull String value, HttpURI httpURI, GeoURI geoURI, MailToURI mailToURI, TelURI telURI, SelfReferencedURI selfReferencedURI) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(value, "value");
        this.__typename = __typename;
        this.value = value;
        this.httpURI = httpURI;
        this.geoURI = geoURI;
        this.mailToURI = mailToURI;
        this.telURI = telURI;
        this.selfReferencedURI = selfReferencedURI;
    }

    /* renamed from: a, reason: from getter */
    public final GeoURI getGeoURI() {
        return this.geoURI;
    }

    /* renamed from: b, reason: from getter */
    public final HttpURI getHttpURI() {
        return this.httpURI;
    }

    /* renamed from: c, reason: from getter */
    public final MailToURI getMailToURI() {
        return this.mailToURI;
    }

    /* renamed from: d, reason: from getter */
    public final SelfReferencedURI getSelfReferencedURI() {
        return this.selfReferencedURI;
    }

    /* renamed from: e, reason: from getter */
    public final TelURI getTelURI() {
        return this.telURI;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommunicationPreferencesURI)) {
            return false;
        }
        CommunicationPreferencesURI communicationPreferencesURI = (CommunicationPreferencesURI) other;
        return Intrinsics.m123810e(this.__typename, communicationPreferencesURI.__typename) && Intrinsics.m123810e(this.value, communicationPreferencesURI.value) && Intrinsics.m123810e(this.httpURI, communicationPreferencesURI.httpURI) && Intrinsics.m123810e(this.geoURI, communicationPreferencesURI.geoURI) && Intrinsics.m123810e(this.mailToURI, communicationPreferencesURI.mailToURI) && Intrinsics.m123810e(this.telURI, communicationPreferencesURI.telURI) && Intrinsics.m123810e(this.selfReferencedURI, communicationPreferencesURI.selfReferencedURI);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = ((this.__typename.hashCode() * 31) + this.value.hashCode()) * 31;
        HttpURI httpURI = this.httpURI;
        int iHashCode2 = (iHashCode + (httpURI == null ? 0 : httpURI.hashCode())) * 31;
        GeoURI geoURI = this.geoURI;
        int iHashCode3 = (iHashCode2 + (geoURI == null ? 0 : geoURI.hashCode())) * 31;
        MailToURI mailToURI = this.mailToURI;
        int iHashCode4 = (iHashCode3 + (mailToURI == null ? 0 : mailToURI.hashCode())) * 31;
        TelURI telURI = this.telURI;
        int iHashCode5 = (iHashCode4 + (telURI == null ? 0 : telURI.hashCode())) * 31;
        SelfReferencedURI selfReferencedURI = this.selfReferencedURI;
        return iHashCode5 + (selfReferencedURI != null ? selfReferencedURI.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CommunicationPreferencesURI(__typename=" + this.__typename + ", value=" + this.value + ", httpURI=" + this.httpURI + ", geoURI=" + this.geoURI + ", mailToURI=" + this.mailToURI + ", telURI=" + this.telURI + ", selfReferencedURI=" + this.selfReferencedURI + ")";
    }
}
