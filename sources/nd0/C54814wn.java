package nd0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import md0.PaymentMethodConfigurationInput;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PaymentMethodConfigurationInput_InputAdapter.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lnd0/wn;", "Lma/a;", "Lmd0/kp2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmd0/kp2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmd0/kp2;)V", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nd0.wn */
/* loaded from: classes17.dex */
public final class C54814wn implements InterfaceC46460a<PaymentMethodConfigurationInput> {

    /* renamed from: a */
    @NotNull
    public static final C54814wn f217214a = new C54814wn();

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PaymentMethodConfigurationInput fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        throw new IllegalStateException("Input type used in output position");
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PaymentMethodConfigurationInput value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.m152825a() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("adyenConfiguration");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54333jn.f216729a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m152825a());
        }
        if (value.m152826b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("affirmConfiguration");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54370kn.f216767a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m152826b());
        }
        if (value.m152827c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("applePayConfiguration");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54444mn.f216843a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m152827c());
        }
        if (value.m152828d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("bin");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m152828d());
        }
        if (value.m152829e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("braintreeConfiguration");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54592qn.f216992a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m152829e());
        }
        if (value.m152830f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("challenge3DsResult");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m152830f());
        }
        if (value.m152831g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("encodedBrowserMetadata");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m152831g());
        }
        if (value.m152832h() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("etzToken");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m152832h());
        }
        if (value.m152833i() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("kcpConfiguration");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54329jj.f216725a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m152833i());
        }
        if (value.m152834j() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("paypalConfiguration");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54925zn.f217325a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m152834j());
        }
        if (value.m152835k() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("providerConfirmationStatus");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m152835k());
        }
        if (value.m152836l() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("storedCardInstrument");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54598qt.f216998a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m152836l());
        }
        if (value.m152837m() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("subMethodUrn");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m152837m());
        }
    }
}
