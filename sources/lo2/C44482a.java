package lo2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j10.EgdsSearchFormDatePickerField;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l10.EGDSErrorSummaryFragment;
import mo2.ActivityErrorMessageData;
import mo2.ActivitySearchFormUIState;
import mo2.ActivityValidationData;
import mo2.DateSelectorState;
import mo2.EnumC52669b;
import mo2.LocationState;
import n10.EgdsSearchFormLocationField;
import org.jetbrains.annotations.NotNull;
import s00.ActivitySearchFormFragment;
import yp2.C85872a;

/* compiled from: ActivitySearchFormMapper.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Llo2/a;", "", "<init>", "()V", "Ls00/a;", "formFragment", "Lmo2/n;", "d", "(Ls00/a;)Lmo2/n;", "Lmo2/m;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ls00/a;)Lmo2/m;", "Lmo2/h;", "state", "Lmo2/l;", "e", "(Lmo2/h;)Lmo2/l;", "Lmo2/b;", "error", "Lmo2/a;", "b", "(Lmo2/b;Lmo2/h;)Lmo2/a;", "Ll10/j;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ls00/a;)Ll10/j;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lo2.a */
/* loaded from: classes2.dex */
public final class C44482a {
    @NotNull
    /* renamed from: a */
    public final DateSelectorState m139979a(@NotNull ActivitySearchFormFragment formFragment) {
        EgdsSearchFormDatePickerField egdsSearchFormDatePickerField;
        Intrinsics.checkNotNullParameter(formFragment, "formFragment");
        Iterator<T> it = formFragment.m209879a().iterator();
        while (true) {
            if (!it.hasNext()) {
                egdsSearchFormDatePickerField = null;
                break;
            }
            egdsSearchFormDatePickerField = ((ActivitySearchFormFragment.Element) it.next()).getEgdsSearchFormDatePickerField();
            if (egdsSearchFormDatePickerField != null) {
                break;
            }
        }
        return new DateSelectorState(egdsSearchFormDatePickerField, false, null, 6, null);
    }

    @NotNull
    /* renamed from: b */
    public final ActivityErrorMessageData m139980b(EnumC52669b error, @NotNull ActivitySearchFormUIState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return new ActivityErrorMessageData(state.getLocation().getLocationField(), state.getDateSelector().getDatePickerField(), error);
    }

    /* renamed from: c */
    public final EGDSErrorSummaryFragment m139981c(@NotNull ActivitySearchFormFragment formFragment) {
        Intrinsics.checkNotNullParameter(formFragment, "formFragment");
        ActivitySearchFormFragment.ErrorSummary errorSummary = formFragment.getErrorSummary();
        if (errorSummary != null) {
            return errorSummary.getEGDSErrorSummaryFragment();
        }
        return null;
    }

    @NotNull
    /* renamed from: d */
    public final LocationState m139982d(@NotNull ActivitySearchFormFragment formFragment) {
        EgdsSearchFormLocationField egdsSearchFormLocationField;
        Intrinsics.checkNotNullParameter(formFragment, "formFragment");
        Iterator<T> it = formFragment.m209879a().iterator();
        while (true) {
            if (!it.hasNext()) {
                egdsSearchFormLocationField = null;
                break;
            }
            egdsSearchFormLocationField = ((ActivitySearchFormFragment.Element) it.next()).getEgdsSearchFormLocationField();
            if (egdsSearchFormLocationField != null) {
                break;
            }
        }
        EgdsSearchFormLocationField egdsSearchFormLocationField2 = egdsSearchFormLocationField;
        return new LocationState(egdsSearchFormLocationField2, false, null, C85872a.m269601i(egdsSearchFormLocationField2), null, null, 54, null);
    }

    @NotNull
    /* renamed from: e */
    public final ActivityValidationData m139983e(@NotNull ActivitySearchFormUIState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return new ActivityValidationData(state.getLocation().getLocationField(), state.getDateSelector().getDatePickerField());
    }
}
