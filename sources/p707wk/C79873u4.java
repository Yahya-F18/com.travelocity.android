package p707wk;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityMessageTile;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ActivityMessageTileImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwk/u4;", "Lma/a;", "Lwk/s4;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwk/s4;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwk/s4;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wk.u4 */
/* loaded from: classes13.dex */
public final class C79873u4 implements InterfaceC46460a<ActivityMessageTile> {

    /* renamed from: a */
    @NotNull
    public static final C79873u4 f329683a = new C79873u4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(IconElement.JSON_PROPERTY_ICON, "mark", "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "action");

    /* renamed from: c */
    public static final int f329685c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ActivityMessageTile fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ActivityMessageTile.Icon icon = null;
        ActivityMessageTile.Mark mark = null;
        ActivityMessageTile.Title title = null;
        ActivityMessageTile.Subtitle subtitle = null;
        ActivityMessageTile.Action action = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                icon = (ActivityMessageTile.Icon) C46463b.m146338b(C46463b.m146339c(C79925y4.f329875a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                mark = (ActivityMessageTile.Mark) C46463b.m146338b(C46463b.m146339c(C79938z4.f329927a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                title = (ActivityMessageTile.Title) C46463b.m146338b(C46463b.m146340d(C79612b5.f328518a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                subtitle = (ActivityMessageTile.Subtitle) C46463b.m146338b(C46463b.m146340d(C79598a5.f328455a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    return new ActivityMessageTile(icon, mark, title, subtitle, action);
                }
                action = (ActivityMessageTile.Action) C46463b.m146338b(C46463b.m146340d(C79860t4.f329637a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ActivityMessageTile value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C79925y4.f329875a, true)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("mark");
        C46463b.m146338b(C46463b.m146339c(C79938z4.f329927a, true)).toJson(writer, customScalarAdapters, value.getMark());
        writer.mo193593r0("title");
        C46463b.m146338b(C46463b.m146340d(C79612b5.f328518a, false, 1, null)).toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0(NotificationMessage.NOTIF_KEY_SUB_TITLE);
        C46463b.m146338b(C46463b.m146340d(C79598a5.f328455a, false, 1, null)).toJson(writer, customScalarAdapters, value.getSubtitle());
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146340d(C79860t4.f329637a, false, 1, null)).toJson(writer, customScalarAdapters, value.getAction());
    }
}
