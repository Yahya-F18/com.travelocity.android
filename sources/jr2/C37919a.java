package jr2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionalElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import ge.EgdsBasicLocalizedText;
import ge.EgdsBasicRemovablePill;
import ge.EgdsPillCommonFields;
import java.util.ArrayList;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kr2.BasicFilterPayload;
import kr2.C41583c;
import kr2.InterfaceC41584d;
import kr2.SelectedFilterPillPayload;
import md0.xk3;
import org.jetbrains.annotations.NotNull;
import p813zj.SortAndFilterSignalEmitter;
import vj0.InterfaceC77835d;
import zq2.ShoppingPriceRange;

/* compiled from: SortAndFilterSignalPublishExtensions.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aG\u0010\r\u001a\u00020\f*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a;\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a7\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a7\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lvj0/d;", "", "Lzj/mc;", "emitters", "Lmd0/xk3;", ConditionalElement.JSON_PROPERTY_CONDITION, "", "value", "Lzq2/t0;", "priceRange", "", TextNodeElement.JSON_PROPERTY_TEXT, "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lvj0/d;Ljava/util/List;Lmd0/xk3;ILzq2/t0;Ljava/lang/String;)V", "Lge/o0$a;", "analytics", "min", "max", PhoneLaunchActivity.TAG, "(Lge/o0$a;IIILjava/lang/String;)Lge/o0$a;", "Lzj/mc$b;", "source", "e", "(Lzj/mc$b;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lge/z;", "localizedText", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lge/z;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jr2.a */
/* loaded from: classes2.dex */
public final class C37919a {
    /* renamed from: a */
    public static final String m113635a(EgdsBasicLocalizedText egdsBasicLocalizedText, int i14, String str, String str2, String str3) {
        String template = egdsBasicLocalizedText.getTemplate();
        String strM130407J = template;
        for (EgdsBasicLocalizedText.Model model : egdsBasicLocalizedText.m88536b()) {
            strM130407J = C41405k.m130407J(strM130407J, "{" + model.getTemplateModel().getKey() + "}", m113636b("stepInput.value", i14, "selected.min", str, "selected.max", str2, "selected", str3, model.getTemplateModel().getSource()), false, 4, null);
        }
        return strM130407J;
    }

    /* renamed from: b */
    public static final String m113636b(String str, int i14, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        return Intrinsics.m123810e(str8, str) ? String.valueOf(i14) : Intrinsics.m123810e(str8, str2) ? str3 : Intrinsics.m123810e(str8, str4) ? str5 : Intrinsics.m123810e(str8, str6) ? str7 : "";
    }

