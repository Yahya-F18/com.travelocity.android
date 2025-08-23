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
import p699wb.CommunicationCenterConversationViewQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CommunicationCenterConversationViewQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxb/w0;", "Lma/a;", "Lwb/h$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwb/h$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwb/h$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xb.w0 */
/* loaded from: classes12.dex */
public final class C82350w0 implements InterfaceC46460a<CommunicationCenterConversationViewQuery.CommunicationCenterConversationView> {

    /* renamed from: a */
    @NotNull
    public static final C82350w0 f339975a = new C82350w0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "conversation", "conversationMetadata", "emptyState", "messageInput", "banner", "impressionAnalytics", "fileUploadSection");

    /* renamed from: c */
    public static final int f339977c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CommunicationCenterConversationViewQuery.CommunicationCenterConversationView fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        List listFromJson = null;
        CommunicationCenterConversationViewQuery.ConversationMetadata conversationMetadata = null;
        CommunicationCenterConversationViewQuery.EmptyState emptyState = null;
        CommunicationCenterConversationViewQuery.MessageInput messageInput = null;
        CommunicationCenterConversationViewQuery.Banner banner = null;
        CommunicationCenterConversationViewQuery.ImpressionAnalytics impressionAnalytics = null;
        CommunicationCenterConversationViewQuery.FileUploadSection fileUploadSection = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C82369x0.f340032a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    conversationMetadata = (CommunicationCenterConversationViewQuery.ConversationMetadata) C46463b.m146339c(C82388y0.f340081a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    emptyState = (CommunicationCenterConversationViewQuery.EmptyState) C46463b.m146338b(C46463b.m146339c(C81916a1.f338789a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    messageInput = (CommunicationCenterConversationViewQuery.MessageInput) C46463b.m146339c(C81976d1.f338957a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    banner = (CommunicationCenterConversationViewQuery.Banner) C46463b.m146338b(C46463b.m146339c(C82312u0.f339867a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    impressionAnalytics = (CommunicationCenterConversationViewQuery.ImpressionAnalytics) C46463b.m146338b(C46463b.m146339c(C81956c1.f338905a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    fileUploadSection = (CommunicationCenterConversationViewQuery.FileUploadSection) C46463b.m146338b(C46463b.m146339c(C81936b1.f338845a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "conversation");
                        throw new KotlinNothingValueException();
                    }
                    if (conversationMetadata == null) {
                        C46471f.m146418a(reader, "conversationMetadata");
                        throw new KotlinNothingValueException();
                    }
                    if (messageInput != null) {
                        return new CommunicationCenterConversationViewQuery.CommunicationCenterConversationView(strFromJson, listFromJson, conversationMetadata, emptyState, messageInput, banner, impressionAnalytics, fileUploadSection);
                    }
                    C46471f.m146418a(reader, "messageInput");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CommunicationCenterConversationViewQuery.CommunicationCenterConversationView value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("conversation");
        C46463b.m146337a(C46463b.m146339c(C82369x0.f340032a, true)).toJson(writer, customScalarAdapters, value.m248459b());
        writer.mo193593r0("conversationMetadata");
        C46463b.m146339c(C82388y0.f340081a, true).toJson(writer, customScalarAdapters, value.getConversationMetadata());
        writer.mo193593r0("emptyState");
        C46463b.m146338b(C46463b.m146339c(C81916a1.f338789a, true)).toJson(writer, customScalarAdapters, value.getEmptyState());
        writer.mo193593r0("messageInput");
        C46463b.m146339c(C81976d1.f338957a, true).toJson(writer, customScalarAdapters, value.getMessageInput());
        writer.mo193593r0("banner");
        C46463b.m146338b(C46463b.m146339c(C82312u0.f339867a, true)).toJson(writer, customScalarAdapters, value.getBanner());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146339c(C81956c1.f338905a, true)).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("fileUploadSection");
        C46463b.m146338b(C46463b.m146339c(C81936b1.f338845a, true)).toJson(writer, customScalarAdapters, value.getFileUploadSection());
    }
}
