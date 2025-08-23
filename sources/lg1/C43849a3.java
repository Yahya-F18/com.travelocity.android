package lg1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import lg1.CommunicationCenterNotifications;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CommunicationCenterNotificationsImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llg1/a3;", "Lma/a;", "Llg1/x2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llg1/x2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llg1/x2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lg1.a3 */
/* loaded from: classes17.dex */
public final class C43849a3 implements InterfaceC46460a<CommunicationCenterNotifications> {

    /* renamed from: a */
    @NotNull
    public static final C43849a3 f175800a = new C43849a3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("emptyState", "heading", "notifications", "genericNotifications", "redirectPath", "showAllButton", "banner", "actionCards", "impressionAnalytics", "revealActions");

    /* renamed from: c */
    public static final int f175802c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CommunicationCenterNotifications fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CommunicationCenterNotifications.EmptyState emptyState = null;
        CommunicationCenterNotifications.Heading heading = null;
        List list = null;
        List list2 = null;
        String strFromJson = null;
        CommunicationCenterNotifications.ShowAllButton showAllButton = null;
        CommunicationCenterNotifications.Banner banner = null;
        List list3 = null;
        List list4 = null;
        List list5 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    emptyState = (CommunicationCenterNotifications.EmptyState) C46463b.m146339c(C43854b3.f175815a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    heading = (CommunicationCenterNotifications.Heading) C46463b.m146339c(C43864d3.f175875a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43874f3.f175936a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43859c3.f175860a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    showAllButton = (CommunicationCenterNotifications.ShowAllButton) C46463b.m146338b(C46463b.m146339c(C43884h3.f175974a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    banner = (CommunicationCenterNotifications.Banner) C46463b.m146338b(C46463b.m146339c(C43973z2.f176426a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43968y2.f176391a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    list4 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43869e3.f175921a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    list5 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43879g3.f175951a, true))).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (emptyState == null) {
                        C46471f.m146418a(reader, "emptyState");
                        throw new KotlinNothingValueException();
                    }
                    if (heading != null) {
                        return new CommunicationCenterNotifications(emptyState, heading, list, list2, strFromJson, showAllButton, banner, list3, list4, list5);
                    }
                    C46471f.m146418a(reader, "heading");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CommunicationCenterNotifications value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("emptyState");
        C46463b.m146339c(C43854b3.f175815a, true).toJson(writer, customScalarAdapters, value.getEmptyState());
        writer.mo193593r0("heading");
        C46463b.m146339c(C43864d3.f175875a, true).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("notifications");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43874f3.f175936a, true))).toJson(writer, customScalarAdapters, value.m138208g());
        writer.mo193593r0("genericNotifications");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43859c3.f175860a, true))).toJson(writer, customScalarAdapters, value.m138205d());
        writer.mo193593r0("redirectPath");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getRedirectPath());
        writer.mo193593r0("showAllButton");
        C46463b.m146338b(C46463b.m146339c(C43884h3.f175974a, true)).toJson(writer, customScalarAdapters, value.getShowAllButton());
        writer.mo193593r0("banner");
        C46463b.m146338b(C46463b.m146339c(C43973z2.f176426a, true)).toJson(writer, customScalarAdapters, value.getBanner());
        writer.mo193593r0("actionCards");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43968y2.f176391a, true))).toJson(writer, customScalarAdapters, value.m138202a());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43869e3.f175921a, true))).toJson(writer, customScalarAdapters, value.m138207f());
        writer.mo193593r0("revealActions");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43879g3.f175951a, true))).toJson(writer, customScalarAdapters, value.m138210i());
    }
}
