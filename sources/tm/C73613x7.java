package tm;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import tm.UniversalProfileErrorResponse;

/* compiled from: UniversalProfileErrorResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltm/x7;", "Lma/a;", "Ltm/r7;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltm/r7;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltm/r7;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tm.x7 */
/* loaded from: classes14.dex */
public final class C73613x7 implements InterfaceC46460a<UniversalProfileErrorResponse> {

    /* renamed from: a */
    @NotNull
    public static final C73613x7 f297357a = new C73613x7();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("analytics", "accountTakeOverWidgets", "errorFields", "errorSummary", "clickstreamAnalytics");

    /* renamed from: c */
    public static final int f297359c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public UniversalProfileErrorResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List list = null;
        List list2 = null;
        List list3 = null;
        UniversalProfileErrorResponse.ErrorSummary errorSummary = null;
        List listFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C73549t7.f297121a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C73533s7.f297059a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C73581v7.f297247a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                errorSummary = (UniversalProfileErrorResponse.ErrorSummary) C46463b.m146338b(C46463b.m146339c(C73597w7.f297307a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                listFromJson = C46463b.m146337a(C46463b.m146339c(C73565u7.f297182a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (listFromJson != null) {
            return new UniversalProfileErrorResponse(list, list2, list3, errorSummary, listFromJson);
        }
        C46471f.m146418a(reader, "clickstreamAnalytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull UniversalProfileErrorResponse value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C73549t7.f297121a, true))).toJson(writer, customScalarAdapters, value.m231788b());
        writer.mo193593r0("accountTakeOverWidgets");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C73533s7.f297059a, true))).toJson(writer, customScalarAdapters, value.m231787a());
        writer.mo193593r0("errorFields");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C73581v7.f297247a, true))).toJson(writer, customScalarAdapters, value.m231790d());
        writer.mo193593r0("errorSummary");
        C46463b.m146338b(C46463b.m146339c(C73597w7.f297307a, true)).toJson(writer, customScalarAdapters, value.getErrorSummary());
        writer.mo193593r0("clickstreamAnalytics");
        C46463b.m146337a(C46463b.m146339c(C73565u7.f297182a, true)).toJson(writer, customScalarAdapters, value.m231789c());
    }
}
