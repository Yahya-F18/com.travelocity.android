package lg1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import lg1.CommunicationCenterConversationCard;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46496r0;
import ma.InterfaceC46460a;
import md0.m20;
import md0.o20;
import nd0.C54352k5;
import nd0.C54389l5;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CommunicationCenterConversationCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llg1/h0;", "Lma/a;", "Llg1/e0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llg1/e0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llg1/e0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lg1.h0 */
/* loaded from: classes17.dex */
public final class C43881h0 implements InterfaceC46460a<CommunicationCenterConversationCard> {

    /* renamed from: a */
    @NotNull
    public static final C43881h0 f175965a = new C43881h0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("author", "authorChannel", "cardId", "title", "body", IconElement.JSON_PROPERTY_ICON, ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "clickAnalytics", "conversationType", "impressionAnalytics", "timeStamp", "state", "entityDetail", "location", "participantId", "sentDateTime");

    /* renamed from: c */
    public static final int f175967c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CommunicationCenterConversationCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        CommunicationCenterConversationCard.Title title = null;
        List list = null;
        CommunicationCenterConversationCard.Icon icon = null;
        CommunicationCenterConversationCard.Image image = null;
        List list2 = null;
        o20 o20Var = null;
        List list3 = null;
        CommunicationCenterConversationCard.TimeStamp timeStamp = null;
        m20 m20Var = null;
        CommunicationCenterConversationCard.EntityDetail entityDetail = null;
        CommunicationCenterConversationCard.Location location = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    title = (CommunicationCenterConversationCard.Title) C46463b.m146338b(C46463b.m146339c(C43916o0.f176123a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43871f0.f175927a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    icon = (CommunicationCenterConversationCard.Icon) C46463b.m146338b(C46463b.m146339c(C43891j0.f176043a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    image = (CommunicationCenterConversationCard.Image) C46463b.m146338b(C46463b.m146339c(C43896k0.f176058a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43876g0.f175942a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    o20Var = (o20) C46463b.m146338b(C54389l5.f216787a).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43901l0.f176073a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    timeStamp = (CommunicationCenterConversationCard.TimeStamp) C46463b.m146338b(C46463b.m146339c(C43911n0.f176108a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    m20Var = (m20) C46463b.m146338b(C54352k5.f216749a).fromJson(reader, customScalarAdapters);
                    break;
                case 12:
                    entityDetail = (CommunicationCenterConversationCard.EntityDetail) C46463b.m146338b(C46463b.m146339c(C43886i0.f175980a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 13:
                    location = (CommunicationCenterConversationCard.Location) C46463b.m146338b(C46463b.m146339c(C43906m0.f176093a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 14:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 15:
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson3 != null) {
                        return new CommunicationCenterConversationCard(strFromJson, strFromJson2, strFromJson3, title, list, icon, image, list2, o20Var, list3, timeStamp, m20Var, entityDetail, location, strFromJson4, strFromJson5);
                    }
                    C46471f.m146418a(reader, "cardId");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CommunicationCenterConversationCard value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("author");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getAuthor());
        writer.mo193593r0("authorChannel");
        c46496r0.toJson(writer, customScalarAdapters, value.getAuthorChannel());
        writer.mo193593r0("cardId");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getCardId());
        writer.mo193593r0("title");
        C46463b.m146338b(C46463b.m146339c(C43916o0.f176123a, true)).toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("body");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43871f0.f175927a, true))).toJson(writer, customScalarAdapters, value.m137820c());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C43891j0.f176043a, true)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
        C46463b.m146338b(C46463b.m146339c(C43896k0.f176058a, true)).toJson(writer, customScalarAdapters, value.getImage());
        writer.mo193593r0("clickAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43876g0.f175942a, true))).toJson(writer, customScalarAdapters, value.m137822e());
        writer.mo193593r0("conversationType");
        C46463b.m146338b(C54389l5.f216787a).toJson(writer, customScalarAdapters, value.getConversationType());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43901l0.f176073a, true))).toJson(writer, customScalarAdapters, value.m137827j());
        writer.mo193593r0("timeStamp");
        C46463b.m146338b(C46463b.m146339c(C43911n0.f176108a, true)).toJson(writer, customScalarAdapters, value.getTimeStamp());
        writer.mo193593r0("state");
        C46463b.m146338b(C54352k5.f216749a).toJson(writer, customScalarAdapters, value.getState());
        writer.mo193593r0("entityDetail");
        C46463b.m146338b(C46463b.m146339c(C43886i0.f175980a, true)).toJson(writer, customScalarAdapters, value.getEntityDetail());
        writer.mo193593r0("location");
        C46463b.m146338b(C46463b.m146339c(C43906m0.f176093a, true)).toJson(writer, customScalarAdapters, value.getLocation());
        writer.mo193593r0("participantId");
        c46496r0.toJson(writer, customScalarAdapters, value.getParticipantId());
        writer.mo193593r0("sentDateTime");
        c46496r0.toJson(writer, customScalarAdapters, value.getSentDateTime());
    }
}
