package ja0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ja0.TripsUITripListFullBleedImageCard;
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

/* compiled from: TripsUITripListFullBleedImageCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lja0/g0;", "Lma/a;", "Lja0/y;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lja0/y;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lja0/y;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ja0.g0 */
/* loaded from: classes16.dex */
public final class C36325g0 implements InterfaceC46460a<TripsUITripListFullBleedImageCard> {

    /* renamed from: a */
    @NotNull
    public static final C36325g0 f139428a = new C36325g0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("accessibilityText", "primaryText", "background", "badge", "cardAction", "enrichedSecondariesText", "floatingButtons", "impressionAnalytics", "productTypes");

    /* renamed from: c */
    public static final int f139430c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUITripListFullBleedImageCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        TripsUITripListFullBleedImageCard.Background background = null;
        TripsUITripListFullBleedImageCard.Badge badge = null;
        TripsUITripListFullBleedImageCard.CardAction cardAction = null;
        List listFromJson = null;
        List list = null;
        TripsUITripListFullBleedImageCard.ImpressionAnalytics impressionAnalytics = null;
        List listFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    background = (TripsUITripListFullBleedImageCard.Background) C46463b.m146338b(C46463b.m146339c(C36347z.f139528a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    badge = (TripsUITripListFullBleedImageCard.Badge) C46463b.m146338b(C46463b.m146339c(C36313a0.f139386a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    cardAction = (TripsUITripListFullBleedImageCard.CardAction) C46463b.m146339c(C36315b0.f139392a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C36317c0.f139404a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C36319d0.f139410a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    impressionAnalytics = (TripsUITripListFullBleedImageCard.ImpressionAnalytics) C46463b.m146338b(C46463b.m146339c(C36321e0.f139416a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C36323f0.f139422a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "accessibilityText");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "primaryText");
                        throw new KotlinNothingValueException();
                    }
                    if (cardAction == null) {
                        C46471f.m146418a(reader, "cardAction");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "enrichedSecondariesText");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 != null) {
                        return new TripsUITripListFullBleedImageCard(strFromJson, strFromJson2, background, badge, cardAction, listFromJson, list, impressionAnalytics, listFromJson2);
                    }
                    C46471f.m146418a(reader, "productTypes");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUITripListFullBleedImageCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("accessibilityText");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getAccessibilityText());
        writer.mo193593r0("primaryText");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getPrimaryText());
        writer.mo193593r0("background");
        C46463b.m146338b(C46463b.m146339c(C36347z.f139528a, true)).toJson(writer, customScalarAdapters, value.getBackground());
        writer.mo193593r0("badge");
        C46463b.m146338b(C46463b.m146339c(C36313a0.f139386a, true)).toJson(writer, customScalarAdapters, value.getBadge());
        writer.mo193593r0("cardAction");
        C46463b.m146339c(C36315b0.f139392a, true).toJson(writer, customScalarAdapters, value.getCardAction());
        writer.mo193593r0("enrichedSecondariesText");
        C46463b.m146337a(C46463b.m146339c(C36317c0.f139404a, true)).toJson(writer, customScalarAdapters, value.m108708e());
        writer.mo193593r0("floatingButtons");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C36319d0.f139410a, true))).toJson(writer, customScalarAdapters, value.m108709f());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146339c(C36321e0.f139416a, true)).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("productTypes");
        C46463b.m146337a(C46463b.m146339c(C36323f0.f139422a, true)).toJson(writer, customScalarAdapters, value.m108712i());
    }
}
