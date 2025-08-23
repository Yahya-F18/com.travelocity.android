package p820zr;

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
import p786yr.AndroidSeatMapDetailsLoadedQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AndroidSeatMapDetailsLoadedQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lzr/r;", "Lma/a;", "Lyr/b$o;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lyr/b$o;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lyr/b$o;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zr.r */
/* loaded from: classes14.dex */
public final class C88442r implements InterfaceC46460a<AndroidSeatMapDetailsLoadedQuery.OnFlightsSeatSelectionToastMessages> {

    /* renamed from: a */
    @NotNull
    public static final C88442r f366089a = new C88442r();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("seatSelectionErrorMessage", "seatSelectionForTripMessage", "seatUnselectionErrorMessage", "seatUnselectionSuccessMessage", "selectSeatForNextTravelerMessage");

    /* renamed from: c */
    public static final int f366091c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AndroidSeatMapDetailsLoadedQuery.OnFlightsSeatSelectionToastMessages fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AndroidSeatMapDetailsLoadedQuery.SeatSelectionErrorMessage seatSelectionErrorMessage = null;
        AndroidSeatMapDetailsLoadedQuery.SeatSelectionForTripMessage seatSelectionForTripMessage = null;
        AndroidSeatMapDetailsLoadedQuery.SeatUnselectionErrorMessage seatUnselectionErrorMessage = null;
        AndroidSeatMapDetailsLoadedQuery.SeatUnselectionSuccessMessage seatUnselectionSuccessMessage = null;
        AndroidSeatMapDetailsLoadedQuery.SelectSeatForNextTravelerMessage selectSeatForNextTravelerMessage = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                seatSelectionErrorMessage = (AndroidSeatMapDetailsLoadedQuery.SeatSelectionErrorMessage) C46463b.m146339c(C88444t.f366095a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                seatSelectionForTripMessage = (AndroidSeatMapDetailsLoadedQuery.SeatSelectionForTripMessage) C46463b.m146339c(C88445u.f366098a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                seatUnselectionErrorMessage = (AndroidSeatMapDetailsLoadedQuery.SeatUnselectionErrorMessage) C46463b.m146339c(C88447w.f366104a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                seatUnselectionSuccessMessage = (AndroidSeatMapDetailsLoadedQuery.SeatUnselectionSuccessMessage) C46463b.m146338b(C46463b.m146339c(C88448x.f366107a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                selectSeatForNextTravelerMessage = (AndroidSeatMapDetailsLoadedQuery.SelectSeatForNextTravelerMessage) C46463b.m146339c(C88449y.f366110a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (seatSelectionErrorMessage == null) {
            C46471f.m146418a(reader, "seatSelectionErrorMessage");
            throw new KotlinNothingValueException();
        }
        if (seatSelectionForTripMessage == null) {
            C46471f.m146418a(reader, "seatSelectionForTripMessage");
            throw new KotlinNothingValueException();
        }
        if (seatUnselectionErrorMessage == null) {
            C46471f.m146418a(reader, "seatUnselectionErrorMessage");
            throw new KotlinNothingValueException();
        }
        if (selectSeatForNextTravelerMessage != null) {
            return new AndroidSeatMapDetailsLoadedQuery.OnFlightsSeatSelectionToastMessages(seatSelectionErrorMessage, seatSelectionForTripMessage, seatUnselectionErrorMessage, seatUnselectionSuccessMessage, selectSeatForNextTravelerMessage);
        }
        C46471f.m146418a(reader, "selectSeatForNextTravelerMessage");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AndroidSeatMapDetailsLoadedQuery.OnFlightsSeatSelectionToastMessages value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("seatSelectionErrorMessage");
        C46463b.m146339c(C88444t.f366095a, true).toJson(writer, customScalarAdapters, value.getSeatSelectionErrorMessage());
        writer.mo193593r0("seatSelectionForTripMessage");
        C46463b.m146339c(C88445u.f366098a, true).toJson(writer, customScalarAdapters, value.getSeatSelectionForTripMessage());
        writer.mo193593r0("seatUnselectionErrorMessage");
        C46463b.m146339c(C88447w.f366104a, true).toJson(writer, customScalarAdapters, value.getSeatUnselectionErrorMessage());
        writer.mo193593r0("seatUnselectionSuccessMessage");
        C46463b.m146338b(C46463b.m146339c(C88448x.f366107a, true)).toJson(writer, customScalarAdapters, value.getSeatUnselectionSuccessMessage());
        writer.mo193593r0("selectSeatForNextTravelerMessage");
        C46463b.m146339c(C88449y.f366110a, true).toJson(writer, customScalarAdapters, value.getSelectSeatForNextTravelerMessage());
    }
}
