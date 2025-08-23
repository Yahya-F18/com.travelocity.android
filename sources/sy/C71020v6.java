package sy;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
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
import sy.LodgingForm;

/* compiled from: LodgingFormImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsy/v6;", "Lma/a;", "Lsy/o6$f;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsy/o6$f;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsy/o6$f;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.v6 */
/* loaded from: classes15.dex */
public final class C71020v6 implements InterfaceC46460a<LodgingForm.Submit> {

    /* renamed from: a */
    @NotNull
    public static final C71020v6 f284704a = new C71020v6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(TextNodeElement.JSON_PROPERTY_TEXT, ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "analytics", "lodgingRecommendationClickstreamEvent", "adaptExSuccessActionTracking", "adaptExSuccessEvents");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LodgingForm.Submit fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        LodgingForm.Analytics analytics = null;
        LodgingForm.LodgingRecommendationClickstreamEvent lodgingRecommendationClickstreamEvent = null;
        List list = null;
        List listFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                analytics = (LodgingForm.Analytics) C46463b.m146338b(C46463b.m146339c(C70872r6.f284173a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                lodgingRecommendationClickstreamEvent = (LodgingForm.LodgingRecommendationClickstreamEvent) C46463b.m146338b(C46463b.m146340d(C70983u6.f284565a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C70798p6.f283827a, true))).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                listFromJson = C46463b.m146337a(C46463b.m146339c(C70835q6.f283992a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, TextNodeElement.JSON_PROPERTY_TEXT);
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new LodgingForm.Submit(strFromJson, strFromJson2, analytics, lodgingRecommendationClickstreamEvent, list, listFromJson);
        }
        C46471f.m146418a(reader, "adaptExSuccessEvents");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LodgingForm.Submit value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getText());
        writer.mo193593r0(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibilityLabel());
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146339c(C70872r6.f284173a, true)).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("lodgingRecommendationClickstreamEvent");
        C46463b.m146338b(C46463b.m146340d(C70983u6.f284565a, false, 1, null)).toJson(writer, customScalarAdapters, value.getLodgingRecommendationClickstreamEvent());
        writer.mo193593r0("adaptExSuccessActionTracking");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C70798p6.f283827a, true))).toJson(writer, customScalarAdapters, value.m221287b());
        writer.mo193593r0("adaptExSuccessEvents");
        C46463b.m146337a(C46463b.m146339c(C70835q6.f283992a, true)).toJson(writer, customScalarAdapters, value.m221288c());
    }
}
