package ac;

import ac.AffiliatesCuratedTripItineraryItemCardFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46496r0;
import ma.InterfaceC46460a;
import md0.EnumC48792ka;
import nd0.C54495o0;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesCuratedTripItineraryItemCardFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lac/y0;", "Lma/a;", "Lac/w0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lac/w0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lac/w0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ac.y0 */
/* loaded from: classes12.dex */
public final class C0624y0 implements InterfaceC46460a<AffiliatesCuratedTripItineraryItemCardFragment> {

    /* renamed from: a */
    @NotNull
    public static final C0624y0 f3043a = new C0624y0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("carousel", "ctaButton", "description", "heading", "location", "priceSection", "rating", "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "tripsSaveItem", "type");

    /* renamed from: c */
    public static final int f3045c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesCuratedTripItineraryItemCardFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AffiliatesCuratedTripItineraryItemCardFragment.Carousel carousel = null;
        AffiliatesCuratedTripItineraryItemCardFragment.CtaButton ctaButton = null;
        List listFromJson = null;
        AffiliatesCuratedTripItineraryItemCardFragment.Heading heading = null;
        AffiliatesCuratedTripItineraryItemCardFragment.Location location = null;
        AffiliatesCuratedTripItineraryItemCardFragment.PriceSection priceSection = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        AffiliatesCuratedTripItineraryItemCardFragment.TripsSaveItem tripsSaveItem = null;
        EnumC48792ka enumC48792kaFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    carousel = (AffiliatesCuratedTripItineraryItemCardFragment.Carousel) C46463b.m146338b(C46463b.m146339c(C0441a1.f2243a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    ctaButton = (AffiliatesCuratedTripItineraryItemCardFragment.CtaButton) C46463b.m146338b(C46463b.m146339c(C0449b1.f2268a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C0457c1.f2298a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    heading = (AffiliatesCuratedTripItineraryItemCardFragment.Heading) C46463b.m146339c(C0465d1.f2322a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    location = (AffiliatesCuratedTripItineraryItemCardFragment.Location) C46463b.m146338b(C46463b.m146339c(C0473e1.f2348a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    priceSection = (AffiliatesCuratedTripItineraryItemCardFragment.PriceSection) C46463b.m146338b(C46463b.m146339c(C0489g1.f2399a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    tripsSaveItem = (AffiliatesCuratedTripItineraryItemCardFragment.TripsSaveItem) C46463b.m146338b(C46463b.m146339c(C0497h1.f2449a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    enumC48792kaFromJson = C54495o0.f216895a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "description");
                        throw new KotlinNothingValueException();
                    }
                    if (heading == null) {
                        C46471f.m146418a(reader, "heading");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "title");
                        throw new KotlinNothingValueException();
                    }
                    if (enumC48792kaFromJson != null) {
                        return new AffiliatesCuratedTripItineraryItemCardFragment(carousel, ctaButton, listFromJson, heading, location, priceSection, strFromJson, strFromJson2, strFromJson3, tripsSaveItem, enumC48792kaFromJson);
                    }
                    C46471f.m146418a(reader, "type");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesCuratedTripItineraryItemCardFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("carousel");
        C46463b.m146338b(C46463b.m146339c(C0441a1.f2243a, true)).toJson(writer, customScalarAdapters, value.getCarousel());
        writer.mo193593r0("ctaButton");
        C46463b.m146338b(C46463b.m146339c(C0449b1.f2268a, true)).toJson(writer, customScalarAdapters, value.getCtaButton());
        writer.mo193593r0("description");
        C46463b.m146337a(C46463b.m146339c(C0457c1.f2298a, true)).toJson(writer, customScalarAdapters, value.m1929c());
        writer.mo193593r0("heading");
        C46463b.m146339c(C0465d1.f2322a, true).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("location");
        C46463b.m146338b(C46463b.m146339c(C0473e1.f2348a, true)).toJson(writer, customScalarAdapters, value.getLocation());
        writer.mo193593r0("priceSection");
        C46463b.m146338b(C46463b.m146339c(C0489g1.f2399a, true)).toJson(writer, customScalarAdapters, value.getPriceSection());
        writer.mo193593r0("rating");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getRating());
        writer.mo193593r0("title");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0(NotificationMessage.NOTIF_KEY_SUB_TITLE);
        c46496r0.toJson(writer, customScalarAdapters, value.getSubtitle());
        writer.mo193593r0("tripsSaveItem");
        C46463b.m146338b(C46463b.m146339c(C0497h1.f2449a, true)).toJson(writer, customScalarAdapters, value.getTripsSaveItem());
        writer.mo193593r0("type");
        C54495o0.f216895a.toJson(writer, customScalarAdapters, value.getType());
    }
}
