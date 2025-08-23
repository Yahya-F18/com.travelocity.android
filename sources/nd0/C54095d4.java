package nd0;

import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import md0.CarDetailContextInput;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CarDetailContextInput_InputAdapter.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lnd0/d4;", "Lma/a;", "Lmd0/ov;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmd0/ov;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmd0/ov;)V", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nd0.d4 */
/* loaded from: classes17.dex */
public final class C54095d4 implements InterfaceC46460a<CarDetailContextInput> {

    /* renamed from: a */
    @NotNull
    public static final C54095d4 f216485a = new C54095d4();

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CarDetailContextInput fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        throw new IllegalStateException("Input type used in output position");
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CarDetailContextInput value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(CarConstants.CAR_OFFER_TOKEN);
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getCarOfferToken());
        if (value.m155239b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("continuationContextualId");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m155239b());
        }
        if (value.m155240c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("optionAction");
            C46463b.m146341e(C46463b.m146338b(C54022b4.f216410a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m155240c());
        }
        if (value.m155241d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("optionToken");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m155241d());
        }
        if (value.m155242e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("originalDeeplink");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m155242e());
        }
        if (value.m155243f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("principalToken");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m155243f());
        }
        if (value.m155244g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("rewardPointsSelection");
            C46463b.m146341e(C46463b.m146338b(C54117dr.f216507a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m155244g());
        }
        if (value.m155245h() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("selectedAccessories");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(interfaceC46460a))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m155245h());
        }
    }
}
