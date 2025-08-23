package zd0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import yd0.PaymentMethodConfigurationInput;

/* compiled from: PaymentMethodConfigurationInput_InputAdapter.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lzd0/u;", "Lma/a;", "Lyd0/o0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lyd0/o0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lyd0/o0;)V", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: zd0.u */
/* loaded from: classes17.dex */
public final class C87129u implements InterfaceC46460a<PaymentMethodConfigurationInput> {

    /* renamed from: a */
    @NotNull
    public static final C87129u f360196a = new C87129u();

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
        if (value.m268009a() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("applePayConfiguration");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C87121m.f360188a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m268009a());
        }
        if (value.m268010b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("bin");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m268010b());
        }
        if (value.m268011c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("challenge3DsResult");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m268011c());
        }
        if (value.m268012d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("encodedBrowserMetadata");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m268012d());
        }
        if (value.m268013e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("etzToken");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m268013e());
        }
        if (value.m268014f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("kcpConfiguration");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C87119k.f360186a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m268014f());
        }
        if (value.m268015g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("providerConfirmationStatus");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m268015g());
        }
        if (value.m268016h() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("storedCardInstrument");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C87133y.f360200a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m268016h());
        }
    }
}
