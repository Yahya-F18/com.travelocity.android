package p390ku;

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
import org.jetbrains.annotations.NotNull;
import p390ku.InsurtechNudgeRejectedCollapsedView;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: InsurtechNudgeRejectedCollapsedViewImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lku/o4;", "Lma/a;", "Lku/j4;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lku/j4;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lku/j4;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ku.o4 */
/* loaded from: classes15.dex */
public final class C42023o4 implements InterfaceC46460a<InsurtechNudgeRejectedCollapsedView> {

    /* renamed from: a */
    @NotNull
    public static final C42023o4 f166792a = new C42023o4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("action", "footer", "heading", "id", "residency", "cardHeading");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InsurtechNudgeRejectedCollapsedView fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        InsurtechNudgeRejectedCollapsedView.Action action = null;
        List list = null;
        InsurtechNudgeRejectedCollapsedView.Heading heading = null;
        vw1 vw1VarFromJson = null;
        InsurtechNudgeRejectedCollapsedView.Residency residency = null;
        InsurtechNudgeRejectedCollapsedView.CardHeading cardHeading = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                action = (InsurtechNudgeRejectedCollapsedView.Action) C46463b.m146338b(C46463b.m146339c(C41971k4.f166652a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C41997m4.f166714a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                heading = (InsurtechNudgeRejectedCollapsedView.Heading) C46463b.m146338b(C46463b.m146339c(C42010n4.f166747a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                vw1VarFromJson = C54110dj.f216500a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                residency = (InsurtechNudgeRejectedCollapsedView.Residency) C46463b.m146338b(C46463b.m146339c(C42036p4.f166848a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                cardHeading = (InsurtechNudgeRejectedCollapsedView.CardHeading) C46463b.m146338b(C46463b.m146339c(C41984l4.f166684a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (vw1VarFromJson != null) {
            return new InsurtechNudgeRejectedCollapsedView(action, list, heading, vw1VarFromJson, residency, cardHeading);
        }
        C46471f.m146418a(reader, "id");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull InsurtechNudgeRejectedCollapsedView value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C41971k4.f166652a, true)).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("footer");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C41997m4.f166714a, true))).toJson(writer, customScalarAdapters, value.m132180c());
        writer.mo193593r0("heading");
        C46463b.m146338b(C46463b.m146339c(C42010n4.f166747a, true)).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("id");
        C54110dj.f216500a.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0("residency");
        C46463b.m146338b(C46463b.m146339c(C42036p4.f166848a, true)).toJson(writer, customScalarAdapters, value.getResidency());
        writer.mo193593r0("cardHeading");
        C46463b.m146338b(C46463b.m146339c(C41984l4.f166684a, true)).toJson(writer, customScalarAdapters, value.getCardHeading());
    }
}
