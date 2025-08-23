package p618te;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p618te.VirtualAgentControlInboundFileMessageFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: VirtualAgentControlInboundFileMessageFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lte/a8;", "Lma/a;", "Lte/h7;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lte/h7;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lte/h7;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: te.a8 */
/* loaded from: classes13.dex */
public final class C72206a8 implements InterfaceC46460a<VirtualAgentControlInboundFileMessageFragment> {

    /* renamed from: a */
    @NotNull
    public static final C72206a8 f289645a = new C72206a8();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("attachmentList", "eyebrow", "avatar", Key.METADATA, "stateUpdates", "__typename");

    /* renamed from: c */
    public static final int f289647c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public VirtualAgentControlInboundFileMessageFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List list = null;
        String strFromJson = null;
        VirtualAgentControlInboundFileMessageFragment.Avatar avatar = null;
        VirtualAgentControlInboundFileMessageFragment.Metadata metadata = null;
        VirtualAgentControlInboundFileMessageFragment.StateUpdates stateUpdates = null;
        String strFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C72315k7.f290134a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                avatar = (VirtualAgentControlInboundFileMessageFragment.Avatar) C46463b.m146338b(C46463b.m146339c(C72337m7.f290246a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                metadata = (VirtualAgentControlInboundFileMessageFragment.Metadata) C46463b.m146339c(C72381q7.f290466a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                stateUpdates = (VirtualAgentControlInboundFileMessageFragment.StateUpdates) C46463b.m146338b(C46463b.m146340d(C72480z7.f290974a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (metadata == null) {
            C46471f.m146418a(reader, Key.METADATA);
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 != null) {
            return new VirtualAgentControlInboundFileMessageFragment(list, strFromJson, avatar, metadata, stateUpdates, strFromJson2);
        }
        C46471f.m146418a(reader, "__typename");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull VirtualAgentControlInboundFileMessageFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("attachmentList");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C72315k7.f290134a, true))).toJson(writer, customScalarAdapters, value.m225651a());
        writer.mo193593r0("eyebrow");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getEyebrow());
        writer.mo193593r0("avatar");
        C46463b.m146338b(C46463b.m146339c(C72337m7.f290246a, true)).toJson(writer, customScalarAdapters, value.getAvatar());
        writer.mo193593r0(Key.METADATA);
        C46463b.m146339c(C72381q7.f290466a, true).toJson(writer, customScalarAdapters, value.getMetadata());
        writer.mo193593r0("stateUpdates");
        C46463b.m146338b(C46463b.m146340d(C72480z7.f290974a, false, 1, null)).toJson(writer, customScalarAdapters, value.getStateUpdates());
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
    }
}
