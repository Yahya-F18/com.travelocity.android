package p588ry;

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
import p556qy.LodgingCheaperDatesQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: LodgingCheaperDatesQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lry/h0;", "Lma/a;", "Lqy/f$b;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lqy/f$b;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lqy/f$b;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ry.h0 */
/* loaded from: classes15.dex */
public final class C66769h0 implements InterfaceC46460a<LodgingCheaperDatesQuery.CheaperDates> {

    /* renamed from: a */
    @NotNull
    public static final C66769h0 f267489a = new C66769h0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("title", "cheaperDatesCarouselContainer", "contents", "infoIconAnalytics", "infoTrigger", "presentedAnalytics", "shoppingInvokeFunctionParams", "shoppingJoinListContainer");

    /* renamed from: c */
    public static final int f267491c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LodgingCheaperDatesQuery.CheaperDates fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        LodgingCheaperDatesQuery.CheaperDatesCarouselContainer cheaperDatesCarouselContainer = null;
        List list = null;
        String str = null;
        LodgingCheaperDatesQuery.InfoTrigger infoTrigger = null;
        String strFromJson2 = null;
        List list2 = null;
        LodgingCheaperDatesQuery.ShoppingJoinListContainer shoppingJoinListContainer = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    cheaperDatesCarouselContainer = (LodgingCheaperDatesQuery.CheaperDatesCarouselContainer) C46463b.m146338b(C46463b.m146340d(C66774i0.f267500a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C66784k0.f267526a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    str = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    infoTrigger = (LodgingCheaperDatesQuery.InfoTrigger) C46463b.m146338b(C46463b.m146340d(C66804o0.f267580a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C66823s0.f267633a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    shoppingJoinListContainer = (LodgingCheaperDatesQuery.ShoppingJoinListContainer) C46463b.m146338b(C46463b.m146339c(C66827t0.f267643a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson2 != null) {
                        return new LodgingCheaperDatesQuery.CheaperDates(strFromJson, cheaperDatesCarouselContainer, list, str, infoTrigger, strFromJson2, list2, shoppingJoinListContainer);
                    }
                    C46471f.m146418a(reader, "presentedAnalytics");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LodgingCheaperDatesQuery.CheaperDates value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("title");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("cheaperDatesCarouselContainer");
        C46463b.m146338b(C46463b.m146340d(C66774i0.f267500a, false, 1, null)).toJson(writer, customScalarAdapters, value.getCheaperDatesCarouselContainer());
        writer.mo193593r0("contents");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C66784k0.f267526a, false, 1, null))).toJson(writer, customScalarAdapters, value.m197185b());
        writer.mo193593r0("infoIconAnalytics");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        C46463b.m146338b(interfaceC46460a).toJson(writer, customScalarAdapters, value.getInfoIconAnalytics());
        writer.mo193593r0("infoTrigger");
        C46463b.m146338b(C46463b.m146340d(C66804o0.f267580a, false, 1, null)).toJson(writer, customScalarAdapters, value.getInfoTrigger());
        writer.mo193593r0("presentedAnalytics");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getPresentedAnalytics());
        writer.mo193593r0("shoppingInvokeFunctionParams");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C66823s0.f267633a, true))).toJson(writer, customScalarAdapters, value.m197189f());
        writer.mo193593r0("shoppingJoinListContainer");
        C46463b.m146338b(C46463b.m146339c(C66827t0.f267643a, true)).toJson(writer, customScalarAdapters, value.getShoppingJoinListContainer());
    }
}
