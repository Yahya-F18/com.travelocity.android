package p473od;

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
import p473od.SocialConnectionsHubPendingSection;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: SocialConnectionsHubPendingSectionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lod/j0;", "Lma/a;", "Lod/z$j;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lod/z$j;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lod/z$j;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: od.j0 */
/* loaded from: classes12.dex */
public final class C57314j0 implements InterfaceC46460a<SocialConnectionsHubPendingSection.Item> {

    /* renamed from: a */
    @NotNull
    public static final C57314j0 f227453a = new C57314j0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "requestedFrom", "acceptButton", "denyButton");

    /* renamed from: c */
    public static final int f227455c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SocialConnectionsHubPendingSection.Item fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        SocialConnectionsHubPendingSection.RequestedFrom requestedFrom = null;
        SocialConnectionsHubPendingSection.AcceptButton acceptButton = null;
        SocialConnectionsHubPendingSection.DenyButton denyButton = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                requestedFrom = (SocialConnectionsHubPendingSection.RequestedFrom) C46463b.m146340d(C57323m0.f227507a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                acceptButton = (SocialConnectionsHubPendingSection.AcceptButton) C46463b.m146340d(C57283a0.f227355a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                denyButton = (SocialConnectionsHubPendingSection.DenyButton) C46463b.m146340d(C57295d0.f227397a, false, 1, null).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }
        if (requestedFrom == null) {
            C46471f.m146418a(reader, "requestedFrom");
            throw new KotlinNothingValueException();
        }
        if (acceptButton == null) {
            C46471f.m146418a(reader, "acceptButton");
            throw new KotlinNothingValueException();
        }
        if (denyButton != null) {
            return new SocialConnectionsHubPendingSection.Item(strFromJson, requestedFrom, acceptButton, denyButton);
        }
        C46471f.m146418a(reader, "denyButton");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SocialConnectionsHubPendingSection.Item value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("requestedFrom");
        C46463b.m146340d(C57323m0.f227507a, false, 1, null).toJson(writer, customScalarAdapters, value.getRequestedFrom());
        writer.mo193593r0("acceptButton");
        C46463b.m146340d(C57283a0.f227355a, false, 1, null).toJson(writer, customScalarAdapters, value.getAcceptButton());
        writer.mo193593r0("denyButton");
        C46463b.m146340d(C57295d0.f227397a, false, 1, null).toJson(writer, customScalarAdapters, value.getDenyButton());
    }
}
