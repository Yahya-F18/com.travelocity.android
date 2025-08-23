package p319ih;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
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
import p319ih.DealsFlightOfferCardFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: DealsFlightOfferCardFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lih/i0;", "Lma/a;", "Lih/e0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lih/e0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lih/e0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ih.i0 */
/* loaded from: classes13.dex */
public final class C34554i0 implements InterfaceC46460a<DealsFlightOfferCardFragment> {

    /* renamed from: a */
    @NotNull
    public static final C34554i0 f131498a = new C34554i0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("badge", "carrier", "clickActionId", "dates", "footer", "priceSection", "shoppingJoinListContainer", "timeline", "onClickAnalytics", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL);

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DealsFlightOfferCardFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        DealsFlightOfferCardFragment.Badge badge = null;
        DealsFlightOfferCardFragment.Carrier carrier = null;
        String strFromJson = null;
        DealsFlightOfferCardFragment.Dates dates = null;
        DealsFlightOfferCardFragment.Footer footer = null;
        DealsFlightOfferCardFragment.PriceSection priceSection = null;
        DealsFlightOfferCardFragment.ShoppingJoinListContainer shoppingJoinListContainer = null;
        DealsFlightOfferCardFragment.Timeline timeline = null;
        List listFromJson = null;
        String strFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    badge = (DealsFlightOfferCardFragment.Badge) C46463b.m146338b(C46463b.m146339c(C34543f0.f131469a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    carrier = (DealsFlightOfferCardFragment.Carrier) C46463b.m146339c(C34547g0.f131477a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    dates = (DealsFlightOfferCardFragment.Dates) C46463b.m146339c(C34551h0.f131492a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    footer = (DealsFlightOfferCardFragment.Footer) C46463b.m146339c(C34557j0.f131504a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    priceSection = (DealsFlightOfferCardFragment.PriceSection) C46463b.m146340d(C34566m0.f131530a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    shoppingJoinListContainer = (DealsFlightOfferCardFragment.ShoppingJoinListContainer) C46463b.m146339c(C34575p0.f131560a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    timeline = (DealsFlightOfferCardFragment.Timeline) C46463b.m146339c(C34578q0.f131566a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C34563l0.f131519a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (carrier == null) {
                        C46471f.m146418a(reader, "carrier");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "clickActionId");
                        throw new KotlinNothingValueException();
                    }
                    if (dates == null) {
                        C46471f.m146418a(reader, "dates");
                        throw new KotlinNothingValueException();
                    }
                    if (footer == null) {
                        C46471f.m146418a(reader, "footer");
                        throw new KotlinNothingValueException();
                    }
                    if (priceSection == null) {
                        C46471f.m146418a(reader, "priceSection");
                        throw new KotlinNothingValueException();
                    }
                    if (shoppingJoinListContainer == null) {
                        C46471f.m146418a(reader, "shoppingJoinListContainer");
                        throw new KotlinNothingValueException();
                    }
                    if (timeline == null) {
                        C46471f.m146418a(reader, "timeline");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson != null) {
                        return new DealsFlightOfferCardFragment(badge, carrier, strFromJson, dates, footer, priceSection, shoppingJoinListContainer, timeline, listFromJson, strFromJson2);
                    }
                    C46471f.m146418a(reader, "onClickAnalytics");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DealsFlightOfferCardFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("badge");
        C46463b.m146338b(C46463b.m146339c(C34543f0.f131469a, true)).toJson(writer, customScalarAdapters, value.getBadge());
        writer.mo193593r0("carrier");
        C46463b.m146339c(C34547g0.f131477a, true).toJson(writer, customScalarAdapters, value.getCarrier());
        writer.mo193593r0("clickActionId");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getClickActionId());
        writer.mo193593r0("dates");
        C46463b.m146339c(C34551h0.f131492a, true).toJson(writer, customScalarAdapters, value.getDates());
        writer.mo193593r0("footer");
        C46463b.m146339c(C34557j0.f131504a, true).toJson(writer, customScalarAdapters, value.getFooter());
        writer.mo193593r0("priceSection");
        C46463b.m146340d(C34566m0.f131530a, false, 1, null).toJson(writer, customScalarAdapters, value.getPriceSection());
        writer.mo193593r0("shoppingJoinListContainer");
        C46463b.m146339c(C34575p0.f131560a, true).toJson(writer, customScalarAdapters, value.getShoppingJoinListContainer());
        writer.mo193593r0("timeline");
        C46463b.m146339c(C34578q0.f131566a, true).toJson(writer, customScalarAdapters, value.getTimeline());
        writer.mo193593r0("onClickAnalytics");
        C46463b.m146337a(C46463b.m146339c(C34563l0.f131519a, true)).toJson(writer, customScalarAdapters, value.m102866g());
        writer.mo193593r0(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibilityLabel());
    }
}
