package db0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import db0.TripsUIScheduleItemContent;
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

/* compiled from: TripsUIScheduleItemContentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ldb0/t0;", "Lma/a;", "Ldb0/l0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ldb0/l0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ldb0/l0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: db0.t0 */
/* loaded from: classes16.dex */
public final class C21514t0 implements InterfaceC46460a<TripsUIScheduleItemContent> {

    /* renamed from: a */
    @NotNull
    public static final C21514t0 f74278a = new C21514t0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(OTUXParamsKeys.OT_UX_BUTTONS, "card", "date", "endTime", "startTime");

    /* renamed from: c */
    public static final int f74280c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIScheduleItemContent fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List listFromJson = null;
        TripsUIScheduleItemContent.Card card = null;
        TripsUIScheduleItemContent.Date date = null;
        TripsUIScheduleItemContent.EndTime endTime = null;
        TripsUIScheduleItemContent.StartTime startTime = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C21499o0.f74230a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                card = (TripsUIScheduleItemContent.Card) C46463b.m146339c(C21502p0.f74239a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                date = (TripsUIScheduleItemContent.Date) C46463b.m146339c(C21505q0.f74248a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                endTime = (TripsUIScheduleItemContent.EndTime) C46463b.m146338b(C46463b.m146339c(C21508r0.f74257a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                startTime = (TripsUIScheduleItemContent.StartTime) C46463b.m146339c(C21511s0.f74266a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, OTUXParamsKeys.OT_UX_BUTTONS);
            throw new KotlinNothingValueException();
        }
        if (card == null) {
            C46471f.m146418a(reader, "card");
            throw new KotlinNothingValueException();
        }
        if (date == null) {
            C46471f.m146418a(reader, "date");
            throw new KotlinNothingValueException();
        }
        if (startTime != null) {
            return new TripsUIScheduleItemContent(listFromJson, card, date, endTime, startTime);
        }
        C46471f.m146418a(reader, "startTime");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIScheduleItemContent value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(OTUXParamsKeys.OT_UX_BUTTONS);
        C46463b.m146337a(C46463b.m146339c(C21499o0.f74230a, true)).toJson(writer, customScalarAdapters, value.m63114a());
        writer.mo193593r0("card");
        C46463b.m146339c(C21502p0.f74239a, true).toJson(writer, customScalarAdapters, value.getCard());
        writer.mo193593r0("date");
        C46463b.m146339c(C21505q0.f74248a, true).toJson(writer, customScalarAdapters, value.getDate());
        writer.mo193593r0("endTime");
        C46463b.m146338b(C46463b.m146339c(C21508r0.f74257a, true)).toJson(writer, customScalarAdapters, value.getEndTime());
        writer.mo193593r0("startTime");
        C46463b.m146339c(C21511s0.f74266a, true).toJson(writer, customScalarAdapters, value.getStartTime());
    }
}
