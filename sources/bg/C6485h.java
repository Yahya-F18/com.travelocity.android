package bg;

import bg.InlineNotification;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import md0.sf2;
import nd0.C54812wl;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: InlineNotificationImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lbg/h;", "Lma/a;", "Lbg/a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lbg/a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lbg/a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bg.h */
/* loaded from: classes13.dex */
public final class C6485h implements InterfaceC46460a<InlineNotification> {

    /* renamed from: a */
    @NotNull
    public static final C6485h f34237a = new C6485h();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("type", "title", "body", "subBody", "containerLink", OTUXParamsKeys.OT_UX_LINKS, "revealActions", IconElement.JSON_PROPERTY_ICON);

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InlineNotification fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        sf2 sf2VarFromJson = null;
        InlineNotification.Title title = null;
        List list = null;
        List list2 = null;
        InlineNotification.ContainerLink containerLink = null;
        List list3 = null;
        List list4 = null;
        InlineNotification.Icon icon = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    sf2VarFromJson = C54812wl.f217212a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    title = (InlineNotification.Title) C46463b.m146338b(C46463b.m146339c(C6491n.f34249a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C6482e.f34231a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C6489l.f34245a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    containerLink = (InlineNotification.ContainerLink) C46463b.m146338b(C46463b.m146340d(C6483f.f34233a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C6486i.f34239a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    list4 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C6488k.f34243a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    icon = (InlineNotification.Icon) C46463b.m146338b(C46463b.m146339c(C6484g.f34235a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (sf2VarFromJson != null) {
                        return new InlineNotification(sf2VarFromJson, title, list, list2, containerLink, list3, list4, icon);
                    }
                    C46471f.m146418a(reader, "type");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull InlineNotification value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("type");
        C54812wl.f217212a.toJson(writer, customScalarAdapters, value.getType());
        writer.mo193593r0("title");
        C46463b.m146338b(C46463b.m146339c(C6491n.f34249a, true)).toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("body");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C6482e.f34231a, true))).toJson(writer, customScalarAdapters, value.m28205a());
        writer.mo193593r0("subBody");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C6489l.f34245a, true))).toJson(writer, customScalarAdapters, value.m28210f());
        writer.mo193593r0("containerLink");
        C46463b.m146338b(C46463b.m146340d(C6483f.f34233a, false, 1, null)).toJson(writer, customScalarAdapters, value.getContainerLink());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_LINKS);
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C6486i.f34239a, false, 1, null))).toJson(writer, customScalarAdapters, value.m28208d());
        writer.mo193593r0("revealActions");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C6488k.f34243a, true))).toJson(writer, customScalarAdapters, value.m28209e());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C6484g.f34235a, true)).toJson(writer, customScalarAdapters, value.getIcon());
    }
}
