package p485oo;

import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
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
import md0.ln3;
import nd0.C54709tt;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ExperimentalTabsConfigImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Loo/f4;", "Lma/a;", "Loo/e4;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Loo/e4;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Loo/e4;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oo.f4 */
/* loaded from: classes14.dex */
public final class C58013f4 implements InterfaceC46460a<ExperimentalTabsConfig> {

    /* renamed from: a */
    @NotNull
    public static final C58013f4 f230713a = new C58013f4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("border", "isJumpLink", "scrollTo", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "tabs", "type");

    /* renamed from: c */
    public static final int f230715c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ExperimentalTabsConfig fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        Boolean boolFromJson2 = null;
        Boolean boolFromJson3 = null;
        Integer numFromJson = null;
        List listFromJson = null;
        ln3 ln3VarFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                boolFromJson2 = C46463b.f186412f.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                boolFromJson3 = C46463b.f186412f.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C58019g4.f230731a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                ln3VarFromJson = C54709tt.f217109a.fromJson(reader, customScalarAdapters);
            }
        }
        if (boolFromJson == null) {
            C46471f.m146418a(reader, "border");
            throw new KotlinNothingValueException();
        }
        boolean zBooleanValue = boolFromJson.booleanValue();
        if (boolFromJson2 == null) {
            C46471f.m146418a(reader, "isJumpLink");
            throw new KotlinNothingValueException();
        }
        boolean zBooleanValue2 = boolFromJson2.booleanValue();
        if (boolFromJson3 == null) {
            C46471f.m146418a(reader, "scrollTo");
            throw new KotlinNothingValueException();
        }
        boolean zBooleanValue3 = boolFromJson3.booleanValue();
        if (numFromJson == null) {
            C46471f.m146418a(reader, FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX);
            throw new KotlinNothingValueException();
        }
        int iIntValue = numFromJson.intValue();
        if (listFromJson == null) {
            C46471f.m146418a(reader, "tabs");
            throw new KotlinNothingValueException();
        }
        if (ln3VarFromJson != null) {
            return new ExperimentalTabsConfig(zBooleanValue, zBooleanValue2, zBooleanValue3, iIntValue, listFromJson, ln3VarFromJson);
        }
        C46471f.m146418a(reader, "type");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ExperimentalTabsConfig value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("border");
        InterfaceC46460a<Boolean> interfaceC46460a = C46463b.f186412f;
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getBorder()));
        writer.mo193593r0("isJumpLink");
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getIsJumpLink()));
        writer.mo193593r0("scrollTo");
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getScrollTo()));
        writer.mo193593r0(FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX);
        C46463b.f186408b.toJson(writer, customScalarAdapters, Integer.valueOf(value.getSelectedIndex()));
        writer.mo193593r0("tabs");
        C46463b.m146337a(C46463b.m146339c(C58019g4.f230731a, true)).toJson(writer, customScalarAdapters, value.m181449d());
        writer.mo193593r0("type");
        C54709tt.f217109a.toJson(writer, customScalarAdapters, value.getType());
    }
}
