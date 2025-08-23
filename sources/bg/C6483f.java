package bg;

import bg.InlineNotification;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import md0.xe2;
import nd0.C54405ll;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: InlineNotificationImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lbg/f;", "Lma/a;", "Lbg/a$e;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lbg/a$e;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lbg/a$e;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bg.f */
/* loaded from: classes13.dex */
public final class C6483f implements InterfaceC46460a<InlineNotification.ContainerLink> {

    /* renamed from: a */
    @NotNull
    public static final C6483f f34233a = new C6483f();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("uri", "target", "actions");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InlineNotification.ContainerLink fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        InlineNotification.Uri uri = null;
        xe2 xe2Var = null;
        List list = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                uri = (InlineNotification.Uri) C46463b.m146338b(C46463b.m146339c(C6493p.f34253a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                xe2Var = (xe2) C46463b.m146338b(C54405ll.f216803a).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    return new InlineNotification.ContainerLink(uri, xe2Var, list);
                }
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C6480c.f34227a, true))).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull InlineNotification.ContainerLink value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("uri");
        C46463b.m146338b(C46463b.m146339c(C6493p.f34253a, true)).toJson(writer, customScalarAdapters, value.getUri());
        writer.mo193593r0("target");
        C46463b.m146338b(C54405ll.f216803a).toJson(writer, customScalarAdapters, value.getTarget());
        writer.mo193593r0("actions");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C6480c.f34227a, true))).toJson(writer, customScalarAdapters, value.m28220a());
    }
}
