package lg1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import lg1.CommunicationCenterConversationEntity;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CommunicationCenterConversationEntityImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llg1/s0;", "Lma/a;", "Llg1/p0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llg1/p0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llg1/p0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lg1.s0 */
/* loaded from: classes17.dex */
public final class C43936s0 implements InterfaceC46460a<CommunicationCenterConversationEntity> {

    /* renamed from: a */
    @NotNull
    public static final C43936s0 f176253a = new C43936s0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("banner", "status", "entityName", "tripDate", "viewDetailButton", "navigationIcon", "impressionAnalytics", "clickAnalytics");

    /* renamed from: c */
    public static final int f176255c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CommunicationCenterConversationEntity fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CommunicationCenterConversationEntity.Banner banner = null;
        CommunicationCenterConversationEntity.Status status = null;
        CommunicationCenterConversationEntity.EntityName entityName = null;
        CommunicationCenterConversationEntity.TripDate tripDate = null;
        CommunicationCenterConversationEntity.ViewDetailButton viewDetailButton = null;
        CommunicationCenterConversationEntity.NavigationIcon navigationIcon = null;
        List list = null;
        List list2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    banner = (CommunicationCenterConversationEntity.Banner) C46463b.m146338b(C46463b.m146339c(C43926q0.f176210a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    status = (CommunicationCenterConversationEntity.Status) C46463b.m146338b(C46463b.m146339c(C43956w0.f176329a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    entityName = (CommunicationCenterConversationEntity.EntityName) C46463b.m146338b(C46463b.m146339c(C43941t0.f176281a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    tripDate = (CommunicationCenterConversationEntity.TripDate) C46463b.m146338b(C46463b.m146339c(C43961x0.f176344a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    viewDetailButton = (CommunicationCenterConversationEntity.ViewDetailButton) C46463b.m146338b(C46463b.m146339c(C43966y0.f176385a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    navigationIcon = (CommunicationCenterConversationEntity.NavigationIcon) C46463b.m146338b(C46463b.m146339c(C43951v0.f176311a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43946u0.f176296a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43931r0.f176225a, true))).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    return new CommunicationCenterConversationEntity(banner, status, entityName, tripDate, viewDetailButton, navigationIcon, list, list2);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CommunicationCenterConversationEntity value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("banner");
        C46463b.m146338b(C46463b.m146339c(C43926q0.f176210a, true)).toJson(writer, customScalarAdapters, value.getBanner());
        writer.mo193593r0("status");
        C46463b.m146338b(C46463b.m146339c(C43956w0.f176329a, true)).toJson(writer, customScalarAdapters, value.getStatus());
        writer.mo193593r0("entityName");
        C46463b.m146338b(C46463b.m146339c(C43941t0.f176281a, true)).toJson(writer, customScalarAdapters, value.getEntityName());
        writer.mo193593r0("tripDate");
        C46463b.m146338b(C46463b.m146339c(C43961x0.f176344a, true)).toJson(writer, customScalarAdapters, value.getTripDate());
        writer.mo193593r0("viewDetailButton");
        C46463b.m146338b(C46463b.m146339c(C43966y0.f176385a, true)).toJson(writer, customScalarAdapters, value.getViewDetailButton());
        writer.mo193593r0("navigationIcon");
        C46463b.m146338b(C46463b.m146339c(C43951v0.f176311a, true)).toJson(writer, customScalarAdapters, value.getNavigationIcon());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43946u0.f176296a, true))).toJson(writer, customScalarAdapters, value.m138030d());
        writer.mo193593r0("clickAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43931r0.f176225a, true))).toJson(writer, customScalarAdapters, value.m138028b());
    }
}
