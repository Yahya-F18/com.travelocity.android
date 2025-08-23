package p415lq;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import md0.oz0;
import md0.qz0;
import nd0.C54470nc;
import nd0.C54507oc;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAction;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llq/x1;", "Lma/a;", "Llq/p1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llq/p1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llq/p1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.x1 */
/* loaded from: classes14.dex */
public final class C45000x1 implements InterfaceC46460a<FlightsAction> {

    /* renamed from: a */
    @NotNull
    public static final C45000x1 f180801a = new C45000x1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("displayAnalytics", "accessibilityMessage", "analyticsList", "displayAction", "flightsDetailCriteria", "journeySearchCriteria", "type", "displayType", "stepIndicator", FlightsConstants.SHOPPING_CONTEXT, "relativeURI");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightsAction.DisplayAnalytics displayAnalytics = null;
        String strFromJson = null;
        List listFromJson = null;
        String strFromJson2 = null;
        FlightsAction.FlightsDetailCriteria flightsDetailCriteria = null;
        FlightsAction.JourneySearchCriteria journeySearchCriteria = null;
        qz0 qz0VarFromJson = null;
        oz0 oz0VarFromJson = null;
        FlightsAction.StepIndicator stepIndicator = null;
        FlightsAction.ShoppingContext shoppingContext = null;
        FlightsAction.RelativeURI relativeURI = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    displayAnalytics = (FlightsAction.DisplayAnalytics) C46463b.m146338b(C46463b.m146339c(C44981w1.f180743a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C44962v1.f180702a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    flightsDetailCriteria = (FlightsAction.FlightsDetailCriteria) C46463b.m146338b(C46463b.m146340d(C45019y1.f180859a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    journeySearchCriteria = (FlightsAction.JourneySearchCriteria) C46463b.m146338b(C46463b.m146339c(C45038z1.f180914a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    qz0VarFromJson = C54507oc.f216907a.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    oz0VarFromJson = C54470nc.f216870a.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    stepIndicator = (FlightsAction.StepIndicator) C46463b.m146338b(C46463b.m146340d(C44592c2.f179141a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    shoppingContext = (FlightsAction.ShoppingContext) C46463b.m146338b(C46463b.m146339c(C44572b2.f179061a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    relativeURI = (FlightsAction.RelativeURI) C46463b.m146338b(C46463b.m146340d(C44552a2.f178963a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "analyticsList");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "displayAction");
                        throw new KotlinNothingValueException();
                    }
                    if (qz0VarFromJson == null) {
                        C46471f.m146418a(reader, "type");
                        throw new KotlinNothingValueException();
                    }
                    if (oz0VarFromJson != null) {
                        return new FlightsAction(displayAnalytics, strFromJson, listFromJson, strFromJson2, flightsDetailCriteria, journeySearchCriteria, qz0VarFromJson, oz0VarFromJson, stepIndicator, shoppingContext, relativeURI);
                    }
                    C46471f.m146418a(reader, "displayType");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsAction value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("displayAnalytics");
        C46463b.m146338b(C46463b.m146339c(C44981w1.f180743a, true)).toJson(writer, customScalarAdapters, value.getDisplayAnalytics());
        writer.mo193593r0("accessibilityMessage");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibilityMessage());
        writer.mo193593r0("analyticsList");
        C46463b.m146337a(C46463b.m146339c(C44962v1.f180702a, true)).toJson(writer, customScalarAdapters, value.m141397b());
        writer.mo193593r0("displayAction");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getDisplayAction());
        writer.mo193593r0("flightsDetailCriteria");
        C46463b.m146338b(C46463b.m146340d(C45019y1.f180859a, false, 1, null)).toJson(writer, customScalarAdapters, value.getFlightsDetailCriteria());
        writer.mo193593r0("journeySearchCriteria");
        C46463b.m146338b(C46463b.m146339c(C45038z1.f180914a, true)).toJson(writer, customScalarAdapters, value.getJourneySearchCriteria());
        writer.mo193593r0("type");
        C54507oc.f216907a.toJson(writer, customScalarAdapters, value.getType());
        writer.mo193593r0("displayType");
        C54470nc.f216870a.toJson(writer, customScalarAdapters, value.getDisplayType());
        writer.mo193593r0("stepIndicator");
        C46463b.m146338b(C46463b.m146340d(C44592c2.f179141a, false, 1, null)).toJson(writer, customScalarAdapters, value.getStepIndicator());
        writer.mo193593r0(FlightsConstants.SHOPPING_CONTEXT);
        C46463b.m146338b(C46463b.m146339c(C44572b2.f179061a, true)).toJson(writer, customScalarAdapters, value.getShoppingContext());
        writer.mo193593r0("relativeURI");
        C46463b.m146338b(C46463b.m146340d(C44552a2.f178963a, false, 1, null)).toJson(writer, customScalarAdapters, value.getRelativeURI());
    }
}
