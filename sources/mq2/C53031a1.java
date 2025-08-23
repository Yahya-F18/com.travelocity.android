package mq2;

import androidx.compose.runtime.InterfaceC3048a;
import ap2.C5046a;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.RegionNames;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import j10.EGDSDateRangePickerFragment;
import j10.EGDSOpenDatePickerActionFragment;
import kotlin.AbstractC27767l2;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TypeaheadData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lq2.EnumC45072e;
import lq2.InterfaceC45079l;
import lq2.PackagesSearchFormUIState;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.IdentityInput;
import md0.ak2;
import md0.zl2;
import n10.EgdsSearchFormLocationField;
import n10.OpenTypeaheadActionFragment;
import n10.TypeaheadInfoFragment;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesSearchFormTypeahead.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aQ\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a1\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a;\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\n2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0001¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Llq2/n;", "state", "Llq2/e;", "locationType", "Lmd0/ak2;", "packageType", "Lkotlin/Function1;", "Llq2/l;", "", "action", "", "useSearchLocationBFF", "Lmd0/zl2;", "pageLocation", "d", "(Llq2/n;Llq2/e;Lmd0/ak2;Lkotlin/jvm/functions/Function1;ZLmd0/zl2;Landroidx/compose/runtime/a;II)V", "Lmd0/u40;", "contextInput", "Lfp2/m2;", "h", "(Lmd0/u40;Llq2/n;Llq2/e;Lmd0/ak2;)Lfp2/m2;", "Lfp2/l2;", "typeaheadAction", "isSmallScreen", "i", "(Lfp2/l2;Llq2/e;ZLkotlin/jvm/functions/Function1;)V", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mq2.a1 */
/* loaded from: classes2.dex */
public final class C53031a1 {

