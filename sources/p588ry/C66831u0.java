package p588ry;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import nd0.C54024b6;
import nd0.C54299ip;
import org.jetbrains.annotations.NotNull;
import p556qy.LodgingCheaperDatesQuery;
import qa.InterfaceC62145g;

/* compiled from: LodgingCheaperDatesQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lry/u0;", "", "<init>", "()V", "Lqa/g;", "writer", "Lqy/f;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lqy/f;Lma/c0;Z)V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ry.u0 */
/* loaded from: classes15.dex */
public final class C66831u0 {

    /* renamed from: a */
    @NotNull
    public static final C66831u0 f267653a = new C66831u0();

    /* renamed from: a */
    public final void m209552a(@NotNull InterfaceC62145g writer, @NotNull LodgingCheaperDatesQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("productIdentifier");
        C46463b.m146340d(C54299ip.f216694a, false, 1, null).toJson(writer, customScalarAdapters, value.getProductIdentifier());
        writer.mo193593r0("cheapestLeadPrice");
        C46463b.f186409c.toJson(writer, customScalarAdapters, Double.valueOf(value.getCheapestLeadPrice()));
        writer.mo193593r0("maxSegmentLabel");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getMaxSegmentLabel());
        writer.mo193593r0("minSegmentLabel");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getMinSegmentLabel());
        writer.mo193593r0("pinLabel");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getPinLabel());
        writer.mo193593r0("pinPosition");
        C46463b.f186408b.toJson(writer, customScalarAdapters, Integer.valueOf(value.getPinPosition()));
    }
}
