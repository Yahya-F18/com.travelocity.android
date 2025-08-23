package kg1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import jg1.CommunicationCenterConversationByIdQuery;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CommunicationCenterConversationByIdQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkg1/c;", "Lma/a;", "Ljg1/a$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ljg1/a$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ljg1/a$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kg1.c */
/* loaded from: classes17.dex */
public final class C40424c implements InterfaceC46460a<CommunicationCenterConversationByIdQuery.CommunicationCenterConversationById> {

    /* renamed from: a */
    @NotNull
    public static final C40424c f157273a = new C40424c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("banner", "heading", "conversation", "genericConversation");

    /* renamed from: c */
    public static final int f157275c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CommunicationCenterConversationByIdQuery.CommunicationCenterConversationById fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CommunicationCenterConversationByIdQuery.Banner banner = null;
        CommunicationCenterConversationByIdQuery.Heading heading = null;
        CommunicationCenterConversationByIdQuery.Conversation conversation = null;
        CommunicationCenterConversationByIdQuery.GenericConversation genericConversation = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                banner = (CommunicationCenterConversationByIdQuery.Banner) C46463b.m146338b(C46463b.m146339c(C40420a.f157263a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                heading = (CommunicationCenterConversationByIdQuery.Heading) C46463b.m146338b(C46463b.m146339c(C40432g.f157295a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                conversation = (CommunicationCenterConversationByIdQuery.Conversation) C46463b.m146338b(C46463b.m146339c(C40426d.f157279a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    return new CommunicationCenterConversationByIdQuery.CommunicationCenterConversationById(banner, heading, conversation, genericConversation);
                }
                genericConversation = (CommunicationCenterConversationByIdQuery.GenericConversation) C46463b.m146338b(C46463b.m146339c(C40430f.f157291a, true)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CommunicationCenterConversationByIdQuery.CommunicationCenterConversationById value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("banner");
        C46463b.m146338b(C46463b.m146339c(C40420a.f157263a, true)).toJson(writer, customScalarAdapters, value.getBanner());
        writer.mo193593r0("heading");
        C46463b.m146338b(C46463b.m146339c(C40432g.f157295a, true)).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("conversation");
        C46463b.m146338b(C46463b.m146339c(C40426d.f157279a, true)).toJson(writer, customScalarAdapters, value.getConversation());
        writer.mo193593r0("genericConversation");
        C46463b.m146338b(C46463b.m146339c(C40430f.f157291a, true)).toJson(writer, customScalarAdapters, value.getGenericConversation());
    }
}