    /* compiled from: PackagesSearchFormTypeahead.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mq2.a1$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f212708a;

        static {
            int[] iArr = new int[EnumC45072e.values().length];
            try {
                iArr[EnumC45072e.f181036d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC45072e.f181037e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f212708a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f1  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m166562d(@org.jetbrains.annotations.NotNull final lq2.PackagesSearchFormUIState r19, @org.jetbrains.annotations.NotNull final lq2.EnumC45072e r20, final md0.ak2 r21, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super lq2.InterfaceC45079l, kotlin.Unit> r22, boolean r23, md0.zl2 r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 508
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: mq2.C53031a1.m166562d(lq2.n, lq2.e, md0.ak2, kotlin.jvm.functions.Function1, boolean, md0.zl2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m166563e(EnumC45072e enumC45072e, boolean z14, Function1 function1, AbstractC27767l2 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m166567i(it, enumC45072e, z14, function1);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m166564f(EnumC45072e enumC45072e, boolean z14, Function1 function1, AbstractC27767l2 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m166567i(it, enumC45072e, z14, function1);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m166565g(PackagesSearchFormUIState packagesSearchFormUIState, EnumC45072e enumC45072e, ak2 ak2Var, Function1 function1, boolean z14, zl2 zl2Var, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m166562d(packagesSearchFormUIState, enumC45072e, ak2Var, function1, z14, zl2Var, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final TypeaheadData m166566h(ContextInput contextInput, PackagesSearchFormUIState packagesSearchFormUIState, EnumC45072e enumC45072e, ak2 ak2Var) {
        EgdsSearchFormLocationField origin;
        SuggestionV4 originSuggestion;
        String dateFormat;
        RegionNames regionNames;
        EgdsSearchFormLocationField.Action action;
        OpenTypeaheadActionFragment openTypeaheadActionFragment;
        OpenTypeaheadActionFragment.Info info;
        AbstractC46506w0<String> abstractC46506w0M148364c;
        EGDSDateRangePickerFragment eGDSDateRangePickerFragment;
        int[] iArr = a.f212708a;
        int i14 = iArr[enumC45072e.ordinal()];
        if (i14 == 1) {
            origin = packagesSearchFormUIState.getLocation().getOrigin();
        } else {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            origin = packagesSearchFormUIState.getLocation().getDestination();
        }
        EgdsSearchFormLocationField egdsSearchFormLocationField = origin;
        int i15 = iArr[enumC45072e.ordinal()];
        if (i15 == 1) {
            originSuggestion = packagesSearchFormUIState.getLocation().getOriginSuggestion();
        } else {
            if (i15 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            originSuggestion = packagesSearchFormUIState.getLocation().getDestinationSuggestion();
        }
        IdentityInput identityInputM146515a = contextInput.m158964h().m146515a();
        EGDSOpenDatePickerActionFragment.DatePicker datePickerM23857a = C5046a.m23857a(packagesSearchFormUIState.getDatePicker().getDatePickerField());
        if (datePickerM23857a == null || (eGDSDateRangePickerFragment = datePickerM23857a.getEGDSDateRangePickerFragment()) == null || (dateFormat = eGDSDateRangePickerFragment.getDateFormat()) == null) {
            dateFormat = "EEE MMM d";
        }
        String str = dateFormat;
        String primaryDisplayName = null;
        String strM146515a = (identityInputM146515a == null || (abstractC46506w0M148364c = identityInputM146515a.m148364c()) == null) ? null : abstractC46506w0M148364c.m146515a();
        String str2 = strM146515a == null ? "" : strM146515a;
        String duaid = identityInputM146515a != null ? identityInputM146515a.getDuaid() : null;
        String str3 = duaid == null ? "" : duaid;
        int siteId = contextInput.getSiteId();
        String locale = contextInput.getLocale();
        String label = egdsSearchFormLocationField != null ? egdsSearchFormLocationField.getLabel() : null;
        String str4 = label == null ? "" : label;
        TypeaheadInfoFragment typeaheadInfoFragment = (egdsSearchFormLocationField == null || (action = egdsSearchFormLocationField.getAction()) == null || (openTypeaheadActionFragment = action.getOpenTypeaheadActionFragment()) == null || (info = openTypeaheadActionFragment.getInfo()) == null) ? null : info.getTypeaheadInfoFragment();
        if (originSuggestion != null && (regionNames = originSuggestion.getRegionNames()) != null) {
            primaryDisplayName = regionNames.getPrimaryDisplayName();
        }
        return new TypeaheadData(str2, str3, siteId, locale, str4, primaryDisplayName == null ? "" : primaryDisplayName, null, null, null, typeaheadInfoFragment, packagesSearchFormUIState.getLocation().getSearchLocation(), egdsSearchFormLocationField, false, null, false, false, null, null, null, null, false, false, str, null, null, false, false, false, false, ak2Var, 532672960, null);
    }

    /* renamed from: i */
    public static final void m166567i(@NotNull AbstractC27767l2 typeaheadAction, @NotNull EnumC45072e locationType, boolean z14, @NotNull Function1<? super InterfaceC45079l, Unit> action) {
        Object mVar;
        Intrinsics.checkNotNullParameter(typeaheadAction, "typeaheadAction");
        Intrinsics.checkNotNullParameter(locationType, "locationType");
        Intrinsics.checkNotNullParameter(action, "action");
        if (typeaheadAction instanceof AbstractC27767l2.a) {
            SuggestionV4 selectedSuggestions = ((AbstractC27767l2.a) typeaheadAction).getSelectedSuggestions();
            int i14 = a.f212708a[locationType.ordinal()];
            if (i14 == 1) {
                mVar = new InterfaceC45079l.m(selectedSuggestions, z14);
            } else {
                if (i14 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                mVar = new InterfaceC45079l.h(selectedSuggestions, z14);
            }
        } else {
            int i15 = a.f212708a[locationType.ordinal()];
            if (i15 == 1) {
                mVar = InterfaceC45079l.o.f181092a;
            } else {
                if (i15 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                mVar = InterfaceC45079l.j.f181085a;
            }
        }
        action.invoke(mVar);
    }
}
