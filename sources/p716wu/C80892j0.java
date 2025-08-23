package p716wu;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p716wu.InsurtechShoppingStaticCard;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: InsurtechShoppingStaticCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwu/j0;", "Lma/a;", "Lwu/h0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwu/h0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwu/h0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wu.j0 */
/* loaded from: classes15.dex */
public final class C80892j0 implements InterfaceC46460a<InsurtechShoppingStaticCard> {

    /* renamed from: a */
    @NotNull
    public static final C80892j0 f334182a = new C80892j0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("id", AppsFlyerConstants.PRICE, "staticCardHeading", "staticCardContent", "staticCardFooter", "displayAnalytics");

    /* renamed from: c */
    public static final int f334184c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InsurtechShoppingStaticCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        InsurtechShoppingStaticCard.Price price = null;
        InsurtechShoppingStaticCard.StaticCardHeading staticCardHeading = null;
        List list = null;
        List list2 = null;
        List list3 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                price = (InsurtechShoppingStaticCard.Price) C46463b.m146338b(C46463b.m146339c(C80894k0.f334189a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                staticCardHeading = (InsurtechShoppingStaticCard.StaticCardHeading) C46463b.m146338b(C46463b.m146339c(C80900n0.f334217a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C80896l0.f334195a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C80898m0.f334201a, true))).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    return new InsurtechShoppingStaticCard(strFromJson, price, staticCardHeading, list, list2, list3);
                }
                list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C80890i0.f334176a, true))).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull InsurtechShoppingStaticCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("id");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0(AppsFlyerConstants.PRICE);
        C46463b.m146338b(C46463b.m146339c(C80894k0.f334189a, true)).toJson(writer, customScalarAdapters, value.getPrice());
        writer.mo193593r0("staticCardHeading");
        C46463b.m146338b(C46463b.m146339c(C80900n0.f334217a, true)).toJson(writer, customScalarAdapters, value.getStaticCardHeading());
        writer.mo193593r0("staticCardContent");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C80896l0.f334195a, true))).toJson(writer, customScalarAdapters, value.m255940d());
        writer.mo193593r0("staticCardFooter");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C80898m0.f334201a, true))).toJson(writer, customScalarAdapters, value.m255941e());
        writer.mo193593r0("displayAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C80890i0.f334176a, true))).toJson(writer, customScalarAdapters, value.m255937a());
    }
}
