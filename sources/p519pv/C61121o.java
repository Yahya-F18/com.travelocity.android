package p519pv;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46496r0;
import ma.InterfaceC46460a;
import nd0.C54504o9;
import org.jetbrains.annotations.NotNull;
import p519pv.LodgingEgdsStandardMessagingCard;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: LodgingEgdsStandardMessagingCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lpv/o;", "Lma/a;", "Lpv/c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lpv/c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lpv/c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pv.o */
/* loaded from: classes15.dex */
public final class C61121o implements InterfaceC46460a<LodgingEgdsStandardMessagingCard> {

    /* renamed from: a */
    @NotNull
    public static final C61121o f243132a = new C61121o();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("egdsElementId", GrowthMobileProviderImpl.MESSAGE, "heading", "cardGraphic", OTUXParamsKeys.OT_UX_LINKS, OTUXParamsKeys.OT_UX_BUTTONS, "impressionTracking", "dismiss", "themeProvider", "background", "themes");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LodgingEgdsStandardMessagingCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        LodgingEgdsStandardMessagingCard.CardGraphic cardGraphic = null;
        List list = null;
        List list2 = null;
        LodgingEgdsStandardMessagingCard.ImpressionTracking impressionTracking = null;
        LodgingEgdsStandardMessagingCard.Dismiss dismiss = null;
        LodgingEgdsStandardMessagingCard.ThemeProvider themeProvider = null;
        String strFromJson4 = null;
        List list3 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    cardGraphic = (LodgingEgdsStandardMessagingCard.CardGraphic) C46463b.m146338b(C46463b.m146339c(C61105k.f243085a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C61117n.f243124a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C61093h.f243061a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    impressionTracking = (LodgingEgdsStandardMessagingCard.ImpressionTracking) C46463b.m146338b(C46463b.m146339c(C61113m.f243105a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    dismiss = (LodgingEgdsStandardMessagingCard.Dismiss) C46463b.m146338b(C46463b.m146340d(C61109l.f243093a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    themeProvider = (LodgingEgdsStandardMessagingCard.ThemeProvider) C46463b.m146338b(C46463b.m146339c(C61137s.f243188a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C54504o9.f216904a)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson2 != null) {
                        return new LodgingEgdsStandardMessagingCard(strFromJson, strFromJson2, strFromJson3, cardGraphic, list, list2, impressionTracking, dismiss, themeProvider, strFromJson4, list3);
                    }
                    C46471f.m146418a(reader, GrowthMobileProviderImpl.MESSAGE);
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LodgingEgdsStandardMessagingCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("egdsElementId");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getEgdsElementId());
        writer.mo193593r0(GrowthMobileProviderImpl.MESSAGE);
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getMessage());
        writer.mo193593r0("heading");
        c46496r0.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("cardGraphic");
        C46463b.m146338b(C46463b.m146339c(C61105k.f243085a, true)).toJson(writer, customScalarAdapters, value.getCardGraphic());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_LINKS);
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C61117n.f243124a, false, 1, null))).toJson(writer, customScalarAdapters, value.m190752h());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_BUTTONS);
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C61093h.f243061a, true))).toJson(writer, customScalarAdapters, value.m190746b());
        writer.mo193593r0("impressionTracking");
        C46463b.m146338b(C46463b.m146339c(C61113m.f243105a, true)).toJson(writer, customScalarAdapters, value.getImpressionTracking());
        writer.mo193593r0("dismiss");
        C46463b.m146338b(C46463b.m146340d(C61109l.f243093a, false, 1, null)).toJson(writer, customScalarAdapters, value.getDismiss());
        writer.mo193593r0("themeProvider");
        C46463b.m146338b(C46463b.m146339c(C61137s.f243188a, true)).toJson(writer, customScalarAdapters, value.getThemeProvider());
        writer.mo193593r0("background");
        c46496r0.toJson(writer, customScalarAdapters, value.getBackground());
        writer.mo193593r0("themes");
        C46463b.m146338b(C46463b.m146337a(C54504o9.f216904a)).toJson(writer, customScalarAdapters, value.m190755k());
    }
}
