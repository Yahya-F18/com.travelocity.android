package p720wy;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54190fq;
import org.jetbrains.annotations.NotNull;
import p685vy.PropertyPriceSummaryQuery;
import qa.InterfaceC62145g;

/* compiled from: PropertyPriceSummaryQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lwy/a0;", "", "<init>", "()V", "Lqa/g;", "writer", "Lvy/b;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lvy/b;Lma/c0;Z)V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wy.a0 */
/* loaded from: classes15.dex */
public final class C81050a0 {

    /* renamed from: a */
    @NotNull
    public static final C81050a0 f334810a = new C81050a0();

    /* renamed from: a */
    public final void m256357a(@NotNull InterfaceC62145g writer, @NotNull PropertyPriceSummaryQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("propertyId");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getPropertyId());
        if (value.m246660g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("propertySearchCriteriaInput");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54190fq.f216582a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m246660g());
        }
        if (value.m246656c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("includeFallback");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m246656c());
        } else if (withDefaultValues) {
            writer.mo193593r0("includeFallback");
            C46463b.f186419m.toJson(writer, customScalarAdapters, Boolean.FALSE);
        }
        if (value.m246655b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("includeCategorizedListings");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m246655b());
        } else if (withDefaultValues) {
            writer.mo193593r0("includeCategorizedListings");
            C46463b.f186419m.toJson(writer, customScalarAdapters, Boolean.FALSE);
        }
        if (value.m246657d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("includeLodgingOffersPriceDetails");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m246657d());
        } else if (withDefaultValues) {
            writer.mo193593r0("includeLodgingOffersPriceDetails");
            C46463b.f186419m.toJson(writer, customScalarAdapters, Boolean.TRUE);
        }
        if (value.m246658e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("includeLodgingOneKeyBurnSwitch");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m246658e());
        } else if (withDefaultValues) {
            writer.mo193593r0("includeLodgingOneKeyBurnSwitch");
            C46463b.f186419m.toJson(writer, customScalarAdapters, Boolean.FALSE);
        }
    }
}
