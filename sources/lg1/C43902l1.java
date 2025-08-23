package lg1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import lg1.CommunicationCenterConversationsList;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CommunicationCenterConversationsListImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llg1/l1;", "Lma/a;", "Llg1/i1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llg1/i1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llg1/i1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lg1.l1 */
/* loaded from: classes17.dex */
public final class C43902l1 implements InterfaceC46460a<CommunicationCenterConversationsList> {

    /* renamed from: a */
    @NotNull
    public static final C43902l1 f176076a = new C43902l1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("emptyState", "heading", "conversations", "genericConversations", "unread", "banner", "impressionAnalytics", "clickToActionButton");

    /* renamed from: c */
    public static final int f176078c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CommunicationCenterConversationsList fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CommunicationCenterConversationsList.EmptyState emptyState = null;
        CommunicationCenterConversationsList.Heading heading = null;
        List list = null;
        List list2 = null;
        Integer numFromJson = null;
        CommunicationCenterConversationsList.Banner banner = null;
        List list3 = null;
        CommunicationCenterConversationsList.ClickToActionButton clickToActionButton = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    emptyState = (CommunicationCenterConversationsList.EmptyState) C46463b.m146338b(C46463b.m146339c(C43912n1.f176111a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    heading = (CommunicationCenterConversationsList.Heading) C46463b.m146338b(C46463b.m146339c(C43922p1.f176163a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43907m1.f176096a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43917o1.f176126a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    numFromJson = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    banner = (CommunicationCenterConversationsList.Banner) C46463b.m146338b(C46463b.m146339c(C43892j1.f176046a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43927q1.f176213a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    clickToActionButton = (CommunicationCenterConversationsList.ClickToActionButton) C46463b.m146338b(C46463b.m146339c(C43897k1.f176061a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    return new CommunicationCenterConversationsList(emptyState, heading, list, list2, numFromJson, banner, list3, clickToActionButton);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CommunicationCenterConversationsList value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("emptyState");
        C46463b.m146338b(C46463b.m146339c(C43912n1.f176111a, true)).toJson(writer, customScalarAdapters, value.getEmptyState());
        writer.mo193593r0("heading");
        C46463b.m146338b(C46463b.m146339c(C43922p1.f176163a, true)).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("conversations");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43907m1.f176096a, true))).toJson(writer, customScalarAdapters, value.m137903c());
        writer.mo193593r0("genericConversations");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43917o1.f176126a, true))).toJson(writer, customScalarAdapters, value.m137905e());
        writer.mo193593r0("unread");
        C46463b.f186417k.toJson(writer, customScalarAdapters, value.getUnread());
        writer.mo193593r0("banner");
        C46463b.m146338b(C46463b.m146339c(C43892j1.f176046a, true)).toJson(writer, customScalarAdapters, value.getBanner());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43927q1.f176213a, true))).toJson(writer, customScalarAdapters, value.m137907g());
        writer.mo193593r0("clickToActionButton");
        C46463b.m146338b(C46463b.m146339c(C43897k1.f176061a, true)).toJson(writer, customScalarAdapters, value.getClickToActionButton());
    }
}
