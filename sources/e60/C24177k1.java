package e60;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import e60.TripsUICommentsAndVotesSheetItemReplayCard;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import md0.ec4;
import nd0.C54490nw;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: TripsUICommentsAndVotesSheetItemReplayCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Le60/k1;", "Lma/a;", "Le60/g1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Le60/g1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Le60/g1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e60.k1 */
/* loaded from: classes16.dex */
public final class C24177k1 implements InterfaceC46460a<TripsUICommentsAndVotesSheetItemReplayCard> {

    /* renamed from: a */
    @NotNull
    public static final C24177k1 f85436a = new C24177k1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("impressionAnalytics", "media", "mediaPosition", "primary", "secondaries");

    /* renamed from: c */
    public static final int f85438c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUICommentsAndVotesSheetItemReplayCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsUICommentsAndVotesSheetItemReplayCard.ImpressionAnalytics impressionAnalytics = null;
        TripsUICommentsAndVotesSheetItemReplayCard.Media media = null;
        ec4 ec4VarFromJson = null;
        String strFromJson = null;
        List list = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                impressionAnalytics = (TripsUICommentsAndVotesSheetItemReplayCard.ImpressionAnalytics) C46463b.m146339c(C24162h1.f85388a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                media = (TripsUICommentsAndVotesSheetItemReplayCard.Media) C46463b.m146338b(C46463b.m146339c(C24167i1.f85406a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                ec4VarFromJson = C54490nw.f216890a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C24172j1.f85421a, true))).fromJson(reader, customScalarAdapters);
            }
        }
        if (impressionAnalytics == null) {
            C46471f.m146418a(reader, "impressionAnalytics");
            throw new KotlinNothingValueException();
        }
        if (ec4VarFromJson == null) {
            C46471f.m146418a(reader, "mediaPosition");
            throw new KotlinNothingValueException();
        }
        if (strFromJson != null) {
            return new TripsUICommentsAndVotesSheetItemReplayCard(impressionAnalytics, media, ec4VarFromJson, strFromJson, list);
        }
        C46471f.m146418a(reader, "primary");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUICommentsAndVotesSheetItemReplayCard value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146339c(C24162h1.f85388a, true).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("media");
        C46463b.m146338b(C46463b.m146339c(C24167i1.f85406a, true)).toJson(writer, customScalarAdapters, value.getMedia());
        writer.mo193593r0("mediaPosition");
        C54490nw.f216890a.toJson(writer, customScalarAdapters, value.getMediaPosition());
        writer.mo193593r0("primary");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("secondaries");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C24172j1.f85421a, true))).toJson(writer, customScalarAdapters, value.m71210e());
    }
}
