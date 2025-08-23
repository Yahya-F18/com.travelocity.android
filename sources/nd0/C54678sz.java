package nd0;

import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import md0.UriIdentifiersInput;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: UriIdentifiersInput_InputAdapter.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lnd0/sz;", "Lma/a;", "Lmd0/jz4;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmd0/jz4;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmd0/jz4;)V", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nd0.sz */
/* loaded from: classes17.dex */
public final class C54678sz implements InterfaceC46460a<UriIdentifiersInput> {

    /* renamed from: a */
    @NotNull
    public static final C54678sz f217078a = new C54678sz();

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public UriIdentifiersInput fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        throw new IllegalStateException("Input type used in output position");
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull UriIdentifiersInput value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.m152427a() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("accommodationType");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m152427a());
        }
        if (value.m152428b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(PlaceTypes.AIRPORT);
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m152428b());
        }
        if (value.m152429c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("brand");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m152429c());
        }
        if (value.m152430d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("carClass");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m152430d());
        }
        if (value.m152431e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("carSupplierLocation");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m152431e());
        }
        if (value.m152432f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("carrierCode");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m152432f());
        }
        if (value.m152433g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("company");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m152433g());
        }
        if (value.m152434h() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("cruiseLine");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m152434h());
        }
        if (value.m152435i() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("destination");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m152435i());
        }
        if (value.m152436j() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("discriminator");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m152436j());
        }
        if (value.m152437k() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("feature");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m152437k());
        }
        if (value.m152438l() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("flightRoute");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m152438l());
        }
        if (value.m152439m() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(CarConstants.KEY_FUNNEL_LOCATION);
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m152439m());
        }
        if (value.m152440n() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(Constants.PRODUCT_HOTEL);
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m152440n());
        }
        if (value.m152441o() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("id");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m152441o());
        }
        if (value.m152442p() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(CarConstants.KEY_LINE_OF_BUSINESS);
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m152442p());
        }
        if (value.m152443q() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("lodgingType");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m152443q());
        }
        if (value.m152444r() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("origin");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m152444r());
        }
        if (value.m152445s() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("ship");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m152445s());
        }
        if (value.m152446t() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("starRating");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m152446t());
        }
        if (value.m152447u() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("theme");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m152447u());
        }
        if (value.m152448v() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("url");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m152448v());
        }
    }
}
