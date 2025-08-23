package nd0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import md0.AuthenticateUsingSocialSDKRequestInput;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AuthenticateUsingSocialSDKRequestInput_InputAdapter.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lnd0/c2;", "Lma/a;", "Lmd0/hm;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmd0/hm;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmd0/hm;)V", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nd0.c2 */
/* loaded from: classes17.dex */
public final class C54056c2 implements InterfaceC46460a<AuthenticateUsingSocialSDKRequestInput> {

    /* renamed from: a */
    @NotNull
    public static final C54056c2 f216445a = new C54056c2();

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AuthenticateUsingSocialSDKRequestInput fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        throw new IllegalStateException("Input type used in output position");
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AuthenticateUsingSocialSDKRequestInput value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.m151127a() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("atoInputs");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54363kg.f216760a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m151127a());
        }
        if (value.m151128b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("firstName");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m151128b());
        }
        if (value.m151129c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("lastName");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m151129c());
        }
        if (value.m151130d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("nonce");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m151130d());
        }
        if (value.m151131e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("socialType");
            C46463b.m146341e(C46463b.m146338b(C54291ih.f216686a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m151131e());
        }
        if (value.m151132f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("token");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m151132f());
        }
        if (value.m151133g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("tokenType");
            C46463b.m146341e(C46463b.m146338b(C54255hh.f216649a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m151133g());
        }
    }
}
