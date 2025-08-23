package nd0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import md0.PrimaryGroundTransfersCriteriaInput;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PrimaryGroundTransfersCriteriaInput_InputAdapter.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lnd0/ep;", "Lma/a;", "Lmd0/hw2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmd0/hw2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmd0/hw2;)V", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nd0.ep */
/* loaded from: classes17.dex */
public final class C54152ep implements InterfaceC46460a<PrimaryGroundTransfersCriteriaInput> {

    /* renamed from: a */
    @NotNull
    public static final C54152ep f216543a = new C54152ep();

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PrimaryGroundTransfersCriteriaInput fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        throw new IllegalStateException("Input type used in output position");
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PrimaryGroundTransfersCriteriaInput value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("dateRange");
        C46463b.m146340d(C54369km.f216766a, false, 1, null).toJson(writer, customScalarAdapters, value.getDateRange());
        writer.mo193593r0(LayoutFlexElement.JSON_PROPERTY_DIRECTION);
        C54806wf.f217206a.toJson(writer, customScalarAdapters, value.getDirection());
        if (value.m151290c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("journeyCriteria");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54843xf.f217243a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m151290c());
        }
        writer.mo193593r0("locations");
        C46463b.m146337a(C46463b.m146340d(C54880yf.f217280a, false, 1, null)).toJson(writer, customScalarAdapters, value.m151291d());
        if (value.m151292e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("pinnedOffers");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54917zf.f217317a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m151292e());
        }
        if (value.m151293f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("pinnedProductIds");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.f186407a))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m151293f());
        }
        if (value.m151294g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("selectedOffers");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54917zf.f217317a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m151294g());
        }
        if (value.m151295h() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("shoppingPath");
            C46463b.m146341e(C46463b.m146338b(C54046bs.f216434a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m151295h());
        }
        writer.mo193593r0("travelerDetails");
        C46463b.m146337a(C46463b.m146340d(C53997ag.f216384a, false, 1, null)).toJson(writer, customScalarAdapters, value.m151296i());
    }
}
