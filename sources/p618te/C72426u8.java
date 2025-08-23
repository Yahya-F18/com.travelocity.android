package p618te;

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
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p618te.VirtualAgentControlInboundTextMessageFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: VirtualAgentControlInboundTextMessageFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lte/u8;", "Lma/a;", "Lte/n8$g;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lte/n8$g;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lte/n8$g;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: te.u8 */
/* loaded from: classes13.dex */
public final class C72426u8 implements InterfaceC46460a<VirtualAgentControlInboundTextMessageFragment.OnVirtualAgentControlMessageMetadata> {

    /* renamed from: a */
    @NotNull
    public static final C72426u8 f290662a = new C72426u8();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("newMessageAccessibilityAnnouncement", "messageContextAccessibilityLabel", "isActivityIndicatorMessage", "messageAuthor", "timeStamp", "messageId", "__typename");

    /* renamed from: c */
    public static final int f290664c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public VirtualAgentControlInboundTextMessageFragment.OnVirtualAgentControlMessageMetadata fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        Boolean boolFromJson = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        String strFromJson6 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    boolFromJson = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson5 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson6 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson5 == null) {
                        C46471f.m146418a(reader, "messageId");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson6 != null) {
                        return new VirtualAgentControlInboundTextMessageFragment.OnVirtualAgentControlMessageMetadata(strFromJson, strFromJson2, boolFromJson, strFromJson3, strFromJson4, strFromJson5, strFromJson6);
                    }
                    C46471f.m146418a(reader, "__typename");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull VirtualAgentControlInboundTextMessageFragment.OnVirtualAgentControlMessageMetadata value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("newMessageAccessibilityAnnouncement");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getNewMessageAccessibilityAnnouncement());
        writer.mo193593r0("messageContextAccessibilityLabel");
        c46496r0.toJson(writer, customScalarAdapters, value.getMessageContextAccessibilityLabel());
        writer.mo193593r0("isActivityIndicatorMessage");
        C46463b.f186418l.toJson(writer, customScalarAdapters, value.getIsActivityIndicatorMessage());
        writer.mo193593r0("messageAuthor");
        c46496r0.toJson(writer, customScalarAdapters, value.getMessageAuthor());
        writer.mo193593r0("timeStamp");
        c46496r0.toJson(writer, customScalarAdapters, value.getTimeStamp());
        writer.mo193593r0("messageId");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getMessageId());
        writer.mo193593r0("__typename");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
    }
}
