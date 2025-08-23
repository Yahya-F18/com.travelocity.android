package p734xb;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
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
import md0.z20;
import nd0.C54463n5;
import org.jetbrains.annotations.NotNull;
import p699wb.CommunicationCenterMessagesQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.C64616lg;
import re.CommunicationCenterBody;

/* compiled from: CommunicationCenterMessagesQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxb/r1;", "Lma/a;", "Lwb/j$b;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwb/j$b;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwb/j$b;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xb.r1 */
/* loaded from: classes12.dex */
public final class C82255r1 implements InterfaceC46460a<CommunicationCenterMessagesQuery.Card> {

    /* renamed from: a */
    @NotNull
    public static final C82255r1 f339718a = new C82255r1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "cardId", "title", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, PillElement.JSON_PROPERTY_LABEL, "state", "timeStamp");

    /* renamed from: c */
    public static final int f339720c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CommunicationCenterMessagesQuery.Card fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        CommunicationCenterMessagesQuery.Title title = null;
        CommunicationCenterMessagesQuery.Image image = null;
        CommunicationCenterMessagesQuery.Label label = null;
        z20 z20VarFromJson = null;
        CommunicationCenterMessagesQuery.TimeStamp timeStamp = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    title = (CommunicationCenterMessagesQuery.Title) C46463b.m146338b(C46463b.m146339c(C81937b2.f338848a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    image = (CommunicationCenterMessagesQuery.Image) C46463b.m146339c(C82370x1.f340035a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    label = (CommunicationCenterMessagesQuery.Label) C46463b.m146338b(C46463b.m146339c(C82408z1.f340135a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    z20VarFromJson = C54463n5.f216863a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    timeStamp = (CommunicationCenterMessagesQuery.TimeStamp) C46463b.m146338b(C46463b.m146339c(C81917a2.f338792a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    reader.rewind();
                    CommunicationCenterBody communicationCenterBodyFromJson = C64616lg.f258233a.fromJson(reader, customScalarAdapters);
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "cardId");
                        throw new KotlinNothingValueException();
                    }
                    if (image == null) {
                        C46471f.m146418a(reader, ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
                        throw new KotlinNothingValueException();
                    }
                    if (z20VarFromJson != null) {
                        return new CommunicationCenterMessagesQuery.Card(strFromJson, strFromJson2, title, image, label, z20VarFromJson, timeStamp, communicationCenterBodyFromJson);
                    }
                    C46471f.m146418a(reader, "state");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CommunicationCenterMessagesQuery.Card value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("cardId");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getCardId());
        writer.mo193593r0("title");
        C46463b.m146338b(C46463b.m146339c(C81937b2.f338848a, true)).toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
        C46463b.m146339c(C82370x1.f340035a, true).toJson(writer, customScalarAdapters, value.getImage());
        writer.mo193593r0(PillElement.JSON_PROPERTY_LABEL);
        C46463b.m146338b(C46463b.m146339c(C82408z1.f340135a, true)).toJson(writer, customScalarAdapters, value.getLabel());
        writer.mo193593r0("state");
        C54463n5.f216863a.toJson(writer, customScalarAdapters, value.getState());
        writer.mo193593r0("timeStamp");
        C46463b.m146338b(C46463b.m146339c(C81917a2.f338792a, true)).toJson(writer, customScalarAdapters, value.getTimeStamp());
        C64616lg.f258233a.toJson(writer, customScalarAdapters, value.getCommunicationCenterBody());
    }
}
