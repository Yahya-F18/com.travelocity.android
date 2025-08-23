package p415lq;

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
import md0.d01;
import nd0.C54729uc;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAncillarySummaryCardFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsAncillarySummaryCardFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llq/s3;", "Lma/a;", "Llq/m3;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llq/m3;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llq/m3;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.s3 */
/* loaded from: classes14.dex */
public final class C44907s3 implements InterfaceC46460a<FlightsAncillarySummaryCardFragment> {

    /* renamed from: a */
    @NotNull
    public static final C44907s3 f180464a = new C44907s3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("ancillaryCard", "accessibilityMessages", "analytics", "errorMessages", "onDisplayAction", "__typename");

    /* renamed from: c */
    public static final int f180466c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsAncillarySummaryCardFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightsAncillarySummaryCardFragment.AncillaryCard ancillaryCard = null;
        List listFromJson = null;
        FlightsAncillarySummaryCardFragment.Analytics analytics = null;
        List list = null;
        d01 d01VarFromJson = null;
        String strFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                ancillaryCard = (FlightsAncillarySummaryCardFragment.AncillaryCard) C46463b.m146339c(C44869q3.f180286a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                listFromJson = C46463b.m146337a(C46463b.m146340d(C44812n3.f180030a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                analytics = (FlightsAncillarySummaryCardFragment.Analytics) C46463b.m146340d(C44831o3.f180107a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C44888r3.f180355a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                d01VarFromJson = C54729uc.f217129a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (ancillaryCard == null) {
            C46471f.m146418a(reader, "ancillaryCard");
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "accessibilityMessages");
            throw new KotlinNothingValueException();
        }
        if (analytics == null) {
            C46471f.m146418a(reader, "analytics");
            throw new KotlinNothingValueException();
        }
        if (d01VarFromJson == null) {
            C46471f.m146418a(reader, "onDisplayAction");
            throw new KotlinNothingValueException();
        }
        if (strFromJson != null) {
            return new FlightsAncillarySummaryCardFragment(ancillaryCard, listFromJson, analytics, list, d01VarFromJson, strFromJson);
        }
        C46471f.m146418a(reader, "__typename");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsAncillarySummaryCardFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("ancillaryCard");
        C46463b.m146339c(C44869q3.f180286a, true).toJson(writer, customScalarAdapters, value.getAncillaryCard());
        writer.mo193593r0("accessibilityMessages");
        C46463b.m146337a(C46463b.m146340d(C44812n3.f180030a, false, 1, null)).toJson(writer, customScalarAdapters, value.m141177a());
        writer.mo193593r0("analytics");
        C46463b.m146340d(C44831o3.f180107a, false, 1, null).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("errorMessages");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C44888r3.f180355a, true))).toJson(writer, customScalarAdapters, value.m141180d());
        writer.mo193593r0("onDisplayAction");
        C54729uc.f217129a.toJson(writer, customScalarAdapters, value.getOnDisplayAction());
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
    }
}
