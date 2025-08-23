package mh;

import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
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
import p408lh.PropertyLodgingCardQuery;
import qa.InterfaceC62145g;

/* compiled from: PropertyLodgingCardQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lmh/k;", "", "<init>", "()V", "Lqa/g;", "writer", "Llh/c;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Llh/c;Lma/c0;Z)V", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mh.k */
/* loaded from: classes13.dex */
public final class C52251k {

    /* renamed from: a */
    @NotNull
    public static final C52251k f209196a = new C52251k();

    /* renamed from: a */
    public final void m164326a(@NotNull InterfaceC62145g writer, @NotNull PropertyLodgingCardQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        if (value.m138297b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("criteria");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54190fq.f216582a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m138297b());
        }
        if (value.m138305j() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(ShareLogConstants.ROOMS);
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54154er.f216545a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m138305j());
        }
        if (value.m138298c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("dateRange");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54668sp.f217068a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m138298c());
        }
        writer.mo193593r0("destination");
        C46463b.m146340d(C54283i8.f216678a, false, 1, null).toJson(writer, customScalarAdapters, value.getDestination());
        if (value.m138303h() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("propertyShopOptions");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54336jq.f216732a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m138303h());
        }
        if (value.m138308m() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(Constants.HOTEL_FILTER_SORT_KEY);
            C46463b.m146341e(C46463b.m146338b(C54373kq.f216770a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m138308m());
        }
        if (value.m138300e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("filters");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54227gq.f216620a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m138300e());
        }
        if (value.m138301f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("marketing");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54816wp.f217216a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m138301f());
        }
        if (value.m138306k() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("searchPagination");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54187fn.f216579a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m138306k());
        }
        if (value.m138307l() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(FlightsConstants.SHOPPING_CONTEXT);
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54892yr.f217292a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m138307l());
        }
        if (value.m138304i() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("returnPropertyType");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m138304i());
        }
        if (value.m138302g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("productShoppingCriteriaInput");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54409lp.f216807a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m138302g());
        }
    }
}
