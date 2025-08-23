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
import z20.BrandResultsListingCarsAdFragment;

/* compiled from: BrandResultsListingCarsAdFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lz20/d0;", "Lma/a;", "Lz20/x;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lz20/x;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lz20/x;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z20.d0 */
/* loaded from: classes15.dex */
public final class C86549d0 implements InterfaceC46460a<BrandResultsListingCarsAdFragment> {

    /* renamed from: a */
    @NotNull
    public static final C86549d0 f357108a = new C86549d0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "badge", "logo", "heading", "paragraph", "callToAction", "clickAction", "impressionAnalytics", "link", "beacons", "adTransparencyTrigger");

    /* renamed from: c */
    public static final int f357110c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public BrandResultsListingCarsAdFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        BrandResultsListingCarsAdFragment.Badge badge = null;
        BrandResultsListingCarsAdFragment.Logo logo = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        BrandResultsListingCarsAdFragment.CallToAction callToAction = null;
        BrandResultsListingCarsAdFragment.ClickAction clickAction = null;
        BrandResultsListingCarsAdFragment.ImpressionAnalytics impressionAnalytics = null;
        BrandResultsListingCarsAdFragment.Link link = null;
        BrandResultsListingCarsAdFragment.Beacons beacons = null;
        BrandResultsListingCarsAdFragment.AdTransparencyTrigger adTransparencyTrigger = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    badge = (BrandResultsListingCarsAdFragment.Badge) C46463b.m146339c(C86540b0.f357040a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    logo = (BrandResultsListingCarsAdFragment.Logo) C46463b.m146338b(C46463b.m146339c(C86569i0.f357190a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    callToAction = (BrandResultsListingCarsAdFragment.CallToAction) C46463b.m146338b(C46463b.m146340d(C86553e0.f357146a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    clickAction = (BrandResultsListingCarsAdFragment.ClickAction) C46463b.m146338b(C46463b.m146339c(C86557f0.f357157a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    impressionAnalytics = (BrandResultsListingCarsAdFragment.ImpressionAnalytics) C46463b.m146339c(C86561g0.f357168a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    link = (BrandResultsListingCarsAdFragment.Link) C46463b.m146339c(C86565h0.f357179a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    beacons = (BrandResultsListingCarsAdFragment.Beacons) C46463b.m146338b(C46463b.m146339c(C86545c0.f357084a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    adTransparencyTrigger = (BrandResultsListingCarsAdFragment.AdTransparencyTrigger) C46463b.m146338b(C46463b.m146339c(C86636z.f357511a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (badge == null) {
                        C46471f.m146418a(reader, "badge");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "heading");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "paragraph");
                        throw new KotlinNothingValueException();
                    }
                    if (impressionAnalytics == null) {
                        C46471f.m146418a(reader, "impressionAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (link != null) {
                        return new BrandResultsListingCarsAdFragment(strFromJson, badge, logo, strFromJson2, strFromJson3, callToAction, clickAction, impressionAnalytics, link, beacons, adTransparencyTrigger);
                    }
                    C46471f.m146418a(reader, "link");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull BrandResultsListingCarsAdFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("badge");
        C46463b.m146339c(C86540b0.f357040a, true).toJson(writer, customScalarAdapters, value.getBadge());
        writer.mo193593r0("logo");
        C46463b.m146338b(C46463b.m146339c(C86569i0.f357190a, true)).toJson(writer, customScalarAdapters, value.getLogo());
        writer.mo193593r0("heading");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("paragraph");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getParagraph());
        writer.mo193593r0("callToAction");
        C46463b.m146338b(C46463b.m146340d(C86553e0.f357146a, false, 1, null)).toJson(writer, customScalarAdapters, value.getCallToAction());
        writer.mo193593r0("clickAction");
        C46463b.m146338b(C46463b.m146339c(C86557f0.f357157a, true)).toJson(writer, customScalarAdapters, value.getClickAction());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146339c(C86561g0.f357168a, true).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("link");
        C46463b.m146339c(C86565h0.f357179a, true).toJson(writer, customScalarAdapters, value.getLink());
        writer.mo193593r0("beacons");
        C46463b.m146338b(C46463b.m146339c(C86545c0.f357084a, true)).toJson(writer, customScalarAdapters, value.getBeacons());
        writer.mo193593r0("adTransparencyTrigger");
        C46463b.m146338b(C46463b.m146339c(C86636z.f357511a, true)).toJson(writer, customScalarAdapters, value.getAdTransparencyTrigger());
    }
}
