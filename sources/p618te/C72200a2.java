package p618te;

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
import ma.C46496r0;
import ma.InterfaceC46460a;
import nd0.C54281i6;
import org.jetbrains.annotations.NotNull;
import p618te.VacChatConfigFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: VacChatConfigFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lte/a2;", "Lma/a;", "Lte/y1$b;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lte/y1$b;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lte/y1$b;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: te.a2 */
/* loaded from: classes13.dex */
public final class C72200a2 implements InterfaceC46460a<VacChatConfigFragment.ChatCapabilities> {

    /* renamed from: a */
    @NotNull
    public static final C72200a2 f289623a = new C72200a2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("enableCoachmark", "enableHistory", "enableTagging", "showAvatar", "showParticipantEventMarker", "participantTypesForEventMarkers", "notificationConfig", "presenceConfig");

    /* renamed from: c */
    public static final int f289625c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public VacChatConfigFragment.ChatCapabilities fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        Boolean boolFromJson2 = null;
        Boolean boolFromJson3 = null;
        Boolean boolFromJson4 = null;
        Boolean boolFromJson5 = null;
        List list = null;
        VacChatConfigFragment.NotificationConfig notificationConfig = null;
        VacChatConfigFragment.PresenceConfig presenceConfig = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    boolFromJson = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    boolFromJson2 = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    boolFromJson3 = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    boolFromJson4 = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    boolFromJson5 = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C54281i6.f216676a)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    notificationConfig = (VacChatConfigFragment.NotificationConfig) C46463b.m146340d(C72211b2.f289660a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    presenceConfig = (VacChatConfigFragment.PresenceConfig) C46463b.m146338b(C46463b.m146340d(C72222c2.f289702a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (notificationConfig != null) {
                        return new VacChatConfigFragment.ChatCapabilities(boolFromJson, boolFromJson2, boolFromJson3, boolFromJson4, boolFromJson5, list, notificationConfig, presenceConfig);
                    }
                    C46471f.m146418a(reader, "notificationConfig");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull VacChatConfigFragment.ChatCapabilities value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("enableCoachmark");
        C46496r0<Boolean> c46496r0 = C46463b.f186418l;
        c46496r0.toJson(writer, customScalarAdapters, value.getEnableCoachmark());
        writer.mo193593r0("enableHistory");
        c46496r0.toJson(writer, customScalarAdapters, value.getEnableHistory());
        writer.mo193593r0("enableTagging");
        c46496r0.toJson(writer, customScalarAdapters, value.getEnableTagging());
        writer.mo193593r0("showAvatar");
        c46496r0.toJson(writer, customScalarAdapters, value.getShowAvatar());
        writer.mo193593r0("showParticipantEventMarker");
        c46496r0.toJson(writer, customScalarAdapters, value.getShowParticipantEventMarker());
        writer.mo193593r0("participantTypesForEventMarkers");
        C46463b.m146338b(C46463b.m146337a(C54281i6.f216676a)).toJson(writer, customScalarAdapters, value.m226370e());
        writer.mo193593r0("notificationConfig");
        C46463b.m146340d(C72211b2.f289660a, false, 1, null).toJson(writer, customScalarAdapters, value.getNotificationConfig());
        writer.mo193593r0("presenceConfig");
        C46463b.m146338b(C46463b.m146340d(C72222c2.f289702a, false, 1, null)).toJson(writer, customScalarAdapters, value.getPresenceConfig());
    }
}
