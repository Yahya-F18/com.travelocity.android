package p745xm;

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
import org.jetbrains.annotations.NotNull;
import p709wm.DestinationTravelGuideRecommendationQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: DestinationTravelGuideRecommendationQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxm/q1;", "Lma/a;", "Lwm/i$p;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwm/i$p;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwm/i$p;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xm.q1 */
/* loaded from: classes14.dex */
public final class C83333q1 implements InterfaceC46460a<DestinationTravelGuideRecommendationQuery.TravelGuideRecommendation> {

    /* renamed from: a */
    @NotNull
    public static final C83333q1 f343726a = new C83333q1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("heading", "cards", "impression", "bottomLink", "backgroundImage", "badge", "button");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DestinationTravelGuideRecommendationQuery.TravelGuideRecommendation fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        DestinationTravelGuideRecommendationQuery.Heading heading = null;
        List listFromJson = null;
        DestinationTravelGuideRecommendationQuery.Impression impression = null;
        DestinationTravelGuideRecommendationQuery.BottomLink bottomLink = null;
        DestinationTravelGuideRecommendationQuery.BackgroundImage backgroundImage = null;
        DestinationTravelGuideRecommendationQuery.Badge badge = null;
        DestinationTravelGuideRecommendationQuery.Button button = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    heading = (DestinationTravelGuideRecommendationQuery.Heading) C46463b.m146339c(C83303l1.f343643a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C83289j1.f343610a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    impression = (DestinationTravelGuideRecommendationQuery.Impression) C46463b.m146339c(C83309m1.f343660a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    bottomLink = (DestinationTravelGuideRecommendationQuery.BottomLink) C46463b.m146338b(C46463b.m146339c(C83261f1.f343540a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    backgroundImage = (DestinationTravelGuideRecommendationQuery.BackgroundImage) C46463b.m146338b(C46463b.m146339c(C83247d1.f343506a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    badge = (DestinationTravelGuideRecommendationQuery.Badge) C46463b.m146338b(C46463b.m146339c(C83254e1.f343523a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    button = (DestinationTravelGuideRecommendationQuery.Button) C46463b.m146338b(C46463b.m146339c(C83268g1.f343558a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (heading == null) {
                        C46471f.m146418a(reader, "heading");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "cards");
                        throw new KotlinNothingValueException();
                    }
                    if (impression != null) {
                        return new DestinationTravelGuideRecommendationQuery.TravelGuideRecommendation(heading, listFromJson, impression, bottomLink, backgroundImage, badge, button);
                    }
                    C46471f.m146418a(reader, "impression");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DestinationTravelGuideRecommendationQuery.TravelGuideRecommendation value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("heading");
        C46463b.m146339c(C83303l1.f343643a, true).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("cards");
        C46463b.m146337a(C46463b.m146339c(C83289j1.f343610a, true)).toJson(writer, customScalarAdapters, value.m252586e());
        writer.mo193593r0("impression");
        C46463b.m146339c(C83309m1.f343660a, true).toJson(writer, customScalarAdapters, value.getImpression());
        writer.mo193593r0("bottomLink");
        C46463b.m146338b(C46463b.m146339c(C83261f1.f343540a, true)).toJson(writer, customScalarAdapters, value.getBottomLink());
        writer.mo193593r0("backgroundImage");
        C46463b.m146338b(C46463b.m146339c(C83247d1.f343506a, true)).toJson(writer, customScalarAdapters, value.getBackgroundImage());
        writer.mo193593r0("badge");
        C46463b.m146338b(C46463b.m146339c(C83254e1.f343523a, true)).toJson(writer, customScalarAdapters, value.getBadge());
        writer.mo193593r0("button");
        C46463b.m146338b(C46463b.m146339c(C83268g1.f343558a, true)).toJson(writer, customScalarAdapters, value.getButton());
    }
}
