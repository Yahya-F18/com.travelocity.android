package us;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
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
import us.HomeCard;

/* compiled from: HomeCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lus/l;", "Lma/a;", "Lus/f;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lus/f;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lus/f;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: us.l */
/* loaded from: classes14.dex */
public final class C76368l implements InterfaceC46460a<HomeCard> {

    /* renamed from: a */
    @NotNull
    public static final C76368l f309755a = new C76368l();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("action", OTUXParamsKeys.OT_UX_BUTTONS, "buttonContents", "dismissAction", "heading", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "images", "impressionTracking", OTUXParamsKeys.OT_UX_LINKS, "secondaries", "secondaryContents", "subheading", "supportingMessageContents", "urgencyMessage", "clickAction", "productRatingSummary", "nextButton", "prevButton");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public HomeCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        HomeCard.Action action = null;
        List list = null;
        List list2 = null;
        HomeCard.DismissAction dismissAction = null;
        String strFromJson = null;
        HomeCard.Image image = null;
        List listFromJson = null;
        HomeCard.ImpressionTracking impressionTracking = null;
        List list3 = null;
        List list4 = null;
        List list5 = null;
        String strFromJson2 = null;
        List list6 = null;
        String strFromJson3 = null;
        HomeCard.ClickAction clickAction = null;
        HomeCard.ProductRatingSummary productRatingSummary = null;
        HomeCard.NextButton nextButton = null;
        HomeCard.PrevButton prevButton = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    action = (HomeCard.Action) C46463b.m146338b(C46463b.m146339c(C76348g.f309703a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C76352h.f309711a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C76356i.f309724a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    dismissAction = (HomeCard.DismissAction) C46463b.m146338b(C46463b.m146339c(C76364k.f309747a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    image = (HomeCard.Image) C46463b.m146338b(C46463b.m146339c(C76376n.f309798a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C76372m.f309784a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    impressionTracking = (HomeCard.ImpressionTracking) C46463b.m146338b(C46463b.m146339c(C76380o.f309806a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C76384p.f309814a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    list4 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C76397t.f309843a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    list5 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C76400u.f309859a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 12:
                    list6 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146337a(C46463b.m146339c(C76403v.f309869a, true)))).fromJson(reader, customScalarAdapters);
                    break;
                case 13:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 14:
                    clickAction = (HomeCard.ClickAction) C46463b.m146338b(C46463b.m146339c(C76360j.f309732a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 15:
                    productRatingSummary = (HomeCard.ProductRatingSummary) C46463b.m146338b(C46463b.m146339c(C76394s.f309837a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 16:
                    nextButton = (HomeCard.NextButton) C46463b.m146338b(C46463b.m146339c(C76388q.f309822a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 17:
                    prevButton = (HomeCard.PrevButton) C46463b.m146338b(C46463b.m146339c(C76391r.f309831a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (listFromJson != null) {
                        return new HomeCard(action, list, list2, dismissAction, strFromJson, image, listFromJson, impressionTracking, list3, list4, list5, strFromJson2, list6, strFromJson3, clickAction, productRatingSummary, nextButton, prevButton);
                    }
                    C46471f.m146418a(reader, "images");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull HomeCard value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C76348g.f309703a, true)).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_BUTTONS);
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C76352h.f309711a, true))).toJson(writer, customScalarAdapters, value.m239151c());
        writer.mo193593r0("buttonContents");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C76356i.f309724a, true))).toJson(writer, customScalarAdapters, value.m239150b());
        writer.mo193593r0("dismissAction");
        C46463b.m146338b(C46463b.m146339c(C76364k.f309747a, true)).toJson(writer, customScalarAdapters, value.getDismissAction());
        writer.mo193593r0("heading");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
        C46463b.m146338b(C46463b.m146339c(C76376n.f309798a, true)).toJson(writer, customScalarAdapters, value.getImage());
        writer.mo193593r0("images");
        C46463b.m146337a(C46463b.m146339c(C76372m.f309784a, true)).toJson(writer, customScalarAdapters, value.m239156h());
        writer.mo193593r0("impressionTracking");
        C46463b.m146338b(C46463b.m146339c(C76380o.f309806a, true)).toJson(writer, customScalarAdapters, value.getImpressionTracking());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_LINKS);
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C76384p.f309814a, true))).toJson(writer, customScalarAdapters, value.m239158j());
        writer.mo193593r0("secondaries");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C76397t.f309843a, true))).toJson(writer, customScalarAdapters, value.m239162n());
        writer.mo193593r0("secondaryContents");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C76400u.f309859a, true))).toJson(writer, customScalarAdapters, value.m239163o());
        writer.mo193593r0("subheading");
        c46496r0.toJson(writer, customScalarAdapters, value.getSubheading());
        writer.mo193593r0("supportingMessageContents");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146337a(C46463b.m146339c(C76403v.f309869a, true)))).toJson(writer, customScalarAdapters, value.m239165q());
        writer.mo193593r0("urgencyMessage");
        c46496r0.toJson(writer, customScalarAdapters, value.getUrgencyMessage());
        writer.mo193593r0("clickAction");
        C46463b.m146338b(C46463b.m146339c(C76360j.f309732a, true)).toJson(writer, customScalarAdapters, value.getClickAction());
        writer.mo193593r0("productRatingSummary");
        C46463b.m146338b(C46463b.m146339c(C76394s.f309837a, true)).toJson(writer, customScalarAdapters, value.getProductRatingSummary());
        writer.mo193593r0("nextButton");
        C46463b.m146338b(C46463b.m146339c(C76388q.f309822a, true)).toJson(writer, customScalarAdapters, value.getNextButton());
        writer.mo193593r0("prevButton");
        C46463b.m146338b(C46463b.m146339c(C76391r.f309831a, true)).toJson(writer, customScalarAdapters, value.getPrevButton());
    }
}
