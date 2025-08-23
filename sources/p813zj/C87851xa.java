package p813zj;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import p813zj.ShoppingSortAndFilterToggleFilter;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ShoppingSortAndFilterToggleFilterImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lzj/xa;", "Lma/a;", "Lzj/sa$e;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lzj/sa$e;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lzj/sa$e;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj.xa */
/* loaded from: classes13.dex */
public final class C87851xa implements InterfaceC46460a<ShoppingSortAndFilterToggleFilter.OnShoppingSelectableFilterOption> {

    /* renamed from: a */
    @NotNull
    public static final C87851xa f363694a = new C87851xa();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("id", "value", "analytics", "selectAnalytics", "deselectAnalytics");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ShoppingSortAndFilterToggleFilter.OnShoppingSelectableFilterOption fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        ShoppingSortAndFilterToggleFilter.Analytics analytics = null;
        ShoppingSortAndFilterToggleFilter.SelectAnalytics selectAnalytics = null;
        ShoppingSortAndFilterToggleFilter.DeselectAnalytics deselectAnalytics = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                analytics = (ShoppingSortAndFilterToggleFilter.Analytics) C46463b.m146339c(C87792ta.f363456a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                selectAnalytics = (ShoppingSortAndFilterToggleFilter.SelectAnalytics) C46463b.m146339c(C87879za.f363775a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                deselectAnalytics = (ShoppingSortAndFilterToggleFilter.DeselectAnalytics) C46463b.m146339c(C87807ua.f363486a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "id");
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 == null) {
            C46471f.m146418a(reader, "value");
            throw new KotlinNothingValueException();
        }
        if (analytics == null) {
            C46471f.m146418a(reader, "analytics");
            throw new KotlinNothingValueException();
        }
        if (selectAnalytics == null) {
            C46471f.m146418a(reader, "selectAnalytics");
            throw new KotlinNothingValueException();
        }
        if (deselectAnalytics != null) {
            return new ShoppingSortAndFilterToggleFilter.OnShoppingSelectableFilterOption(strFromJson, strFromJson2, analytics, selectAnalytics, deselectAnalytics);
        }
        C46471f.m146418a(reader, "deselectAnalytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ShoppingSortAndFilterToggleFilter.OnShoppingSelectableFilterOption value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("id");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0("value");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getValue());
        writer.mo193593r0("analytics");
        C46463b.m146339c(C87792ta.f363456a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("selectAnalytics");
        C46463b.m146339c(C87879za.f363775a, true).toJson(writer, customScalarAdapters, value.getSelectAnalytics());
        writer.mo193593r0("deselectAnalytics");
        C46463b.m146339c(C87807ua.f363486a, true).toJson(writer, customScalarAdapters, value.getDeselectAnalytics());
    }
}
