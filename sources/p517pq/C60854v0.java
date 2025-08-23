package p517pq;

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
import org.jetbrains.annotations.NotNull;
import p517pq.JourneySummaryDetail;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: JourneySummaryDetailImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lpq/v0;", "Lma/a;", "Lpq/r0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lpq/r0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lpq/r0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pq.v0 */
/* loaded from: classes14.dex */
public final class C60854v0 implements InterfaceC46460a<JourneySummaryDetail> {

    /* renamed from: a */
    @NotNull
    public static final C60854v0 f242252a = new C60854v0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("basicFlightDetails", "differentDayArrival", "heading", "arrivalDayInformation");

    /* renamed from: c */
    public static final int f242254c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public JourneySummaryDetail fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List listFromJson = null;
        JourneySummaryDetail.DifferentDayArrival differentDayArrival = null;
        JourneySummaryDetail.Heading heading = null;
        String strFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                listFromJson = C46463b.m146337a(C46463b.m146340d(C60848s0.f242234a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                differentDayArrival = (JourneySummaryDetail.DifferentDayArrival) C46463b.m146338b(C46463b.m146340d(C60850t0.f242240a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                heading = (JourneySummaryDetail.Heading) C46463b.m146340d(C60852u0.f242246a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "basicFlightDetails");
            throw new KotlinNothingValueException();
        }
        if (heading == null) {
            C46471f.m146418a(reader, "heading");
            throw new KotlinNothingValueException();
        }
        if (strFromJson != null) {
            return new JourneySummaryDetail(listFromJson, differentDayArrival, heading, strFromJson);
        }
        C46471f.m146418a(reader, "arrivalDayInformation");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull JourneySummaryDetail value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("basicFlightDetails");
        C46463b.m146337a(C46463b.m146340d(C60848s0.f242234a, false, 1, null)).toJson(writer, customScalarAdapters, value.m190130b());
        writer.mo193593r0("differentDayArrival");
        C46463b.m146338b(C46463b.m146340d(C60850t0.f242240a, false, 1, null)).toJson(writer, customScalarAdapters, value.getDifferentDayArrival());
        writer.mo193593r0("heading");
        C46463b.m146340d(C60852u0.f242246a, false, 1, null).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("arrivalDayInformation");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getArrivalDayInformation());
    }
}
