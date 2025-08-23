package p360jv;

import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54154er;
import nd0.C54187fn;
import nd0.C54190fq;
import nd0.C54227gq;
import nd0.C54283i8;
import nd0.C54336jq;
import nd0.C54373kq;
import nd0.C54409lp;
import nd0.C54668sp;
import nd0.C54816wp;
import nd0.C54892yr;
import org.jetbrains.annotations.NotNull;
import p325iv.PropertySearchMapQuery;
import qa.InterfaceC62145g;

/* compiled from: PropertySearchMapQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Ljv/o;", "", "<init>", "()V", "Lqa/g;", "writer", "Liv/a;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Liv/a;Lma/c0;Z)V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jv.o */
/* loaded from: classes15.dex */
public final class C38214o {

    /* renamed from: a */
    @NotNull
    public static final C38214o f147748a = new C38214o();

    /* renamed from: a */
    public final void m114441a(@NotNull InterfaceC62145g writer, @NotNull PropertySearchMapQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        if (value.m106457b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("criteria");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54190fq.f216582a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m106457b());
        }
        if (value.m106467l() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(ShareLogConstants.ROOMS);
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54154er.f216545a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m106467l());
        }
        if (value.m106458c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("dateRange");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54668sp.f217068a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m106458c());
        }
        writer.mo193593r0("destination");
        C46463b.m146340d(C54283i8.f216678a, false, 1, null).toJson(writer, customScalarAdapters, value.getDestination());
        if (value.m106464i() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("productShoppingCriteriaInput");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54409lp.f216807a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m106464i());
        }
        if (value.m106465j() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("propertyShopOptions");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54336jq.f216732a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m106465j());
        }
        if (value.m106470o() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(Constants.HOTEL_FILTER_SORT_KEY);
            C46463b.m146341e(C46463b.m146338b(C54373kq.f216770a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m106470o());
        }
        if (value.m106460e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("filters");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54227gq.f216620a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m106460e());
        }
        if (value.m106463h() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("marketing");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54816wp.f217216a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m106463h());
        }
        if (value.m106468m() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("searchPagination");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54187fn.f216579a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m106468m());
        }
        if (value.m106469n() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(FlightsConstants.SHOPPING_CONTEXT);
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54892yr.f217292a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m106469n());
        }
        if (value.m106466k() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("returnPropertyType");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m106466k());
        }
        if (value.m106462g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("includeListingCards");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m106462g());
        } else if (withDefaultValues) {
            writer.mo193593r0("includeListingCards");
            C46463b.f186419m.toJson(writer, customScalarAdapters, Boolean.FALSE);
        }
        if (value.m106461f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("includeDeferredListings");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m106461f());
        } else if (withDefaultValues) {
            writer.mo193593r0("includeDeferredListings");
            C46463b.f186419m.toJson(writer, customScalarAdapters, Boolean.FALSE);
        }
    }
}
