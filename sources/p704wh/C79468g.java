package p704wh;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import nd0.C54024b6;
import nd0.C54221gk;
import nd0.C54639rx;
import nd0.C54676sx;
import nd0.C54769vf;
import org.jetbrains.annotations.NotNull;
import p671vh.NewMessageModuleQuery;
import qa.InterfaceC62145g;

/* compiled from: NewMessageModuleQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lwh/g;", "", "<init>", "()V", "Lqa/g;", "writer", "Lvh/b;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lvh/b;Lma/c0;Z)V", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wh.g */
/* loaded from: classes13.dex */
public final class C79468g {

    /* renamed from: a */
    @NotNull
    public static final C79468g f327712a = new C79468g();

    /* renamed from: a */
    public final void m250601a(@NotNull InterfaceC62145g writer, @NotNull NewMessageModuleQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        if (value.m243918b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("dynamicData");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54769vf.f217169a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m243918b());
        }
        writer.mo193593r0("mmLocation");
        C54221gk.f216614a.toJson(writer, customScalarAdapters, value.getMmLocation());
        writer.mo193593r0("sessionId");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getSessionId());
        if (value.m243923g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("uiSignalPayload");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54639rx.f217039a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m243923g());
        }
        if (value.m243921e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("serverSignalsPayload");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54676sx.f217076a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m243921e());
        }
        if (value.m243919c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("messageNames");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(interfaceC46460a))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m243919c());
        }
    }
}
