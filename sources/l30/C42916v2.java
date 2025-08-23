package l30;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import l30.TravellerSearchSummary;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: TravellerSearchSummaryImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ll30/v2;", "Lma/a;", "Ll30/l2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ll30/l2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ll30/l2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l30.v2 */
/* loaded from: classes15.dex */
public final class C42916v2 implements InterfaceC46460a<TravellerSearchSummary> {

    /* renamed from: a */
    @NotNull
    public static final C42916v2 f171070a = new C42916v2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("heading", "subHeading", "description", "highlightedText", "travellerSearchFeedback", "items", "itemSummary");

    /* renamed from: c */
    public static final int f171072c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TravellerSearchSummary fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        TravellerSearchSummary.Description description = null;
        TravellerSearchSummary.HighlightedText highlightedText = null;
        TravellerSearchSummary.TravellerSearchFeedback travellerSearchFeedback = null;
        List list = null;
        TravellerSearchSummary.ItemSummary itemSummary = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    description = (TravellerSearchSummary.Description) C46463b.m146338b(C46463b.m146340d(C42880m2.f170920a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    highlightedText = (TravellerSearchSummary.HighlightedText) C46463b.m146339c(C42888o2.f170944a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    travellerSearchFeedback = (TravellerSearchSummary.TravellerSearchFeedback) C46463b.m146338b(C46463b.m146340d(C42908t2.f171017a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C42892p2.f170959a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    itemSummary = (TravellerSearchSummary.ItemSummary) C46463b.m146338b(C46463b.m146339c(C42896q2.f170971a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (highlightedText != null) {
                        return new TravellerSearchSummary(strFromJson, strFromJson2, description, highlightedText, travellerSearchFeedback, list, itemSummary);
                    }
                    C46471f.m146418a(reader, "highlightedText");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TravellerSearchSummary value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("heading");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("subHeading");
        c46496r0.toJson(writer, customScalarAdapters, value.getSubHeading());
        writer.mo193593r0("description");
        C46463b.m146338b(C46463b.m146340d(C42880m2.f170920a, false, 1, null)).toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0("highlightedText");
        C46463b.m146339c(C42888o2.f170944a, true).toJson(writer, customScalarAdapters, value.getHighlightedText());
        writer.mo193593r0("travellerSearchFeedback");
        C46463b.m146338b(C46463b.m146340d(C42908t2.f171017a, false, 1, null)).toJson(writer, customScalarAdapters, value.getTravellerSearchFeedback());
        writer.mo193593r0("items");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C42892p2.f170959a, true))).toJson(writer, customScalarAdapters, value.m135241e());
        writer.mo193593r0("itemSummary");
        C46463b.m146338b(C46463b.m146339c(C42896q2.f170971a, true)).toJson(writer, customScalarAdapters, value.getItemSummary());
    }
}
