package p734xb;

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
import p699wb.CreditCardAwarenessPlacementQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CreditCardAwarenessPlacementQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxb/v4;", "Lma/a;", "Lwb/t$d;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwb/t$d;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwb/t$d;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xb.v4 */
/* loaded from: classes12.dex */
public final class C82335v4 implements InterfaceC46460a<CreditCardAwarenessPlacementQuery.CreditCardAwarenessPlacement> {

    /* renamed from: a */
    @NotNull
    public static final C82335v4 f339932a = new C82335v4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("backgroundImage", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "badge", "stylizedHeading", "subHeading", "ctaAction", "ctaIcon", "impressionAnalytics");

    /* renamed from: c */
    public static final int f339934c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CreditCardAwarenessPlacementQuery.CreditCardAwarenessPlacement fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CreditCardAwarenessPlacementQuery.BackgroundImage backgroundImage = null;
        CreditCardAwarenessPlacementQuery.Image image = null;
        CreditCardAwarenessPlacementQuery.Badge badge = null;
        CreditCardAwarenessPlacementQuery.StylizedHeading stylizedHeading = null;
        CreditCardAwarenessPlacementQuery.SubHeading subHeading = null;
        CreditCardAwarenessPlacementQuery.CtaAction ctaAction = null;
        CreditCardAwarenessPlacementQuery.CtaIcon ctaIcon = null;
        CreditCardAwarenessPlacementQuery.ImpressionAnalytics impressionAnalytics = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    backgroundImage = (CreditCardAwarenessPlacementQuery.BackgroundImage) C46463b.m146339c(C82297t4.f339826a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    image = (CreditCardAwarenessPlacementQuery.Image) C46463b.m146339c(C82411z4.f340144a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    badge = (CreditCardAwarenessPlacementQuery.Badge) C46463b.m146338b(C46463b.m146339c(C82316u4.f339879a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    stylizedHeading = (CreditCardAwarenessPlacementQuery.StylizedHeading) C46463b.m146339c(C81940b5.f338857a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    subHeading = (CreditCardAwarenessPlacementQuery.SubHeading) C46463b.m146338b(C46463b.m146339c(C81960c5.f338915a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    ctaAction = (CreditCardAwarenessPlacementQuery.CtaAction) C46463b.m146338b(C46463b.m146339c(C82354w4.f339987a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    ctaIcon = (CreditCardAwarenessPlacementQuery.CtaIcon) C46463b.m146338b(C46463b.m146339c(C82373x4.f340044a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    impressionAnalytics = (CreditCardAwarenessPlacementQuery.ImpressionAnalytics) C46463b.m146339c(C81920a5.f338801a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (backgroundImage == null) {
                        C46471f.m146418a(reader, "backgroundImage");
                        throw new KotlinNothingValueException();
                    }
                    if (image == null) {
                        C46471f.m146418a(reader, ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
                        throw new KotlinNothingValueException();
                    }
                    if (stylizedHeading == null) {
                        C46471f.m146418a(reader, "stylizedHeading");
                        throw new KotlinNothingValueException();
                    }
                    if (impressionAnalytics != null) {
                        return new CreditCardAwarenessPlacementQuery.CreditCardAwarenessPlacement(backgroundImage, image, badge, stylizedHeading, subHeading, ctaAction, ctaIcon, impressionAnalytics);
                    }
                    C46471f.m146418a(reader, "impressionAnalytics");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CreditCardAwarenessPlacementQuery.CreditCardAwarenessPlacement value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("backgroundImage");
        C46463b.m146339c(C82297t4.f339826a, true).toJson(writer, customScalarAdapters, value.getBackgroundImage());
        writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
        C46463b.m146339c(C82411z4.f340144a, true).toJson(writer, customScalarAdapters, value.getImage());
        writer.mo193593r0("badge");
        C46463b.m146338b(C46463b.m146339c(C82316u4.f339879a, true)).toJson(writer, customScalarAdapters, value.getBadge());
        writer.mo193593r0("stylizedHeading");
        C46463b.m146339c(C81940b5.f338857a, true).toJson(writer, customScalarAdapters, value.getStylizedHeading());
        writer.mo193593r0("subHeading");
        C46463b.m146338b(C46463b.m146339c(C81960c5.f338915a, true)).toJson(writer, customScalarAdapters, value.getSubHeading());
        writer.mo193593r0("ctaAction");
        C46463b.m146338b(C46463b.m146339c(C82354w4.f339987a, true)).toJson(writer, customScalarAdapters, value.getCtaAction());
        writer.mo193593r0("ctaIcon");
        C46463b.m146338b(C46463b.m146339c(C82373x4.f340044a, true)).toJson(writer, customScalarAdapters, value.getCtaIcon());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146339c(C81920a5.f338801a, true).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
    }
}
