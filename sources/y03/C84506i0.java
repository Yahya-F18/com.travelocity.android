package y03;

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
import x03.IdentitySubmitRequestInput;

/* compiled from: IdentitySubmitRequestInput_InputAdapter.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Ly03/i0;", "Lma/a;", "Lx03/j2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lx03/j2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lx03/j2;)V", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: y03.i0 */
/* loaded from: classes3.dex */
public final class C84506i0 implements InterfaceC46460a<IdentitySubmitRequestInput> {

    /* renamed from: a */
    @NotNull
    public static final C84506i0 f348229a = new C84506i0();

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public IdentitySubmitRequestInput fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        throw new IllegalStateException("Input type used in output position");
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull IdentitySubmitRequestInput value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("atoInputs");
        C46463b.m146337a(C46463b.m146340d(C84528u.f348251a, false, 1, null)).toJson(writer, customScalarAdapters, value.m257122a());
        writer.mo193593r0("context");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("input");
        C46463b.m146337a(C46463b.m146340d(C84523r.f348246a, false, 1, null)).toJson(writer, customScalarAdapters, value.m257124c());
        if (value.m257125d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("migrationContextInput");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m257125d());
        }
        if (value.m257126e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("socialInput");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C84498e0.f348221a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m257126e());
        }
    }
}
