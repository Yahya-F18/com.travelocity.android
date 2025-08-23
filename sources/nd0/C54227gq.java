package nd0;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import md0.PropertySearchFiltersInput;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PropertySearchFiltersInput_InputAdapter.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lnd0/gq;", "Lma/a;", "Lmd0/x23;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmd0/x23;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmd0/x23;)V", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nd0.gq */
/* loaded from: classes17.dex */
public final class C54227gq implements InterfaceC46460a<PropertySearchFiltersInput> {

    /* renamed from: a */
    @NotNull
    public static final C54227gq f216620a = new C54227gq();

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertySearchFiltersInput fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        throw new IllegalStateException("Input type used in output position");
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertySearchFiltersInput value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.m162052a() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C54742up.f217142a))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m162052a());
        }
        if (value.m162053b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("agencyBusinessModels");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C54385l1.f216783a))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m162053b());
        }
        if (value.m162054c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(Constants.HOTEL_FILTER_AMENITIES_KEY);
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C54779vp.f217179a))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m162054c());
        }
        if (value.m162055d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(Constants.HOTEL_FILTER_BEDROOM);
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.f186408b))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m162055d());
        }
        if (value.m162056e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(Constants.HOTEL_FILTER_CHAIN);
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m162056e());
        }
        if (value.m162057f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("cleaningAndSafetyPractices");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C53986a5.f216373a))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m162057f());
        }
        if (value.m162058g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("commissionTiers");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C54315j5.f216711a))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m162058g());
        }
        if (value.m162059h() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(Constants.COMMSCENTER_EXPLORE_DEALS_ENDPOINT);
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C54099d8.f216489a))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m162059h());
        }
        if (value.m162060i() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(Constants.HOTEL_FILTER_MEAL_PLAN_KEY);
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C54330jk.f216726a))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m162060i());
        }
        if (value.m162061j() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(PlaceTypes.NEIGHBORHOOD);
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m162061j());
        }
        if (value.m162062k() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(Constants.HOTEL_FILTER_PAYMENT_TYPE_KEY);
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C54188fo.f216580a))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m162062k());
        }
        if (value.m162063l() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("poi");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m162063l());
        }
        if (value.m162064m() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(AppsFlyerConstants.PRICE);
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54741uo.f217141a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m162064m());
        }
        if (value.m162065n() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("priceBuckets");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.f186408b))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m162065n());
        }
        if (value.m162066o() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("propertyName");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m162066o());
        }
        if (value.m162067p() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("propertyStyles");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C54410lq.f216808a))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m162067p());
        }
        if (value.m162068q() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("reviewScore");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54008ar.f216395a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m162068q());
        }
        if (value.m162069r() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("rewards");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.f186407a))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m162069r());
        }
        if (value.m162070s() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("showAvailableOnly");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m162070s());
        }
        if (value.m162071t() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("starList");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.f186409c))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m162071t());
        }
        if (value.m162072u() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("stars");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54487nt.f216887a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m162072u());
        }
        if (value.m162073v() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("stayTypes");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C54561pt.f216961a))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m162073v());
        }
        if (value.m162074w() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("structureTypes");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C54672st.f217072a))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m162074w());
        }
        if (value.m162075x() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("theme");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m162075x());
        }
        if (value.m162076y() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(Constants.HOTEL_FILTER_TRAVELER_TYPE);
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C54157eu.f216548a))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m162076y());
        }
        if (value.m162077z() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("unmappedFilters");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54382kz.f216779a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m162077z());
        }
        if (value.m162051A() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("vipOnly");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m162051A());
        }
    }
}
