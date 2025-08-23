package p214em;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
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
import org.jetbrains.annotations.NotNull;
import p214em.ShoppingProductContentItem;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ShoppingProductContentItemImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lem/o1;", "Lma/a;", "Lem/i1$f;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lem/i1$f;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lem/i1$f;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: em.o1 */
/* loaded from: classes14.dex */
public final class C25117o1 implements InterfaceC46460a<ShoppingProductContentItem.OnShoppingProductContentGraphicsItem> {

    /* renamed from: a */
    @NotNull
    public static final C25117o1 f90294a = new C25117o1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "impressionAnalytics", "clickStreamAnalytics", "leadingIcon", "mediaItem", "state", TextNodeElement.JSON_PROPERTY_TEXT, "subText", "additionalText", "actionId", "trailingIcon");

    /* renamed from: c */
    public static final int f90296c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ShoppingProductContentItem.OnShoppingProductContentGraphicsItem fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        ShoppingProductContentItem.ImpressionAnalytics impressionAnalytics = null;
        String str = null;
        ShoppingProductContentItem.LeadingIcon leadingIcon = null;
        ShoppingProductContentItem.MediaItem mediaItem = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        String strFromJson6 = null;
        ShoppingProductContentItem.TrailingIcon trailingIcon = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    impressionAnalytics = (ShoppingProductContentItem.ImpressionAnalytics) C46463b.m146338b(C46463b.m146339c(C25101k1.f90237a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    str = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    leadingIcon = (ShoppingProductContentItem.LeadingIcon) C46463b.m146338b(C46463b.m146339c(C25105l1.f90256a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    mediaItem = (ShoppingProductContentItem.MediaItem) C46463b.m146338b(C46463b.m146339c(C25109m1.f90270a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    strFromJson6 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    trailingIcon = (ShoppingProductContentItem.TrailingIcon) C46463b.m146338b(C46463b.m146339c(C25133s1.f90384a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 != null) {
                        return new ShoppingProductContentItem.OnShoppingProductContentGraphicsItem(strFromJson, impressionAnalytics, str, leadingIcon, mediaItem, strFromJson2, strFromJson3, strFromJson4, strFromJson5, strFromJson6, trailingIcon);
                    }
                    C46471f.m146418a(reader, TextNodeElement.JSON_PROPERTY_TEXT);
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ShoppingProductContentItem.OnShoppingProductContentGraphicsItem value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146339c(C25101k1.f90237a, true)).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("clickStreamAnalytics");
        C46463b.m146338b(interfaceC46460a).toJson(writer, customScalarAdapters, value.getClickStreamAnalytics());
        writer.mo193593r0("leadingIcon");
        C46463b.m146338b(C46463b.m146339c(C25105l1.f90256a, true)).toJson(writer, customScalarAdapters, value.getLeadingIcon());
        writer.mo193593r0("mediaItem");
        C46463b.m146338b(C46463b.m146339c(C25109m1.f90270a, true)).toJson(writer, customScalarAdapters, value.getMediaItem());
        writer.mo193593r0("state");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getState());
        writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getText());
        writer.mo193593r0("subText");
        c46496r0.toJson(writer, customScalarAdapters, value.getSubText());
        writer.mo193593r0("additionalText");
        c46496r0.toJson(writer, customScalarAdapters, value.getAdditionalText());
        writer.mo193593r0("actionId");
        c46496r0.toJson(writer, customScalarAdapters, value.getActionId());
        writer.mo193593r0("trailingIcon");
        C46463b.m146338b(C46463b.m146339c(C25133s1.f90384a, true)).toJson(writer, customScalarAdapters, value.getTrailingIcon());
    }
}
