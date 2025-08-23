package s30;

import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import md0.cr3;
import md0.xx1;
import nd0.C54414lu;
import nd0.C54440mj;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import s30.TripsUnsaveItemFromTripAction;

/* compiled from: TripsUnsaveItemFromTripActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ls30/to;", "Lma/a;", "Ls30/po;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ls30/po;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ls30/po;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.to */
/* loaded from: classes16.dex */
public final class C67719to implements InterfaceC46460a<TripsUnsaveItemFromTripAction> {

    /* renamed from: a */
    @NotNull
    public static final C67719to f270792a = new C67719to();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(CarConstants.KEY_LINE_OF_BUSINESS, "tripItem", Constants.HOTEL_FILTER_ACCESSIBILITY, "emitSignals", "tripEntity");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUnsaveItemFromTripAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        xx1 xx1VarFromJson = null;
        TripsUnsaveItemFromTripAction.TripItem tripItem = null;
        TripsUnsaveItemFromTripAction.Accessibility accessibility = null;
        List list = null;
        cr3 cr3VarFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                xx1VarFromJson = C54440mj.f216839a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                tripItem = (TripsUnsaveItemFromTripAction.TripItem) C46463b.m146340d(C67692so.f270711a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                accessibility = (TripsUnsaveItemFromTripAction.Accessibility) C46463b.m146338b(C46463b.m146340d(C67638qo.f270548a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C67665ro.f270622a, true))).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                cr3VarFromJson = C54414lu.f216812a.fromJson(reader, customScalarAdapters);
            }
        }
        if (xx1VarFromJson == null) {
            C46471f.m146418a(reader, CarConstants.KEY_LINE_OF_BUSINESS);
            throw new KotlinNothingValueException();
        }
        if (tripItem == null) {
            C46471f.m146418a(reader, "tripItem");
            throw new KotlinNothingValueException();
        }
        if (cr3VarFromJson != null) {
            return new TripsUnsaveItemFromTripAction(xx1VarFromJson, tripItem, accessibility, list, cr3VarFromJson);
        }
        C46471f.m146418a(reader, "tripEntity");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUnsaveItemFromTripAction value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(CarConstants.KEY_LINE_OF_BUSINESS);
        C54440mj.f216839a.toJson(writer, customScalarAdapters, value.getLineOfBusiness());
        writer.mo193593r0("tripItem");
        C46463b.m146340d(C67692so.f270711a, false, 1, null).toJson(writer, customScalarAdapters, value.getTripItem());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.m146338b(C46463b.m146340d(C67638qo.f270548a, false, 1, null)).toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("emitSignals");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C67665ro.f270622a, true))).toJson(writer, customScalarAdapters, value.m212165b());
        writer.mo193593r0("tripEntity");
        C54414lu.f216812a.toJson(writer, customScalarAdapters, value.getTripEntity());
    }
}
