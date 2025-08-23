package x30;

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
import md0.xc0;
import nd0.C54135e8;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import x30.InsightsStandardToggle;

/* compiled from: InsightsStandardToggleImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lx30/t;", "Lma/a;", "Lx30/o;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lx30/o;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lx30/o;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x30.t */
/* loaded from: classes16.dex */
public final class C81528t implements InterfaceC46460a<InsightsStandardToggle> {

    /* renamed from: a */
    @NotNull
    public static final C81528t f337013a = new C81528t();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("actionData", "actionTrigger", "toggle", "displayAnalytics", "actionAnalytics", "errorStateId");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InsightsStandardToggle fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        InsightsStandardToggle.ActionData actionData = null;
        InsightsStandardToggle.ActionTrigger actionTrigger = null;
        InsightsStandardToggle.Toggle toggle = null;
        List list = null;
        InsightsStandardToggle.ActionAnalytics actionAnalytics = null;
        xc0 xc0Var = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                actionData = (InsightsStandardToggle.ActionData) C46463b.m146338b(C46463b.m146339c(C81525q.f337007a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                actionTrigger = (InsightsStandardToggle.ActionTrigger) C46463b.m146340d(C81526r.f337009a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                toggle = (InsightsStandardToggle.Toggle) C46463b.m146340d(C81530v.f337017a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C81527s.f337011a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                actionAnalytics = (InsightsStandardToggle.ActionAnalytics) C46463b.m146339c(C81524p.f337005a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                xc0Var = (xc0) C46463b.m146338b(C54135e8.f216526a).fromJson(reader, customScalarAdapters);
            }
        }
        if (actionTrigger == null) {
            C46471f.m146418a(reader, "actionTrigger");
            throw new KotlinNothingValueException();
        }
        if (toggle == null) {
            C46471f.m146418a(reader, "toggle");
            throw new KotlinNothingValueException();
        }
        if (actionAnalytics != null) {
            return new InsightsStandardToggle(actionData, actionTrigger, toggle, list, actionAnalytics, xc0Var);
        }
        C46471f.m146418a(reader, "actionAnalytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull InsightsStandardToggle value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("actionData");
        C46463b.m146338b(C46463b.m146339c(C81525q.f337007a, true)).toJson(writer, customScalarAdapters, value.getActionData());
        writer.mo193593r0("actionTrigger");
        C46463b.m146340d(C81526r.f337009a, false, 1, null).toJson(writer, customScalarAdapters, value.getActionTrigger());
        writer.mo193593r0("toggle");
        C46463b.m146340d(C81530v.f337017a, false, 1, null).toJson(writer, customScalarAdapters, value.getToggle());
        writer.mo193593r0("displayAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C81527s.f337011a, true))).toJson(writer, customScalarAdapters, value.m258148d());
        writer.mo193593r0("actionAnalytics");
        C46463b.m146339c(C81524p.f337005a, true).toJson(writer, customScalarAdapters, value.getActionAnalytics());
        writer.mo193593r0("errorStateId");
        C46463b.m146338b(C54135e8.f216526a).toJson(writer, customScalarAdapters, value.getErrorStateId());
    }
}
