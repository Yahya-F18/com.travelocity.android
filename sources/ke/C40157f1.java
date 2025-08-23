package ke;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.io.IOException;
import java.util.List;
import ke.EgdsMapFeature;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46496r0;
import ma.InterfaceC46460a;
import md0.nn0;
import md0.qn0;
import nd0.C54800w9;
import nd0.C54874y9;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: EgdsMapFeatureImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lke/f1;", "Lma/a;", "Lke/d1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lke/d1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lke/d1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ke.f1 */
/* loaded from: classes12.dex */
public final class C40157f1 implements InterfaceC46460a<EgdsMapFeature> {

    /* renamed from: a */
    @NotNull
    public static final C40157f1 f156289a = new C40157f1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("markerPosition", "markerStatus", "clientSideAnalytics", "description", "id", "name", "onEnterAccessibilityMessage", "onSelectAccessibilityMessage", AppsFlyerConstants.PRICE, "qualifiers", "score", "type", TextNodeElement.JSON_PROPERTY_TEXT);

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EgdsMapFeature fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        EgdsMapFeature.MarkerPosition markerPosition = null;
        qn0 qn0Var = null;
        EgdsMapFeature.ClientSideAnalytics clientSideAnalytics = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        Double dFromJson = null;
        List listFromJson = null;
        Double dFromJson2 = null;
        nn0 nn0Var = null;
        String strFromJson6 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    markerPosition = (EgdsMapFeature.MarkerPosition) C46463b.m146339c(C40163g1.f156302a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    qn0Var = (qn0) C46463b.m146338b(C54874y9.f217274a).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    clientSideAnalytics = (EgdsMapFeature.ClientSideAnalytics) C46463b.m146338b(C46463b.m146339c(C40151e1.f156277a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    dFromJson = C46463b.f186416j.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    listFromJson = C46463b.m146337a(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    dFromJson2 = C46463b.f186416j.fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    nn0Var = (nn0) C46463b.m146338b(C54800w9.f217200a).fromJson(reader, customScalarAdapters);
                    break;
                case 12:
                    strFromJson6 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (markerPosition == null) {
                        C46471f.m146418a(reader, "markerPosition");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson != null) {
                        return new EgdsMapFeature(markerPosition, qn0Var, clientSideAnalytics, strFromJson, strFromJson2, strFromJson3, strFromJson4, strFromJson5, dFromJson, listFromJson, dFromJson2, nn0Var, strFromJson6);
                    }
                    C46471f.m146418a(reader, "qualifiers");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EgdsMapFeature value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("markerPosition");
        C46463b.m146339c(C40163g1.f156302a, true).toJson(writer, customScalarAdapters, value.getMarkerPosition());
        writer.mo193593r0("markerStatus");
        C46463b.m146338b(C54874y9.f217274a).toJson(writer, customScalarAdapters, value.getMarkerStatus());
        writer.mo193593r0("clientSideAnalytics");
        C46463b.m146338b(C46463b.m146339c(C40151e1.f156277a, true)).toJson(writer, customScalarAdapters, value.getClientSideAnalytics());
        writer.mo193593r0("description");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0("id");
        c46496r0.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0("name");
        c46496r0.toJson(writer, customScalarAdapters, value.getName());
        writer.mo193593r0("onEnterAccessibilityMessage");
        c46496r0.toJson(writer, customScalarAdapters, value.getOnEnterAccessibilityMessage());
        writer.mo193593r0("onSelectAccessibilityMessage");
        c46496r0.toJson(writer, customScalarAdapters, value.getOnSelectAccessibilityMessage());
        writer.mo193593r0(AppsFlyerConstants.PRICE);
        C46496r0<Double> c46496r02 = C46463b.f186416j;
        c46496r02.toJson(writer, customScalarAdapters, value.getPrice());
        writer.mo193593r0("qualifiers");
        C46463b.m146337a(C46463b.f186407a).toJson(writer, customScalarAdapters, value.m120575j());
        writer.mo193593r0("score");
        c46496r02.toJson(writer, customScalarAdapters, value.getScore());
        writer.mo193593r0("type");
        C46463b.m146338b(C54800w9.f217200a).toJson(writer, customScalarAdapters, value.getType());
        writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
        c46496r0.toJson(writer, customScalarAdapters, value.getText());
    }
}
