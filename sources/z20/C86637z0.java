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
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import z20.InterstitialAdContent;

/* compiled from: InterstitialAdContentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lz20/z0;", "Lma/a;", "Lz20/v0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lz20/v0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lz20/v0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z20.z0 */
/* loaded from: classes15.dex */
public final class C86637z0 implements InterfaceC46460a<InterstitialAdContent> {

    /* renamed from: a */
    @NotNull
    public static final C86637z0 f357514a = new C86637z0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("heading", "description", "sponsoredLabel", "heroImage", "logo", "beacons", "impressionAnalytics");

    /* renamed from: c */
    public static final int f357516c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InterstitialAdContent fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        InterstitialAdContent.HeroImage heroImage = null;
        InterstitialAdContent.Logo logo = null;
        InterstitialAdContent.Beacons beacons = null;
        InterstitialAdContent.ImpressionAnalytics impressionAnalytics = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    heroImage = (InterstitialAdContent.HeroImage) C46463b.m146338b(C46463b.m146339c(C86629x0.f357493a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    logo = (InterstitialAdContent.Logo) C46463b.m146338b(C46463b.m146339c(C86536a1.f357031a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    beacons = (InterstitialAdContent.Beacons) C46463b.m146338b(C46463b.m146340d(C86625w0.f357434a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    impressionAnalytics = (InterstitialAdContent.ImpressionAnalytics) C46463b.m146339c(C86633y0.f357504a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "heading");
                        throw new KotlinNothingValueException();
                    }
                    if (impressionAnalytics != null) {
                        return new InterstitialAdContent(strFromJson, strFromJson2, strFromJson3, heroImage, logo, beacons, impressionAnalytics);
                    }
                    C46471f.m146418a(reader, "impressionAnalytics");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull InterstitialAdContent value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("heading");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("description");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0("sponsoredLabel");
        c46496r0.toJson(writer, customScalarAdapters, value.getSponsoredLabel());
        writer.mo193593r0("heroImage");
        C46463b.m146338b(C46463b.m146339c(C86629x0.f357493a, true)).toJson(writer, customScalarAdapters, value.getHeroImage());
        writer.mo193593r0("logo");
        C46463b.m146338b(C46463b.m146339c(C86536a1.f357031a, true)).toJson(writer, customScalarAdapters, value.getLogo());
        writer.mo193593r0("beacons");
        C46463b.m146338b(C46463b.m146340d(C86625w0.f357434a, false, 1, null)).toJson(writer, customScalarAdapters, value.getBeacons());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146339c(C86633y0.f357504a, true).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
    }
}
