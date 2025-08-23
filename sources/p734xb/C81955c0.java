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
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxb/c0;", "Lma/a;", "Lwb/f$b;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwb/f$b;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwb/f$b;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xb.c0 */
/* loaded from: classes12.dex */
public final class C81955c0 implements InterfaceC46460a<ChatWindowUIQuery.Chat> {

    /* renamed from: a */
    @NotNull
    public static final C81955c0 f338902a = new C81955c0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("analytics", "header", "conversationIntro", "footer", "skipToMostRecentMessageAccessibilityLabel", "__typename");

    /* renamed from: c */
    public static final int f338904c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ChatWindowUIQuery.Chat fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List list = null;
        ChatWindowUIQuery.Header header = null;
        ChatWindowUIQuery.ConversationIntro conversationIntro = null;
        ChatWindowUIQuery.Footer footer = null;
        String strFromJson = null;
        String strFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C81935b0.f338842a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                header = (ChatWindowUIQuery.Header) C46463b.m146338b(C46463b.m146339c(C82114k0.f339335a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                conversationIntro = (ChatWindowUIQuery.ConversationIntro) C46463b.m146338b(C46463b.m146339c(C81995e0.f339006a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                footer = (ChatWindowUIQuery.Footer) C46463b.m146339c(C82094j0.f339277a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (footer == null) {
            C46471f.m146418a(reader, "footer");
            throw new KotlinNothingValueException();
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "skipToMostRecentMessageAccessibilityLabel");
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 != null) {
            return new ChatWindowUIQuery.Chat(list, header, conversationIntro, footer, strFromJson, strFromJson2);
        }
        C46471f.m146418a(reader, "__typename");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ChatWindowUIQuery.Chat value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C81935b0.f338842a, true))).toJson(writer, customScalarAdapters, value.m248345a());
        writer.mo193593r0("header");
        C46463b.m146338b(C46463b.m146339c(C82114k0.f339335a, true)).toJson(writer, customScalarAdapters, value.getHeader());
        writer.mo193593r0("conversationIntro");
        C46463b.m146338b(C46463b.m146339c(C81995e0.f339006a, true)).toJson(writer, customScalarAdapters, value.getConversationIntro());
        writer.mo193593r0("footer");
        C46463b.m146339c(C82094j0.f339277a, true).toJson(writer, customScalarAdapters, value.getFooter());
        writer.mo193593r0("skipToMostRecentMessageAccessibilityLabel");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getSkipToMostRecentMessageAccessibilityLabel());
        writer.mo193593r0("__typename");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
    }
}
