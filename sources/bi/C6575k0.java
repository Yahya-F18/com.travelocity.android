package bi;

import ai.TripCollaborationChatHeaderQuery;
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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: TripCollaborationChatHeaderQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lbi/k0;", "Lma/a;", "Lai/c$j;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lai/c$j;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lai/c$j;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bi.k0 */
/* loaded from: classes13.dex */
public final class C6575k0 implements InterfaceC46460a<TripCollaborationChatHeaderQuery.TripCollaborationChatHeader1> {

    /* renamed from: a */
    @NotNull
    public static final C6575k0 f34621a = new C6575k0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("primary", "secondary", "inviteLink", "inviteMessage", "inviteImage", "inviteAnalytics", "inviteAccessibility", "inviteIcon", "backIcon", "moreOptionsIcon");

    /* renamed from: c */
    public static final int f34623c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripCollaborationChatHeaderQuery.TripCollaborationChatHeader1 fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        TripCollaborationChatHeaderQuery.InviteLink inviteLink = null;
        List listFromJson = null;
        TripCollaborationChatHeaderQuery.InviteImage inviteImage = null;
        TripCollaborationChatHeaderQuery.InviteAnalytics inviteAnalytics = null;
        String strFromJson3 = null;
        TripCollaborationChatHeaderQuery.InviteIcon inviteIcon = null;
        TripCollaborationChatHeaderQuery.BackIcon backIcon = null;
        TripCollaborationChatHeaderQuery.MoreOptionsIcon moreOptionsIcon = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    inviteLink = (TripCollaborationChatHeaderQuery.InviteLink) C46463b.m146340d(C6569h0.f34603a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    listFromJson = C46463b.m146337a(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    inviteImage = (TripCollaborationChatHeaderQuery.InviteImage) C46463b.m146338b(C46463b.m146340d(C6567g0.f34597a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    inviteAnalytics = (TripCollaborationChatHeaderQuery.InviteAnalytics) C46463b.m146339c(C6563e0.f34585a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    inviteIcon = (TripCollaborationChatHeaderQuery.InviteIcon) C46463b.m146340d(C6565f0.f34591a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    backIcon = (TripCollaborationChatHeaderQuery.BackIcon) C46463b.m146340d(C6559c0.f34573a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    moreOptionsIcon = (TripCollaborationChatHeaderQuery.MoreOptionsIcon) C46463b.m146340d(C6571i0.f34609a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "primary");
                        throw new KotlinNothingValueException();
                    }
                    if (inviteLink == null) {
                        C46471f.m146418a(reader, "inviteLink");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "inviteMessage");
                        throw new KotlinNothingValueException();
                    }
                    if (inviteAnalytics == null) {
                        C46471f.m146418a(reader, "inviteAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "inviteAccessibility");
                        throw new KotlinNothingValueException();
                    }
                    if (inviteIcon == null) {
                        C46471f.m146418a(reader, "inviteIcon");
                        throw new KotlinNothingValueException();
                    }
                    if (backIcon == null) {
                        C46471f.m146418a(reader, "backIcon");
                        throw new KotlinNothingValueException();
                    }
                    if (moreOptionsIcon != null) {
                        return new TripCollaborationChatHeaderQuery.TripCollaborationChatHeader1(strFromJson, strFromJson2, inviteLink, listFromJson, inviteImage, inviteAnalytics, strFromJson3, inviteIcon, backIcon, moreOptionsIcon);
                    }
                    C46471f.m146418a(reader, "moreOptionsIcon");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripCollaborationChatHeaderQuery.TripCollaborationChatHeader1 value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("primary");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("secondary");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getSecondary());
        writer.mo193593r0("inviteLink");
        C46463b.m146340d(C6569h0.f34603a, false, 1, null).toJson(writer, customScalarAdapters, value.getInviteLink());
        writer.mo193593r0("inviteMessage");
        C46463b.m146337a(interfaceC46460a).toJson(writer, customScalarAdapters, value.m3219g());
        writer.mo193593r0("inviteImage");
        C46463b.m146338b(C46463b.m146340d(C6567g0.f34597a, false, 1, null)).toJson(writer, customScalarAdapters, value.getInviteImage());
        writer.mo193593r0("inviteAnalytics");
        C46463b.m146339c(C6563e0.f34585a, true).toJson(writer, customScalarAdapters, value.getInviteAnalytics());
        writer.mo193593r0("inviteAccessibility");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getInviteAccessibility());
        writer.mo193593r0("inviteIcon");
        C46463b.m146340d(C6565f0.f34591a, false, 1, null).toJson(writer, customScalarAdapters, value.getInviteIcon());
        writer.mo193593r0("backIcon");
        C46463b.m146340d(C6559c0.f34573a, false, 1, null).toJson(writer, customScalarAdapters, value.getBackIcon());
        writer.mo193593r0("moreOptionsIcon");
        C46463b.m146340d(C6571i0.f34609a, false, 1, null).toJson(writer, customScalarAdapters, value.getMoreOptionsIcon());
    }
}
