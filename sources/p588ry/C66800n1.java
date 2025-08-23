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
import p556qy.PropertyOffersQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import sy.C70702ml;
import sy.C70800p8;
import sy.C70813pl;
import sy.C70924sl;
import sy.C70974ty;
import sy.C70998ul;
import sy.C71077wq;
import sy.LodgingPriceInsight;
import sy.PropertyLevelMessagingSection;
import sy.PropertyLevelOffersCard;
import sy.PropertyLevelOffersMessage;
import sy.PropertyLevelTripSummary;
import sy.PropertyUnitCategorization;
import sy.SpaceDetailsFragment;
import sy.VipMessagingCardV2Fragment;
import sy.VipMessagingFragment;
import sy.VipPerksMessaging;
import sy.a00;
import sy.d00;
import sy.g00;

/* compiled from: PropertyOffersQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lry/n1;", "Lma/a;", "Lqy/j$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lqy/j$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lqy/j$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ry.n1 */
/* loaded from: classes15.dex */
public final class C66800n1 implements InterfaceC46460a<PropertyOffersQuery.PropertyOffers> {

    /* renamed from: a */
    @NotNull
    public static final C66800n1 f267570a = new C66800n1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "clickstreamEvents");

    /* renamed from: c */
    public static final int f267572c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertyOffersQuery.PropertyOffers fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        List listFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 1) {
                    break;
                }
                listFromJson = C46463b.m146337a(C46463b.f186407a).fromJson(reader, customScalarAdapters);
            }
        }
        reader.rewind();
        VipMessagingFragment vipMessagingFragmentFromJson = d00.f281823a.fromJson(reader, customScalarAdapters);
        reader.rewind();
        VipMessagingCardV2Fragment vipMessagingCardV2FragmentFromJson = a00.f281335a.fromJson(reader, customScalarAdapters);
        reader.rewind();
        PropertyLevelOffersMessage propertyLevelOffersMessageFromJson = C70924sl.f284383a.fromJson(reader, customScalarAdapters);
        reader.rewind();
        PropertyLevelMessagingSection propertyLevelMessagingSectionFromJson = C70702ml.f283264a.fromJson(reader, customScalarAdapters);
        reader.rewind();
        PropertyLevelOffersCard propertyLevelOffersCardFromJson = C70813pl.f283897a.fromJson(reader, customScalarAdapters);
        reader.rewind();
        PropertyLevelTripSummary propertyLevelTripSummaryFromJson = C70998ul.f284623a.fromJson(reader, customScalarAdapters);
        reader.rewind();
        SpaceDetailsFragment spaceDetailsFragmentFromJson = C70974ty.f284540a.fromJson(reader, customScalarAdapters);
        reader.rewind();
        PropertyUnitCategorization propertyUnitCategorizationFromJson = C71077wq.f284892a.fromJson(reader, customScalarAdapters);
        reader.rewind();
        VipPerksMessaging vipPerksMessagingFromJson = g00.f282224a.fromJson(reader, customScalarAdapters);
        reader.rewind();
        LodgingPriceInsight lodgingPriceInsightFromJson = C70800p8.f283831a.fromJson(reader, customScalarAdapters);
        if (strFromJson == null) {
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new PropertyOffersQuery.PropertyOffers(strFromJson, listFromJson, vipMessagingFragmentFromJson, vipMessagingCardV2FragmentFromJson, propertyLevelOffersMessageFromJson, propertyLevelMessagingSectionFromJson, propertyLevelOffersCardFromJson, propertyLevelTripSummaryFromJson, spaceDetailsFragmentFromJson, propertyUnitCategorizationFromJson, vipPerksMessagingFromJson, lodgingPriceInsightFromJson);
        }
        C46471f.m146418a(reader, "clickstreamEvents");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyOffersQuery.PropertyOffers value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("clickstreamEvents");
        C46463b.m146337a(interfaceC46460a).toJson(writer, customScalarAdapters, value.m197293a());
        d00.f281823a.toJson(writer, customScalarAdapters, value.getVipMessagingFragment());
        a00.f281335a.toJson(writer, customScalarAdapters, value.getVipMessagingCardV2Fragment());
        C70924sl.f284383a.toJson(writer, customScalarAdapters, value.getPropertyLevelOffersMessage());
        C70702ml.f283264a.toJson(writer, customScalarAdapters, value.getPropertyLevelMessagingSection());
        C70813pl.f283897a.toJson(writer, customScalarAdapters, value.getPropertyLevelOffersCard());
        C70998ul.f284623a.toJson(writer, customScalarAdapters, value.getPropertyLevelTripSummary());
        C70974ty.f284540a.toJson(writer, customScalarAdapters, value.getSpaceDetailsFragment());
        C71077wq.f284892a.toJson(writer, customScalarAdapters, value.getPropertyUnitCategorization());
        g00.f282224a.toJson(writer, customScalarAdapters, value.getVipPerksMessaging());
        C70800p8.f283831a.toJson(writer, customScalarAdapters, value.getLodgingPriceInsight());
    }
}
