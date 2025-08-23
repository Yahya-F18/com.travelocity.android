package p269go;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import fo.CollectionLodgingCarouselComponentLoadQuery;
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

/* compiled from: CollectionLodgingCarouselComponentLoadQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lgo/h0;", "Lma/a;", "Lfo/b$d0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lfo/b$d0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lfo/b$d0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: go.h0 */
/* loaded from: classes14.dex */
public final class C30442h0 implements InterfaceC46460a<CollectionLodgingCarouselComponentLoadQuery.OnCollectionCarouselMediaTilesBody> {

    /* renamed from: a */
    @NotNull
    public static final C30442h0 f113822a = new C30442h0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("tiles", OTUXParamsKeys.OT_UX_SUMMARY, "previousSelectedAnalytics", "nextSelectedAnalytics");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CollectionLodgingCarouselComponentLoadQuery.OnCollectionCarouselMediaTilesBody fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List listFromJson = null;
        CollectionLodgingCarouselComponentLoadQuery.Summary summary = null;
        CollectionLodgingCarouselComponentLoadQuery.PreviousSelectedAnalytics previousSelectedAnalytics = null;
        CollectionLodgingCarouselComponentLoadQuery.NextSelectedAnalytics nextSelectedAnalytics = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C30482u1.f113902a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                summary = (CollectionLodgingCarouselComponentLoadQuery.Summary) C46463b.m146338b(C46463b.m146339c(C30476s1.f113890a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                previousSelectedAnalytics = (CollectionLodgingCarouselComponentLoadQuery.PreviousSelectedAnalytics) C46463b.m146339c(C30449j1.f113836a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                nextSelectedAnalytics = (CollectionLodgingCarouselComponentLoadQuery.NextSelectedAnalytics) C46463b.m146339c(C30439g0.f113816a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "tiles");
            throw new KotlinNothingValueException();
        }
        if (previousSelectedAnalytics == null) {
            C46471f.m146418a(reader, "previousSelectedAnalytics");
            throw new KotlinNothingValueException();
        }
        if (nextSelectedAnalytics != null) {
            return new CollectionLodgingCarouselComponentLoadQuery.OnCollectionCarouselMediaTilesBody(listFromJson, summary, previousSelectedAnalytics, nextSelectedAnalytics);
        }
        C46471f.m146418a(reader, "nextSelectedAnalytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CollectionLodgingCarouselComponentLoadQuery.OnCollectionCarouselMediaTilesBody value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("tiles");
        C46463b.m146337a(C46463b.m146339c(C30482u1.f113902a, true)).toJson(writer, customScalarAdapters, value.m82291d());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_SUMMARY);
        C46463b.m146338b(C46463b.m146339c(C30476s1.f113890a, true)).toJson(writer, customScalarAdapters, value.getSummary());
        writer.mo193593r0("previousSelectedAnalytics");
        C46463b.m146339c(C30449j1.f113836a, true).toJson(writer, customScalarAdapters, value.getPreviousSelectedAnalytics());
        writer.mo193593r0("nextSelectedAnalytics");
        C46463b.m146339c(C30439g0.f113816a, true).toJson(writer, customScalarAdapters, value.getNextSelectedAnalytics());
    }
}
