package nd0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import md0.IdentityVerifyOTPAuthenticationRequestInput;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: IdentityVerifyOTPAuthenticationRequestInput_InputAdapter.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lnd0/lh;", "Lma/a;", "Lmd0/nm1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmd0/nm1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmd0/nm1;)V", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nd0.lh */
/* loaded from: classes17.dex */
public final class C54401lh implements InterfaceC46460a<IdentityVerifyOTPAuthenticationRequestInput> {

    /* renamed from: a */
    @NotNull
    public static final C54401lh f216799a = new C54401lh();

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public IdentityVerifyOTPAuthenticationRequestInput fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        throw new IllegalStateException("Input type used in output position");
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull IdentityVerifyOTPAuthenticationRequestInput value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("atoInputs");
        C46463b.m146337a(C46463b.m146340d(C54363kg.f216760a, false, 1, null)).toJson(writer, customScalarAdapters, value.m154480a());
        if (value.m154481b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("emailInput");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m154481b());
        }
        if (value.m154482c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("emailMarketingConsent");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m154482c());
        }
        if (value.m154483d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("flowScenario");
            C46463b.m146341e(C46463b.m146338b(C54191fr.f216583a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m154483d());
        }
        if (value.m154484e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("identitySocialType");
            C46463b.m146341e(C46463b.m146338b(C54291ih.f216686a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m154484e());
        }
        if (value.m154485f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("loginReferenceId");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m154485f());
        }
        writer.mo193593r0("oneTimePasscode");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getOneTimePasscode());
        if (value.m154487h() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("referenceId");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m154487h());
        }
        if (value.m154488i() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("referrerURL");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m154488i());
        }
        if (value.m154489j() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("rememberMe");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m154489j());
        }
        if (value.m154490k() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("verifyOTPContext");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m154490k());
        }
    }
}
