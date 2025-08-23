package p618te;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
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
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lte/v7;", "Lma/a;", "Lte/h7$n;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lte/h7$n;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lte/h7$n;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: te.v7 */
/* loaded from: classes13.dex */
public final class C72436v7 implements InterfaceC46460a<VirtualAgentControlInboundFileMessageFragment.OnVirtualAgentControlAttachmentData> {

    /* renamed from: a */
    @NotNull
    public static final C72436v7 f290701a = new C72436v7();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("name", "mediaType", C20312i.a.f69502e, "size", "uniqueAttachmentId", "__typename");

    /* renamed from: c */
    public static final int f290703c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public VirtualAgentControlInboundFileMessageFragment.OnVirtualAgentControlAttachmentData fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        String strFromJson6 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                strFromJson4 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                strFromJson5 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                strFromJson6 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "name");
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 == null) {
            C46471f.m146418a(reader, "mediaType");
            throw new KotlinNothingValueException();
        }
        if (strFromJson3 == null) {
            C46471f.m146418a(reader, C20312i.a.f69502e);
            throw new KotlinNothingValueException();
        }
        if (strFromJson4 == null) {
            C46471f.m146418a(reader, "size");
            throw new KotlinNothingValueException();
        }
        if (strFromJson5 == null) {
            C46471f.m146418a(reader, "uniqueAttachmentId");
            throw new KotlinNothingValueException();
        }
        if (strFromJson6 != null) {
            return new VirtualAgentControlInboundFileMessageFragment.OnVirtualAgentControlAttachmentData(strFromJson, strFromJson2, strFromJson3, strFromJson4, strFromJson5, strFromJson6);
        }
        C46471f.m146418a(reader, "__typename");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull VirtualAgentControlInboundFileMessageFragment.OnVirtualAgentControlAttachmentData value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("name");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getName());
        writer.mo193593r0("mediaType");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getMediaType());
        writer.mo193593r0(C20312i.a.f69502e);
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getMediaUrl());
        writer.mo193593r0("size");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getSize());
        writer.mo193593r0("uniqueAttachmentId");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getUniqueAttachmentId());
        writer.mo193593r0("__typename");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
    }
}
