package lg1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import lg1.CommunicationCenterConversationTrip;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CommunicationCenterConversationTripImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llg1/b1;", "Lma/a;", "Llg1/z0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llg1/z0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llg1/z0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lg1.b1 */
/* loaded from: classes17.dex */
public final class C43852b1 implements InterfaceC46460a<CommunicationCenterConversationTrip> {

    /* renamed from: a */
    @NotNull
    public static final C43852b1 f175809a = new C43852b1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("tripId", "tripName", "participantsName", "inviteIcon", "navigationIcon", "clickAnalytics", "impressionAnalytics", "tripBoardNavigationIconButton");

    /* renamed from: c */
    public static final int f175811c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CommunicationCenterConversationTrip fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        CommunicationCenterConversationTrip.TripName tripName = null;
        CommunicationCenterConversationTrip.ParticipantsName participantsName = null;
        CommunicationCenterConversationTrip.InviteIcon inviteIcon = null;
        CommunicationCenterConversationTrip.NavigationIcon navigationIcon = null;
        List list = null;
        List list2 = null;
        CommunicationCenterConversationTrip.TripBoardNavigationIconButton tripBoardNavigationIconButton = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    tripName = (CommunicationCenterConversationTrip.TripName) C46463b.m146338b(C46463b.m146339c(C43882h1.f175968a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    participantsName = (CommunicationCenterConversationTrip.ParticipantsName) C46463b.m146338b(C46463b.m146339c(C43872f1.f175930a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    inviteIcon = (CommunicationCenterConversationTrip.InviteIcon) C46463b.m146338b(C46463b.m146339c(C43862d1.f175869a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    navigationIcon = (CommunicationCenterConversationTrip.NavigationIcon) C46463b.m146338b(C46463b.m146339c(C43867e1.f175915a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43847a1.f175794a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43857c1.f175824a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    tripBoardNavigationIconButton = (CommunicationCenterConversationTrip.TripBoardNavigationIconButton) C46463b.m146338b(C46463b.m146339c(C43877g1.f175945a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    return new CommunicationCenterConversationTrip(strFromJson, tripName, participantsName, inviteIcon, navigationIcon, list, list2, tripBoardNavigationIconButton);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CommunicationCenterConversationTrip value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("tripId");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getTripId());
        writer.mo193593r0("tripName");
        C46463b.m146338b(C46463b.m146339c(C43882h1.f175968a, true)).toJson(writer, customScalarAdapters, value.getTripName());
        writer.mo193593r0("participantsName");
        C46463b.m146338b(C46463b.m146339c(C43872f1.f175930a, true)).toJson(writer, customScalarAdapters, value.getParticipantsName());
        writer.mo193593r0("inviteIcon");
        C46463b.m146338b(C46463b.m146339c(C43862d1.f175869a, true)).toJson(writer, customScalarAdapters, value.getInviteIcon());
        writer.mo193593r0("navigationIcon");
        C46463b.m146338b(C46463b.m146339c(C43867e1.f175915a, true)).toJson(writer, customScalarAdapters, value.getNavigationIcon());
        writer.mo193593r0("clickAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43847a1.f175794a, true))).toJson(writer, customScalarAdapters, value.m138245a());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43857c1.f175824a, true))).toJson(writer, customScalarAdapters, value.m138246b());
        writer.mo193593r0("tripBoardNavigationIconButton");
        C46463b.m146338b(C46463b.m146339c(C43877g1.f175945a, true)).toJson(writer, customScalarAdapters, value.getTripBoardNavigationIconButton());
    }
}
