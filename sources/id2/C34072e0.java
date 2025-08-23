package id2;

import ax0.CompareSheetPresented;
import ax0.Event;
import ax0.Experience;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: CompareBottomSheetTracking.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a;\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Ltz2/v;", "", ProductTemplateFailureEventKeys.EVENT_TYPE, "eventCategory", "eventName", "pageName", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltz2/v;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: id2.e0 */
/* loaded from: classes19.dex */
public final class C34072e0 {
    /* renamed from: a */
    public static final void m101499a(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String eventType, @NotNull String eventCategory, @NotNull String eventName, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        InterfaceC74590v.a.m234668b(interfaceC74590v, CompareSheetPresented.INSTANCE.m25844a(new Event(eventType, eventCategory, eventName, null, null, 24, null), new Experience(pageName)).m25843a(), null, 2, null);
    }

    /* renamed from: b */
    public static /* synthetic */ void m101500b(InterfaceC74590v interfaceC74590v, String str, String str2, String str3, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Impression";
        }
        if ((i14 & 2) != 0) {
            str2 = "property_comparison";
        }
        if ((i14 & 4) != 0) {
            str3 = "compare_sheet.presented";
        }
        if ((i14 & 8) != 0) {
            str4 = "Shopping Compare";
        }
        m101499a(interfaceC74590v, str, str2, str3, str4);
    }
}
