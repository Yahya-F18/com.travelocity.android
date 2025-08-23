package p389kt;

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
import p358jt.HelpCenterTripViewQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: HelpCenterTripViewQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkt/p1;", "Lma/a;", "Ljt/l$q;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ljt/l$q;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ljt/l$q;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kt.p1 */
/* loaded from: classes14.dex */
public final class C41757p1 implements InterfaceC46460a<HelpCenterTripViewQuery.Trip> {

    /* renamed from: a */
    @NotNull
    public static final C41757p1 f165869a = new C41757p1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("header", "goToTrips", "allTrips", "emptyState");

    /* renamed from: c */
    public static final int f165871c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public HelpCenterTripViewQuery.Trip fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        HelpCenterTripViewQuery.GoToTrips goToTrips = null;
        List list = null;
        HelpCenterTripViewQuery.EmptyState emptyState = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                goToTrips = (HelpCenterTripViewQuery.GoToTrips) C46463b.m146338b(C46463b.m146340d(C41733h1.f165805a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C41718c1.f165766a, false, 1, null))).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    return new HelpCenterTripViewQuery.Trip(strFromJson, goToTrips, list, emptyState);
                }
                emptyState = (HelpCenterTripViewQuery.EmptyState) C46463b.m146338b(C46463b.m146340d(C41727f1.f165789a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull HelpCenterTripViewQuery.Trip value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("header");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getHeader());
        writer.mo193593r0("goToTrips");
        C46463b.m146338b(C46463b.m146340d(C41733h1.f165805a, false, 1, null)).toJson(writer, customScalarAdapters, value.getGoToTrips());
        writer.mo193593r0("allTrips");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C41718c1.f165766a, false, 1, null))).toJson(writer, customScalarAdapters, value.m113953a());
        writer.mo193593r0("emptyState");
        C46463b.m146338b(C46463b.m146340d(C41727f1.f165789a, false, 1, null)).toJson(writer, customScalarAdapters, value.getEmptyState());
    }
}
