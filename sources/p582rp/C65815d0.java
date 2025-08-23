package p582rp;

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
import p582rp.FlightsSeatSelectionFooterFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsSeatSelectionFooterFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lrp/d0;", "Lma/a;", "Lrp/c0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lrp/c0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lrp/c0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rp.d0 */
/* loaded from: classes14.dex */
public final class C65815d0 implements InterfaceC46460a<FlightsSeatSelectionFooterFragment> {

    /* renamed from: a */
    @NotNull
    public static final C65815d0 f264308a = new C65815d0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("unselectSeatPrice", "selectSeatPrice", "seatInfo", "selectButton", "unselectButton");

    /* renamed from: c */
    public static final int f264310c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsSeatSelectionFooterFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightsSeatSelectionFooterFragment.UnselectSeatPrice unselectSeatPrice = null;
        FlightsSeatSelectionFooterFragment.SelectSeatPrice selectSeatPrice = null;
        FlightsSeatSelectionFooterFragment.SeatInfo seatInfo = null;
        FlightsSeatSelectionFooterFragment.SelectButton selectButton = null;
        FlightsSeatSelectionFooterFragment.UnselectButton unselectButton = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                unselectSeatPrice = (FlightsSeatSelectionFooterFragment.UnselectSeatPrice) C46463b.m146339c(C65825i0.f264354a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                selectSeatPrice = (FlightsSeatSelectionFooterFragment.SelectSeatPrice) C46463b.m146339c(C65821g0.f264342a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                seatInfo = (FlightsSeatSelectionFooterFragment.SeatInfo) C46463b.m146339c(C65817e0.f264314a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                selectButton = (FlightsSeatSelectionFooterFragment.SelectButton) C46463b.m146338b(C46463b.m146339c(C65819f0.f264320a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                unselectButton = (FlightsSeatSelectionFooterFragment.UnselectButton) C46463b.m146338b(C46463b.m146339c(C65823h0.f264348a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (unselectSeatPrice == null) {
            C46471f.m146418a(reader, "unselectSeatPrice");
            throw new KotlinNothingValueException();
        }
        if (selectSeatPrice == null) {
            C46471f.m146418a(reader, "selectSeatPrice");
            throw new KotlinNothingValueException();
        }
        if (seatInfo != null) {
            return new FlightsSeatSelectionFooterFragment(unselectSeatPrice, selectSeatPrice, seatInfo, selectButton, unselectButton);
        }
        C46471f.m146418a(reader, "seatInfo");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsSeatSelectionFooterFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("unselectSeatPrice");
        C46463b.m146339c(C65825i0.f264354a, true).toJson(writer, customScalarAdapters, value.getUnselectSeatPrice());
        writer.mo193593r0("selectSeatPrice");
        C46463b.m146339c(C65821g0.f264342a, true).toJson(writer, customScalarAdapters, value.getSelectSeatPrice());
        writer.mo193593r0("seatInfo");
        C46463b.m146339c(C65817e0.f264314a, true).toJson(writer, customScalarAdapters, value.getSeatInfo());
        writer.mo193593r0("selectButton");
        C46463b.m146338b(C46463b.m146339c(C65819f0.f264320a, true)).toJson(writer, customScalarAdapters, value.getSelectButton());
        writer.mo193593r0("unselectButton");
        C46463b.m146338b(C46463b.m146339c(C65823h0.f264348a, true)).toJson(writer, customScalarAdapters, value.getUnselectButton());
    }
}
