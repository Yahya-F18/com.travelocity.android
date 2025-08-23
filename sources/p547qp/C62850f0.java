package p547qp;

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
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p516pp.SeatDetailsUpdateMutation;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: SeatDetailsUpdateMutation_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lqp/f0;", "Lma/a;", "Lpp/c$e;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lpp/c$e;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lpp/c$e;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qp.f0 */
/* loaded from: classes14.dex */
public final class C62850f0 implements InterfaceC46460a<SeatDetailsUpdateMutation.FlightsAncillaryUpdate> {

    /* renamed from: a */
    @NotNull
    public static final C62850f0 f250716a = new C62850f0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("error", "ancillaryId", "egcsDisplayAnalytics", "errorMessage", "selectionToastMessage");

    /* renamed from: c */
    public static final int f250718c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SeatDetailsUpdateMutation.FlightsAncillaryUpdate fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        List listFromJson = null;
        SeatDetailsUpdateMutation.ErrorMessage errorMessage = null;
        SeatDetailsUpdateMutation.SelectionToastMessage selectionToastMessage = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C62846d0.f250704a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                errorMessage = (SeatDetailsUpdateMutation.ErrorMessage) C46463b.m146338b(C46463b.m146339c(C62848e0.f250710a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                selectionToastMessage = (SeatDetailsUpdateMutation.SelectionToastMessage) C46463b.m146338b(C46463b.m146339c(C62852g0.f250722a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (listFromJson != null) {
            return new SeatDetailsUpdateMutation.FlightsAncillaryUpdate(strFromJson, strFromJson2, listFromJson, errorMessage, selectionToastMessage);
        }
        C46471f.m146418a(reader, "egcsDisplayAnalytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SeatDetailsUpdateMutation.FlightsAncillaryUpdate value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("error");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getError());
        writer.mo193593r0("ancillaryId");
        c46496r0.toJson(writer, customScalarAdapters, value.getAncillaryId());
        writer.mo193593r0("egcsDisplayAnalytics");
        C46463b.m146337a(C46463b.m146339c(C62846d0.f250704a, true)).toJson(writer, customScalarAdapters, value.m189804b());
        writer.mo193593r0("errorMessage");
        C46463b.m146338b(C46463b.m146339c(C62848e0.f250710a, true)).toJson(writer, customScalarAdapters, value.getErrorMessage());
        writer.mo193593r0("selectionToastMessage");
        C46463b.m146338b(C46463b.m146339c(C62852g0.f250722a, true)).toJson(writer, customScalarAdapters, value.getSelectionToastMessage());
    }
}
