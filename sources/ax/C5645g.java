package ax;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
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
import zw.PlaceCardDetailsQuery;

/* compiled from: PlaceCardDetailsQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lax/g;", "Lma/a;", "Lzw/a$h;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lzw/a$h;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lzw/a$h;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ax.g */
/* loaded from: classes15.dex */
public final class C5645g implements InterfaceC46460a<PlaceCardDetailsQuery.PlaceCardDetails> {

    /* renamed from: a */
    @NotNull
    public static final C5645g f30112a = new C5645g();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("id", "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "description", "media", "footerText", DialogElement.JSON_PROPERTY_CLOSE_ACTION);

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PlaceCardDetailsQuery.PlaceCardDetails fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        PlaceCardDetailsQuery.Title title = null;
        PlaceCardDetailsQuery.Subtitle subtitle = null;
        PlaceCardDetailsQuery.Description description = null;
        PlaceCardDetailsQuery.Media media = null;
        PlaceCardDetailsQuery.FooterText footerText = null;
        PlaceCardDetailsQuery.CloseAction closeAction = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    title = (PlaceCardDetailsQuery.Title) C46463b.m146340d(C5647i.f30116a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    subtitle = (PlaceCardDetailsQuery.Subtitle) C46463b.m146338b(C46463b.m146340d(C5646h.f30114a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    description = (PlaceCardDetailsQuery.Description) C46463b.m146338b(C46463b.m146340d(C5641c.f30104a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    media = (PlaceCardDetailsQuery.Media) C46463b.m146338b(C46463b.m146339c(C5644f.f30110a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    footerText = (PlaceCardDetailsQuery.FooterText) C46463b.m146338b(C46463b.m146340d(C5642d.f30106a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    closeAction = (PlaceCardDetailsQuery.CloseAction) C46463b.m146338b(C46463b.m146340d(C5639a.f30100a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "id");
                        throw new KotlinNothingValueException();
                    }
                    if (title != null) {
                        return new PlaceCardDetailsQuery.PlaceCardDetails(strFromJson, title, subtitle, description, media, footerText, closeAction);
                    }
                    C46471f.m146418a(reader, "title");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PlaceCardDetailsQuery.PlaceCardDetails value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("id");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0("title");
        C46463b.m146340d(C5647i.f30116a, false, 1, null).toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0(NotificationMessage.NOTIF_KEY_SUB_TITLE);
        C46463b.m146338b(C46463b.m146340d(C5646h.f30114a, false, 1, null)).toJson(writer, customScalarAdapters, value.getSubtitle());
        writer.mo193593r0("description");
        C46463b.m146338b(C46463b.m146340d(C5641c.f30104a, false, 1, null)).toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0("media");
        C46463b.m146338b(C46463b.m146339c(C5644f.f30110a, true)).toJson(writer, customScalarAdapters, value.getMedia());
        writer.mo193593r0("footerText");
        C46463b.m146338b(C46463b.m146340d(C5642d.f30106a, false, 1, null)).toJson(writer, customScalarAdapters, value.getFooterText());
        writer.mo193593r0(DialogElement.JSON_PROPERTY_CLOSE_ACTION);
        C46463b.m146338b(C46463b.m146340d(C5639a.f30100a, false, 1, null)).toJson(writer, customScalarAdapters, value.getCloseAction());
    }
}
