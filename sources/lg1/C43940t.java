package lg1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import lg1.CommunicationCenterBookingConfirmationNotificationCard;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import md0.f30;
import nd0.C54500o5;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CommunicationCenterBookingConfirmationNotificationCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llg1/t;", "Lma/a;", "Llg1/q;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llg1/q;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llg1/q;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lg1.t */
/* loaded from: classes17.dex */
public final class C43940t implements InterfaceC46460a<CommunicationCenterBookingConfirmationNotificationCard> {

    /* renamed from: a */
    @NotNull
    public static final C43940t f176278a = new C43940t();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("backgroundImage", "body", "cardId", "deeplink", IconElement.JSON_PROPERTY_ICON, ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "impressionAnalytics", "moreMenuButton", "revealActions", "state", "timeStamp", "title", "userActions", "viewReceiptCard");

    /* renamed from: c */
    public static final int f176280c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CommunicationCenterBookingConfirmationNotificationCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CommunicationCenterBookingConfirmationNotificationCard.BackgroundImage backgroundImage = null;
        List list = null;
        String strFromJson = null;
        CommunicationCenterBookingConfirmationNotificationCard.Deeplink deeplink = null;
        CommunicationCenterBookingConfirmationNotificationCard.Icon icon = null;
        CommunicationCenterBookingConfirmationNotificationCard.Image image = null;
        List list2 = null;
        CommunicationCenterBookingConfirmationNotificationCard.MoreMenuButton moreMenuButton = null;
        List list3 = null;
        f30 f30VarFromJson = null;
        CommunicationCenterBookingConfirmationNotificationCard.TimeStamp timeStamp = null;
        CommunicationCenterBookingConfirmationNotificationCard.Title title = null;
        List listFromJson = null;
        CommunicationCenterBookingConfirmationNotificationCard.ViewReceiptCard viewReceiptCard = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    backgroundImage = (CommunicationCenterBookingConfirmationNotificationCard.BackgroundImage) C46463b.m146338b(C46463b.m146339c(C43930r.f176222a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43935s.f176250a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    deeplink = (CommunicationCenterBookingConfirmationNotificationCard.Deeplink) C46463b.m146339c(C43945u.f176293a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    icon = (CommunicationCenterBookingConfirmationNotificationCard.Icon) C46463b.m146339c(C43950v.f176308a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    image = (CommunicationCenterBookingConfirmationNotificationCard.Image) C46463b.m146339c(C43955w.f176326a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43960x.f176341a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    moreMenuButton = (CommunicationCenterBookingConfirmationNotificationCard.MoreMenuButton) C46463b.m146338b(C46463b.m146339c(C43965y.f176382a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43970z.f176397a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    f30VarFromJson = C54500o5.f216900a.fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    timeStamp = (CommunicationCenterBookingConfirmationNotificationCard.TimeStamp) C46463b.m146338b(C46463b.m146339c(C43846a0.f175791a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    title = (CommunicationCenterBookingConfirmationNotificationCard.Title) C46463b.m146339c(C43851b0.f175806a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 12:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C43856c0.f175821a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 13:
                    viewReceiptCard = (CommunicationCenterBookingConfirmationNotificationCard.ViewReceiptCard) C46463b.m146339c(C43861d0.f175866a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "cardId");
                        throw new KotlinNothingValueException();
                    }
                    if (deeplink == null) {
                        C46471f.m146418a(reader, "deeplink");
                        throw new KotlinNothingValueException();
                    }
                    if (icon == null) {
                        C46471f.m146418a(reader, IconElement.JSON_PROPERTY_ICON);
                        throw new KotlinNothingValueException();
                    }
                    if (image == null) {
                        C46471f.m146418a(reader, ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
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
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "userActions");
                        throw new KotlinNothingValueException();
                    }
                    if (viewReceiptCard != null) {
                        return new CommunicationCenterBookingConfirmationNotificationCard(backgroundImage, list, strFromJson, deeplink, icon, image, list2, moreMenuButton, list3, f30VarFromJson, timeStamp, title, listFromJson, viewReceiptCard);
                    }
                    C46471f.m146418a(reader, "viewReceiptCard");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CommunicationCenterBookingConfirmationNotificationCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("backgroundImage");
        C46463b.m146338b(C46463b.m146339c(C43930r.f176222a, true)).toJson(writer, customScalarAdapters, value.getBackgroundImage());
        writer.mo193593r0("body");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43935s.f176250a, true))).toJson(writer, customScalarAdapters, value.m138058b());
        writer.mo193593r0("cardId");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getCardId());
        writer.mo193593r0("deeplink");
        C46463b.m146339c(C43945u.f176293a, true).toJson(writer, customScalarAdapters, value.getDeeplink());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146339c(C43950v.f176308a, true).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
        C46463b.m146339c(C43955w.f176326a, true).toJson(writer, customScalarAdapters, value.getImage());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43960x.f176341a, true))).toJson(writer, customScalarAdapters, value.m138063g());
        writer.mo193593r0("moreMenuButton");
        C46463b.m146338b(C46463b.m146339c(C43965y.f176382a, true)).toJson(writer, customScalarAdapters, value.getMoreMenuButton());
        writer.mo193593r0("revealActions");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43970z.f176397a, true))).toJson(writer, customScalarAdapters, value.m138065i());
        writer.mo193593r0("state");
        C54500o5.f216900a.toJson(writer, customScalarAdapters, value.getState());
        writer.mo193593r0("timeStamp");
        C46463b.m146338b(C46463b.m146339c(C43846a0.f175791a, true)).toJson(writer, customScalarAdapters, value.getTimeStamp());
        writer.mo193593r0("title");
        C46463b.m146339c(C43851b0.f175806a, true).toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("userActions");
        C46463b.m146337a(C46463b.m146339c(C43856c0.f175821a, true)).toJson(writer, customScalarAdapters, value.m138069m());
        writer.mo193593r0("viewReceiptCard");
        C46463b.m146339c(C43861d0.f175866a, true).toJson(writer, customScalarAdapters, value.getViewReceiptCard());
    }
}
