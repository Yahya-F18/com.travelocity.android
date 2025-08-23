package z20;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import z20.BrandResultsListingFlightsAdFragment;

/* compiled from: BrandResultsListingFlightsAdFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lz20/p0;", "Lma/a;", "Lz20/k0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lz20/k0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lz20/k0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z20.p0 */
/* loaded from: classes15.dex */
public final class C86597p0 implements InterfaceC46460a<BrandResultsListingFlightsAdFragment> {

    /* renamed from: a */
    @NotNull
    public static final C86597p0 f357334a = new C86597p0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "advertiserName", "badge", "logo", "heading", "paragraph", "callToAction", "link", "beacons", "adTransparencyTrigger", "impressionAnalytics");

    /* renamed from: c */
    public static final int f357336c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public BrandResultsListingFlightsAdFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        BrandResultsListingFlightsAdFragment.Badge badge = null;
        BrandResultsListingFlightsAdFragment.Logo logo = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        BrandResultsListingFlightsAdFragment.CallToAction callToAction = null;
        BrandResultsListingFlightsAdFragment.Link link = null;
        BrandResultsListingFlightsAdFragment.Beacons beacons = null;
        BrandResultsListingFlightsAdFragment.AdTransparencyTrigger adTransparencyTrigger = null;
        BrandResultsListingFlightsAdFragment.ImpressionAnalytics impressionAnalytics = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    badge = (BrandResultsListingFlightsAdFragment.Badge) C46463b.m146339c(C86589n0.f357307a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    logo = (BrandResultsListingFlightsAdFragment.Logo) C46463b.m146338b(C46463b.m146339c(C86613t0.f357392a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson4 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    callToAction = (BrandResultsListingFlightsAdFragment.CallToAction) C46463b.m146338b(C46463b.m146339c(C86601q0.f357345a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    link = (BrandResultsListingFlightsAdFragment.Link) C46463b.m146340d(C86609s0.f357373a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    beacons = (BrandResultsListingFlightsAdFragment.Beacons) C46463b.m146338b(C46463b.m146339c(C86593o0.f357319a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    adTransparencyTrigger = (BrandResultsListingFlightsAdFragment.AdTransparencyTrigger) C46463b.m146338b(C46463b.m146339c(C86581l0.f357283a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    impressionAnalytics = (BrandResultsListingFlightsAdFragment.ImpressionAnalytics) C46463b.m146339c(C86605r0.f357363a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "advertiserName");
                        throw new KotlinNothingValueException();
                    }
                    if (badge == null) {
                        C46471f.m146418a(reader, "badge");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "heading");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson4 == null) {
                        C46471f.m146418a(reader, "paragraph");
                        throw new KotlinNothingValueException();
                    }
                    if (link == null) {
                        C46471f.m146418a(reader, "link");
                        throw new KotlinNothingValueException();
                    }
                    if (impressionAnalytics != null) {
                        return new BrandResultsListingFlightsAdFragment(strFromJson, strFromJson2, badge, logo, strFromJson3, strFromJson4, callToAction, link, beacons, adTransparencyTrigger, impressionAnalytics);
                    }
                    C46471f.m146418a(reader, "impressionAnalytics");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull BrandResultsListingFlightsAdFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("advertiserName");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getAdvertiserName());
        writer.mo193593r0("badge");
        C46463b.m146339c(C86589n0.f357307a, true).toJson(writer, customScalarAdapters, value.getBadge());
        writer.mo193593r0("logo");
        C46463b.m146338b(C46463b.m146339c(C86613t0.f357392a, true)).toJson(writer, customScalarAdapters, value.getLogo());
        writer.mo193593r0("heading");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("paragraph");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getParagraph());
        writer.mo193593r0("callToAction");
        C46463b.m146338b(C46463b.m146339c(C86601q0.f357345a, true)).toJson(writer, customScalarAdapters, value.getCallToAction());
        writer.mo193593r0("link");
        C46463b.m146340d(C86609s0.f357373a, false, 1, null).toJson(writer, customScalarAdapters, value.getLink());
        writer.mo193593r0("beacons");
        C46463b.m146338b(C46463b.m146339c(C86593o0.f357319a, true)).toJson(writer, customScalarAdapters, value.getBeacons());
        writer.mo193593r0("adTransparencyTrigger");
        C46463b.m146338b(C46463b.m146339c(C86581l0.f357283a, true)).toJson(writer, customScalarAdapters, value.getAdTransparencyTrigger());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146339c(C86605r0.f357363a, true).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
    }
}
