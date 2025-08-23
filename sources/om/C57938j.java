package om;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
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
import md0.cc0;
import nd0.C54761v7;
import om.CustomerNotification;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CustomerNotificationImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lom/j;", "Lma/a;", "Lom/a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lom/a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lom/a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: om.j */
/* loaded from: classes14.dex */
public final class C57938j implements InterfaceC46460a<CustomerNotification> {

    /* renamed from: a */
    @NotNull
    public static final C57938j f230397a = new C57938j();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("title", "body", "containerLink", OTUXParamsKeys.OT_UX_LINKS, IconElement.JSON_PROPERTY_ICON, "revealActions", "type");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CustomerNotification fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CustomerNotification.Title title = null;
        List list = null;
        CustomerNotification.ContainerLink containerLink = null;
        List list2 = null;
        CustomerNotification.Icon icon = null;
        List list3 = null;
        cc0 cc0VarFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    title = (CustomerNotification.Title) C46463b.m146338b(C46463b.m146339c(C57942n.f230405a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C57936h.f230393a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    containerLink = (CustomerNotification.ContainerLink) C46463b.m146338b(C46463b.m146339c(C57937i.f230395a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C57940l.f230401a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    icon = (CustomerNotification.Icon) C46463b.m146338b(C46463b.m146339c(C57939k.f230399a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C57941m.f230403a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    cc0VarFromJson = C54761v7.f217161a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (cc0VarFromJson != null) {
                        return new CustomerNotification(title, list, containerLink, list2, icon, list3, cc0VarFromJson);
                    }
                    C46471f.m146418a(reader, "type");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CustomerNotification value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("title");
        C46463b.m146338b(C46463b.m146339c(C57942n.f230405a, true)).toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("body");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C57936h.f230393a, true))).toJson(writer, customScalarAdapters, value.m181154a());
        writer.mo193593r0("containerLink");
        C46463b.m146338b(C46463b.m146339c(C57937i.f230395a, true)).toJson(writer, customScalarAdapters, value.getContainerLink());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_LINKS);
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C57940l.f230401a, true))).toJson(writer, customScalarAdapters, value.m181157d());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C57939k.f230399a, true)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("revealActions");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C57941m.f230403a, true))).toJson(writer, customScalarAdapters, value.m181158e());
        writer.mo193593r0("type");
        C54761v7.f217161a.toJson(writer, customScalarAdapters, value.getType());
    }
}
