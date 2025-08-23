package p241fg;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import eg.PackageDetailsQuery;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54039bl;
import nd0.C54361ke;
import nd0.C54397ld;
import nd0.C54434md;
import nd0.C54663sk;
import nd0.C54818wr;
import nd0.C54892yr;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: PackageDetailsQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lfg/j3;", "", "<init>", "()V", "Lqa/g;", "writer", "Leg/d;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Leg/d;Lma/c0;Z)V", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fg.j3 */
/* loaded from: classes13.dex */
public final class C27146j3 {

    /* renamed from: a */
    @NotNull
    public static final C27146j3 f99477a = new C27146j3();

    /* renamed from: a */
    public final void m80546a(@NotNull InterfaceC62145g writer, @NotNull PackageDetailsQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("shoppedProducts");
        C46463b.m146337a(C46463b.m146340d(C54818wr.f217218a, false, 1, null)).toJson(writer, customScalarAdapters, value.m73308l());
        writer.mo193593r0("propertyContentPrimer");
        C46463b.m146340d(C54663sk.f217063a, false, 1, null).toJson(writer, customScalarAdapters, value.getPropertyContentPrimer());
        if (value.m73307k() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("queryState");
            C46463b.m146341e(C46463b.m146338b(C54361ke.f216758a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m73307k());
        }
        if (value.m73300d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("flightsDetailCriteria");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54434md.f216833a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m73300d());
        }
        if (value.m73309m() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(FlightsConstants.SHOPPING_CONTEXT);
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54892yr.f217292a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m73309m());
        }
        if (value.m73299c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("flightsDetailComponentsCriteria");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54397ld.f216795a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m73299c());
        }
        writer.mo193593r0("multiItemPriceToken");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getMultiItemPriceToken());
        writer.mo193593r0("multiItemProductsInput");
        C46463b.m146340d(C54039bl.f216427a, false, 1, null).toJson(writer, customScalarAdapters, value.getMultiItemProductsInput());
        if (value.m73305i() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("multiItemSessionId");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m73305i());
        }
        if (value.m73310n() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("isQuerySplitEnabled");
            C46463b.m146341e(C46463b.f186412f).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m73310n());
        } else if (withDefaultValues) {
            writer.mo193593r0("isQuerySplitEnabled");
            C46463b.f186419m.toJson(writer, customScalarAdapters, Boolean.FALSE);
        }
        if (value.m73298b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("faresOnSearchResultsEnabled");
            C46463b.m146341e(C46463b.f186412f).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m73298b());
        } else if (withDefaultValues) {
            writer.mo193593r0("faresOnSearchResultsEnabled");
            C46463b.f186419m.toJson(writer, customScalarAdapters, Boolean.FALSE);
        }
        if (value.m73301e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("hideDetailsExpando");
            C46463b.m146341e(C46463b.f186412f).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m73301e());
        } else if (withDefaultValues) {
            writer.mo193593r0("hideDetailsExpando");
            C46463b.f186419m.toJson(writer, customScalarAdapters, Boolean.FALSE);
        }
        if (value.m73302f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("includeFdlNode");
            C46463b.m146341e(C46463b.f186412f).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m73302f());
        } else if (withDefaultValues) {
            writer.mo193593r0("includeFdlNode");
            C46463b.f186419m.toJson(writer, customScalarAdapters, Boolean.FALSE);
        }
    }
}
