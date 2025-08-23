package dp2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bp2.DatePickerData;
import bp2.DateSelectorInternalData;
import cp2.DateSelectorFeatures;
import cp2.EnumC20426g;
import hq2.SoftPackagesState;
import kotlin.C53498u;
import kotlin.C90423g0;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p723x0.C81225c;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xv3.InterfaceC84103o0;

/* compiled from: DateSelectorViewModelSaver.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aQ\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lbp2/a;", "datePickerData", "Lcp2/g;", "modeSelected", "", "flexibleCalendarDatesEnabled", "flexibleDatesEnabled", "monthlyPriceInsightsEnabled", "allowSameDateSelection", "isSingle", "Lhq2/v;", "softPackagesState", "Ldp2/c;", "b", "(Lbp2/a;Lcp2/g;ZZZZZLhq2/v;Landroidx/compose/runtime/a;I)Ldp2/c;", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dp2.f */
/* loaded from: classes2.dex */
public final class C22887f {
    /* renamed from: b */
    public static final C22884c m67048b(@NotNull DatePickerData datePickerData, @NotNull EnumC20426g modeSelected, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, @NotNull SoftPackagesState softPackagesState, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(datePickerData, "datePickerData");
        Intrinsics.checkNotNullParameter(modeSelected, "modeSelected");
        Intrinsics.checkNotNullParameter(softPackagesState, "softPackagesState");
        interfaceC3048a.mo12271u(622290993);
        if (C3049b.m12463J()) {
            C3049b.m12472S(622290993, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.viewmodel.rememberDateSelectorViewModel (DateSelectorViewModelSaver.kt:37)");
        }
        if (datePickerData.getPicker() == null) {
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return null;
        }
        Object objMo12231e = interfaceC3048a.mo12231e(C66903q.m209722U());
        if (objMo12231e == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        final InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
            interfaceC3048a.mo12187I(c53498u);
            objMo12199O = c53498u;
        }
        final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
        final DateSelectorInternalData dateSelectorInternalData = new DateSelectorInternalData(datePickerData.getPicker(), modeSelected, datePickerData.getFlexibleDatesIncludeWeekendExtData(), softPackagesState);
        final DateSelectorFeatures dateSelectorFeatures = new DateSelectorFeatures(z18, z14, z15, z16, z17);
        Object[] objArr = {datePickerData.getPicker(), datePickerData.getFlexibleDatesIncludeWeekendExtData(), dateSelectorFeatures};
        C22885d c22885d = new C22885d(dateSelectorInternalData, dateSelectorFeatures, tracking, coroutineScope);
        interfaceC3048a.mo12271u(-1950325388);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(dateSelectorInternalData) | interfaceC3048a.mo12268t(dateSelectorFeatures) | interfaceC3048a.mo12203Q(tracking) | interfaceC3048a.mo12203Q(coroutineScope);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new Function0() { // from class: dp2.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C22887f.m67049c(dateSelectorInternalData, dateSelectorFeatures, tracking, coroutineScope);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C22884c c22884c = (C22884c) C81225c.m256795d(objArr, c22885d, null, (Function0) objMo12199O2, interfaceC3048a, 0, 4);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c22884c;
    }

    /* renamed from: c */
    public static final C22884c m67049c(DateSelectorInternalData dateSelectorInternalData, DateSelectorFeatures dateSelectorFeatures, InterfaceC74590v interfaceC74590v, InterfaceC84103o0 interfaceC84103o0) {
        return new C22884c(dateSelectorInternalData, dateSelectorFeatures, interfaceC74590v, null, interfaceC84103o0, null, 40, null);
    }
}
