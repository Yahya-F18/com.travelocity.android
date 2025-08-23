package bd0;

import bd0.TripsUIMapItemsCard;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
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

/* compiled from: TripsUIMapItemsCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lbd0/n0;", "Lma/a;", "Lbd0/j0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lbd0/j0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lbd0/j0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bd0.n0 */
/* loaded from: classes16.dex */
public final class C6391n0 implements InterfaceC46460a<TripsUIMapItemsCard> {

    /* renamed from: a */
    @NotNull
    public static final C6391n0 f33293a = new C6391n0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("action", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "primary", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "secondaries", "closeAnalytics");

    /* renamed from: c */
    public static final int f33295c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIMapItemsCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsUIMapItemsCard.Action action = null;
        String strFromJson = null;
        String strFromJson2 = null;
        TripsUIMapItemsCard.Image image = null;
        List list = null;
        TripsUIMapItemsCard.CloseAnalytics closeAnalytics = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                action = (TripsUIMapItemsCard.Action) C46463b.m146338b(C46463b.m146339c(C6385k0.f33261a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                image = (TripsUIMapItemsCard.Image) C46463b.m146338b(C46463b.m146339c(C6389m0.f33287a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                closeAnalytics = (TripsUIMapItemsCard.CloseAnalytics) C46463b.m146339c(C6387l0.f33281a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, ConditionArgument.JSON_PROPERTY_IDENTIFIER);
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 == null) {
            C46471f.m146418a(reader, "primary");
            throw new KotlinNothingValueException();
        }
        if (closeAnalytics != null) {
            return new TripsUIMapItemsCard(action, strFromJson, strFromJson2, image, list, closeAnalytics);
        }
        C46471f.m146418a(reader, "closeAnalytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIMapItemsCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C6385k0.f33261a, true)).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0(ConditionArgument.JSON_PROPERTY_IDENTIFIER);
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getIdentifier());
        writer.mo193593r0("primary");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
        C46463b.m146338b(C46463b.m146339c(C6389m0.f33287a, true)).toJson(writer, customScalarAdapters, value.getImage());
        writer.mo193593r0("secondaries");
        C46463b.m146338b(C46463b.m146337a(interfaceC46460a)).toJson(writer, customScalarAdapters, value.m27793f());
        writer.mo193593r0("closeAnalytics");
        C46463b.m146339c(C6387l0.f33281a, true).toJson(writer, customScalarAdapters, value.getCloseAnalytics());
    }
}
