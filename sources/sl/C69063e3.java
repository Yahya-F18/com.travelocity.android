package sl;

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
import p579rl.CarDropOffSearchQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CarDropOffSearchQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsl/e3;", "Lma/a;", "Lrl/b$e;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lrl/b$e;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lrl/b$e;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sl.e3 */
/* loaded from: classes14.dex */
public final class C69063e3 implements InterfaceC46460a<CarDropOffSearchQuery.CarDropOffSearch> {

    /* renamed from: a */
    @NotNull
    public static final C69063e3 f276991a = new C69063e3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("carDropOffTitle", "carDropOffOfferCardTitle", "carDropOffOfferCard", "map", "shareFeedbackAction");

    /* renamed from: c */
    public static final int f276993c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CarDropOffSearchQuery.CarDropOffSearch fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CarDropOffSearchQuery.CarDropOffTitle carDropOffTitle = null;
        String strFromJson = null;
        List listFromJson = null;
        CarDropOffSearchQuery.Map map = null;
        CarDropOffSearchQuery.ShareFeedbackAction shareFeedbackAction = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                carDropOffTitle = (CarDropOffSearchQuery.CarDropOffTitle) C46463b.m146340d(C69070f3.f277012a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                listFromJson = C46463b.m146337a(C46463b.m146340d(C69056d3.f276970a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                map = (CarDropOffSearchQuery.Map) C46463b.m146338b(C46463b.m146339c(C69137q3.f277211a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                shareFeedbackAction = (CarDropOffSearchQuery.ShareFeedbackAction) C46463b.m146338b(C46463b.m146340d(C69155t3.f277265a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
        }
        if (carDropOffTitle == null) {
            C46471f.m146418a(reader, "carDropOffTitle");
            throw new KotlinNothingValueException();
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "carDropOffOfferCardTitle");
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new CarDropOffSearchQuery.CarDropOffSearch(carDropOffTitle, strFromJson, listFromJson, map, shareFeedbackAction);
        }
        C46471f.m146418a(reader, "carDropOffOfferCard");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CarDropOffSearchQuery.CarDropOffSearch value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("carDropOffTitle");
        C46463b.m146340d(C69070f3.f277012a, false, 1, null).toJson(writer, customScalarAdapters, value.getCarDropOffTitle());
        writer.mo193593r0("carDropOffOfferCardTitle");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getCarDropOffOfferCardTitle());
        writer.mo193593r0("carDropOffOfferCard");
        C46463b.m146337a(C46463b.m146340d(C69056d3.f276970a, false, 1, null)).toJson(writer, customScalarAdapters, value.m205654a());
        writer.mo193593r0("map");
        C46463b.m146338b(C46463b.m146339c(C69137q3.f277211a, true)).toJson(writer, customScalarAdapters, value.getMap());
        writer.mo193593r0("shareFeedbackAction");
        C46463b.m146338b(C46463b.m146340d(C69155t3.f277265a, false, 1, null)).toJson(writer, customScalarAdapters, value.getShareFeedbackAction());
    }
}