    /* renamed from: c */
    public static final void m113637c(@NotNull InterfaceC77835d interfaceC77835d, @NotNull List<SortAndFilterSignalEmitter> emitters, @NotNull xk3 condition, int i14, @NotNull ShoppingPriceRange priceRange, @NotNull String text) {
        EgdsBasicRemovablePill egdsBasicRemovablePill;
        Intrinsics.checkNotNullParameter(interfaceC77835d, "<this>");
        Intrinsics.checkNotNullParameter(emitters, "emitters");
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(priceRange, "priceRange");
        Intrinsics.checkNotNullParameter(text, "text");
        if (emitters.isEmpty()) {
            return;
        }
        ArrayList<SortAndFilterSignalEmitter> arrayList = new ArrayList();
        for (Object obj : emitters) {
            if (condition == ((SortAndFilterSignalEmitter) obj).getCondition()) {
                arrayList.add(obj);
            }
        }
        for (SortAndFilterSignalEmitter sortAndFilterSignalEmitter : arrayList) {
            SortAndFilterSignalEmitter.OnSortAndFilterSelectedFilterPillPayload onSortAndFilterSelectedFilterPillPayload = sortAndFilterSignalEmitter.getPayload().getOnSortAndFilterSelectedFilterPillPayload();
            InterfaceC41584d basicFilterPayload = null;
            if (onSortAndFilterSelectedFilterPillPayload != null && (egdsBasicRemovablePill = onSortAndFilterSelectedFilterPillPayload.getFilter().getEgdsPill().getEgdsBasicRemovablePill()) != null) {
                basicFilterPayload = new SelectedFilterPillPayload(onSortAndFilterSelectedFilterPillPayload.getDeselectionSignalId(), EgdsBasicRemovablePill.m87991b(egdsBasicRemovablePill, null, m113640f(egdsBasicRemovablePill.getRemoveAnalytics(), i14, priceRange.getMinValue(), priceRange.getMaxValue(), text), EgdsPillCommonFields.m87856b(egdsBasicRemovablePill.getEgdsPillCommonFields(), null, null, m113639e(onSortAndFilterSelectedFilterPillPayload.getFilterName(), i14, priceRange.getMinLabel(), priceRange.getMaxLabel(), text), false, null, false, 59, null), 1, null));
            }
            SortAndFilterSignalEmitter.OnSortAndFilterBasicFilterPayload onSortAndFilterBasicFilterPayload = sortAndFilterSignalEmitter.getPayload().getOnSortAndFilterBasicFilterPayload();
            if (onSortAndFilterBasicFilterPayload != null) {
                basicFilterPayload = new BasicFilterPayload(onSortAndFilterBasicFilterPayload.getType(), onSortAndFilterBasicFilterPayload.getFilterId());
            }
            if (basicFilterPayload != null) {
                interfaceC77835d.publish(new C41583c(sortAndFilterSignalEmitter.getSignalId(), basicFilterPayload));
            }
        }
    }

    /* renamed from: d */
    public static /* synthetic */ void m113638d(InterfaceC77835d interfaceC77835d, List list, xk3 xk3Var, int i14, ShoppingPriceRange shoppingPriceRange, String str, int i15, Object obj) {
        if ((i15 & 4) != 0) {
            i14 = 0;
        }
        m113637c(interfaceC77835d, list, xk3Var, i14, (i15 & 8) != 0 ? new ShoppingPriceRange(null, 0, null, 0, 15, null) : shoppingPriceRange, (i15 & 16) != 0 ? "" : str);
    }

    /* renamed from: e */
    public static final String m113639e(SortAndFilterSignalEmitter.FilterName filterName, int i14, String str, String str2, String str3) {
        EgdsBasicLocalizedText egdsBasicLocalizedText;
        SortAndFilterSignalEmitter.OnEGDSPlainText onEGDSPlainText = filterName.getOnEGDSPlainText();
        if (onEGDSPlainText != null) {
            return onEGDSPlainText.getEgdsPlainText().getText();
        }
        SortAndFilterSignalEmitter.OnEGDSLocalizedText onEGDSLocalizedText = filterName.getOnEGDSLocalizedText();
        return (onEGDSLocalizedText == null || (egdsBasicLocalizedText = onEGDSLocalizedText.getEgdsBasicLocalizedText()) == null) ? "" : m113635a(egdsBasicLocalizedText, i14, str, str2, str3);
    }

    /* renamed from: f */
    public static final EgdsBasicRemovablePill.RemoveAnalytics m113640f(EgdsBasicRemovablePill.RemoveAnalytics removeAnalytics, int i14, int i15, int i16, String str) {
        if (removeAnalytics == null) {
            return null;
        }
        ClientSideAnalytics clientSideAnalytics = removeAnalytics.getClientSideAnalytics();
        String referrerId = clientSideAnalytics.getReferrerId();
        if (i15 != Integer.MIN_VALUE && i16 != Integer.MIN_VALUE) {
            str = i15 + "," + i16;
        } else if (i14 != 0) {
            str = String.valueOf(i14);
        }
        return EgdsBasicRemovablePill.RemoveAnalytics.m87996b(removeAnalytics, null, ClientSideAnalytics.m120728b(clientSideAnalytics, null, referrerId + TypeaheadConstants.DOT_VALUE + str, null, 5, null), 1, null);
    }
}
