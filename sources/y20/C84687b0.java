package y20;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54075cl;
import nd0.C54267ht;
import nd0.C54892yr;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;
import x20.MultiListingAdQuery;

/* compiled from: MultiListingAdQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Ly20/b0;", "", "<init>", "()V", "Lqa/g;", "writer", "Lx20/f;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lx20/f;Lma/c0;Z)V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y20.b0 */
/* loaded from: classes15.dex */
public final class C84687b0 {

    /* renamed from: a */
    @NotNull
    public static final C84687b0 f348847a = new C84687b0();

    /* renamed from: a */
    public final void m266661a(@NotNull InterfaceC62145g writer, @NotNull MultiListingAdQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("sponsoredContentContext");
        C46463b.m146340d(C54267ht.f216661a, false, 1, null).toJson(writer, customScalarAdapters, value.getSponsoredContentContext());
        writer.mo193593r0("searchCriteria");
        C46463b.m146340d(C54075cl.f216464a, false, 1, null).toJson(writer, customScalarAdapters, value.getSearchCriteria());
        if (value.m257982a() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("configurationIdentifier");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m257982a());
        }
        if (value.m257985d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("pageId");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m257985d());
        }
        if (value.m257984c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("minCarouselCards");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m257984c());
        }
        if (value.m257987f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("shoppingContextInput");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54892yr.f217292a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m257987f());
        }
    }
}
