package p734xb;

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
import p699wb.CommunicationCenterMessageProductDetailQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CommunicationCenterMessageProductDetailQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxb/g1;", "Lma/a;", "Lwb/i$b;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwb/i$b;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwb/i$b;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xb.g1 */
/* loaded from: classes12.dex */
public final class C82036g1 implements InterfaceC46460a<CommunicationCenterMessageProductDetailQuery.CommunicationCenterMessageProductDetail> {

    /* renamed from: a */
    @NotNull
    public static final C82036g1 f339123a = new C82036g1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "entityName", "entityOwner", "messageId", "navigationIcon", "status", "viewDetailButton");

    /* renamed from: c */
    public static final int f339125c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CommunicationCenterMessageProductDetailQuery.CommunicationCenterMessageProductDetail fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        CommunicationCenterMessageProductDetailQuery.EntityName entityName = null;
        CommunicationCenterMessageProductDetailQuery.EntityOwner entityOwner = null;
        String strFromJson2 = null;
        CommunicationCenterMessageProductDetailQuery.NavigationIcon navigationIcon = null;
        CommunicationCenterMessageProductDetailQuery.Status status = null;
        CommunicationCenterMessageProductDetailQuery.ViewDetailButton viewDetailButton = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    entityName = (CommunicationCenterMessageProductDetailQuery.EntityName) C46463b.m146338b(C46463b.m146339c(C82095j1.f339280a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    entityOwner = (CommunicationCenterMessageProductDetailQuery.EntityOwner) C46463b.m146338b(C46463b.m146340d(C82115k1.f339338a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    navigationIcon = (CommunicationCenterMessageProductDetailQuery.NavigationIcon) C46463b.m146338b(C46463b.m146339c(C82155m1.f339448a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    status = (CommunicationCenterMessageProductDetailQuery.Status) C46463b.m146338b(C46463b.m146339c(C82175n1.f339504a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    viewDetailButton = (CommunicationCenterMessageProductDetailQuery.ViewDetailButton) C46463b.m146338b(C46463b.m146339c(C82195o1.f339558a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 != null) {
                        return new CommunicationCenterMessageProductDetailQuery.CommunicationCenterMessageProductDetail(strFromJson, entityName, entityOwner, strFromJson2, navigationIcon, status, viewDetailButton);
                    }
                    C46471f.m146418a(reader, "messageId");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CommunicationCenterMessageProductDetailQuery.CommunicationCenterMessageProductDetail value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("entityName");
        C46463b.m146338b(C46463b.m146339c(C82095j1.f339280a, true)).toJson(writer, customScalarAdapters, value.getEntityName());
        writer.mo193593r0("entityOwner");
        C46463b.m146338b(C46463b.m146340d(C82115k1.f339338a, false, 1, null)).toJson(writer, customScalarAdapters, value.getEntityOwner());
        writer.mo193593r0("messageId");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getMessageId());
        writer.mo193593r0("navigationIcon");
        C46463b.m146338b(C46463b.m146339c(C82155m1.f339448a, true)).toJson(writer, customScalarAdapters, value.getNavigationIcon());
        writer.mo193593r0("status");
        C46463b.m146338b(C46463b.m146339c(C82175n1.f339504a, true)).toJson(writer, customScalarAdapters, value.getStatus());
        writer.mo193593r0("viewDetailButton");
        C46463b.m146338b(C46463b.m146339c(C82195o1.f339558a, true)).toJson(writer, customScalarAdapters, value.getViewDetailButton());
    }
}
