package p734xb;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54076cm;
import nd0.C54190fq;
import nd0.C54447mq;
import nd0.C54522or;
import nd0.C54816wp;
import nd0.C54892yr;
import org.jetbrains.annotations.NotNull;
import p699wb.ContactHostContentQuery;
import qa.InterfaceC62145g;

/* compiled from: ContactHostContentQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lxb/s2;", "", "<init>", "()V", "Lqa/g;", "writer", "Lwb/m;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lwb/m;Lma/c0;Z)V", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xb.s2 */
/* loaded from: classes12.dex */
public final class C82276s2 {

    /* renamed from: a */
    @NotNull
    public static final C82276s2 f339777a = new C82276s2();

    /* renamed from: a */
    public final void m260089a(@NotNull InterfaceC62145g writer, @NotNull ContactHostContentQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        if (value.m248788b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("inquiryFormInput");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54076cm.f216465a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m248788b());
        }
        writer.mo193593r0("propertyId");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getPropertyId());
        if (value.m248794h() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(FlightsConstants.SHOPPING_CONTEXT);
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54892yr.f217292a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m248794h());
        }
        if (value.m248791e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("referrer");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m248791e());
        }
        if (value.m248789c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("marketing");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54816wp.f217216a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m248789c());
        }
        if (value.m248792f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("searchCriteria");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54190fq.f216582a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m248792f());
        }
        if (value.m248795i() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("travelAdTrackingInfo");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54447mq.f216846a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m248795i());
        }
        if (value.m248793g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("searchOffer");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54522or.f216922a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m248793g());
        }
    }
}
