package p618te;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p618te.DynamicCardActionFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: DynamicCardActionFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lte/n0;", "Lma/a;", "Lte/j0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lte/j0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lte/j0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: te.n0 */
/* loaded from: classes13.dex */
public final class C72341n0 implements InterfaceC46460a<DynamicCardActionFragment> {

    /* renamed from: a */
    @NotNull
    public static final C72341n0 f290271a = new C72341n0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("dialog", "event", "link", "properties", "webview");

    /* renamed from: c */
    public static final int f290273c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DynamicCardActionFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        DynamicCardActionFragment.Dialog dialog = null;
        DynamicCardActionFragment.Event event = null;
        DynamicCardActionFragment.Link link = null;
        DynamicCardActionFragment.Properties properties = null;
        DynamicCardActionFragment.Webview webview = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                dialog = (DynamicCardActionFragment.Dialog) C46463b.m146338b(C46463b.m146340d(C72330m0.f290197a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                event = (DynamicCardActionFragment.Event) C46463b.m146338b(C46463b.m146340d(C72352o0.f290378a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                link = (DynamicCardActionFragment.Link) C46463b.m146338b(C46463b.m146340d(C72374q0.f290444a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                properties = (DynamicCardActionFragment.Properties) C46463b.m146338b(C46463b.m146340d(C72385r0.f290487a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    return new DynamicCardActionFragment(dialog, event, link, properties, webview);
                }
                webview = (DynamicCardActionFragment.Webview) C46463b.m146338b(C46463b.m146340d(C72418u0.f290638a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DynamicCardActionFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("dialog");
        C46463b.m146338b(C46463b.m146340d(C72330m0.f290197a, false, 1, null)).toJson(writer, customScalarAdapters, value.getDialog());
        writer.mo193593r0("event");
        C46463b.m146338b(C46463b.m146340d(C72352o0.f290378a, false, 1, null)).toJson(writer, customScalarAdapters, value.getEvent());
        writer.mo193593r0("link");
        C46463b.m146338b(C46463b.m146340d(C72374q0.f290444a, false, 1, null)).toJson(writer, customScalarAdapters, value.getLink());
        writer.mo193593r0("properties");
        C46463b.m146338b(C46463b.m146340d(C72385r0.f290487a, false, 1, null)).toJson(writer, customScalarAdapters, value.getProperties());
        writer.mo193593r0("webview");
        C46463b.m146338b(C46463b.m146340d(C72418u0.f290638a, false, 1, null)).toJson(writer, customScalarAdapters, value.getWebview());
    }
}
