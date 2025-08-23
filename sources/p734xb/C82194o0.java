package p734xb;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p699wb.ChatWindowUIQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ChatWindowUIQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxb/o0;", "Lma/a;", "Lwb/f$o;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwb/f$o;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwb/f$o;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xb.o0 */
/* loaded from: classes12.dex */
public final class C82194o0 implements InterfaceC46460a<ChatWindowUIQuery.VirtualAgentControl> {

    /* renamed from: a */
    @NotNull
    public static final C82194o0 f339555a = new C82194o0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("chat", "feedback", "chatConfig", "settingsMenu");

    /* renamed from: c */
    public static final int f339557c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ChatWindowUIQuery.VirtualAgentControl fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ChatWindowUIQuery.Chat chat = null;
        ChatWindowUIQuery.Feedback feedback = null;
        ChatWindowUIQuery.ChatConfig chatConfig = null;
        ChatWindowUIQuery.SettingsMenu settingsMenu = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                chat = (ChatWindowUIQuery.Chat) C46463b.m146340d(C81955c0.f338902a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                feedback = (ChatWindowUIQuery.Feedback) C46463b.m146338b(C46463b.m146339c(C82075i0.f339226a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                chatConfig = (ChatWindowUIQuery.ChatConfig) C46463b.m146339c(C81975d0.f338954a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                settingsMenu = (ChatWindowUIQuery.SettingsMenu) C46463b.m146338b(C46463b.m146339c(C82174n0.f339501a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (chat == null) {
            C46471f.m146418a(reader, "chat");
            throw new KotlinNothingValueException();
        }
        if (chatConfig != null) {
            return new ChatWindowUIQuery.VirtualAgentControl(chat, feedback, chatConfig, settingsMenu);
        }
        C46471f.m146418a(reader, "chatConfig");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ChatWindowUIQuery.VirtualAgentControl value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("chat");
        C46463b.m146340d(C81955c0.f338902a, false, 1, null).toJson(writer, customScalarAdapters, value.getChat());
        writer.mo193593r0("feedback");
        C46463b.m146338b(C46463b.m146339c(C82075i0.f339226a, true)).toJson(writer, customScalarAdapters, value.getFeedback());
        writer.mo193593r0("chatConfig");
        C46463b.m146339c(C81975d0.f338954a, true).toJson(writer, customScalarAdapters, value.getChatConfig());
        writer.mo193593r0("settingsMenu");
        C46463b.m146338b(C46463b.m146339c(C82174n0.f339501a, true)).toJson(writer, customScalarAdapters, value.getSettingsMenu());
    }
}
