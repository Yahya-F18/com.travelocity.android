package p30;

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
import o30.SavedUpcomingTripCarouselQuery;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: SavedUpcomingTripCarouselQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lp30/r;", "Lma/a;", "Lo30/f$g;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lo30/f$g;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lo30/f$g;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p30.r */
/* loaded from: classes16.dex */
public final class C59407r implements InterfaceC46460a<SavedUpcomingTripCarouselQuery.TripsAlbumCarousel> {

    /* renamed from: a */
    @NotNull
    public static final C59407r f236007a = new C59407r();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("carousel", "content", "moreInfoLink");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SavedUpcomingTripCarouselQuery.TripsAlbumCarousel fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        SavedUpcomingTripCarouselQuery.Carousel carousel = null;
        List listFromJson = null;
        SavedUpcomingTripCarouselQuery.MoreInfoLink moreInfoLink = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                carousel = (SavedUpcomingTripCarouselQuery.Carousel) C46463b.m146340d(C59403n.f235999a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C59404o.f236001a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                moreInfoLink = (SavedUpcomingTripCarouselQuery.MoreInfoLink) C46463b.m146338b(C46463b.m146339c(C59406q.f236005a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (carousel == null) {
            C46471f.m146418a(reader, "carousel");
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new SavedUpcomingTripCarouselQuery.TripsAlbumCarousel(carousel, listFromJson, moreInfoLink);
        }
        C46471f.m146418a(reader, "content");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SavedUpcomingTripCarouselQuery.TripsAlbumCarousel value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("carousel");
        C46463b.m146340d(C59403n.f235999a, false, 1, null).toJson(writer, customScalarAdapters, value.getCarousel());
        writer.mo193593r0("content");
        C46463b.m146337a(C46463b.m146339c(C59404o.f236001a, true)).toJson(writer, customScalarAdapters, value.m177377b());
        writer.mo193593r0("moreInfoLink");
        C46463b.m146338b(C46463b.m146339c(C59406q.f236005a, true)).toJson(writer, customScalarAdapters, value.getMoreInfoLink());
    }
}
