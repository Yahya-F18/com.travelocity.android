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
import p618te.VirtualAgentControlMessageLoaderFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: VirtualAgentControlMessageLoaderFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lte/f9;", "Lma/a;", "Lte/y8;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lte/y8;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lte/y8;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: te.f9 */
/* loaded from: classes13.dex */
public final class C72262f9 implements InterfaceC46460a<VirtualAgentControlMessageLoaderFragment> {

    /* renamed from: a */
    @NotNull
    public static final C72262f9 f289852a = new C72262f9();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("conversationHistoryAttributes", "loaderText", "retryIcon", "retryText", "__typename");

    /* renamed from: c */
    public static final int f289854c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public VirtualAgentControlMessageLoaderFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List list = null;
        String strFromJson = null;
        VirtualAgentControlMessageLoaderFragment.RetryIcon retryIcon = null;
        VirtualAgentControlMessageLoaderFragment.RetryText retryText = null;
        String strFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C72481z8.f290977a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                retryIcon = (VirtualAgentControlMessageLoaderFragment.RetryIcon) C46463b.m146339c(C72229c9.f289723a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                retryText = (VirtualAgentControlMessageLoaderFragment.RetryText) C46463b.m146339c(C72240d9.f289760a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (retryIcon == null) {
            C46471f.m146418a(reader, "retryIcon");
            throw new KotlinNothingValueException();
        }
        if (retryText == null) {
            C46471f.m146418a(reader, "retryText");
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 != null) {
            return new VirtualAgentControlMessageLoaderFragment(list, strFromJson, retryIcon, retryText, strFromJson2);
        }
        C46471f.m146418a(reader, "__typename");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull VirtualAgentControlMessageLoaderFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("conversationHistoryAttributes");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C72481z8.f290977a, true))).toJson(writer, customScalarAdapters, value.m226458a());
        writer.mo193593r0("loaderText");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getLoaderText());
        writer.mo193593r0("retryIcon");
        C46463b.m146339c(C72229c9.f289723a, true).toJson(writer, customScalarAdapters, value.getRetryIcon());
        writer.mo193593r0("retryText");
        C46463b.m146339c(C72240d9.f289760a, true).toJson(writer, customScalarAdapters, value.getRetryText());
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
    }
}
