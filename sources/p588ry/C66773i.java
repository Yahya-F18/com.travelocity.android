package p588ry;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import nd0.C54024b6;
import nd0.C54190fq;
import nd0.C54299ip;
import nd0.C54447mq;
import nd0.C54522or;
import nd0.C54816wp;
import nd0.C54892yr;
import org.jetbrains.annotations.NotNull;
import p556qy.AndroidPropertyOffersPropertyInfoQuery;
import qa.InterfaceC62145g;

/* compiled from: AndroidPropertyOffersPropertyInfoQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lry/i;", "", "<init>", "()V", "Lqa/g;", "writer", "Lqy/b;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lqy/b;Lma/c0;Z)V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ry.i */
/* loaded from: classes15.dex */
public final class C66773i {

    /* renamed from: a */
    @NotNull
    public static final C66773i f267499a = new C66773i();

    /* renamed from: a */
    public final void m209446a(@NotNull InterfaceC62145g writer, @NotNull AndroidPropertyOffersPropertyInfoQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        if (value.m197103g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("marketing");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54816wp.f217216a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m197103g());
        }
        if (value.m197104h() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("productIdentifier");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54299ip.f216694a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m197104h());
        }
        writer.mo193593r0("propertyId");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getPropertyId());
        if (value.m197106j() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("referrer");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m197106j());
        }
        if (value.m197107k() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("searchCriteria");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54190fq.f216582a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m197107k());
        }
        if (value.m197108l() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("searchOffer");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54522or.f216922a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m197108l());
        }
        if (value.m197109m() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(FlightsConstants.SHOPPING_CONTEXT);
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54892yr.f217292a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m197109m());
        }
        if (value.m197110n() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("travelAdTrackingInfo");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54447mq.f216846a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m197110n());
        }
        writer.mo193593r0("includeCategorizedListings");
        InterfaceC46460a<Boolean> interfaceC46460a = C46463b.f186412f;
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getIncludeCategorizedListings()));
        writer.mo193593r0("includeLodgingOffersPriceDetails");
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getIncludeLodgingOffersPriceDetails()));
        if (value.m197100d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("includeFallback");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m197100d());
        } else if (withDefaultValues) {
            writer.mo193593r0("includeFallback");
            C46463b.f186419m.toJson(writer, customScalarAdapters, Boolean.TRUE);
        }
        if (value.m197102f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("includeUnits");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m197102f());
        } else if (withDefaultValues) {
            writer.mo193593r0("includeUnits");
            C46463b.f186419m.toJson(writer, customScalarAdapters, Boolean.TRUE);
        }
        if (value.m197098b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("includeAllOffersInclude");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m197098b());
        } else if (withDefaultValues) {
            writer.mo193593r0("includeAllOffersInclude");
            C46463b.f186419m.toJson(writer, customScalarAdapters, Boolean.TRUE);
        }
    }
}
