package tk;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import nd0.C54024b6;
import nd0.C54046bs;
import nd0.C54200g;
import nd0.C54237h;
import nd0.C54274i;
import nd0.C54457n;
import nd0.C54494o;
import nd0.C54835x7;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;
import sk.OfferDetailsLazyQuery;

/* compiled from: OfferDetailsLazyQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Ltk/j3;", "", "<init>", "()V", "Lqa/g;", "writer", "Lsk/k;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lsk/k;Lma/c0;Z)V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tk.j3 */
/* loaded from: classes13.dex */
public final class C72789j3 {

    /* renamed from: a */
    @NotNull
    public static final C72789j3 f293777a = new C72789j3();

    /* renamed from: a */
    public final void m229220a(@NotNull InterfaceC62145g writer, @NotNull OfferDetailsLazyQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("activityId");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getActivityId());
        if (value.m215605c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("dateRange");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54200g.f216592a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m215605c());
        }
        if (value.m215606d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("destination");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54237h.f216630a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m215606d());
        }
        if (value.m215607e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("detailsViewOptions");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C54274i.f216668a))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m215607e());
        }
        if (value.m215608f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("offerFilters");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54457n.f216856a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m215608f());
        }
        writer.mo193593r0("offerId");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getOfferId());
        writer.mo193593r0("selectedDate");
        C46463b.m146340d(C54835x7.f217235a, false, 1, null).toJson(writer, customScalarAdapters, value.getSelectedDate());
        if (value.m215612j() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("shoppingPath");
            C46463b.m146341e(C46463b.m146338b(C54046bs.f216434a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m215612j());
        }
        if (value.m215611i() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("selectedOffers");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54494o.f216894a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m215611i());
        }
    }
}
