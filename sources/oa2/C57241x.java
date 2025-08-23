package oa2;

import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import t21.Experience;
import t21.InsuranceLinkSelected;
import u21.InsuranceModuleFailed;
import v21.InsuranceModuleInitiated;
import w21.InsuranceModulePresented;

/* compiled from: PostBookAnalytics.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Loa2/x;", "", "<init>", "()V", "", "eventName", "pageName", "Lcom/eg/clickstream/schema_v5/Event;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;)Lcom/eg/clickstream/schema_v5/Event;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oa2.x */
/* loaded from: classes19.dex */
public final class C57241x {

    /* renamed from: a */
    @NotNull
    public static final C57241x f227094a = new C57241x();

    /* renamed from: a */
    public final Event m178461a(@NotNull String eventName, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        switch (eventName.hashCode()) {
            case -1017970326:
                if (eventName.equals("insurance_link.selected")) {
                    return new InsuranceLinkSelected(new t21.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new Experience(pageName, null, null, null, null, 30, null), null, 4, null);
                }
                return null;
            case -805818275:
                if (eventName.equals("insurance_module.presented")) {
                    return new InsuranceModulePresented(new w21.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new w21.Experience(pageName, null, null, null, null, 30, null), null, 4, null);
                }
                return null;
            case -132862290:
                if (eventName.equals("insurance_module.initiated")) {
                    return new InsuranceModuleInitiated(new v21.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new v21.Experience(pageName, null, null, null, null, 30, null));
                }
                return null;
            case 1816671578:
                if (eventName.equals("insurance_module.failed")) {
                    return new InsuranceModuleFailed(new u21.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new u21.Experience(pageName, null, null, null, null, 30, null), null, 4, null);
                }
                return null;
            default:
                return null;
        }
    }
}
