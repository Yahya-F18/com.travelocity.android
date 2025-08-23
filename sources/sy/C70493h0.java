package sy;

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
import md0.el0;
import nd0.C54467n9;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import sy.AboutTheHostSummary;

/* compiled from: AboutTheHostSummaryImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsy/h0;", "Lma/a;", "Lsy/g0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsy/g0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsy/g0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.h0 */
/* loaded from: classes15.dex */
public final class C70493h0 implements InterfaceC46460a<AboutTheHostSummary> {

    /* renamed from: a */
    @NotNull
    public static final C70493h0 f282374a = new C70493h0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "hostName", "hostGraphic", "header", "highlightScoreCard", "hostFeaturedInfo", "badges", "action", "fraudMessage", "primaryHostFeaturedInfo", "scoreCardTheme");

    /* renamed from: c */
    public static final int f282376c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AboutTheHostSummary fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        AboutTheHostSummary.HostGraphic hostGraphic = null;
        AboutTheHostSummary.Header header = null;
        List list = null;
        List list2 = null;
        List list3 = null;
        AboutTheHostSummary.Action action = null;
        AboutTheHostSummary.FraudMessage fraudMessage = null;
        List list4 = null;
        el0 el0VarFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    hostGraphic = (AboutTheHostSummary.HostGraphic) C46463b.m146339c(C70755o0.f283647a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    header = (AboutTheHostSummary.Header) C46463b.m146339c(C70644l0.f283077a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C70681m0.f283181a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C70718n0.f283372a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C70570j0.f282713a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    action = (AboutTheHostSummary.Action) C46463b.m146338b(C46463b.m146339c(C70535i0.f282536a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    fraudMessage = (AboutTheHostSummary.FraudMessage) C46463b.m146338b(C46463b.m146339c(C70607k0.f282916a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    list4 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C70792p0.f283812a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    el0VarFromJson = C54467n9.f216867a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "hostName");
                        throw new KotlinNothingValueException();
                    }
                    if (hostGraphic == null) {
                        C46471f.m146418a(reader, "hostGraphic");
                        throw new KotlinNothingValueException();
                    }
                    if (header == null) {
                        C46471f.m146418a(reader, "header");
                        throw new KotlinNothingValueException();
                    }
                    if (el0VarFromJson != null) {
                        return new AboutTheHostSummary(strFromJson, strFromJson2, hostGraphic, header, list, list2, list3, action, fraudMessage, list4, el0VarFromJson);
                    }
                    C46471f.m146418a(reader, "scoreCardTheme");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AboutTheHostSummary value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("hostName");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getHostName());
        writer.mo193593r0("hostGraphic");
        C46463b.m146339c(C70755o0.f283647a, true).toJson(writer, customScalarAdapters, value.getHostGraphic());
        writer.mo193593r0("header");
        C46463b.m146339c(C70644l0.f283077a, true).toJson(writer, customScalarAdapters, value.getHeader());
        writer.mo193593r0("highlightScoreCard");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C70681m0.f283181a, true))).toJson(writer, customScalarAdapters, value.m219897e());
        writer.mo193593r0("hostFeaturedInfo");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C70718n0.f283372a, true))).toJson(writer, customScalarAdapters, value.m219898f());
        writer.mo193593r0("badges");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C70570j0.f282713a, true))).toJson(writer, customScalarAdapters, value.m219894b());
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C70535i0.f282536a, true)).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("fraudMessage");
        C46463b.m146338b(C46463b.m146339c(C70607k0.f282916a, true)).toJson(writer, customScalarAdapters, value.getFraudMessage());
        writer.mo193593r0("primaryHostFeaturedInfo");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C70792p0.f283812a, true))).toJson(writer, customScalarAdapters, value.m219901i());
        writer.mo193593r0("scoreCardTheme");
        C54467n9.f216867a.toJson(writer, customScalarAdapters, value.getScoreCardTheme());
    }
}
