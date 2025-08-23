package p360jv;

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
import nd0.C54374kr;
import nd0.C54409lp;
import nd0.C54668sp;
import nd0.C54816wp;
import nd0.C54892yr;
import org.jetbrains.annotations.NotNull;
import p325iv.ThematicSearchQuery;
import qa.InterfaceC62145g;

/* compiled from: ThematicSearchQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Ljv/w1;", "", "<init>", "()V", "Lqa/g;", "writer", "Liv/e;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Liv/e;Lma/c0;Z)V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jv.w1 */
/* loaded from: classes15.dex */
public final class C38240w1 {

    /* renamed from: a */
    @NotNull
    public static final C38240w1 f147797a = new C38240w1();

    /* renamed from: a */
    public final void m114490a(@NotNull InterfaceC62145g writer, @NotNull ThematicSearchQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("destination");
        C46463b.m146340d(C54283i8.f216678a, false, 1, null).toJson(writer, customScalarAdapters, value.getDestination());
        if (value.m106674j() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(ShareLogConstants.ROOMS);
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54154er.f216545a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m106674j());
        }
        if (value.m106667c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("dateRange");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54668sp.f217068a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m106667c());
        }
        if (value.m106678n() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(Constants.HOTEL_FILTER_SORT_KEY);
            C46463b.m146341e(C46463b.m146338b(C54373kq.f216770a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m106678n());
        }
        if (value.m106669e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("filters");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54227gq.f216620a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m106669e());
        }
        if (value.m106670f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("marketing");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54816wp.f217216a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m106670f());
        }
        if (value.m106672h() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("propertyShopOptions");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54336jq.f216732a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m106672h());
        }
        if (value.m106676l() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("searchPagination");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54187fn.f216579a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m106676l());
        }
        if (value.m106675k() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("searchIntent");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54374kr.f216771a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m106675k());
        }
        if (value.m106677m() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(FlightsConstants.SHOPPING_CONTEXT);
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54892yr.f217292a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m106677m());
        }
        if (value.m106666b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("criteria");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54190fq.f216582a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m106666b());
        }
        if (value.m106671g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("productShoppingCriteriaInput");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54409lp.f216807a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m106671g());
        }
        if (value.m106673i() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("returnPropertyType");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m106673i());
        }
    }
}
