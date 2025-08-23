package p475of;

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
import md0.EnumC50200r2;
import nd0.C54383l;
import org.jetbrains.annotations.NotNull;
import p475of.ActivityMessagingCard;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ActivityMessagingCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lof/h0;", "Lma/a;", "Lof/f0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lof/f0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lof/f0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: of.h0 */
/* loaded from: classes13.dex */
public final class C57423h0 implements InterfaceC46460a<ActivityMessagingCard> {

    /* renamed from: a */
    @NotNull
    public static final C57423h0 f228227a = new C57423h0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("type", IconElement.JSON_PROPERTY_ICON, "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "action", "analytics");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ActivityMessagingCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        EnumC50200r2 enumC50200r2 = null;
        ActivityMessagingCard.Icon icon = null;
        ActivityMessagingCard.Title title = null;
        ActivityMessagingCard.Subtitle subtitle = null;
        ActivityMessagingCard.Action action = null;
        ActivityMessagingCard.Analytics1 analytics1 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                enumC50200r2 = (EnumC50200r2) C46463b.m146338b(C54383l.f216780a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                icon = (ActivityMessagingCard.Icon) C46463b.m146338b(C46463b.m146340d(C57433m0.f228247a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                title = (ActivityMessagingCard.Title) C46463b.m146338b(C46463b.m146340d(C57437o0.f228255a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                subtitle = (ActivityMessagingCard.Subtitle) C46463b.m146338b(C46463b.m146340d(C57435n0.f228251a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                action = (ActivityMessagingCard.Action) C46463b.m146338b(C46463b.m146340d(C57421g0.f228223a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    return new ActivityMessagingCard(enumC50200r2, icon, title, subtitle, action, analytics1);
                }
                analytics1 = (ActivityMessagingCard.Analytics1) C46463b.m146338b(C46463b.m146339c(C57425i0.f228231a, true)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ActivityMessagingCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("type");
        C46463b.m146338b(C54383l.f216780a).toJson(writer, customScalarAdapters, value.getType());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146340d(C57433m0.f228247a, false, 1, null)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("title");
        C46463b.m146338b(C46463b.m146340d(C57437o0.f228255a, false, 1, null)).toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0(NotificationMessage.NOTIF_KEY_SUB_TITLE);
        C46463b.m146338b(C46463b.m146340d(C57435n0.f228251a, false, 1, null)).toJson(writer, customScalarAdapters, value.getSubtitle());
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146340d(C57421g0.f228223a, false, 1, null)).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146339c(C57425i0.f228231a, true)).toJson(writer, customScalarAdapters, value.getAnalytics());
    }
}
