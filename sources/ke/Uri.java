package ke;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: Uri.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001c\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b\u0019\u0010*¨\u0006+"}, m122960d2 = {"Lke/p4;", "Lma/m0;", "", "__typename", "value", "Lke/x1;", "httpURI", "Lke/v1;", "geoURI", "Lke/l2;", "mailToURI", "Lke/w2;", "telURI", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lke/x1;Lke/v1;Lke/l2;Lke/w2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "e", "Lke/x1;", "b", "()Lke/x1;", "g", "Lke/v1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lke/v1;", "h", "Lke/l2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lke/l2;", "i", "Lke/w2;", "()Lke/w2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ke.p4, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class Uri implements InterfaceC46486m0 {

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

    public Uri(@NotNull String __typename, @NotNull String value, HttpURI httpURI, GeoURI geoURI, MailToURI mailToURI, TelURI telURI) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(value, "value");
        this.__typename = __typename;
        this.value = value;
        this.httpURI = httpURI;
        this.geoURI = geoURI;
        this.mailToURI = mailToURI;
        this.telURI = telURI;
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
    public final TelURI getTelURI() {
        return this.telURI;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Uri)) {
            return false;
        }
        Uri uri = (Uri) other;
        return Intrinsics.m123810e(this.__typename, uri.__typename) && Intrinsics.m123810e(this.value, uri.value) && Intrinsics.m123810e(this.httpURI, uri.httpURI) && Intrinsics.m123810e(this.geoURI, uri.geoURI) && Intrinsics.m123810e(this.mailToURI, uri.mailToURI) && Intrinsics.m123810e(this.telURI, uri.telURI);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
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
        return iHashCode4 + (telURI != null ? telURI.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Uri(__typename=" + this.__typename + ", value=" + this.value + ", httpURI=" + this.httpURI + ", geoURI=" + this.geoURI + ", mailToURI=" + this.mailToURI + ", telURI=" + this.telURI + ")";
    }
}
