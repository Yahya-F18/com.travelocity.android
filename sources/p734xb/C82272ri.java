package p734xb;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54093d2;
import nd0.C54097d6;
import org.jetbrains.annotations.NotNull;
import p699wb.VirtualAgentControlCoachmarkQuery;
import qa.InterfaceC62145g;

/* compiled from: VirtualAgentControlCoachmarkQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lxb/ri;", "", "<init>", "()V", "Lqa/g;", "writer", "Lwb/p1;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lwb/p1;Lma/c0;Z)V", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xb.ri */
/* loaded from: classes12.dex */
public final class C82272ri {

    /* renamed from: a */
    @NotNull
    public static final C82272ri f339767a = new C82272ri();

    /* renamed from: a */
    public final void m260082a(@NotNull InterfaceC62145g writer, @NotNull VirtualAgentControlCoachmarkQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("authenticationConfig");
        C46463b.m146340d(C54093d2.f216483a, false, 1, null).toJson(writer, customScalarAdapters, value.getAuthenticationConfig());
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("conversationContext");
        C46463b.m146340d(C54097d6.f216487a, false, 1, null).toJson(writer, customScalarAdapters, value.getConversationContext());
    }
}
