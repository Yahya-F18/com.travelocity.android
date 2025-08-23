package p50;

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
import o50.SharedUIAndroid_EventsRecommendationQuery;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: SharedUIAndroid_EventsRecommendationQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lp50/e;", "Lma/a;", "Lo50/a$f;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lo50/a$f;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lo50/a$f;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p50.e */
/* loaded from: classes16.dex */
public final class C59488e implements InterfaceC46460a<SharedUIAndroid_EventsRecommendationQuery.EventsRecommendation> {

    /* renamed from: a */
    @NotNull
    public static final C59488e f236325a = new C59488e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("header", "subHeader", "body", "albumCarousel", "seeAllEventsCta");

    /* renamed from: c */
    public static final int f236327c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SharedUIAndroid_EventsRecommendationQuery.EventsRecommendation fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        List list = null;
        SharedUIAndroid_EventsRecommendationQuery.AlbumCarousel albumCarousel = null;
        SharedUIAndroid_EventsRecommendationQuery.SeeAllEventsCta seeAllEventsCta = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                albumCarousel = (SharedUIAndroid_EventsRecommendationQuery.AlbumCarousel) C46463b.m146338b(C46463b.m146340d(C59484a.f236313a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                seeAllEventsCta = (SharedUIAndroid_EventsRecommendationQuery.SeeAllEventsCta) C46463b.m146339c(C59489f.f236328a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson2 == null) {
            C46471f.m146418a(reader, "subHeader");
            throw new KotlinNothingValueException();
        }
        if (seeAllEventsCta != null) {
            return new SharedUIAndroid_EventsRecommendationQuery.EventsRecommendation(strFromJson, strFromJson2, list, albumCarousel, seeAllEventsCta);
        }
        C46471f.m146418a(reader, "seeAllEventsCta");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SharedUIAndroid_EventsRecommendationQuery.EventsRecommendation value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("header");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getHeader());
        writer.mo193593r0("subHeader");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getSubHeader());
        writer.mo193593r0("body");
        C46463b.m146338b(C46463b.m146337a(interfaceC46460a)).toJson(writer, customScalarAdapters, value.m177815b());
        writer.mo193593r0("albumCarousel");
        C46463b.m146338b(C46463b.m146340d(C59484a.f236313a, false, 1, null)).toJson(writer, customScalarAdapters, value.getAlbumCarousel());
        writer.mo193593r0("seeAllEventsCta");
        C46463b.m146339c(C59489f.f236328a, true).toJson(writer, customScalarAdapters, value.getSeeAllEventsCta());
    }
}
