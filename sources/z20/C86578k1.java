package z20;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import java.io.IOException;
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
import z20.MarqueeSponsoredContent;

/* compiled from: MarqueeSponsoredContentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lz20/k1;", "Lma/a;", "Lz20/b1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lz20/b1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lz20/b1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z20.k1 */
/* loaded from: classes15.dex */
public final class C86578k1 implements InterfaceC46460a<MarqueeSponsoredContent> {

    /* renamed from: a */
    @NotNull
    public static final C86578k1 f357274a = new C86578k1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("adTransparencyTrigger", "badge", "heading", "paragraph", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "logo", "link", "beacons", "viewedImpressionAnalytics", "video", "callToAction", "presentedAnalytics", "selectedAnalytics");

    /* renamed from: c */
    public static final int f357276c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public MarqueeSponsoredContent fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        MarqueeSponsoredContent.AdTransparencyTrigger adTransparencyTrigger;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        MarqueeSponsoredContent.AdTransparencyTrigger adTransparencyTrigger2 = null;
        MarqueeSponsoredContent.Badge badge = null;
        String strFromJson = null;
        String strFromJson2 = null;
        MarqueeSponsoredContent.Image image = null;
        MarqueeSponsoredContent.Logo logo = null;
        MarqueeSponsoredContent.Link link = null;
        MarqueeSponsoredContent.Beacons beacons = null;
        MarqueeSponsoredContent.ViewedImpressionAnalytics viewedImpressionAnalytics = null;
        MarqueeSponsoredContent.Video video = null;
        MarqueeSponsoredContent.CallToAction callToAction = null;
        String str = null;
        String str2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    adTransparencyTrigger2 = (MarqueeSponsoredContent.AdTransparencyTrigger) C46463b.m146338b(C46463b.m146339c(C86546c1.f357087a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 1:
                    adTransparencyTrigger = adTransparencyTrigger2;
                    badge = (MarqueeSponsoredContent.Badge) C46463b.m146338b(C46463b.m146340d(C86554e1.f357149a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    continue;
                case 3:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    continue;
                case 4:
                    image = (MarqueeSponsoredContent.Image) C46463b.m146339c(C86566h1.f357182a, true).fromJson(reader, customScalarAdapters);
                    continue;
                case 5:
                    logo = (MarqueeSponsoredContent.Logo) C46463b.m146338b(C46463b.m146339c(C86574j1.f357204a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 6:
                    adTransparencyTrigger = adTransparencyTrigger2;
                    link = (MarqueeSponsoredContent.Link) C46463b.m146340d(C86570i1.f357193a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    adTransparencyTrigger = adTransparencyTrigger2;
                    beacons = (MarqueeSponsoredContent.Beacons) C46463b.m146338b(C46463b.m146340d(C86558f1.f357160a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    viewedImpressionAnalytics = (MarqueeSponsoredContent.ViewedImpressionAnalytics) C46463b.m146339c(C86590n1.f357310a, true).fromJson(reader, customScalarAdapters);
                    continue;
                case 9:
                    video = (MarqueeSponsoredContent.Video) C46463b.m146338b(C46463b.m146339c(C86586m1.f357298a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 10:
                    callToAction = (MarqueeSponsoredContent.CallToAction) C46463b.m146338b(C46463b.m146339c(C86562g1.f357171a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 11:
                    str = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    continue;
                case 12:
                    str2 = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    continue;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "heading");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "paragraph");
                        throw new KotlinNothingValueException();
                    }
                    if (image == null) {
                        C46471f.m146418a(reader, ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
                        throw new KotlinNothingValueException();
                    }
                    if (link == null) {
                        C46471f.m146418a(reader, "link");
                        throw new KotlinNothingValueException();
                    }
                    if (viewedImpressionAnalytics != null) {
                        return new MarqueeSponsoredContent(adTransparencyTrigger2, badge, strFromJson, strFromJson2, image, logo, link, beacons, viewedImpressionAnalytics, video, callToAction, str, str2);
                    }
                    C46471f.m146418a(reader, "viewedImpressionAnalytics");
                    throw new KotlinNothingValueException();
            }
            adTransparencyTrigger2 = adTransparencyTrigger;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull MarqueeSponsoredContent value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("adTransparencyTrigger");
        C46463b.m146338b(C46463b.m146339c(C86546c1.f357087a, true)).toJson(writer, customScalarAdapters, value.getAdTransparencyTrigger());
        writer.mo193593r0("badge");
        C46463b.m146338b(C46463b.m146340d(C86554e1.f357149a, false, 1, null)).toJson(writer, customScalarAdapters, value.getBadge());
        writer.mo193593r0("heading");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("paragraph");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getParagraph());
        writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
        C46463b.m146339c(C86566h1.f357182a, true).toJson(writer, customScalarAdapters, value.getImage());
        writer.mo193593r0("logo");
        C46463b.m146338b(C46463b.m146339c(C86574j1.f357204a, true)).toJson(writer, customScalarAdapters, value.getLogo());
        writer.mo193593r0("link");
        C46463b.m146340d(C86570i1.f357193a, false, 1, null).toJson(writer, customScalarAdapters, value.getLink());
        writer.mo193593r0("beacons");
        C46463b.m146338b(C46463b.m146340d(C86558f1.f357160a, false, 1, null)).toJson(writer, customScalarAdapters, value.getBeacons());
        writer.mo193593r0("viewedImpressionAnalytics");
        C46463b.m146339c(C86590n1.f357310a, true).toJson(writer, customScalarAdapters, value.getViewedImpressionAnalytics());
        writer.mo193593r0("video");
        C46463b.m146338b(C46463b.m146339c(C86586m1.f357298a, true)).toJson(writer, customScalarAdapters, value.getVideo());
        writer.mo193593r0("callToAction");
        C46463b.m146338b(C46463b.m146339c(C86562g1.f357171a, true)).toJson(writer, customScalarAdapters, value.getCallToAction());
        writer.mo193593r0("presentedAnalytics");
        C46463b.m146338b(interfaceC46460a).toJson(writer, customScalarAdapters, value.getPresentedAnalytics());
        writer.mo193593r0("selectedAnalytics");
        C46463b.m146338b(interfaceC46460a).toJson(writer, customScalarAdapters, value.getSelectedAnalytics());
    }
}
