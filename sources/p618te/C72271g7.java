package p618te;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.p063eg.clickstream.serde.Key;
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
import p618te.VirtualAgentControlInboundDynamicCardMessageFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: VirtualAgentControlInboundDynamicCardMessageFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lte/g7;", "Lma/a;", "Lte/t6;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lte/t6;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lte/t6;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: te.g7 */
/* loaded from: classes13.dex */
public final class C72271g7 implements InterfaceC46460a<VirtualAgentControlInboundDynamicCardMessageFragment> {

    /* renamed from: a */
    @NotNull
    public static final C72271g7 f289879a = new C72271g7();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("avatar", "eyebrow", Key.METADATA, "stateUpdates", "cardCarousel", "cardPayload", "dynamicCard", "carousel", "quickReplies", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "webviewUriAppender", "__typename");

    /* renamed from: c */
    public static final int f289881c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public VirtualAgentControlInboundDynamicCardMessageFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        VirtualAgentControlInboundDynamicCardMessageFragment.Avatar avatar;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        VirtualAgentControlInboundDynamicCardMessageFragment.Avatar avatar2 = null;
        String strFromJson = null;
        VirtualAgentControlInboundDynamicCardMessageFragment.Metadata metadata = null;
        VirtualAgentControlInboundDynamicCardMessageFragment.StateUpdates stateUpdates = null;
        VirtualAgentControlInboundDynamicCardMessageFragment.CardCarousel cardCarousel = null;
        String strFromJson2 = null;
        VirtualAgentControlInboundDynamicCardMessageFragment.DynamicCard dynamicCard = null;
        VirtualAgentControlInboundDynamicCardMessageFragment.Carousel carousel = null;
        List list = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    avatar2 = (VirtualAgentControlInboundDynamicCardMessageFragment.Avatar) C46463b.m146338b(C46463b.m146339c(C72424u6.f290656a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 1:
                    avatar = avatar2;
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    avatar = avatar2;
                    metadata = (VirtualAgentControlInboundDynamicCardMessageFragment.Metadata) C46463b.m146339c(C72205a7.f289642a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    avatar = avatar2;
                    stateUpdates = (VirtualAgentControlInboundDynamicCardMessageFragment.StateUpdates) C46463b.m146338b(C46463b.m146340d(C72260f7.f289846a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    cardCarousel = (VirtualAgentControlInboundDynamicCardMessageFragment.CardCarousel) C46463b.m146338b(C46463b.m146339c(C72435v6.f290698a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 5:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    continue;
                case 6:
                    dynamicCard = (VirtualAgentControlInboundDynamicCardMessageFragment.DynamicCard) C46463b.m146338b(C46463b.m146339c(C72468y6.f290892a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 7:
                    carousel = (VirtualAgentControlInboundDynamicCardMessageFragment.Carousel) C46463b.m146338b(C46463b.m146339c(C72446w6.f290733a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 8:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C72249e7.f289808a, true))).fromJson(reader, customScalarAdapters);
                    continue;
                case 9:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    continue;
                case 10:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    continue;
                case 11:
                    strFromJson5 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    continue;
                default:
                    if (metadata == null) {
                        C46471f.m146418a(reader, Key.METADATA);
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson5 != null) {
                        return new VirtualAgentControlInboundDynamicCardMessageFragment(avatar2, strFromJson, metadata, stateUpdates, cardCarousel, strFromJson2, dynamicCard, carousel, list, strFromJson3, strFromJson4, strFromJson5);
                    }
                    C46471f.m146418a(reader, "__typename");
                    throw new KotlinNothingValueException();
            }
            avatar2 = avatar;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull VirtualAgentControlInboundDynamicCardMessageFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("avatar");
        C46463b.m146338b(C46463b.m146339c(C72424u6.f290656a, true)).toJson(writer, customScalarAdapters, value.getAvatar());
        writer.mo193593r0("eyebrow");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getEyebrow());
        writer.mo193593r0(Key.METADATA);
        C46463b.m146339c(C72205a7.f289642a, true).toJson(writer, customScalarAdapters, value.getMetadata());
        writer.mo193593r0("stateUpdates");
        C46463b.m146338b(C46463b.m146340d(C72260f7.f289846a, false, 1, null)).toJson(writer, customScalarAdapters, value.getStateUpdates());
        writer.mo193593r0("cardCarousel");
        C46463b.m146338b(C46463b.m146339c(C72435v6.f290698a, true)).toJson(writer, customScalarAdapters, value.getCardCarousel());
        writer.mo193593r0("cardPayload");
        c46496r0.toJson(writer, customScalarAdapters, value.getCardPayload());
        writer.mo193593r0("dynamicCard");
        C46463b.m146338b(C46463b.m146339c(C72468y6.f290892a, true)).toJson(writer, customScalarAdapters, value.getDynamicCard());
        writer.mo193593r0("carousel");
        C46463b.m146338b(C46463b.m146339c(C72446w6.f290733a, true)).toJson(writer, customScalarAdapters, value.getCarousel());
        writer.mo193593r0("quickReplies");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C72249e7.f289808a, true))).toJson(writer, customScalarAdapters, value.m226198i());
        writer.mo193593r0(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL);
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibilityLabel());
        writer.mo193593r0("webviewUriAppender");
        c46496r0.toJson(writer, customScalarAdapters, value.getWebviewUriAppender());
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
    }
}
