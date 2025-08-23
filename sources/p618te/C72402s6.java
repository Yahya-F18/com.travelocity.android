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
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p618te.VirtualAgentControlInboundCardMessageFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: VirtualAgentControlInboundCardMessageFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lte/s6;", "Lma/a;", "Lte/j6;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lte/j6;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lte/j6;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: te.s6 */
/* loaded from: classes13.dex */
public final class C72402s6 implements InterfaceC46460a<VirtualAgentControlInboundCardMessageFragment> {

    /* renamed from: a */
    @NotNull
    public static final C72402s6 f290553a = new C72402s6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("avatar", "eyebrow", Key.METADATA, "stateUpdates", "header", "primary", "__typename");

    /* renamed from: c */
    public static final int f290555c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public VirtualAgentControlInboundCardMessageFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        VirtualAgentControlInboundCardMessageFragment.Avatar avatar = null;
        String strFromJson = null;
        VirtualAgentControlInboundCardMessageFragment.Metadata metadata = null;
        VirtualAgentControlInboundCardMessageFragment.StateUpdates stateUpdates = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    avatar = (VirtualAgentControlInboundCardMessageFragment.Avatar) C46463b.m146338b(C46463b.m146339c(C72314k6.f290131a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    metadata = (VirtualAgentControlInboundCardMessageFragment.Metadata) C46463b.m146339c(C72347n6.f290334a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    stateUpdates = (VirtualAgentControlInboundCardMessageFragment.StateUpdates) C46463b.m146338b(C46463b.m146340d(C72391r6.f290505a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson4 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (metadata == null) {
                        C46471f.m146418a(reader, Key.METADATA);
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "primary");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson4 != null) {
                        return new VirtualAgentControlInboundCardMessageFragment(avatar, strFromJson, metadata, stateUpdates, strFromJson2, strFromJson3, strFromJson4);
                    }
                    C46471f.m146418a(reader, "__typename");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull VirtualAgentControlInboundCardMessageFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("avatar");
        C46463b.m146338b(C46463b.m146339c(C72314k6.f290131a, true)).toJson(writer, customScalarAdapters, value.getAvatar());
        writer.mo193593r0("eyebrow");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getEyebrow());
        writer.mo193593r0(Key.METADATA);
        C46463b.m146339c(C72347n6.f290334a, true).toJson(writer, customScalarAdapters, value.getMetadata());
        writer.mo193593r0("stateUpdates");
        C46463b.m146338b(C46463b.m146340d(C72391r6.f290505a, false, 1, null)).toJson(writer, customScalarAdapters, value.getStateUpdates());
        writer.mo193593r0("header");
        c46496r0.toJson(writer, customScalarAdapters, value.getHeader());
        writer.mo193593r0("primary");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("__typename");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
    }
}
