package nd0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ContextInput_InputAdapter.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lnd0/b6;", "Lma/a;", "Lmd0/u40;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmd0/u40;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmd0/u40;)V", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nd0.b6 */
/* loaded from: classes17.dex */
public final class C54024b6 implements InterfaceC46460a<ContextInput> {

    /* renamed from: a */
    @NotNull
    public static final C54024b6 f216412a = new C54024b6();

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ContextInput fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        throw new IllegalStateException("Input type used in output position");
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ContextInput value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.m158959c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("clientInfo");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54096d5.f216486a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m158959c());
        }
        if (value.m158960d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("currency");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m158960d());
        }
        if (value.m158961e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("debugContext");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54246h8.f216640a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m158961e());
        }
        writer.mo193593r0("device");
        C46463b.m146340d(C54355k8.f216752a, false, 1, null).toJson(writer, customScalarAdapters, value.getDevice());
        if (value.m158963g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("eapid");
            C46463b.m146341e(C46463b.f186417k).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m158963g());
        }
        if (value.m158964h() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("identity");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C53998ah.f216385a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m158964h());
        }
        writer.mo193593r0(C20314k.a.f69542n);
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getLocale());
        if (value.m158966j() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("privacyTrackingState");
            C46463b.m146341e(C46463b.m146338b(C54263hp.f216657a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m158966j());
        }
        writer.mo193593r0("siteId");
        C46463b.f186408b.toJson(writer, customScalarAdapters, Integer.valueOf(value.getSiteId()));
        if (value.m158968l() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("tpid");
            C46463b.m146341e(C46463b.f186417k).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m158968l());
        }
    }
}
