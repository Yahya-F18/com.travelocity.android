package p237fc;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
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
import p237fc.SuccessResponse;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: SuccessResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lfc/h6;", "Lma/a;", "Lfc/b6$f;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lfc/b6$f;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lfc/b6$f;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fc.h6 */
/* loaded from: classes12.dex */
public final class C26796h6 implements InterfaceC46460a<SuccessResponse.Collection> {

    /* renamed from: a */
    @NotNull
    public static final C26796h6 f98081a = new C26796h6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "card", "cardLinkAction", "collectionHandle", "collectionId", "itemCount");

    /* renamed from: c */
    public static final int f98083c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SuccessResponse.Collection fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        SuccessResponse.Card card = null;
        SuccessResponse.CardLinkAction cardLinkAction = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        SuccessResponse.ItemCount itemCount = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                card = (SuccessResponse.Card) C46463b.m146339c(C26778f6.f98019a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                cardLinkAction = (SuccessResponse.CardLinkAction) C46463b.m146339c(C26787g6.f98054a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                itemCount = (SuccessResponse.ItemCount) C46463b.m146340d(C26932x6.f98673a, false, 1, null).fromJson(reader, customScalarAdapters);
            }
        }
        if (card == null) {
            C46471f.m146418a(reader, "card");
            throw new KotlinNothingValueException();
        }
        if (cardLinkAction == null) {
            C46471f.m146418a(reader, "cardLinkAction");
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 == null) {
            C46471f.m146418a(reader, "collectionHandle");
            throw new KotlinNothingValueException();
        }
        if (strFromJson3 == null) {
            C46471f.m146418a(reader, "collectionId");
            throw new KotlinNothingValueException();
        }
        if (itemCount != null) {
            return new SuccessResponse.Collection(strFromJson, card, cardLinkAction, strFromJson2, strFromJson3, itemCount);
        }
        C46471f.m146418a(reader, "itemCount");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SuccessResponse.Collection value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibilityLabel());
        writer.mo193593r0("card");
        C46463b.m146339c(C26778f6.f98019a, true).toJson(writer, customScalarAdapters, value.getCard());
        writer.mo193593r0("cardLinkAction");
        C46463b.m146339c(C26787g6.f98054a, true).toJson(writer, customScalarAdapters, value.getCardLinkAction());
        writer.mo193593r0("collectionHandle");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getCollectionHandle());
        writer.mo193593r0("collectionId");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getCollectionId());
        writer.mo193593r0("itemCount");
        C46463b.m146340d(C26932x6.f98673a, false, 1, null).toJson(writer, customScalarAdapters, value.getItemCount());
    }
}
