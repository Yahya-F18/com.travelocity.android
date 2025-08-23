package lg1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import lg1.CommunicationCenterNotificationCard;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import md0.f30;
import md0.g30;
import nd0.C54500o5;
import nd0.C54537p5;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CommunicationCenterNotificationCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llg1/f2;", "Lma/a;", "Llg1/c2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llg1/c2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llg1/c2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lg1.f2 */
/* loaded from: classes17.dex */
public final class C43873f2 implements InterfaceC46460a<CommunicationCenterNotificationCard> {

    /* renamed from: a */
    @NotNull
    public static final C43873f2 f175933a = new C43873f2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("backgroundImage", "body", "cardId", IconElement.JSON_PROPERTY_ICON, OTUXParamsKeys.OT_UX_LINKS, "revealActions", "state", "timeStamp", "title", "type", "userActions", "moreMenuButton", "impressionAnalytics");

    /* renamed from: c */
    public static final int f175935c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CommunicationCenterNotificationCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CommunicationCenterNotificationCard.BackgroundImage backgroundImage = null;
        List list = null;
        String strFromJson = null;
        CommunicationCenterNotificationCard.Icon icon = null;
        List list2 = null;
        List list3 = null;
        f30 f30VarFromJson = null;
        CommunicationCenterNotificationCard.TimeStamp timeStamp = null;
        CommunicationCenterNotificationCard.Title title = null;
        g30 g30VarFromJson = null;
        List listFromJson = null;
        CommunicationCenterNotificationCard.MoreMenuButton moreMenuButton = null;
        List list4 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    backgroundImage = (CommunicationCenterNotificationCard.BackgroundImage) C46463b.m146338b(C46463b.m146339c(C43863d2.f175872a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43868e2.f175918a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    icon = (CommunicationCenterNotificationCard.Icon) C46463b.m146339c(C43878g2.f175948a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43888i2.f176006a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43898k2.f176064a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    f30VarFromJson = C54500o5.f216900a.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    timeStamp = (CommunicationCenterNotificationCard.TimeStamp) C46463b.m146338b(C46463b.m146339c(C43903l2.f176079a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    title = (CommunicationCenterNotificationCard.Title) C46463b.m146339c(C43908m2.f176099a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    g30VarFromJson = C54537p5.f216937a.fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C43913n2.f176114a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    moreMenuButton = (CommunicationCenterNotificationCard.MoreMenuButton) C46463b.m146338b(C46463b.m146339c(C43893j2.f176049a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 12:
                    list4 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43883h2.f175971a, true))).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "cardId");
                        throw new KotlinNothingValueException();
                    }
                    if (icon == null) {
                        C46471f.m146418a(reader, IconElement.JSON_PROPERTY_ICON);
                        throw new KotlinNothingValueException();
                    }
                    if (f30VarFromJson == null) {
                        C46471f.m146418a(reader, "state");
                        throw new KotlinNothingValueException();
                    }
                    if (title == null) {
                        C46471f.m146418a(reader, "title");
                        throw new KotlinNothingValueException();
                    }
                    if (g30VarFromJson == null) {
                        C46471f.m146418a(reader, "type");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson != null) {
                        return new CommunicationCenterNotificationCard(backgroundImage, list, strFromJson, icon, list2, list3, f30VarFromJson, timeStamp, title, g30VarFromJson, listFromJson, moreMenuButton, list4);
                    }
                    C46471f.m146418a(reader, "userActions");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CommunicationCenterNotificationCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("backgroundImage");
        C46463b.m146338b(C46463b.m146339c(C43863d2.f175872a, true)).toJson(writer, customScalarAdapters, value.getBackgroundImage());
        writer.mo193593r0("body");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43868e2.f175918a, true))).toJson(writer, customScalarAdapters, value.m137772b());
        writer.mo193593r0("cardId");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getCardId());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146339c(C43878g2.f175948a, true).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_LINKS);
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43888i2.f176006a, true))).toJson(writer, customScalarAdapters, value.m137776f());
        writer.mo193593r0("revealActions");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43898k2.f176064a, true))).toJson(writer, customScalarAdapters, value.m137778h());
        writer.mo193593r0("state");
        C54500o5.f216900a.toJson(writer, customScalarAdapters, value.getState());
        writer.mo193593r0("timeStamp");
        C46463b.m146338b(C46463b.m146339c(C43903l2.f176079a, true)).toJson(writer, customScalarAdapters, value.getTimeStamp());
        writer.mo193593r0("title");
        C46463b.m146339c(C43908m2.f176099a, true).toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("type");
        C54537p5.f216937a.toJson(writer, customScalarAdapters, value.getType());
        writer.mo193593r0("userActions");
        C46463b.m146337a(C46463b.m146339c(C43913n2.f176114a, true)).toJson(writer, customScalarAdapters, value.m137783m());
        writer.mo193593r0("moreMenuButton");
        C46463b.m146338b(C46463b.m146339c(C43893j2.f176049a, true)).toJson(writer, customScalarAdapters, value.getMoreMenuButton());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43883h2.f175971a, true))).toJson(writer, customScalarAdapters, value.m137775e());
    }
}
