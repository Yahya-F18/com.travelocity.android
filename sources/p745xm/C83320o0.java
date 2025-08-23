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
import p709wm.DestinationRecommendationNeighborhoodQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: DestinationRecommendationNeighborhoodQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxm/o0;", "Lma/a;", "Lwm/g$d;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwm/g$d;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwm/g$d;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xm.o0 */
/* loaded from: classes14.dex */
public final class C83320o0 implements InterfaceC46460a<DestinationRecommendationNeighborhoodQuery.DestinationRecommendation> {

    /* renamed from: a */
    @NotNull
    public static final C83320o0 f343691a = new C83320o0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("heading", "cards", "impression", "map");

    /* renamed from: c */
    public static final int f343693c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DestinationRecommendationNeighborhoodQuery.DestinationRecommendation fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        DestinationRecommendationNeighborhoodQuery.Heading heading = null;
        List listFromJson = null;
        DestinationRecommendationNeighborhoodQuery.Impression impression = null;
        DestinationRecommendationNeighborhoodQuery.Map map = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                heading = (DestinationRecommendationNeighborhoodQuery.Heading) C46463b.m146339c(C83326p0.f343706a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C83308m0.f343657a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                impression = (DestinationRecommendationNeighborhoodQuery.Impression) C46463b.m146339c(C83332q0.f343723a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                map = (DestinationRecommendationNeighborhoodQuery.Map) C46463b.m146338b(C46463b.m146339c(C83338r0.f343740a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (heading == null) {
            C46471f.m146418a(reader, "heading");
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "cards");
            throw new KotlinNothingValueException();
        }
        if (impression != null) {
            return new DestinationRecommendationNeighborhoodQuery.DestinationRecommendation(heading, listFromJson, impression, map);
        }
        C46471f.m146418a(reader, "impression");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DestinationRecommendationNeighborhoodQuery.DestinationRecommendation value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("heading");
        C46463b.m146339c(C83326p0.f343706a, true).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("cards");
        C46463b.m146337a(C46463b.m146339c(C83308m0.f343657a, true)).toJson(writer, customScalarAdapters, value.m252520a());
        writer.mo193593r0("impression");
        C46463b.m146339c(C83332q0.f343723a, true).toJson(writer, customScalarAdapters, value.getImpression());
        writer.mo193593r0("map");
        C46463b.m146338b(C46463b.m146339c(C83338r0.f343740a, true)).toJson(writer, customScalarAdapters, value.getMap());
    }
}
