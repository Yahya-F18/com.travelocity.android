package p497oy;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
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
import p497oy.PropertyInfoContent;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PropertyInfoContentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Loy/lc;", "Lma/a;", "Loy/yb;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Loy/yb;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Loy/yb;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oy.lc */
/* loaded from: classes15.dex */
public final class C58721lc implements InterfaceC46460a<PropertyInfoContent> {

    /* renamed from: a */
    @NotNull
    public static final C58721lc f233469a = new C58721lc();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "header", IconElement.JSON_PROPERTY_ICON, "impressionAnalytics", "jumpLink", "adaptExAttemptEvents", "seeMoreAction", "adaptExSuccessEvents");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertyInfoContent fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        PropertyInfoContent.Header header = null;
        PropertyInfoContent.Icon icon = null;
        PropertyInfoContent.ImpressionAnalytics impressionAnalytics = null;
        PropertyInfoContent.JumpLink jumpLink = null;
        List list = null;
        PropertyInfoContent.SeeMoreAction seeMoreAction = null;
        List list2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    header = (PropertyInfoContent.Header) C46463b.m146338b(C46463b.m146339c(C58614fc.f233141a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    icon = (PropertyInfoContent.Icon) C46463b.m146338b(C46463b.m146339c(C58650hc.f233249a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    impressionAnalytics = (PropertyInfoContent.ImpressionAnalytics) C46463b.m146338b(C46463b.m146339c(C58668ic.f233310a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    jumpLink = (PropertyInfoContent.JumpLink) C46463b.m146338b(C46463b.m146340d(C58685jc.f233359a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C58560cc.f232983a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    seeMoreAction = (PropertyInfoContent.SeeMoreAction) C46463b.m146338b(C46463b.m146339c(C58739mc.f233577a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C58578dc.f233067a, true))).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    reader.rewind();
                    PropertyInfoContentItems propertyInfoContentItemsFromJson = C58966zc.f234389a.fromJson(reader, customScalarAdapters);
                    if (strFromJson != null) {
                        return new PropertyInfoContent(strFromJson, header, icon, impressionAnalytics, jumpLink, list, seeMoreAction, list2, propertyInfoContentItemsFromJson);
                    }
                    C46471f.m146418a(reader, "__typename");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyInfoContent value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("header");
        C46463b.m146338b(C46463b.m146339c(C58614fc.f233141a, true)).toJson(writer, customScalarAdapters, value.getHeader());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C58650hc.f233249a, true)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146339c(C58668ic.f233310a, true)).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("jumpLink");
        C46463b.m146338b(C46463b.m146340d(C58685jc.f233359a, false, 1, null)).toJson(writer, customScalarAdapters, value.getJumpLink());
        writer.mo193593r0("adaptExAttemptEvents");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C58560cc.f232983a, true))).toJson(writer, customScalarAdapters, value.m184476a());
        writer.mo193593r0("seeMoreAction");
        C46463b.m146338b(C46463b.m146339c(C58739mc.f233577a, true)).toJson(writer, customScalarAdapters, value.getSeeMoreAction());
        writer.mo193593r0("adaptExSuccessEvents");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C58578dc.f233067a, true))).toJson(writer, customScalarAdapters, value.m184477b());
        C58966zc.f234389a.toJson(writer, customScalarAdapters, value.getPropertyInfoContentItems());
    }
}
