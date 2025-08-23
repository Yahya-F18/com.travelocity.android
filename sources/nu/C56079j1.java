package nu;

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
import md0.vw1;
import nd0.C54110dj;
import nu.InsurtechNudgeAcceptanceView;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: InsurtechNudgeAcceptanceViewImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lnu/j1;", "Lma/a;", "Lnu/b1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lnu/b1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lnu/b1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nu.j1 */
/* loaded from: classes15.dex */
public final class C56079j1 implements InterfaceC46460a<InsurtechNudgeAcceptanceView> {

    /* renamed from: a */
    @NotNull
    public static final C56079j1 f222681a = new C56079j1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("action", "benefits", "expando", "footer", "heading", "id", "residency", "link", "egClickStreamAnalytics", "clickableElement");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InsurtechNudgeAcceptanceView fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        InsurtechNudgeAcceptanceView.Action action = null;
        InsurtechNudgeAcceptanceView.Benefits benefits = null;
        InsurtechNudgeAcceptanceView.Expando expando = null;
        List list = null;
        InsurtechNudgeAcceptanceView.Heading heading = null;
        vw1 vw1VarFromJson = null;
        InsurtechNudgeAcceptanceView.Residency residency = null;
        InsurtechNudgeAcceptanceView.Link link = null;
        List list2 = null;
        InsurtechNudgeAcceptanceView.ClickableElement clickableElement = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    action = (InsurtechNudgeAcceptanceView.Action) C46463b.m146338b(C46463b.m146339c(C56044c1.f222569a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    benefits = (InsurtechNudgeAcceptanceView.Benefits) C46463b.m146338b(C46463b.m146339c(C56049d1.f222581a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    expando = (InsurtechNudgeAcceptanceView.Expando) C46463b.m146338b(C46463b.m146339c(C56064g1.f222629a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C56069h1.f222640a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    heading = (InsurtechNudgeAcceptanceView.Heading) C46463b.m146338b(C46463b.m146339c(C56074i1.f222658a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    vw1VarFromJson = C54110dj.f216500a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    residency = (InsurtechNudgeAcceptanceView.Residency) C46463b.m146338b(C46463b.m146339c(C56089l1.f222710a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    link = (InsurtechNudgeAcceptanceView.Link) C46463b.m146338b(C46463b.m146339c(C56084k1.f222693a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C56059f1.f222605a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    clickableElement = (InsurtechNudgeAcceptanceView.ClickableElement) C46463b.m146338b(C46463b.m146339c(C56054e1.f222593a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (vw1VarFromJson != null) {
                        return new InsurtechNudgeAcceptanceView(action, benefits, expando, list, heading, vw1VarFromJson, residency, link, list2, clickableElement);
                    }
                    C46471f.m146418a(reader, "id");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull InsurtechNudgeAcceptanceView value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C56044c1.f222569a, true)).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("benefits");
        C46463b.m146338b(C46463b.m146339c(C56049d1.f222581a, true)).toJson(writer, customScalarAdapters, value.getBenefits());
        writer.mo193593r0("expando");
        C46463b.m146338b(C46463b.m146339c(C56064g1.f222629a, true)).toJson(writer, customScalarAdapters, value.getExpando());
        writer.mo193593r0("footer");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C56069h1.f222640a, true))).toJson(writer, customScalarAdapters, value.m174888f());
        writer.mo193593r0("heading");
        C46463b.m146338b(C46463b.m146339c(C56074i1.f222658a, true)).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("id");
        C54110dj.f216500a.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0("residency");
        C46463b.m146338b(C46463b.m146339c(C56089l1.f222710a, true)).toJson(writer, customScalarAdapters, value.getResidency());
        writer.mo193593r0("link");
        C46463b.m146338b(C46463b.m146339c(C56084k1.f222693a, true)).toJson(writer, customScalarAdapters, value.getLink());
        writer.mo193593r0("egClickStreamAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C56059f1.f222605a, true))).toJson(writer, customScalarAdapters, value.m174886d());
        writer.mo193593r0("clickableElement");
        C46463b.m146338b(C46463b.m146339c(C56054e1.f222593a, true)).toJson(writer, customScalarAdapters, value.getClickableElement());
    }
}
