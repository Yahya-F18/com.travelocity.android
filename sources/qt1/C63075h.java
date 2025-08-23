package qt1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.GeoURI;
import ke.HttpURI;
import ke.MailToURI;
import ke.TelURI;
import ke.Uri;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qt1.InterfaceC63074g;

/* compiled from: UriAction.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lke/p4;", "Lqt1/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lke/p4;)Lqt1/g;", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qt1.h */
/* loaded from: classes18.dex */
public final class C63075h {
    /* renamed from: a */
    public static final InterfaceC63074g m196318a(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        HttpURI httpURI = uri.getHttpURI();
        GeoURI geoURI = uri.getGeoURI();
        MailToURI mailToURI = uri.getMailToURI();
        TelURI telURI = uri.getTelURI();
        if (httpURI != null) {
            return new InterfaceC63074g.Http(uri.getValue(), httpURI.getRelativePath());
        }
        if (geoURI != null) {
            return new InterfaceC63074g.Geo(uri.getValue(), new Pair(Double.valueOf(geoURI.getLatitude()), Double.valueOf(geoURI.getLongitude())), geoURI.getUncertainty());
        }
        if (mailToURI != null) {
            return new InterfaceC63074g.Email(uri.getValue(), mailToURI.getEmailAddress());
        }
        if (telURI != null) {
            return new InterfaceC63074g.Tel(uri.getValue(), telURI.getPhoneNumber());
        }
        return null;
    }
}
