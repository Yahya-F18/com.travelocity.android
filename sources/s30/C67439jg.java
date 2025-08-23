package s30;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import s30.TripsOpenChangeDatesDatePickerAction;

/* compiled from: TripsOpenChangeDatesDatePickerActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ls30/jg;", "Lma/a;", "Ls30/eg$e;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ls30/eg$e;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ls30/eg$e;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.jg */
/* loaded from: classes16.dex */
public final class C67439jg implements InterfaceC46460a<TripsOpenChangeDatesDatePickerAction.OnTripsDatePickerAttributes> {

    /* renamed from: a */
    @NotNull
    public static final C67439jg f269894a = new C67439jg();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("changeDatesAction", "itemDates", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "daysBookableInAdvance", "midnightBookingOffset", "maxDateRange", "minDateRange");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsOpenChangeDatesDatePickerAction.OnTripsDatePickerAttributes fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Integer num;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Integer numFromJson = null;
        TripsOpenChangeDatesDatePickerAction.ChangeDatesAction changeDatesAction = null;
        TripsOpenChangeDatesDatePickerAction.ItemDates itemDates = null;
        String strFromJson = null;
        Integer numFromJson2 = null;
        Integer numFromJson3 = null;
        Integer numFromJson4 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    num = numFromJson;
                    changeDatesAction = (TripsOpenChangeDatesDatePickerAction.ChangeDatesAction) C46463b.m146339c(C67356gg.f269579a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    num = numFromJson;
                    itemDates = (TripsOpenChangeDatesDatePickerAction.ItemDates) C46463b.m146340d(C67411ig.f269767a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    num = numFromJson;
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                    continue;
                case 4:
                    num = numFromJson;
                    numFromJson3 = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    num = numFromJson;
                    numFromJson2 = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    num = numFromJson;
                    numFromJson4 = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    Integer num2 = numFromJson;
                    if (changeDatesAction == null) {
                        C46471f.m146418a(reader, "changeDatesAction");
                        throw new KotlinNothingValueException();
                    }
                    if (itemDates == null) {
                        C46471f.m146418a(reader, "itemDates");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT);
                        throw new KotlinNothingValueException();
                    }
                    if (num2 == null) {
                        C46471f.m146418a(reader, "daysBookableInAdvance");
                        throw new KotlinNothingValueException();
                    }
                    Integer num3 = numFromJson2;
                    int iIntValue = num2.intValue();
                    if (num3 == null) {
                        C46471f.m146418a(reader, "maxDateRange");
                        throw new KotlinNothingValueException();
                    }
                    Integer num4 = numFromJson4;
                    int iIntValue2 = num3.intValue();
                    if (num4 != null) {
                        return new TripsOpenChangeDatesDatePickerAction.OnTripsDatePickerAttributes(changeDatesAction, itemDates, strFromJson, iIntValue, numFromJson3, iIntValue2, num4.intValue());
                    }
                    C46471f.m146418a(reader, "minDateRange");
                    throw new KotlinNothingValueException();
            }
            numFromJson = num;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsOpenChangeDatesDatePickerAction.OnTripsDatePickerAttributes value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("changeDatesAction");
        C46463b.m146339c(C67356gg.f269579a, true).toJson(writer, customScalarAdapters, value.getChangeDatesAction());
        writer.mo193593r0("itemDates");
        C46463b.m146340d(C67411ig.f269767a, false, 1, null).toJson(writer, customScalarAdapters, value.getItemDates());
        writer.mo193593r0(MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT);
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getButtonText());
        writer.mo193593r0("daysBookableInAdvance");
        InterfaceC46460a<Integer> interfaceC46460a = C46463b.f186408b;
        interfaceC46460a.toJson(writer, customScalarAdapters, Integer.valueOf(value.getDaysBookableInAdvance()));
        writer.mo193593r0("midnightBookingOffset");
        C46463b.f186417k.toJson(writer, customScalarAdapters, value.getMidnightBookingOffset());
        writer.mo193593r0("maxDateRange");
        interfaceC46460a.toJson(writer, customScalarAdapters, Integer.valueOf(value.getMaxDateRange()));
        writer.mo193593r0("minDateRange");
        interfaceC46460a.toJson(writer, customScalarAdapters, Integer.valueOf(value.getMinDateRange()));
    }
}
