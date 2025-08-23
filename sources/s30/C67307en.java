package s30;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import s30.TripsSlimCard;

/* compiled from: TripsSlimCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ls30/en;", "Lma/a;", "Ls30/qm;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ls30/qm;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ls30/qm;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.en */
/* loaded from: classes16.dex */
public final class C67307en implements InterfaceC46460a<TripsSlimCard> {

    /* renamed from: a */
    @NotNull
    public static final C67307en f269318a = new C67307en();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("primary", "secondaries", "slimCardSubTexts", Constants.HOTEL_FILTER_ACCESSIBILITY, "graphic", "action", "dismissAction", "cardId", "impressionTracking");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsSlimCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        List list = null;
        List list2 = null;
        TripsSlimCard.Accessibility accessibility = null;
        TripsSlimCard.Graphic graphic = null;
        TripsSlimCard.Action action = null;
        TripsSlimCard.DismissAction dismissAction = null;
        String strFromJson2 = null;
        TripsSlimCard.ImpressionTracking impressionTracking = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C67280dn.f269210a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    accessibility = (TripsSlimCard.Accessibility) C46463b.m146338b(C46463b.m146340d(C67771vm.f271059a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    graphic = (TripsSlimCard.Graphic) C46463b.m146338b(C46463b.m146339c(C67852ym.f271292a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    action = (TripsSlimCard.Action) C46463b.m146338b(C46463b.m146339c(C67798wm.f271155a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    dismissAction = (TripsSlimCard.DismissAction) C46463b.m146338b(C46463b.m146339c(C67825xm.f271224a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    impressionTracking = (TripsSlimCard.ImpressionTracking) C46463b.m146338b(C46463b.m146339c(C67879zm.f271398a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    return new TripsSlimCard(strFromJson, list, list2, accessibility, graphic, action, dismissAction, strFromJson2, impressionTracking);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsSlimCard value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("primary");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("secondaries");
        C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).toJson(writer, customScalarAdapters, value.m212234h());
        writer.mo193593r0("slimCardSubTexts");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C67280dn.f269210a, true))).toJson(writer, customScalarAdapters, value.m212235i());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.m146338b(C46463b.m146340d(C67771vm.f271059a, false, 1, null)).toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("graphic");
        C46463b.m146338b(C46463b.m146339c(C67852ym.f271292a, true)).toJson(writer, customScalarAdapters, value.getGraphic());
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C67798wm.f271155a, true)).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("dismissAction");
        C46463b.m146338b(C46463b.m146339c(C67825xm.f271224a, true)).toJson(writer, customScalarAdapters, value.getDismissAction());
        writer.mo193593r0("cardId");
        c46496r0.toJson(writer, customScalarAdapters, value.getCardId());
        writer.mo193593r0("impressionTracking");
        C46463b.m146338b(C46463b.m146339c(C67879zm.f271398a, true)).toJson(writer, customScalarAdapters, value.getImpressionTracking());
    }
}
