package s30;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import md0.ox1;
import nd0.C54366kj;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import s30.TripsFullBleedImageCard;

/* compiled from: TripsFullBleedImageCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ls30/sb;", "Lma/a;", "Ls30/fb;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ls30/fb;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ls30/fb;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.sb */
/* loaded from: classes16.dex */
public final class C67679sb implements InterfaceC46460a<TripsFullBleedImageCard> {

    /* renamed from: a */
    @NotNull
    public static final C67679sb f270669a = new C67679sb();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "primary", "secondaries", Constants.HOTEL_FILTER_ACCESSIBILITY, "badges", "background", "icons", "badgeList", "action", "impressionTracking", "tripsViewContentItem", "inviteButton", "enrichedSecondaries", "layout");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsFullBleedImageCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        String str;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        List list = null;
        TripsFullBleedImageCard.Accessibility accessibility = null;
        List list2 = null;
        TripsFullBleedImageCard.Background background = null;
        List list3 = null;
        List list4 = null;
        TripsFullBleedImageCard.Action action = null;
        TripsFullBleedImageCard.ImpressionTracking impressionTracking = null;
        TripsFullBleedImageCard.TripsViewContentItem tripsViewContentItem = null;
        TripsFullBleedImageCard.InviteButton inviteButton = null;
        List list5 = null;
        ox1 ox1Var = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    continue;
                case 1:
                    str = strFromJson;
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    str = strFromJson;
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    str = strFromJson;
                    accessibility = (TripsFullBleedImageCard.Accessibility) C46463b.m146338b(C46463b.m146340d(C67379hb.f269668a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C67462kb.f269971a, true))).fromJson(reader, customScalarAdapters);
                    continue;
                case 5:
                    background = (TripsFullBleedImageCard.Background) C46463b.m146338b(C46463b.m146339c(C67434jb.f269884a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 6:
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C67598pb.f270332a, true))).fromJson(reader, customScalarAdapters);
                    continue;
                case 7:
                    list4 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C67490lb.f270034a, true))).fromJson(reader, customScalarAdapters);
                    continue;
                case 8:
                    action = (TripsFullBleedImageCard.Action) C46463b.m146338b(C46463b.m146339c(C67407ib.f269758a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 9:
                    impressionTracking = (TripsFullBleedImageCard.ImpressionTracking) C46463b.m146338b(C46463b.m146339c(C67625qb.f270494a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 10:
                    tripsViewContentItem = (TripsFullBleedImageCard.TripsViewContentItem) C46463b.m146338b(C46463b.m146339c(C67706tb.f270754a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 11:
                    str = strFromJson;
                    inviteButton = (TripsFullBleedImageCard.InviteButton) C46463b.m146338b(C46463b.m146340d(C67652rb.f270588a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 12:
                    list5 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C67544nb.f270198a, true))).fromJson(reader, customScalarAdapters);
                    continue;
                case 13:
                    ox1Var = (ox1) C46463b.m146338b(C54366kj.f216763a).fromJson(reader, customScalarAdapters);
                    continue;
                default:
                    if (strFromJson != null) {
                        return new TripsFullBleedImageCard(strFromJson, strFromJson2, list, accessibility, list2, background, list3, list4, action, impressionTracking, tripsViewContentItem, inviteButton, list5, ox1Var);
                    }
                    C46471f.m146418a(reader, "__typename");
                    throw new KotlinNothingValueException();
            }
            strFromJson = str;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsFullBleedImageCard value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("primary");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("secondaries");
        C46463b.m146338b(C46463b.m146337a(interfaceC46460a)).toJson(writer, customScalarAdapters, value.m211077l());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.m146338b(C46463b.m146340d(C67379hb.f269668a, false, 1, null)).toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("badges");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C67462kb.f269971a, true))).toJson(writer, customScalarAdapters, value.m211070e());
        writer.mo193593r0("background");
        C46463b.m146338b(C46463b.m146339c(C67434jb.f269884a, true)).toJson(writer, customScalarAdapters, value.getBackground());
        writer.mo193593r0("icons");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C67598pb.f270332a, true))).toJson(writer, customScalarAdapters, value.m211072g());
        writer.mo193593r0("badgeList");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C67490lb.f270034a, true))).toJson(writer, customScalarAdapters, value.m211069d());
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C67407ib.f269758a, true)).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("impressionTracking");
        C46463b.m146338b(C46463b.m146339c(C67625qb.f270494a, true)).toJson(writer, customScalarAdapters, value.getImpressionTracking());
        writer.mo193593r0("tripsViewContentItem");
        C46463b.m146338b(C46463b.m146339c(C67706tb.f270754a, true)).toJson(writer, customScalarAdapters, value.getTripsViewContentItem());
        writer.mo193593r0("inviteButton");
        C46463b.m146338b(C46463b.m146340d(C67652rb.f270588a, false, 1, null)).toJson(writer, customScalarAdapters, value.getInviteButton());
        writer.mo193593r0("enrichedSecondaries");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C67544nb.f270198a, true))).toJson(writer, customScalarAdapters, value.m211071f());
        writer.mo193593r0("layout");
        C46463b.m146338b(C54366kj.f216763a).toJson(writer, customScalarAdapters, value.getLayout());
    }
}
