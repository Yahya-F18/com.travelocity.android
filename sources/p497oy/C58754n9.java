package p497oy;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingPriceSection;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: LodgingPriceSectionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Loy/n9;", "Lma/a;", "Loy/v8$q;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Loy/v8$q;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Loy/v8$q;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oy.n9 */
/* loaded from: classes15.dex */
public final class C58754n9 implements InterfaceC46460a<LodgingPriceSection.PriceSummary> {

    /* renamed from: a */
    @NotNull
    public static final C58754n9 f233630a = new C58754n9();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("displayMessagesV2", "optionsV2", "priceMessagingV2", "displayMessages", UrlParamsAndKeys.optionsParam, "priceMessaging", "reassuranceMessage");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LodgingPriceSection.PriceSummary fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List list = null;
        List list2 = null;
        List list3 = null;
        List list4 = null;
        List list5 = null;
        List list6 = null;
        LodgingPriceSection.ReassuranceMessage reassuranceMessage = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C58521a9.f232714a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C58665i9.f233300a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C58736m9.f233571a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    list4 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C58962z8.f234355a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    list5 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C58647h9.f233235a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    list6 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C58718l9.f233458a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    reassuranceMessage = (LodgingPriceSection.ReassuranceMessage) C46463b.m146338b(C46463b.m146339c(C58808q9.f233811a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    return new LodgingPriceSection.PriceSummary(list, list2, list3, list4, list5, list6, reassuranceMessage);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LodgingPriceSection.PriceSummary value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("displayMessagesV2");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C58521a9.f232714a, true))).toJson(writer, customScalarAdapters, value.m184295b());
        writer.mo193593r0("optionsV2");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C58665i9.f233300a, true))).toJson(writer, customScalarAdapters, value.m184297d());
        writer.mo193593r0("priceMessagingV2");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C58736m9.f233571a, true))).toJson(writer, customScalarAdapters, value.m184299f());
        writer.mo193593r0("displayMessages");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C58962z8.f234355a, false, 1, null))).toJson(writer, customScalarAdapters, value.m184294a());
        writer.mo193593r0(UrlParamsAndKeys.optionsParam);
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C58647h9.f233235a, false, 1, null))).toJson(writer, customScalarAdapters, value.m184296c());
        writer.mo193593r0("priceMessaging");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C58718l9.f233458a, false, 1, null))).toJson(writer, customScalarAdapters, value.m184298e());
        writer.mo193593r0("reassuranceMessage");
        C46463b.m146338b(C46463b.m146339c(C58808q9.f233811a, true)).toJson(writer, customScalarAdapters, value.getReassuranceMessage());
    }
}
