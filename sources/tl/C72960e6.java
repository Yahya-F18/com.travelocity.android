package tl;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import tl.CarRecommendationCard;

/* compiled from: CarRecommendationCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltl/e6;", "Lma/a;", "Ltl/w4$g0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltl/w4$g0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltl/w4$g0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tl.e6 */
/* loaded from: classes14.dex */
public final class C72960e6 implements InterfaceC46460a<CarRecommendationCard.OnPartnerRecommendationCard> {

    /* renamed from: a */
    @NotNull
    public static final C72960e6 f294521a = new C72960e6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(IconElement.JSON_PROPERTY_ICON, "action", "analytics", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "title", "subText", "button", "dialog");

    /* renamed from: c */
    public static final int f294523c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CarRecommendationCard.OnPartnerRecommendationCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CarRecommendationCard.Icon3 icon3 = null;
        CarRecommendationCard.Action3 action3 = null;
        CarRecommendationCard.Analytics analytics = null;
        CarRecommendationCard.Image image = null;
        CarRecommendationCard.Title title = null;
        CarRecommendationCard.SubText1 subText1 = null;
        CarRecommendationCard.Button button = null;
        CarRecommendationCard.Dialog dialog = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    icon3 = (CarRecommendationCard.Icon3) C46463b.m146338b(C46463b.m146339c(C73127s5.f295196a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    action3 = (CarRecommendationCard.Action3) C46463b.m146338b(C46463b.m146339c(C73203z4.f295725a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    analytics = (CarRecommendationCard.Analytics) C46463b.m146338b(C46463b.m146339c(C72959e5.f294518a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    image = (CarRecommendationCard.Image) C46463b.m146338b(C46463b.m146339c(C73193y5.f295665a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    title = (CarRecommendationCard.Title) C46463b.m146338b(C46463b.m146339c(C73128s6.f295199a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    subText1 = (CarRecommendationCard.SubText1) C46463b.m146338b(C46463b.m146339c(C73020j6.f294746a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    button = (CarRecommendationCard.Button) C46463b.m146338b(C46463b.m146339c(C73007i5.f294702a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    dialog = (CarRecommendationCard.Dialog) C46463b.m146338b(C46463b.m146339c(C73079o5.f295030a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    return new CarRecommendationCard.OnPartnerRecommendationCard(icon3, action3, analytics, image, title, subText1, button, dialog);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CarRecommendationCard.OnPartnerRecommendationCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C73127s5.f295196a, true)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C73203z4.f295725a, true)).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146339c(C72959e5.f294518a, true)).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
        C46463b.m146338b(C46463b.m146339c(C73193y5.f295665a, true)).toJson(writer, customScalarAdapters, value.getImage());
        writer.mo193593r0("title");
        C46463b.m146338b(C46463b.m146339c(C73128s6.f295199a, true)).toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("subText");
        C46463b.m146338b(C46463b.m146339c(C73020j6.f294746a, true)).toJson(writer, customScalarAdapters, value.getSubText());
        writer.mo193593r0("button");
        C46463b.m146338b(C46463b.m146339c(C73007i5.f294702a, true)).toJson(writer, customScalarAdapters, value.getButton());
        writer.mo193593r0("dialog");
        C46463b.m146338b(C46463b.m146339c(C73079o5.f295030a, true)).toJson(writer, customScalarAdapters, value.getDialog());
    }
}
