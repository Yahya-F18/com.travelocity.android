package p621tq;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p603sq.FlightsOneClickFareUpgradeLoadingQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsOneClickFareUpgradeLoadingQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltq/g;", "Lma/a;", "Lsq/b$d;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsq/b$d;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsq/b$d;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tq.g */
/* loaded from: classes14.dex */
public final class C73930g implements InterfaceC46460a<FlightsOneClickFareUpgradeLoadingQuery.FlightsOneClickFareUpgrade> {

    /* renamed from: a */
    @NotNull
    public static final C73930g f298671a = new C73930g();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "oneClickFareUpgrade", "oneClickFareUpgradeCard");

    /* renamed from: c */
    public static final int f298673c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsOneClickFareUpgradeLoadingQuery.FlightsOneClickFareUpgrade fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightsOneClickFareUpgradeLoadingQuery.OnFlightsOneClickFareUpgradeCardLoading onFlightsOneClickFareUpgradeCardLoadingFromJson = null;
        String strFromJson = null;
        FlightsOneClickFareUpgradeLoadingQuery.OneClickFareUpgrade oneClickFareUpgrade = null;
        List list = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                oneClickFareUpgrade = (FlightsOneClickFareUpgradeLoadingQuery.OneClickFareUpgrade) C46463b.m146338b(C46463b.m146339c(C73932i.f298677a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C73933j.f298680a, true))).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsOneClickFareUpgradeCardLoading"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onFlightsOneClickFareUpgradeCardLoadingFromJson = C73931h.f298674a.fromJson(reader, customScalarAdapters);
        }
        return new FlightsOneClickFareUpgradeLoadingQuery.FlightsOneClickFareUpgrade(strFromJson, oneClickFareUpgrade, list, onFlightsOneClickFareUpgradeCardLoadingFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsOneClickFareUpgradeLoadingQuery.FlightsOneClickFareUpgrade value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("oneClickFareUpgrade");
        C46463b.m146338b(C46463b.m146339c(C73932i.f298677a, true)).toJson(writer, customScalarAdapters, value.getOneClickFareUpgrade());
        writer.mo193593r0("oneClickFareUpgradeCard");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C73933j.f298680a, true))).toJson(writer, customScalarAdapters, value.m217221c());
        if (value.getOnFlightsOneClickFareUpgradeCardLoading() != null) {
            C73931h.f298674a.toJson(writer, customScalarAdapters, value.getOnFlightsOneClickFareUpgradeCardLoading());
        }
    }
}
