package za2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.GeoURI;
import ke.HttpURI;
import ke.MailToURI;
import ke.TelURI;
import ke.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import za2.AbstractC86996p;

/* compiled from: URIData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lke/p4;", "Lza2/p;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lke/p4;)Lza2/p;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: za2.q */
/* loaded from: classes19.dex */
public final class C86997q {
    /* renamed from: a */
    public static final AbstractC86996p m273010a(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        String value = uri.getValue();
        HttpURI httpURI = uri.getHttpURI();
        GeoURI geoURI = uri.getGeoURI();
        MailToURI mailToURI = uri.getMailToURI();
        TelURI telURI = uri.getTelURI();
        if (httpURI != null) {
            return new AbstractC86996p.Http(value, httpURI.getRelativePath());
        }
        if (geoURI != null) {
            return new AbstractC86996p.Geo(value, new CoordsData(geoURI.getLatitude(), geoURI.getLongitude()), geoURI.getUncertainty());
        }
        if (mailToURI != null) {
            return new AbstractC86996p.Email(value, mailToURI.getEmailAddress());
        }
        if (telURI != null) {
            return new AbstractC86996p.Tel(value, telURI.getPhoneNumber());
        }
        return null;
    }
}
