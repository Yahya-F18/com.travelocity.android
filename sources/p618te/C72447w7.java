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
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p618te.VirtualAgentControlInboundFileMessageFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: VirtualAgentControlInboundFileMessageFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lte/w7;", "Lma/a;", "Lte/h7$o;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lte/h7$o;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lte/h7$o;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: te.w7 */
/* loaded from: classes13.dex */
public final class C72447w7 implements InterfaceC46460a<VirtualAgentControlInboundFileMessageFragment.OnVirtualAgentControlFileItem> {

    /* renamed from: a */
    @NotNull
    public static final C72447w7 f290736a = new C72447w7();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("attachmentMetadata", "attachmentLink");

    /* renamed from: c */
    public static final int f290738c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public VirtualAgentControlInboundFileMessageFragment.OnVirtualAgentControlFileItem fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        VirtualAgentControlInboundFileMessageFragment.AttachmentMetadata attachmentMetadata = null;
        VirtualAgentControlInboundFileMessageFragment.AttachmentLink attachmentLink = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                attachmentMetadata = (VirtualAgentControlInboundFileMessageFragment.AttachmentMetadata) C46463b.m146338b(C46463b.m146339c(C72326l7.f290185a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 1) {
                    break;
                }
                attachmentLink = (VirtualAgentControlInboundFileMessageFragment.AttachmentLink) C46463b.m146339c(C72304j7.f290093a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (attachmentLink != null) {
            return new VirtualAgentControlInboundFileMessageFragment.OnVirtualAgentControlFileItem(attachmentMetadata, attachmentLink);
        }
        C46471f.m146418a(reader, "attachmentLink");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull VirtualAgentControlInboundFileMessageFragment.OnVirtualAgentControlFileItem value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("attachmentMetadata");
        C46463b.m146338b(C46463b.m146339c(C72326l7.f290185a, true)).toJson(writer, customScalarAdapters, value.getAttachmentMetadata());
        writer.mo193593r0("attachmentLink");
        C46463b.m146339c(C72304j7.f290093a, true).toJson(writer, customScalarAdapters, value.getAttachmentLink());
    }
}
