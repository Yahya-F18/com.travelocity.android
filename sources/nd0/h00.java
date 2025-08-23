package nd0;

import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import md0.VirtualAgentControlMessageInput;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: VirtualAgentControlMessageInput_InputAdapter.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lnd0/h00;", "Lma/a;", "Lmd0/u25;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmd0/u25;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmd0/u25;)V", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class h00 implements InterfaceC46460a<VirtualAgentControlMessageInput> {

    /* renamed from: a */
    @NotNull
    public static final h00 f216632a = new h00();

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public VirtualAgentControlMessageInput fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        throw new IllegalStateException("Input type used in output position");
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull VirtualAgentControlMessageInput value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.m158920c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("attachments");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(a00.f216368a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m158920c());
        }
        if (value.m158921d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(C20314k.a.f69536h);
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(f00.f216556a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m158921d());
        }
        if (value.m158922e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("flags");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(g00.f216594a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m158922e());
        }
        if (value.m158923f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(CancelUrlParams.intent);
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m158923f());
        }
        if (value.m158924g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("messageTriggerLocation");
            C46463b.m146341e(C46463b.m146338b(i00.f216670a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m158924g());
        }
        if (value.m158925h() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("messageType");
            C46463b.m146341e(C46463b.m146338b(j00.f216706a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m158925h());
        }
        if (value.m158926i() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("payload");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m158926i());
        }
        if (value.m158927j() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m158927j());
        }
        writer.mo193593r0("umid");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getUmid());
    }
}
