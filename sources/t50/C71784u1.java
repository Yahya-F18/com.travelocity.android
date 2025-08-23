package t50;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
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
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import t50.TripsUIDatePickerAttributes;

/* compiled from: TripsUIDatePickerAttributesImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lt50/u1;", "Lma/a;", "Lt50/q1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lt50/q1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lt50/q1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t50.u1 */
/* loaded from: classes16.dex */
public final class C71784u1 implements InterfaceC46460a<TripsUIDatePickerAttributes> {

    /* renamed from: a */
    @NotNull
    public static final C71784u1 f287750a = new C71784u1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("analytics", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "daysBookableInAdvance", "endDate", "footerText", "itemType", "maxDateRange", "midnightBookingOffset", "minDateRange", "productId", "singleDateSelect", "startDate", "updateItemDatesPrimer");

    /* renamed from: c */
    public static final int f287752c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIDatePickerAttributes fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Integer num;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Integer numFromJson = null;
        Integer numFromJson2 = null;
        TripsUIDatePickerAttributes.Analytics analytics = null;
        String strFromJson = null;
        Integer numFromJson3 = null;
        TripsUIDatePickerAttributes.EndDate endDate = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        Boolean boolFromJson = null;
        Integer numFromJson4 = null;
        String strFromJson4 = null;
        TripsUIDatePickerAttributes.StartDate startDate = null;
        TripsUIDatePickerAttributes.UpdateItemDatesPrimer updateItemDatesPrimer = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    num = numFromJson2;
                    analytics = (TripsUIDatePickerAttributes.Analytics) C46463b.m146339c(C71766r1.f287663a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    num = numFromJson2;
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                    continue;
                case 3:
                    num = numFromJson2;
                    endDate = (TripsUIDatePickerAttributes.EndDate) C46463b.m146338b(C46463b.m146339c(C71772s1.f287693a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    num = numFromJson2;
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    num = numFromJson2;
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    numFromJson2 = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                    continue;
                case 7:
                    num = numFromJson2;
                    numFromJson4 = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    num = numFromJson2;
                    numFromJson3 = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    num = numFromJson2;
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    num = numFromJson2;
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    num = numFromJson2;
                    startDate = (TripsUIDatePickerAttributes.StartDate) C46463b.m146338b(C46463b.m146339c(C71778t1.f287719a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 12:
                    num = numFromJson2;
                    updateItemDatesPrimer = (TripsUIDatePickerAttributes.UpdateItemDatesPrimer) C46463b.m146339c(C71790v1.f287768a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    Integer num2 = numFromJson2;
                    if (analytics == null) {
                        C46471f.m146418a(reader, "analytics");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT);
                        throw new KotlinNothingValueException();
                    }
                    if (numFromJson == null) {
                        C46471f.m146418a(reader, "daysBookableInAdvance");
                        throw new KotlinNothingValueException();
                    }
                    Integer num3 = numFromJson3;
                    int iIntValue = numFromJson.intValue();
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "itemType");
                        throw new KotlinNothingValueException();
                    }
                    if (num2 == null) {
                        C46471f.m146418a(reader, "maxDateRange");
                        throw new KotlinNothingValueException();
                    }
                    Boolean bool = boolFromJson;
                    int iIntValue2 = num2.intValue();
                    if (num3 == null) {
                        C46471f.m146418a(reader, "minDateRange");
                        throw new KotlinNothingValueException();
                    }
                    int iIntValue3 = num3.intValue();
                    if (bool == null) {
                        C46471f.m146418a(reader, "singleDateSelect");
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue = bool.booleanValue();
                    if (updateItemDatesPrimer != null) {
                        return new TripsUIDatePickerAttributes(analytics, strFromJson, iIntValue, endDate, strFromJson2, strFromJson3, iIntValue2, numFromJson4, iIntValue3, strFromJson4, zBooleanValue, startDate, updateItemDatesPrimer);
                    }
                    C46471f.m146418a(reader, "updateItemDatesPrimer");
                    throw new KotlinNothingValueException();
            }
            numFromJson2 = num;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIDatePickerAttributes value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("analytics");
        C46463b.m146339c(C71766r1.f287663a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0(MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT);
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getButtonText());
        writer.mo193593r0("daysBookableInAdvance");
        InterfaceC46460a<Integer> interfaceC46460a2 = C46463b.f186408b;
        interfaceC46460a2.toJson(writer, customScalarAdapters, Integer.valueOf(value.getDaysBookableInAdvance()));
        writer.mo193593r0("endDate");
        C46463b.m146338b(C46463b.m146339c(C71772s1.f287693a, true)).toJson(writer, customScalarAdapters, value.getEndDate());
        writer.mo193593r0("footerText");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getFooterText());
        writer.mo193593r0("itemType");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getItemType());
        writer.mo193593r0("maxDateRange");
        interfaceC46460a2.toJson(writer, customScalarAdapters, Integer.valueOf(value.getMaxDateRange()));
        writer.mo193593r0("midnightBookingOffset");
        C46463b.f186417k.toJson(writer, customScalarAdapters, value.getMidnightBookingOffset());
        writer.mo193593r0("minDateRange");
        interfaceC46460a2.toJson(writer, customScalarAdapters, Integer.valueOf(value.getMinDateRange()));
        writer.mo193593r0("productId");
        c46496r0.toJson(writer, customScalarAdapters, value.getProductId());
        writer.mo193593r0("singleDateSelect");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getSingleDateSelect()));
        writer.mo193593r0("startDate");
        C46463b.m146338b(C46463b.m146339c(C71778t1.f287719a, true)).toJson(writer, customScalarAdapters, value.getStartDate());
        writer.mo193593r0("updateItemDatesPrimer");
        C46463b.m146339c(C71790v1.f287768a, true).toJson(writer, customScalarAdapters, value.getUpdateItemDatesPrimer());
    }
}
