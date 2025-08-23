package nd0;

import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import md0.DiscoveryLodgingContextInput;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: DiscoveryLodgingContextInput_InputAdapter.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lnd0/a9;", "Lma/a;", "Lmd0/fi0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmd0/fi0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmd0/fi0;)V", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nd0.a9 */
/* loaded from: classes17.dex */
public final class C53990a9 implements InterfaceC46460a<DiscoveryLodgingContextInput> {

    /* renamed from: a */
    @NotNull
    public static final C53990a9 f216377a = new C53990a9();

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DiscoveryLodgingContextInput fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        throw new IllegalStateException("Input type used in output position");
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DiscoveryLodgingContextInput value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.m149991a() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("checkin");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54835x7.f217235a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m149991a());
        }
        if (value.m149992b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("checkout");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54835x7.f217235a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m149992b());
        }
        if (value.m149993c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("discoveryFlexFilters");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54910z8.f217310a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m149993c());
        }
        if (value.m149994d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("propertyId");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m149994d());
        }
        if (value.m149995e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(ShareLogConstants.ROOMS);
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54284i9.f216679a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m149995e());
        }
        if (value.m149996f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("searchCriteria");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54118ds.f216508a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m149996f());
        }
    }
}
