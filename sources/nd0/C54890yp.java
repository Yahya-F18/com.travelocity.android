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
import md0.PropertyNaturalKeyInput;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PropertyNaturalKeyInput_InputAdapter.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lnd0/yp;", "Lma/a;", "Lmd0/t13;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmd0/t13;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmd0/t13;)V", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nd0.yp */
/* loaded from: classes17.dex */
public final class C54890yp implements InterfaceC46460a<PropertyNaturalKeyInput> {

    /* renamed from: a */
    @NotNull
    public static final C54890yp f217290a = new C54890yp();

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertyNaturalKeyInput fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        throw new IllegalStateException("Input type used in output position");
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyNaturalKeyInput value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.m158332a() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("businessModelType");
            C46463b.m146341e(C46463b.m146338b(C54794w3.f217194a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m158332a());
        }
        writer.mo193593r0("checkIn");
        C54835x7 c54835x7 = C54835x7.f217235a;
        C46463b.m146340d(c54835x7, false, 1, null).toJson(writer, customScalarAdapters, value.getCheckIn());
        writer.mo193593r0("checkOut");
        C46463b.m146340d(c54835x7, false, 1, null).toJson(writer, customScalarAdapters, value.getCheckOut());
        if (value.m158335d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("homeCountryCode");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m158335d());
        }
        writer.mo193593r0("id");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0("inventoryType");
        C54220gj.f216613a.toJson(writer, customScalarAdapters, value.getInventoryType());
        if (value.m158347p() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("isMember");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m158347p());
        }
        if (value.m158339h() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("membershipLevel");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m158339h());
        }
        if (value.m158338g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("memberTiers");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.f186408b))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m158338g());
        }
        if (value.m158340i() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("noCreditCard");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m158340i());
        }
        if (value.m158341j() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("petsIncluded");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m158341j());
        }
        writer.mo193593r0("ratePlanId");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getRatePlanId());
        if (value.m158343l() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("ratePlanType");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m158343l());
        }
        writer.mo193593r0(ShareLogConstants.ROOMS);
        C46463b.m146337a(C46463b.m146340d(C54153eq.f216544a, false, 1, null)).toJson(writer, customScalarAdapters, value.m158345n());
        writer.mo193593r0("roomTypeId");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getRoomTypeId());
        if (value.m158346o() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("shoppingPath");
            C46463b.m146341e(C46463b.m146338b(C54046bs.f216434a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m158346o());
        }
    }
}
