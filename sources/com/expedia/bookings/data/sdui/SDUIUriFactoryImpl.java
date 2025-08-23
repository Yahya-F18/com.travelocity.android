package com.expedia.bookings.data.sdui;

import com.expedia.bookings.data.Coords;
import com.expedia.bookings.data.sdui.SDUIUri;
import ke.GeoURI;
import ke.HttpURI;
import ke.MailToURI;
import ke.TelURI;
import ke.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIUriFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIUriFactoryImpl;", "Lcom/expedia/bookings/data/sdui/SDUIUriFactory;", "<init>", "()V", "Lke/p4;", "uri", "Lcom/expedia/bookings/data/sdui/SDUIUri;", "create", "(Lke/p4;)Lcom/expedia/bookings/data/sdui/SDUIUri;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUIUriFactoryImpl implements SDUIUriFactory {
    @Override // com.expedia.bookings.data.sdui.SDUIUriFactory
    public SDUIUri create(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String value = uri.getValue();
        HttpURI httpURI = uri.getHttpURI();
        GeoURI geoURI = uri.getGeoURI();
        MailToURI mailToURI = uri.getMailToURI();
        TelURI telURI = uri.getTelURI();
        if (httpURI != null) {
            return new SDUIUri.Http(value, httpURI.getRelativePath());
        }
        if (geoURI != null) {
            return new SDUIUri.Geo(value, new Coords(geoURI.getLatitude(), geoURI.getLongitude()), geoURI.getUncertainty());
        }
        if (mailToURI != null) {
            return new SDUIUri.Email(value, mailToURI.getEmailAddress());
        }
        if (telURI != null) {
            return new SDUIUri.Tel(value, telURI.getPhoneNumber());
        }
        return null;
    }
}
