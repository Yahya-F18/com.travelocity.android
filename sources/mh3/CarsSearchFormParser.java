package mh3;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ih3.C34624b;
import ih3.CarsDeepLinkParam;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarsSearchFormParser.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\b2\b\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001e\u001a\u0004\b\u001a\u0010\u001f¨\u0006 "}, m122960d2 = {"Lmh3/b;", "", "Lih3/b;", "carsDeepLinkParser", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "<init>", "(Lih3/b;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;)V", "Lokhttp3/HttpUrl;", "deeplink", "Lih3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lokhttp3/HttpUrl;)Lih3/a;", "param", "b", "(Lih3/a;)Lokhttp3/HttpUrl;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lih3/b;", "getCarsDeepLinkParser", "()Lih3/b;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "()Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "search-entry_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mh3.b, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class CarsSearchFormParser {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final C34624b carsDeepLinkParser;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final PointOfSaleSource pointOfSaleSource;

    public CarsSearchFormParser(@NotNull C34624b carsDeepLinkParser, @NotNull PointOfSaleSource pointOfSaleSource) {
        Intrinsics.checkNotNullParameter(carsDeepLinkParser, "carsDeepLinkParser");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        this.carsDeepLinkParser = carsDeepLinkParser;
        this.pointOfSaleSource = pointOfSaleSource;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final PointOfSaleSource getPointOfSaleSource() {
        return this.pointOfSaleSource;
    }

    /* renamed from: b */
    public final HttpUrl m164375b(CarsDeepLinkParam param) {
        C34624b c34624b = this.carsDeepLinkParser;
        String url = this.pointOfSaleSource.getPointOfSale().getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
        return c34624b.m103204a(param, url);
    }

    /* renamed from: c */
    public final CarsDeepLinkParam m164376c(@NotNull HttpUrl deeplink) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        return this.carsDeepLinkParser.m103205b(deeplink);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarsSearchFormParser)) {
            return false;
        }
        CarsSearchFormParser carsSearchFormParser = (CarsSearchFormParser) other;
        return Intrinsics.m123810e(this.carsDeepLinkParser, carsSearchFormParser.carsDeepLinkParser) && Intrinsics.m123810e(this.pointOfSaleSource, carsSearchFormParser.pointOfSaleSource);
    }

    public int hashCode() {
        return (this.carsDeepLinkParser.hashCode() * 31) + this.pointOfSaleSource.hashCode();
    }

    @NotNull
    public String toString() {
        return "CarsSearchFormParser(carsDeepLinkParser=" + this.carsDeepLinkParser + ", pointOfSaleSource=" + this.pointOfSaleSource + ")";
    }
}
