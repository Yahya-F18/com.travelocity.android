package sy;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46496r0;
import ma.InterfaceC46460a;
import md0.an3;
import nd0.C54635rt;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import sy.PropertyPriceOnPropertyOffers;

/* compiled from: PropertyPriceOnPropertyOffersImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsy/bn;", "Lma/a;", "Lsy/wm;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsy/wm;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsy/wm;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.bn */
/* loaded from: classes15.dex */
public final class C70295bn implements InterfaceC46460a<PropertyPriceOnPropertyOffers> {

    /* renamed from: a */
    @NotNull
    public static final C70295bn f281600a = new C70295bn();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(UrlParamsAndKeys.optionsParam, "lead", "roomNightMessage", "strikeOut", "displayMessages", "multiItemPriceToken", "strikeOutType", "total", "priceMessaging", "reassuranceMessage");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertyPriceOnPropertyOffers fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List list = null;
        PropertyPriceOnPropertyOffers.Lead lead = null;
        String strFromJson = null;
        PropertyPriceOnPropertyOffers.StrikeOut strikeOut = null;
        List list2 = null;
        String strFromJson2 = null;
        an3 an3Var = null;
        PropertyPriceOnPropertyOffers.Total total = null;
        List list3 = null;
        PropertyPriceOnPropertyOffers.ReassuranceMessage reassuranceMessage = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C71184zm.f285257a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    lead = (PropertyPriceOnPropertyOffers.Lead) C46463b.m146338b(C46463b.m146339c(C71147ym.f285111a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strikeOut = (PropertyPriceOnPropertyOffers.StrikeOut) C46463b.m146338b(C46463b.m146339c(C70368dn.f281922a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C71110xm.f284995a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    an3Var = (an3) C46463b.m146338b(C54635rt.f217035a).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    total = (PropertyPriceOnPropertyOffers.Total) C46463b.m146338b(C46463b.m146340d(C70405en.f282026a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C70257an.f281455a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    reassuranceMessage = (PropertyPriceOnPropertyOffers.ReassuranceMessage) C46463b.m146338b(C46463b.m146339c(C70331cn.f281776a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    return new PropertyPriceOnPropertyOffers(list, lead, strFromJson, strikeOut, list2, strFromJson2, an3Var, total, list3, reassuranceMessage);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyPriceOnPropertyOffers value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(UrlParamsAndKeys.optionsParam);
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C71184zm.f285257a, true))).toJson(writer, customScalarAdapters, value.m222378d());
        writer.mo193593r0("lead");
        C46463b.m146338b(C46463b.m146339c(C71147ym.f285111a, true)).toJson(writer, customScalarAdapters, value.getLead());
        writer.mo193593r0("roomNightMessage");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getRoomNightMessage());
        writer.mo193593r0("strikeOut");
        C46463b.m146338b(C46463b.m146339c(C70368dn.f281922a, true)).toJson(writer, customScalarAdapters, value.getStrikeOut());
        writer.mo193593r0("displayMessages");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C71110xm.f284995a, true))).toJson(writer, customScalarAdapters, value.m222375a());
        writer.mo193593r0("multiItemPriceToken");
        c46496r0.toJson(writer, customScalarAdapters, value.getMultiItemPriceToken());
        writer.mo193593r0("strikeOutType");
        C46463b.m146338b(C54635rt.f217035a).toJson(writer, customScalarAdapters, value.getStrikeOutType());
        writer.mo193593r0("total");
        C46463b.m146338b(C46463b.m146340d(C70405en.f282026a, false, 1, null)).toJson(writer, customScalarAdapters, value.getTotal());
        writer.mo193593r0("priceMessaging");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C70257an.f281455a, true))).toJson(writer, customScalarAdapters, value.m222379e());
        writer.mo193593r0("reassuranceMessage");
        C46463b.m146338b(C46463b.m146339c(C70331cn.f281776a, true)).toJson(writer, customScalarAdapters, value.getReassuranceMessage());
    }
}
