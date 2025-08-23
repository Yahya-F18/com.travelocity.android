package jo;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import jo.DemandSurgeCard;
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

/* compiled from: DemandSurgeCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ljo/z;", "Lma/a;", "Ljo/x;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ljo/x;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ljo/x;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jo.z */
/* loaded from: classes14.dex */
public final class C37629z implements InterfaceC46460a<DemandSurgeCard> {

    /* renamed from: a */
    @NotNull
    public static final C37629z f144418a = new C37629z();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("detailedContent", "dismiss", "graphic", "impressionTracking", "primary", "secondaries");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DemandSurgeCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        DemandSurgeCard.DetailedContent detailedContent = null;
        DemandSurgeCard.Dismiss dismiss = null;
        DemandSurgeCard.Graphic graphic = null;
        DemandSurgeCard.ImpressionTracking impressionTracking = null;
        String strFromJson = null;
        List listFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                detailedContent = (DemandSurgeCard.DetailedContent) C46463b.m146338b(C46463b.m146339c(C37339a0.f143377a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                dismiss = (DemandSurgeCard.Dismiss) C46463b.m146338b(C46463b.m146340d(C37351b0.f143417a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                graphic = (DemandSurgeCard.Graphic) C46463b.m146338b(C46463b.m146339c(C37363c0.f143492a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                impressionTracking = (DemandSurgeCard.ImpressionTracking) C46463b.m146338b(C46463b.m146339c(C37375d0.f143552a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                listFromJson = C46463b.m146337a(C46463b.m146339c(C37387e0.f143576a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (listFromJson != null) {
            return new DemandSurgeCard(detailedContent, dismiss, graphic, impressionTracking, strFromJson, listFromJson);
        }
        C46471f.m146418a(reader, "secondaries");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DemandSurgeCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("detailedContent");
        C46463b.m146338b(C46463b.m146339c(C37339a0.f143377a, true)).toJson(writer, customScalarAdapters, value.getDetailedContent());
        writer.mo193593r0("dismiss");
        C46463b.m146338b(C46463b.m146340d(C37351b0.f143417a, false, 1, null)).toJson(writer, customScalarAdapters, value.getDismiss());
        writer.mo193593r0("graphic");
        C46463b.m146338b(C46463b.m146339c(C37363c0.f143492a, true)).toJson(writer, customScalarAdapters, value.getGraphic());
        writer.mo193593r0("impressionTracking");
        C46463b.m146338b(C46463b.m146339c(C37375d0.f143552a, true)).toJson(writer, customScalarAdapters, value.getImpressionTracking());
        writer.mo193593r0("primary");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("secondaries");
        C46463b.m146337a(C46463b.m146339c(C37387e0.f143576a, true)).toJson(writer, customScalarAdapters, value.m112558f());
    }
}
