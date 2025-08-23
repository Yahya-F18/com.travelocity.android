package p269go;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fo.CollectionLodgingCarouselComponentLoadQuery;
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

/* compiled from: CollectionLodgingCarouselComponentLoadQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lgo/r;", "Lma/a;", "Lfo/b$m;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lfo/b$m;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lfo/b$m;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: go.r */
/* loaded from: classes14.dex */
public final class C30471r implements InterfaceC46460a<CollectionLodgingCarouselComponentLoadQuery.CollectionLodgingCarousel> {

    /* renamed from: a */
    @NotNull
    public static final C30471r f113880a = new C30471r();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("collectionHeader", "collectionBody", "impressionAnalytics", "presentedAnalytics", "heroImage");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CollectionLodgingCarouselComponentLoadQuery.CollectionLodgingCarousel fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CollectionLodgingCarouselComponentLoadQuery.CollectionHeader collectionHeader = null;
        CollectionLodgingCarouselComponentLoadQuery.CollectionBody collectionBody = null;
        CollectionLodgingCarouselComponentLoadQuery.ImpressionAnalytics2 impressionAnalytics2 = null;
        CollectionLodgingCarouselComponentLoadQuery.PresentedAnalytics2 presentedAnalytics2 = null;
        CollectionLodgingCarouselComponentLoadQuery.HeroImage heroImage = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                collectionHeader = (CollectionLodgingCarouselComponentLoadQuery.CollectionHeader) C46463b.m146338b(C46463b.m146339c(C30468q.f113874a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                collectionBody = (CollectionLodgingCarouselComponentLoadQuery.CollectionBody) C46463b.m146338b(C46463b.m146339c(C30462o.f113862a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                impressionAnalytics2 = (CollectionLodgingCarouselComponentLoadQuery.ImpressionAnalytics2) C46463b.m146338b(C46463b.m146340d(C30420b0.f113781a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                presentedAnalytics2 = (CollectionLodgingCarouselComponentLoadQuery.PresentedAnalytics2) C46463b.m146338b(C46463b.m146339c(C30443h1.f113824a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    return new CollectionLodgingCarouselComponentLoadQuery.CollectionLodgingCarousel(collectionHeader, collectionBody, impressionAnalytics2, presentedAnalytics2, heroImage);
                }
                heroImage = (CollectionLodgingCarouselComponentLoadQuery.HeroImage) C46463b.m146338b(C46463b.m146340d(C30492y.f113921a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CollectionLodgingCarouselComponentLoadQuery.CollectionLodgingCarousel value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("collectionHeader");
        C46463b.m146338b(C46463b.m146339c(C30468q.f113874a, true)).toJson(writer, customScalarAdapters, value.getCollectionHeader());
        writer.mo193593r0("collectionBody");
        C46463b.m146338b(C46463b.m146339c(C30462o.f113862a, true)).toJson(writer, customScalarAdapters, value.getCollectionBody());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146340d(C30420b0.f113781a, false, 1, null)).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("presentedAnalytics");
        C46463b.m146338b(C46463b.m146339c(C30443h1.f113824a, true)).toJson(writer, customScalarAdapters, value.getPresentedAnalytics());
        writer.mo193593r0("heroImage");
        C46463b.m146338b(C46463b.m146340d(C30492y.f113921a, false, 1, null)).toJson(writer, customScalarAdapters, value.getHeroImage());
    }
}
