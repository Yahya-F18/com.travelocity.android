package p707wk;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import md0.EnumC50819u3;
import nd0.C54531p;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityOffer;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ActivityOfferImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwk/g5;", "Lma/a;", "Lwk/f5;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwk/f5;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwk/f5;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wk.g5 */
/* loaded from: classes13.dex */
public final class C79682g5 implements InterfaceC46460a<ActivityOffer> {

    /* renamed from: a */
    @NotNull
    public static final C79682g5 f328859a = new C79682g5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("id", "promoId", "name", "description", "activityOfferMessages", "features", "hotelPickupAvailable", "maxTicketSelectionAllowed", "availableTime", "badges", "priceType", "count", "ticketTypes");

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0023. Please report as an issue. */
    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ActivityOffer fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Boolean bool;
        Boolean bool2;
        Integer num;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        ActivityOffer.ActivityOfferMessages activityOfferMessages = null;
        List listFromJson = null;
        Integer numFromJson = null;
        Integer numFromJson2 = null;
        ActivityOffer.AvailableTime availableTime = null;
        ActivityOffer.Badges badges = null;
        EnumC50819u3 enumC50819u3FromJson = null;
        List listFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    bool = boolFromJson;
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
                case 1:
                    bool = boolFromJson;
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
                case 2:
                    bool = boolFromJson;
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
                case 3:
                    bool = boolFromJson;
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
                case 4:
                    bool2 = boolFromJson;
                    num = numFromJson;
                    activityOfferMessages = (ActivityOffer.ActivityOfferMessages) C46463b.m146338b(C46463b.m146340d(C79696h5.f328910a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool2;
                    numFromJson = num;
                case 5:
                    bool = boolFromJson;
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C79738k5.f329064a, true)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
                case 6:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                case 7:
                    numFromJson2 = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                case 8:
                    bool2 = boolFromJson;
                    num = numFromJson;
                    availableTime = (ActivityOffer.AvailableTime) C46463b.m146340d(C79710i5.f328971a, false, 1, null).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool2;
                    numFromJson = num;
                case 9:
                    bool2 = boolFromJson;
                    num = numFromJson;
                    badges = (ActivityOffer.Badges) C46463b.m146338b(C46463b.m146340d(C79724j5.f329014a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool2;
                    numFromJson = num;
                case 10:
                    enumC50819u3FromJson = C54531p.f216931a.fromJson(reader, customScalarAdapters);
                case 11:
                    numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                case 12:
                    bool = boolFromJson;
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C79794o5.f329255a, true)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
            }
            Boolean bool3 = boolFromJson;
            if (strFromJson == null) {
                C46471f.m146418a(reader, "id");
                throw new KotlinNothingValueException();
            }
            if (strFromJson3 == null) {
                C46471f.m146418a(reader, "name");
                throw new KotlinNothingValueException();
            }
            if (listFromJson == null) {
                C46471f.m146418a(reader, "features");
                throw new KotlinNothingValueException();
            }
            if (bool3 == null) {
                C46471f.m146418a(reader, "hotelPickupAvailable");
                throw new KotlinNothingValueException();
            }
            Integer num2 = numFromJson;
            boolean zBooleanValue = bool3.booleanValue();
            if (availableTime == null) {
                C46471f.m146418a(reader, "availableTime");
                throw new KotlinNothingValueException();
            }
            if (enumC50819u3FromJson == null) {
                C46471f.m146418a(reader, "priceType");
                throw new KotlinNothingValueException();
            }
            if (num2 == null) {
                C46471f.m146418a(reader, "count");
                throw new KotlinNothingValueException();
            }
            int iIntValue = num2.intValue();
            if (listFromJson2 != null) {
                return new ActivityOffer(strFromJson, strFromJson2, strFromJson3, strFromJson4, activityOfferMessages, listFromJson, zBooleanValue, numFromJson2, availableTime, badges, enumC50819u3FromJson, iIntValue, listFromJson2);
            }
            C46471f.m146418a(reader, "ticketTypes");
            throw new KotlinNothingValueException();
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ActivityOffer value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("id");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0("promoId");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getPromoId());
        writer.mo193593r0("name");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getName());
        writer.mo193593r0("description");
        c46496r0.toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0("activityOfferMessages");
        C46463b.m146338b(C46463b.m146340d(C79696h5.f328910a, false, 1, null)).toJson(writer, customScalarAdapters, value.getActivityOfferMessages());
        writer.mo193593r0("features");
        C46463b.m146337a(C46463b.m146339c(C79738k5.f329064a, true)).toJson(writer, customScalarAdapters, value.m251222f());
        writer.mo193593r0("hotelPickupAvailable");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getHotelPickupAvailable()));
        writer.mo193593r0("maxTicketSelectionAllowed");
        C46463b.f186417k.toJson(writer, customScalarAdapters, value.getMaxTicketSelectionAllowed());
        writer.mo193593r0("availableTime");
        C46463b.m146340d(C79710i5.f328971a, false, 1, null).toJson(writer, customScalarAdapters, value.getAvailableTime());
        writer.mo193593r0("badges");
        C46463b.m146338b(C46463b.m146340d(C79724j5.f329014a, false, 1, null)).toJson(writer, customScalarAdapters, value.getBadges());
        writer.mo193593r0("priceType");
        C54531p.f216931a.toJson(writer, customScalarAdapters, value.getPriceType());
        writer.mo193593r0("count");
        C46463b.f186408b.toJson(writer, customScalarAdapters, Integer.valueOf(value.getCount()));
        writer.mo193593r0("ticketTypes");
        C46463b.m146337a(C46463b.m146339c(C79794o5.f329255a, true)).toJson(writer, customScalarAdapters, value.m251229m());
    }
}
