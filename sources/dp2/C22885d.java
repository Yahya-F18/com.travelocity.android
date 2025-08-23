package dp2;

import android.os.Bundle;
import bp2.DateSelectorInternalData;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.state.FlexibleDatesContentState;
import cp2.DateSelectorFeatures;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p308i3.C33545c;
import p723x0.InterfaceC81233k;
import p723x0.InterfaceC81235m;
import tz2.InterfaceC74590v;
import xv3.InterfaceC84103o0;

/* compiled from: DateSelectorViewModelSaver.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B'\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\u0004\u0018\u00010\u0003*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001e\u001a\u00020\u001a*\u00020\u00038BX\u0082\u0004¢\u0006\f\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0014\u0010\u001b¨\u0006\u001f"}, m122960d2 = {"Ldp2/d;", "Lx0/k;", "Ldp2/c;", "Landroid/os/Bundle;", "Lbp2/d;", "data", "Lcp2/d;", "features", "Ltz2/v;", "tracking", "Lxv3/o0;", "coroutineScope", "<init>", "(Lbp2/d;Lcp2/d;Ltz2/v;Lxv3/o0;)V", "Lx0/m;", "value", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lx0/m;Ldp2/c;)Landroid/os/Bundle;", "b", "(Landroid/os/Bundle;)Ldp2/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lbp2/d;", "Lcp2/d;", "Ltz2/v;", "d", "Lxv3/o0;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/fields/dateselector/state/FlexibleDatesContentState;", "(Landroid/os/Bundle;)Lcom/eg/shareduicomponents/searchtools/forms/internal/fields/dateselector/state/FlexibleDatesContentState;", "getFlexibleDatesContentState$annotations", "(Landroid/os/Bundle;)V", "flexibleDatesContentState", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dp2.d */
/* loaded from: classes2.dex */
public final class C22885d implements InterfaceC81233k<C22884c, Bundle> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final DateSelectorInternalData data;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final DateSelectorFeatures features;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 coroutineScope;

    public C22885d(@NotNull DateSelectorInternalData data, @NotNull DateSelectorFeatures features, @NotNull InterfaceC74590v tracking, @NotNull InterfaceC84103o0 coroutineScope) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(features, "features");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.data = data;
        this.features = features;
        this.tracking = tracking;
        this.coroutineScope = coroutineScope;
    }

    /* renamed from: a */
    public final FlexibleDatesContentState m67044a(Bundle bundle) {
        FlexibleDatesContentState flexibleDatesContentState = (FlexibleDatesContentState) bundle.getParcelable("FLEXIBLE_DATES_CONTENT");
        return flexibleDatesContentState == null ? new FlexibleDatesContentState(null, null, null, null, null, false, 63, null) : flexibleDatesContentState;
    }

    @Override // p723x0.InterfaceC81233k
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C22884c restore(@NotNull Bundle value) {
        Intrinsics.checkNotNullParameter(value, "value");
        C22884c c22884c = new C22884c(this.data, this.features, this.tracking, null, this.coroutineScope, null, 40, null);
        c22884c.m67043z(new DateSelectorVMSavableState(m67044a(value), value.getInt("SELECTED_CALENDAR_FLEX_DATE_INDEX"), value.getInt("SELECTED_TAB_INDEX"), value.getBoolean("SHOW_LEGAL_TEXT_POPOVER"), value.getBoolean("SHOW_LEGAL_TEXT_BOTTOM_SHEET")));
        return c22884c;
    }

    @Override // p723x0.InterfaceC81233k
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Bundle save(@NotNull InterfaceC81235m interfaceC81235m, @NotNull C22884c value) {
        Intrinsics.checkNotNullParameter(interfaceC81235m, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        DateSelectorVMSavableState dateSelectorVMSavableStateM67031n = value.m67031n();
        return C33545c.m99648b(TuplesKt.m122991a("FLEXIBLE_DATES_CONTENT", dateSelectorVMSavableStateM67031n.getFlexibleDatesContentState()), TuplesKt.m122991a("SELECTED_TAB_INDEX", Integer.valueOf(dateSelectorVMSavableStateM67031n.getSelectedTabIndex())), TuplesKt.m122991a("SHOW_LEGAL_TEXT_POPOVER", Boolean.valueOf(dateSelectorVMSavableStateM67031n.getShowLegalTextPopover())), TuplesKt.m122991a("SHOW_LEGAL_TEXT_BOTTOM_SHEET", Boolean.valueOf(dateSelectorVMSavableStateM67031n.getShowLegalTextBottomSheet())), TuplesKt.m122991a("SELECTED_CALENDAR_FLEX_DATE_INDEX", Integer.valueOf(dateSelectorVMSavableStateM67031n.getSelectedCalendarFlexDateIndex())));
    }
}
