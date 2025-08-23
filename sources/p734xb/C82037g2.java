package p734xb;

import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import nd0.C54024b6;
import nd0.C54367kk;
import org.jetbrains.annotations.NotNull;
import p699wb.CommunicationCenterSendMessageMutation;
import qa.InterfaceC62145g;

/* compiled from: CommunicationCenterSendMessageMutation_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lxb/g2;", "", "<init>", "()V", "Lqa/g;", "writer", "Lwb/k;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lwb/k;Lma/c0;Z)V", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xb.g2 */
/* loaded from: classes12.dex */
public final class C82037g2 {

    /* renamed from: a */
    @NotNull
    public static final C82037g2 f339126a = new C82037g2();

    /* renamed from: a */
    public final void m259644a(@NotNull InterfaceC62145g writer, @NotNull CommunicationCenterSendMessageMutation value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0(CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG);
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getConversationId());
        writer.mo193593r0("messageText");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getMessageText());
        if (value.m248691a() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("attachments");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54367kk.f216764a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m248691a());
        }
    }
}
