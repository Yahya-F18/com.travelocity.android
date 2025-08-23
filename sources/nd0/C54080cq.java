package nd0;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import md0.PropertyReviewFiltersInput;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PropertyReviewFiltersInput_InputAdapter.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lnd0/cq;", "Lma/a;", "Lmd0/h23;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmd0/h23;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmd0/h23;)V", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nd0.cq */
/* loaded from: classes17.dex */
public final class C54080cq implements InterfaceC46460a<PropertyReviewFiltersInput> {

    /* renamed from: a */
    @NotNull
    public static final C54080cq f216469a = new C54080cq();

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertyReviewFiltersInput fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        throw new IllegalStateException("Input type used in output position");
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyReviewFiltersInput value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.m150851a() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("category");
            C46463b.m146341e(C46463b.m146338b(C54044bq.f216432a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m150851a());
        }
        if (value.m150852b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("includeRatingsOnlyReviews");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m150852b());
        }
        if (value.m150853c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("includeRecentReviews");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m150853c());
        }
        if (value.m150854d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("language");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m150854d());
        }
        if (value.m150855e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(C20314k.a.f69542n);
            C46463b.m146341e(C46463b.m146338b(C46463b.f186407a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m150855e());
        }
        if (value.m150856f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("popularMention");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m150856f());
        }
        if (value.m150857g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("ratings");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.f186409c))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m150857g());
        }
        if (value.m150858h() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("reviewType");
            C46463b.m146341e(C46463b.m146338b(C54116dq.f216506a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m150858h());
        }
        if (value.m150859i() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("roomTypeId");
            C46463b.m146341e(C46463b.f186417k).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m150859i());
        }
        if (value.m150860j() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("searchTerm");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m150860j());
        }
        if (value.m150861k() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("sortRating");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.f186407a))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m150861k());
        }
        if (value.m150862l() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("travelCompanion");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.f186407a))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m150862l());
        }
        if (value.m150863m() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(Constants.HOTEL_FILTER_TRAVELER_TYPE);
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.f186407a))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m150863m());
        }
        if (value.m150864n() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("tripReason");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.f186407a))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m150864n());
        }
    }
}
