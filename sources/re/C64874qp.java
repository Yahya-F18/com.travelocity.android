package re;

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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.CreditCardRewardsActivityHistoryExpando;

/* compiled from: CreditCardRewardsActivityHistoryExpandoImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/qp;", "Lma/a;", "Lre/pp;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/pp;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/pp;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.qp */
/* loaded from: classes13.dex */
public final class C64874qp implements InterfaceC46460a<CreditCardRewardsActivityHistoryExpando> {

    /* renamed from: a */
    @NotNull
    public static final C64874qp f259500a = new C64874qp();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("title", "value", "items", "total", "expandAnalytics");

    /* renamed from: c */
    public static final int f259502c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CreditCardRewardsActivityHistoryExpando fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        CreditCardRewardsActivityHistoryExpando.Value value = null;
        List listFromJson = null;
        CreditCardRewardsActivityHistoryExpando.Total total = null;
        CreditCardRewardsActivityHistoryExpando.ExpandAnalytics expandAnalytics = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                value = (CreditCardRewardsActivityHistoryExpando.Value) C46463b.m146339c(C65052up.f260409a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C64963sp.f259917a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                total = (CreditCardRewardsActivityHistoryExpando.Total) C46463b.m146339c(C65007tp.f260149a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                expandAnalytics = (CreditCardRewardsActivityHistoryExpando.ExpandAnalytics) C46463b.m146338b(C46463b.m146339c(C64918rp.f259709a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "title");
            throw new KotlinNothingValueException();
        }
        if (value == null) {
            C46471f.m146418a(reader, "value");
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "items");
            throw new KotlinNothingValueException();
        }
        if (total != null) {
            return new CreditCardRewardsActivityHistoryExpando(strFromJson, value, listFromJson, total, expandAnalytics);
        }
        C46471f.m146418a(reader, "total");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CreditCardRewardsActivityHistoryExpando value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("title");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("value");
        C46463b.m146339c(C65052up.f260409a, true).toJson(writer, customScalarAdapters, value.getValue());
        writer.mo193593r0("items");
        C46463b.m146337a(C46463b.m146339c(C64963sp.f259917a, true)).toJson(writer, customScalarAdapters, value.m202368b());
        writer.mo193593r0("total");
        C46463b.m146339c(C65007tp.f260149a, true).toJson(writer, customScalarAdapters, value.getTotal());
        writer.mo193593r0("expandAnalytics");
        C46463b.m146338b(C46463b.m146339c(C64918rp.f259709a, true)).toJson(writer, customScalarAdapters, value.getExpandAnalytics());
    }
}
