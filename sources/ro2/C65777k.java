package ro2;

import c10.FlightSearchFormFragment;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.Airport;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.HierarchyInfo;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.RegionNames;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import io.ably.lib.transport.Defaults;
import j10.EGDSDateRangePickerFragment;
import j10.EGDSOpenDatePickerActionFragment;
import j10.EGDSSingleDatePickerFragment;
import j10.EgdsSearchFormDatePickerField;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ke.Date;
import kotlin.C53493s2;
import kotlin.C73823s;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l10.EGDSSearchFormLocationsFieldFragment;
import l10.EGDSSecondaryButtonSwapperFragment;
import ma.InterfaceC46486m0;
import md0.ud1;
import n10.EgdsSearchFormLocationField;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p760y0.SnapshotStateList;
import yp2.C85872a;

/* compiled from: LegsManager.kt */
@Metadata(m122959d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J%\u0010\u001c\u001a\u0004\u0018\u00010\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u00020\u00042\b\b\u0002\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b$\u0010%J#\u0010)\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u0004¢\u0006\u0004\b+\u0010\u0003J\u0013\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00150&¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b0\u0010/J\u0015\u00102\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u000101¢\u0006\u0004\b2\u00103J\u000f\u00105\u001a\u0004\u0018\u000104¢\u0006\u0004\b5\u00106J%\u0010<\u001a\n\u0012\u0004\u0012\u00020;\u0018\u00010:2\u0006\u00107\u001a\u00020\u000f2\u0006\u00109\u001a\u000208¢\u0006\u0004\b<\u0010=J\u001f\u0010?\u001a\u0004\u0018\u00010>2\u0006\u00107\u001a\u00020\u000f2\u0006\u00109\u001a\u000208¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u0004\u0018\u00010A2\u0006\u00109\u001a\u000208¢\u0006\u0004\bB\u0010CJ\u001f\u0010E\u001a\u00020\u00042\b\u0010D\u001a\u0004\u0018\u00010A2\u0006\u00109\u001a\u000208¢\u0006\u0004\bE\u0010FJ\u001f\u0010G\u001a\u0004\u0018\u00010\u00132\u0006\u00107\u001a\u00020\u000f2\u0006\u00109\u001a\u000208¢\u0006\u0004\bG\u0010HJ%\u0010K\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u00109\u001a\u0002082\u0006\u0010J\u001a\u00020I¢\u0006\u0004\bK\u0010LJ\u0015\u0010M\u001a\u00020\u00042\u0006\u00109\u001a\u000208¢\u0006\u0004\bM\u0010NJ\u0015\u0010O\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\bO\u0010#J\r\u0010P\u001a\u00020\u0004¢\u0006\u0004\bP\u0010\u0003J\u0015\u0010R\u001a\u00020Q2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\bR\u0010SJ%\u0010V\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020 2\u0006\u0010U\u001a\u00020T¢\u0006\u0004\bV\u0010WJ\u0015\u0010Y\u001a\u00020Q2\u0006\u0010X\u001a\u00020\u000f¢\u0006\u0004\bY\u0010ZR\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00150[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\\R&\u0010a\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u0013010^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010c\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010b¨\u0006d"}, m122960d2 = {"Lro2/k;", "", "<init>", "()V", "", "d", "Lke/z;", "u", "(Lke/z;)Lke/z;", "Lma/m0;", "datePicker", "", PhoneLaunchActivity.TAG, "(Lma/m0;)Ljava/lang/String;", "B", "Lmd0/ud1;", "flightsTripType", "D", "(Lmd0/ud1;)V", "Lro2/j;", "legState", "Lro2/h;", "legData", "A", "(Lro2/j;Lro2/h;)V", "C", "originalEndDate", "selectedStartDate", "p", "(Lke/z;Lke/z;)Lke/z;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lro2/j;Lmd0/ud1;)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "g", "(I)V", "e", "(Lro2/j;)Lro2/j;", "", "Lc10/a$g;", "legs", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lmd0/ud1;Ljava/util/List;)V", "w", "j", "()Ljava/util/List;", "o", "()Lro2/j;", "m", "Ly0/v;", "l", "()Ly0/v;", "Lj10/f0;", "n", "()Lj10/f0;", "type", "Lro2/g;", "config", "Ln0/i1;", "Ln10/a;", "y", "(Lmd0/ud1;Lro2/g;)Ln0/i1;", "Ll10/g1;", "i", "(Lmd0/ud1;Lro2/g;)Ll10/g1;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "q", "(Lro2/g;)Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "newSuggestion", "E", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Lro2/g;)V", "x", "(Lmd0/ud1;Lro2/g;)Lro2/j;", "Lj10/q$b;", "dateSelector", "z", "(Lmd0/ud1;Lro2/g;Lj10/q$b;)V", Defaults.ABLY_VERSION_PARAM, "(Lro2/g;)V", "t", "s", "", "F", "(I)Z", "Lro2/l;", "locationType", "k", "(Lmd0/ud1;ILro2/l;)Ljava/lang/String;", "flightType", "r", "(Lmd0/ud1;)Z", "", "Ljava/util/List;", "legsDataList", "", "b", "Ljava/util/Map;", "legsStateMap", "Lro2/j;", "multiCityLegTemplate", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ro2.k */
/* loaded from: classes2.dex */
public final class C65777k {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<LegData> legsDataList = new ArrayList();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Map<ud1, SnapshotStateList<LegState>> legsStateMap = new LinkedHashMap();

    /* renamed from: c, reason: from kotlin metadata */
    public LegState multiCityLegTemplate;

    /* compiled from: LegsManager.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ro2.k$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f264224a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f264225b;

        static {
            int[] iArr = new int[EnumC65778l.values().length];
            try {
                iArr[EnumC65778l.f264226d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC65778l.f264227e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f264224a = iArr;
            int[] iArr2 = new int[ud1.values().length];
            try {
                iArr2[ud1.f202149g.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ud1.f202150h.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ud1.f202151i.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ud1.f202152j.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            f264225b = iArr2;
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m206409b(C65777k c65777k, LegState legState, ud1 ud1Var, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            ud1Var = ud1.f202149g;
        }
        c65777k.m206417a(legState, ud1Var);
    }

    /* renamed from: h */
    public static /* synthetic */ void m206410h(C65777k c65777k, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = 0;
        }
        c65777k.m206422g(i14);
    }

    /* renamed from: A */
    public final void m206411A(LegState legState, LegData legData) {
        EGDSOpenDatePickerActionFragment eGDSOpenDatePickerActionFragment;
        EGDSDateRangePickerFragment.SelectedEndDate selectedEndDate;
        EGDSDateRangePickerFragment.SelectedStartDate selectedStartDate;
        InterfaceC53449i1<EgdsSearchFormDatePickerField> interfaceC53449i1M206404c = legState.m206404c();
        EgdsSearchFormDatePickerField.Action action = interfaceC53449i1M206404c.getValue().getAction();
        if (action == null || (eGDSOpenDatePickerActionFragment = action.getEGDSOpenDatePickerActionFragment()) == null) {
            return;
        }
        Date startDate = legData.getStartDate();
        Date endDate = legData.getEndDate();
        if (startDate == null || endDate == null) {
            return;
        }
        EGDSDateRangePickerFragment eGDSDateRangePickerFragment = eGDSOpenDatePickerActionFragment.getDatePicker().getEGDSDateRangePickerFragment();
        EGDSDateRangePickerFragment eGDSDateRangePickerFragmentM107403b = null;
        selectedEndDateM107445b = null;
        EGDSDateRangePickerFragment.SelectedEndDate selectedEndDateM107445b = null;
        if (eGDSDateRangePickerFragment != null) {
            EGDSDateRangePickerFragment eGDSDateRangePickerFragment2 = eGDSOpenDatePickerActionFragment.getDatePicker().getEGDSDateRangePickerFragment();
            EGDSDateRangePickerFragment.SelectedStartDate selectedStartDateM107449b = (eGDSDateRangePickerFragment2 == null || (selectedStartDate = eGDSDateRangePickerFragment2.getSelectedStartDate()) == null) ? null : EGDSDateRangePickerFragment.SelectedStartDate.m107449b(selectedStartDate, null, startDate, 1, null);
            EGDSDateRangePickerFragment eGDSDateRangePickerFragment3 = eGDSOpenDatePickerActionFragment.getDatePicker().getEGDSDateRangePickerFragment();
            if (eGDSDateRangePickerFragment3 != null && (selectedEndDate = eGDSDateRangePickerFragment3.getSelectedEndDate()) != null) {
                selectedEndDateM107445b = EGDSDateRangePickerFragment.SelectedEndDate.m107445b(selectedEndDate, null, endDate, 1, null);
            }
            eGDSDateRangePickerFragmentM107403b = EGDSDateRangePickerFragment.m107403b(eGDSDateRangePickerFragment, null, null, null, null, null, null, null, null, null, false, selectedEndDateM107445b, selectedStartDateM107449b, null, null, null, null, null, null, null, null, null, null, null, 8385535, null);
        }
        interfaceC53449i1M206404c.setValue(EgdsSearchFormDatePickerField.m107483b(interfaceC53449i1M206404c.getValue(), new EgdsSearchFormDatePickerField.Action(action.get__typename(), new EGDSOpenDatePickerActionFragment(eGDSOpenDatePickerActionFragment.getAccessibility(), eGDSOpenDatePickerActionFragment.getAnalytics(), new EGDSOpenDatePickerActionFragment.DatePicker(eGDSOpenDatePickerActionFragment.getDatePicker().get__typename(), eGDSDateRangePickerFragmentM107403b, eGDSOpenDatePickerActionFragment.getDatePicker().getEGDSSingleDatePickerFragment()))), null, null, null, null, null, null, null, null, null, null, m206421f(eGDSDateRangePickerFragmentM107403b), 2046, null));
    }

    /* renamed from: B */
    public final void m206412B() {
        LegState legState;
        InterfaceC53449i1<EgdsSearchFormLocationField> interfaceC53449i1M206405d;
        RegionNames regionNames;
        String primaryDisplayName;
        HierarchyInfo hierarchyInfo;
        Airport airport;
        LegState legState2;
        InterfaceC53449i1<EgdsSearchFormLocationField> interfaceC53449i1M206408g;
        RegionNames regionNames2;
        String primaryDisplayName2;
        HierarchyInfo hierarchyInfo2;
        Airport airport2;
        int i14 = 0;
        for (Object obj : this.legsDataList) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            LegData legData = (LegData) obj;
            for (ud1 ud1Var : ud1.INSTANCE.m159104a()) {
                SnapshotStateList<LegState> snapshotStateList = this.legsStateMap.get(ud1Var);
                if (snapshotStateList != null && (legState2 = (LegState) CollectionsKt.m123365x0(snapshotStateList, i14)) != null && (interfaceC53449i1M206408g = legState2.m206408g()) != null) {
                    EgdsSearchFormLocationField value = interfaceC53449i1M206408g.getValue();
                    SuggestionV4 origin = legData.getOrigin();
                    String airportCode = (origin == null || (hierarchyInfo2 = origin.getHierarchyInfo()) == null || (airport2 = hierarchyInfo2.getAirport()) == null) ? null : airport2.getAirportCode();
                    SuggestionV4 origin2 = legData.getOrigin();
                    String gaiaId = origin2 != null ? origin2.getGaiaId() : null;
                    SuggestionV4 origin3 = legData.getOrigin();
                    interfaceC53449i1M206408g.setValue(EgdsSearchFormLocationField.m167774b(value, null, null, null, null, null, null, null, null, null, null, null, null, null, gaiaId, (origin3 == null || (regionNames2 = origin3.getRegionNames()) == null || (primaryDisplayName2 = regionNames2.getPrimaryDisplayName()) == null) ? "" : primaryDisplayName2, null, null, airportCode, null, null, 892927, null));
                }
                SnapshotStateList<LegState> snapshotStateList2 = this.legsStateMap.get(ud1Var);
                if (snapshotStateList2 != null && (legState = (LegState) CollectionsKt.m123365x0(snapshotStateList2, i14)) != null && (interfaceC53449i1M206405d = legState.m206405d()) != null) {
                    EgdsSearchFormLocationField value2 = interfaceC53449i1M206405d.getValue();
                    SuggestionV4 destination = legData.getDestination();
                    String airportCode2 = (destination == null || (hierarchyInfo = destination.getHierarchyInfo()) == null || (airport = hierarchyInfo.getAirport()) == null) ? null : airport.getAirportCode();
                    SuggestionV4 destination2 = legData.getDestination();
                    String gaiaId2 = destination2 != null ? destination2.getGaiaId() : null;
                    SuggestionV4 destination3 = legData.getDestination();
                    interfaceC53449i1M206405d.setValue(EgdsSearchFormLocationField.m167774b(value2, null, null, null, null, null, null, null, null, null, null, null, null, null, gaiaId2, (destination3 == null || (regionNames = destination3.getRegionNames()) == null || (primaryDisplayName = regionNames.getPrimaryDisplayName()) == null) ? "" : primaryDisplayName, null, null, airportCode2, null, null, 892927, null));
                }
            }
            i14 = i15;
        }
    }

    /* renamed from: C */
    public final void m206413C(LegState legState, LegData legData) {
        EGDSOpenDatePickerActionFragment eGDSOpenDatePickerActionFragment;
        Date startDate;
        EGDSSingleDatePickerFragment.SelectedStartDate selectedStartDate;
        InterfaceC53449i1<EgdsSearchFormDatePickerField> interfaceC53449i1M206404c = legState.m206404c();
        EgdsSearchFormDatePickerField.Action action = interfaceC53449i1M206404c.getValue().getAction();
        if (action == null || (eGDSOpenDatePickerActionFragment = action.getEGDSOpenDatePickerActionFragment()) == null || (startDate = legData.getStartDate()) == null) {
            return;
        }
        EGDSSingleDatePickerFragment eGDSSingleDatePickerFragment = eGDSOpenDatePickerActionFragment.getDatePicker().getEGDSSingleDatePickerFragment();
        EGDSSingleDatePickerFragment eGDSSingleDatePickerFragmentM107560a = null;
        selectedStartDateM107580b = null;
        EGDSSingleDatePickerFragment.SelectedStartDate selectedStartDateM107580b = null;
        if (eGDSSingleDatePickerFragment != null) {
            EGDSSingleDatePickerFragment eGDSSingleDatePickerFragment2 = eGDSOpenDatePickerActionFragment.getDatePicker().getEGDSSingleDatePickerFragment();
            if (eGDSSingleDatePickerFragment2 != null && (selectedStartDate = eGDSSingleDatePickerFragment2.getSelectedStartDate()) != null) {
                selectedStartDateM107580b = EGDSSingleDatePickerFragment.SelectedStartDate.m107580b(selectedStartDate, null, startDate, 1, null);
            }
            eGDSSingleDatePickerFragmentM107560a = eGDSSingleDatePickerFragment.m107560a((32639 & 1) != 0 ? eGDSSingleDatePickerFragment.buttonText : null, (32639 & 2) != 0 ? eGDSSingleDatePickerFragment.clearButtonText : null, (32639 & 4) != 0 ? eGDSSingleDatePickerFragment.clearDatesButtonAnalytics : null, (32639 & 8) != 0 ? eGDSSingleDatePickerFragment.dateFormat : null, (32639 & 16) != 0 ? eGDSSingleDatePickerFragment.datePickerContent : null, (32639 & 32) != 0 ? eGDSSingleDatePickerFragment.firstDayOfWeek : null, (32639 & 64) != 0 ? eGDSSingleDatePickerFragment.footerText : null, (32639 & 128) != 0 ? eGDSSingleDatePickerFragment.selectedStartDate : selectedStartDateM107580b, (32639 & 256) != 0 ? eGDSSingleDatePickerFragment.showClearDatesButton : null, (32639 & 512) != 0 ? eGDSSingleDatePickerFragment.startDateButtonAnalytics : null, (32639 & 1024) != 0 ? eGDSSingleDatePickerFragment.startDatePlaceholderText : null, (32639 & 2048) != 0 ? eGDSSingleDatePickerFragment.submitButtonAnalytics : null, (32639 & 4096) != 0 ? eGDSSingleDatePickerFragment.validDaysLowerBoundInclusive : null, (32639 & Segment.SIZE) != 0 ? eGDSSingleDatePickerFragment.validDaysUpperBoundInclusive : null, (32639 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? eGDSSingleDatePickerFragment.__typename : null);
        }
        interfaceC53449i1M206404c.setValue(EgdsSearchFormDatePickerField.m107483b(interfaceC53449i1M206404c.getValue(), new EgdsSearchFormDatePickerField.Action(action.get__typename(), new EGDSOpenDatePickerActionFragment(eGDSOpenDatePickerActionFragment.getAccessibility(), eGDSOpenDatePickerActionFragment.getAnalytics(), new EGDSOpenDatePickerActionFragment.DatePicker(eGDSOpenDatePickerActionFragment.getDatePicker().get__typename(), eGDSOpenDatePickerActionFragment.getDatePicker().getEGDSDateRangePickerFragment(), eGDSSingleDatePickerFragmentM107560a))), null, null, null, null, null, null, null, null, null, null, m206421f(eGDSSingleDatePickerFragmentM107560a), 2046, null));
    }

    /* renamed from: D */
    public final void m206414D(ud1 flightsTripType) {
        LegState legState;
        EGDSOpenDatePickerActionFragment eGDSOpenDatePickerActionFragment;
        EGDSOpenDatePickerActionFragment.DatePicker datePicker;
        LegState legState2;
        LegState legState3;
        SnapshotStateList<LegState> snapshotStateList = this.legsStateMap.get(flightsTripType);
        int i14 = a.f264225b[flightsTripType.ordinal()];
        if (i14 != 1) {
            if (i14 == 2) {
                LegData legData = (LegData) CollectionsKt.firstOrNull(this.legsDataList);
                legState3 = snapshotStateList != null ? (LegState) CollectionsKt.firstOrNull(snapshotStateList) : null;
                if (legData == null || legState3 == null) {
                    return;
                }
                m206413C(legState3, legData);
                return;
            }
            if (i14 != 3) {
                if (i14 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                return;
            }
            LegData legData2 = (LegData) CollectionsKt.firstOrNull(this.legsDataList);
            legState3 = snapshotStateList != null ? (LegState) CollectionsKt.firstOrNull(snapshotStateList) : null;
            if (legData2 == null || legState3 == null) {
                return;
            }
            m206411A(legState3, legData2);
            return;
        }
        int i15 = 0;
        for (Object obj : this.legsDataList) {
            int i16 = i15 + 1;
            if (i15 < 0) {
                C41063f.m123537x();
            }
            LegData legData3 = (LegData) obj;
            if (snapshotStateList != null && (legState2 = (LegState) CollectionsKt.m123365x0(snapshotStateList, i15)) != null) {
                m206413C(legState2, legData3);
            }
            i15 = i16;
        }
        int size = snapshotStateList != null ? snapshotStateList.size() : 0;
        for (int size2 = this.legsDataList.size(); size2 < size; size2++) {
            if (snapshotStateList != null && (legState = (LegState) CollectionsKt.m123365x0(snapshotStateList, size2)) != null) {
                InterfaceC53449i1<EgdsSearchFormDatePickerField> interfaceC53449i1M206404c = legState.m206404c();
                EgdsSearchFormDatePickerField value = legState.m206404c().getValue();
                EgdsSearchFormDatePickerField.Action action = legState.m206404c().getValue().getAction();
                interfaceC53449i1M206404c.setValue(EgdsSearchFormDatePickerField.m107483b(value, null, null, null, null, null, null, null, null, null, null, null, m206421f((action == null || (eGDSOpenDatePickerActionFragment = action.getEGDSOpenDatePickerActionFragment()) == null || (datePicker = eGDSOpenDatePickerActionFragment.getDatePicker()) == null) ? null : datePicker.getEGDSSingleDatePickerFragment()), 2047, null));
                m206409b(this, legState, null, 2, null);
            }
        }
    }

    /* renamed from: E */
    public final void m206415E(SuggestionV4 newSuggestion, @NotNull FullScreenComponentConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        LegData legData = this.legsDataList.get(config.getIndex());
        int i14 = a.f264224a[config.getLocationDirection().ordinal()];
        if (i14 == 1) {
            legData.m206399i(newSuggestion);
        } else if (i14 == 2) {
            legData.m206397g(newSuggestion);
            m206422g(config.getIndex());
        }
        m206412B();
    }

    /* renamed from: F */
    public final boolean m206416F(int index) {
        Date startDate;
        LegData legData = (LegData) CollectionsKt.m123365x0(this.legsDataList, index);
        if (legData == null || (startDate = legData.getStartDate()) == null) {
            return true;
        }
        LegData legData2 = (LegData) CollectionsKt.m123365x0(this.legsDataList, index - 1);
        Date startDate2 = legData2 != null ? legData2.getStartDate() : null;
        LegData legData3 = (LegData) CollectionsKt.m123365x0(this.legsDataList, index + 1);
        Date startDate3 = legData3 != null ? legData3.getStartDate() : null;
        if (!(startDate2 != null ? C73823s.f298277a.m232866f(startDate, startDate2) : false)) {
            if (!(startDate3 != null ? C73823s.f298277a.m232866f(startDate3, startDate) : false)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public final void m206417a(LegState legState, ud1 flightsTripType) {
        Date dateM206430p;
        EGDSOpenDatePickerActionFragment eGDSOpenDatePickerActionFragment;
        EGDSOpenDatePickerActionFragment.DatePicker datePicker;
        EGDSOpenDatePickerActionFragment eGDSOpenDatePickerActionFragment2;
        EGDSOpenDatePickerActionFragment.DatePicker datePicker2;
        EgdsSearchFormDatePickerField.Action action = legState.m206404c().getValue().getAction();
        EGDSDateRangePickerFragment eGDSDateRangePickerFragment = (action == null || (eGDSOpenDatePickerActionFragment2 = action.getEGDSOpenDatePickerActionFragment()) == null || (datePicker2 = eGDSOpenDatePickerActionFragment2.getDatePicker()) == null) ? null : datePicker2.getEGDSDateRangePickerFragment();
        EgdsSearchFormDatePickerField.Action action2 = legState.m206404c().getValue().getAction();
        EGDSSingleDatePickerFragment eGDSSingleDatePickerFragment = (action2 == null || (eGDSOpenDatePickerActionFragment = action2.getEGDSOpenDatePickerActionFragment()) == null || (datePicker = eGDSOpenDatePickerActionFragment.getDatePicker()) == null) ? null : datePicker.getEGDSSingleDatePickerFragment();
        if (eGDSDateRangePickerFragment != null && flightsTripType == ud1.f202151i) {
            List<LegData> list = this.legsDataList;
            EGDSDateRangePickerFragment.SelectedStartDate selectedStartDate = eGDSDateRangePickerFragment.getSelectedStartDate();
            Date date = selectedStartDate != null ? selectedStartDate.getDate() : null;
            EGDSDateRangePickerFragment.SelectedEndDate selectedEndDate = eGDSDateRangePickerFragment.getSelectedEndDate();
            list.add(new LegData(legState.m206408g().getValue().getValue() != null ? C85872a.m269601i(legState.m206408g().getValue()) : null, legState.m206405d().getValue().getValue() != null ? C85872a.m269601i(legState.m206405d().getValue()) : null, date, selectedEndDate != null ? selectedEndDate.getDate() : null));
            return;
        }
        if (eGDSSingleDatePickerFragment == null || flightsTripType == ud1.f202151i) {
            return;
        }
        List<LegData> list2 = this.legsDataList;
        EGDSSingleDatePickerFragment.SelectedStartDate selectedStartDate2 = eGDSSingleDatePickerFragment.getSelectedStartDate();
        Date date2 = selectedStartDate2 != null ? selectedStartDate2.getDate() : null;
        if (flightsTripType == ud1.f202150h) {
            dateM206430p = null;
        } else {
            EGDSSingleDatePickerFragment.SelectedStartDate selectedStartDate3 = eGDSSingleDatePickerFragment.getSelectedStartDate();
            dateM206430p = m206430p(null, selectedStartDate3 != null ? selectedStartDate3.getDate() : null);
        }
        list2.add(new LegData(legState.m206408g().getValue().getValue() != null ? C85872a.m269601i(legState.m206408g().getValue()) : null, legState.m206405d().getValue().getValue() != null ? C85872a.m269601i(legState.m206405d().getValue()) : null, date2, dateM206430p));
    }

    /* renamed from: c */
    public final void m206418c(@NotNull ud1 flightsTripType, @NotNull List<FlightSearchFormFragment.Leg> legs) {
        Intrinsics.checkNotNullParameter(flightsTripType, "flightsTripType");
        Intrinsics.checkNotNullParameter(legs, "legs");
        List<FlightSearchFormFragment.Leg> list = legs;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new LegState((FlightSearchFormFragment.Leg) it.next()));
        }
        SnapshotStateList<LegState> snapshotStateListM167634u = C53493s2.m167634u(arrayList);
        this.legsStateMap.putIfAbsent(flightsTripType, snapshotStateListM167634u);
        if (this.legsDataList.isEmpty()) {
            Iterator<LegState> it4 = snapshotStateListM167634u.iterator();
            while (it4.hasNext()) {
                m206417a(it4.next(), flightsTripType);
            }
        } else if (flightsTripType == ud1.f202151i) {
            m206419d();
        }
        m206414D(flightsTripType);
        if (flightsTripType == ud1.f202149g) {
            this.multiCityLegTemplate = m206420e((LegState) CollectionsKt.m123304G0(snapshotStateListM167634u));
            SnapshotStateList<LegState> snapshotStateListM206426l = m206426l();
            int size = snapshotStateListM206426l != null ? snapshotStateListM206426l.size() : 0;
            boolean z14 = false;
            for (int i14 = 0; i14 < size; i14++) {
                if (CollectionsKt.m123365x0(this.legsDataList, i14) == null) {
                    this.legsDataList.add(i14, new LegData(null, null, null, null, 15, null));
                    z14 = true;
                }
            }
            if (z14) {
                m206437w();
            }
            m206410h(this, 0, 1, null);
        }
        m206412B();
    }

    /* renamed from: d */
    public final void m206419d() {
        SnapshotStateList<LegState> snapshotStateList;
        LegState legState;
        LegData legData = (LegData) CollectionsKt.firstOrNull(this.legsDataList);
        if (legData == null) {
            return;
        }
        Date startDate = legData.getStartDate();
        if (legData.getEndDate() != null || startDate == null || (snapshotStateList = this.legsStateMap.get(ud1.f202151i)) == null || (legState = (LegState) CollectionsKt.firstOrNull(snapshotStateList)) == null) {
            return;
        }
        Date dateM206435u = m206435u(startDate);
        legData.m206398h(new Date(dateM206435u.getDay(), dateM206435u.getMonth(), dateM206435u.getYear()));
        m206411A(legState, legData);
    }

    /* renamed from: e */
    public final LegState m206420e(LegState legState) {
        return legState.m206403a(FlightSearchFormFragment.Leg.m30938b(legState.getLeg(), null, FlightSearchFormFragment.Locations.m30945b(legState.getLeg().getLocations(), null, EGDSSearchFormLocationsFieldFragment.m134430b(legState.getLeg().getLocations().getEGDSSearchFormLocationsFieldFragment(), null, EGDSSearchFormLocationsFieldFragment.Origin.m134444b(legState.getLeg().getLocations().getEGDSSearchFormLocationsFieldFragment().getOrigin(), null, EgdsSearchFormLocationField.m167774b(legState.getLeg().getLocations().getEGDSSearchFormLocationsFieldFragment().getOrigin().getEgdsSearchFormLocationField(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 106495, null), 1, null), EGDSSearchFormLocationsFieldFragment.Destination.m134438b(legState.getLeg().getLocations().getEGDSSearchFormLocationsFieldFragment().getDestination(), null, EgdsSearchFormLocationField.m167774b(legState.getLeg().getLocations().getEGDSSearchFormLocationsFieldFragment().getDestination().getEgdsSearchFormLocationField(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 106495, null), 1, null), null, null, null, 57, null), 1, null), null, 5, null));
    }

    /* renamed from: f */
    public final String m206421f(InterfaceC46486m0 datePicker) {
        if (!(datePicker instanceof EGDSDateRangePickerFragment)) {
            if (!(datePicker instanceof EGDSSingleDatePickerFragment)) {
                return null;
            }
            EGDSSingleDatePickerFragment eGDSSingleDatePickerFragment = (EGDSSingleDatePickerFragment) datePicker;
            EGDSSingleDatePickerFragment.SelectedStartDate selectedStartDate = eGDSSingleDatePickerFragment.getSelectedStartDate();
            return C73823s.m232861c(C73823s.f298277a, selectedStartDate != null ? selectedStartDate.getDate() : null, null, eGDSSingleDatePickerFragment.getDateFormat(), null, 8, null);
        }
        EGDSDateRangePickerFragment eGDSDateRangePickerFragment = (EGDSDateRangePickerFragment) datePicker;
        EGDSDateRangePickerFragment.SelectedStartDate selectedStartDate2 = eGDSDateRangePickerFragment.getSelectedStartDate();
        Date date = selectedStartDate2 != null ? selectedStartDate2.getDate() : null;
        EGDSDateRangePickerFragment.SelectedEndDate selectedEndDate = eGDSDateRangePickerFragment.getSelectedEndDate();
        Date date2 = selectedEndDate != null ? selectedEndDate.getDate() : null;
        C73823s c73823s = C73823s.f298277a;
        String dateFormat = eGDSDateRangePickerFragment.getDateFormat();
        EGDSDateRangePickerFragment.DateRangeFormat dateRangeFormat = eGDSDateRangePickerFragment.getDateRangeFormat();
        return c73823s.m232863b(date, date2, dateFormat, dateRangeFormat != null ? dateRangeFormat.getTemplate() : null);
    }

    /* renamed from: g */
    public final void m206422g(int index) {
        LegData legData;
        int i14 = index + 1;
        LegData legData2 = (LegData) CollectionsKt.m123365x0(this.legsDataList, i14);
        SuggestionV4 origin = legData2 != null ? legData2.getOrigin() : null;
        LegData legData3 = (LegData) CollectionsKt.m123365x0(this.legsDataList, index);
        SuggestionV4 destination = legData3 != null ? legData3.getDestination() : null;
        if (origin != null || destination == null || (legData = (LegData) CollectionsKt.m123365x0(this.legsDataList, i14)) == null) {
            return;
        }
        legData.m206399i(SuggestionV4.copy$default(destination, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null));
    }

    /* renamed from: i */
    public final EGDSSecondaryButtonSwapperFragment m206423i(@NotNull ud1 type, @NotNull FullScreenComponentConfig config) {
        LegState legState;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(config, "config");
        SnapshotStateList<LegState> snapshotStateList = this.legsStateMap.get(type);
        if (snapshotStateList == null || (legState = snapshotStateList.get(config.getIndex())) == null) {
            return null;
        }
        return legState.m206406e();
    }

    @NotNull
    /* renamed from: j */
    public final List<LegData> m206424j() {
        List<LegData> list = this.legsDataList;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(LegData.m206391b((LegData) it.next(), null, null, null, null, 15, null));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x011d  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String m206425k(@org.jetbrains.annotations.NotNull md0.ud1 r11, int r12, @org.jetbrains.annotations.NotNull ro2.EnumC65778l r13) {
        /*
            Method dump skipped, instructions count: 563
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ro2.C65777k.m206425k(md0.ud1, int, ro2.l):java.lang.String");
    }

    /* renamed from: l */
    public final SnapshotStateList<LegState> m206426l() {
        return this.legsStateMap.get(ud1.f202149g);
    }

    /* renamed from: m */
    public final LegState m206427m() {
        SnapshotStateList<LegState> snapshotStateList = this.legsStateMap.get(ud1.f202150h);
        if (snapshotStateList != null) {
            return (LegState) CollectionsKt.m123365x0(snapshotStateList, 0);
        }
        return null;
    }

    /* renamed from: n */
    public final EgdsSearchFormDatePickerField m206428n() {
        LegState legState;
        InterfaceC53449i1<EgdsSearchFormDatePickerField> interfaceC53449i1M206404c;
        SnapshotStateList<LegState> snapshotStateList = this.legsStateMap.get(ud1.f202151i);
        if (snapshotStateList == null || (legState = (LegState) CollectionsKt.firstOrNull(snapshotStateList)) == null || (interfaceC53449i1M206404c = legState.m206404c()) == null) {
            return null;
        }
        return interfaceC53449i1M206404c.getValue();
    }

    /* renamed from: o */
    public final LegState m206429o() {
        SnapshotStateList<LegState> snapshotStateList = this.legsStateMap.get(ud1.f202151i);
        if (snapshotStateList != null) {
            return (LegState) CollectionsKt.m123365x0(snapshotStateList, 0);
        }
        return null;
    }

    /* renamed from: p */
    public final Date m206430p(Date originalEndDate, Date selectedStartDate) {
        if (selectedStartDate == null) {
            return originalEndDate;
        }
        if (originalEndDate != null && C73823s.f298277a.m232865e(originalEndDate, selectedStartDate)) {
            return originalEndDate;
        }
        LocalDate localDatePlusDays = LocalDate.of(selectedStartDate.getYear(), selectedStartDate.getMonth(), selectedStartDate.getDay()).plusDays(1L);
        return new Date(localDatePlusDays.getDayOfMonth(), localDatePlusDays.getMonthValue(), localDatePlusDays.getYear());
    }

    /* renamed from: q */
    public final SuggestionV4 m206431q(@NotNull FullScreenComponentConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        LegData legData = this.legsDataList.get(config.getIndex());
        int i14 = a.f264224a[config.getLocationDirection().ordinal()];
        if (i14 == 1) {
            return legData.getOrigin();
        }
        if (i14 != 2) {
            return null;
        }
        return legData.getDestination();
    }

    /* renamed from: r */
    public final boolean m206432r(@NotNull ud1 flightType) {
        Intrinsics.checkNotNullParameter(flightType, "flightType");
        if (this.legsStateMap.get(flightType) != null) {
            return !r1.isEmpty();
        }
        return false;
    }

    /* renamed from: s */
    public final void m206433s() {
        LegState legStateM206402b;
        FlightSearchFormFragment.Leg leg;
        FlightSearchFormFragment.Locations locations;
        EGDSSearchFormLocationsFieldFragment eGDSSearchFormLocationsFieldFragment;
        Map<ud1, SnapshotStateList<LegState>> map = this.legsStateMap;
        ud1 ud1Var = ud1.f202149g;
        SnapshotStateList<LegState> snapshotStateList = map.get(ud1Var);
        LegState legState = snapshotStateList != null ? (LegState) CollectionsKt.m123306I0(snapshotStateList) : null;
        if (((legState == null || (leg = legState.getLeg()) == null || (locations = leg.getLocations()) == null || (eGDSSearchFormLocationsFieldFragment = locations.getEGDSSearchFormLocationsFieldFragment()) == null) ? null : eGDSSearchFormLocationsFieldFragment.getDestination()) != null) {
            LegState legState2 = this.multiCityLegTemplate;
            if (legState2 == null) {
                Intrinsics.m123828w("multiCityLegTemplate");
                legState2 = null;
            }
            LegState legState3 = this.multiCityLegTemplate;
            if (legState3 == null) {
                Intrinsics.m123828w("multiCityLegTemplate");
                legState3 = null;
            }
            FlightSearchFormFragment.Leg leg2 = legState3.getLeg();
            LegState legState4 = this.multiCityLegTemplate;
            if (legState4 == null) {
                Intrinsics.m123828w("multiCityLegTemplate");
                legState4 = null;
            }
            FlightSearchFormFragment.Locations locations2 = legState4.getLeg().getLocations();
            LegState legState5 = this.multiCityLegTemplate;
            if (legState5 == null) {
                Intrinsics.m123828w("multiCityLegTemplate");
                legState5 = null;
            }
            legStateM206402b = legState2.m206403a(FlightSearchFormFragment.Leg.m30938b(leg2, null, FlightSearchFormFragment.Locations.m30945b(locations2, null, EGDSSearchFormLocationsFieldFragment.m134430b(legState5.getLeg().getLocations().getEGDSSearchFormLocationsFieldFragment(), null, new EGDSSearchFormLocationsFieldFragment.Origin("", legState.m206405d().getValue()), null, null, null, null, 61, null), 1, null), null, 5, null));
        } else {
            LegState legState6 = this.multiCityLegTemplate;
            if (legState6 == null) {
                Intrinsics.m123828w("multiCityLegTemplate");
                legState6 = null;
            }
            legStateM206402b = LegState.m206402b(legState6, null, 1, null);
        }
        SnapshotStateList<LegState> snapshotStateList2 = this.legsStateMap.get(ud1Var);
        if (snapshotStateList2 != null) {
            snapshotStateList2.add(legStateM206402b);
        }
        m206409b(this, legStateM206402b, null, 2, null);
    }

    /* renamed from: t */
    public final void m206434t(int index) {
        this.legsDataList.remove(index);
        Map<ud1, SnapshotStateList<LegState>> map = this.legsStateMap;
        ud1 ud1Var = ud1.f202149g;
        SnapshotStateList<LegState> snapshotStateList = map.get(ud1Var);
        if (snapshotStateList != null) {
            snapshotStateList.remove(index);
        }
        m206412B();
        m206414D(ud1Var);
    }

    /* renamed from: u */
    public final Date m206435u(Date date) {
        LocalDate localDatePlusDays = LocalDate.of(date.getYear(), date.getMonth(), date.getDay()).plusDays(1L);
        return new Date(localDatePlusDays.getDayOfMonth(), localDatePlusDays.getMonthValue(), localDatePlusDays.getYear());
    }

    /* renamed from: v */
    public final void m206436v(@NotNull FullScreenComponentConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        LegData legData = (LegData) CollectionsKt.m123365x0(this.legsDataList, config.getIndex());
        if (legData == null) {
            return;
        }
        SuggestionV4 origin = legData.getOrigin();
        legData.m206399i(legData.getDestination());
        legData.m206397g(origin);
        m206412B();
    }

    /* renamed from: w */
    public final void m206437w() {
        LegState legState;
        LegData legData;
        LegData legData2 = (LegData) CollectionsKt.m123365x0(this.legsDataList, this.legsDataList.size() - 2);
        Date startDate = legData2 != null ? legData2.getStartDate() : null;
        LegData legData3 = (LegData) CollectionsKt.m123306I0(this.legsDataList);
        Date startDate2 = legData3 != null ? legData3.getStartDate() : null;
        if (startDate != null && !Intrinsics.m123810e(startDate2, startDate) && (legData = (LegData) CollectionsKt.m123306I0(this.legsDataList)) != null) {
            legData.m206400j(startDate);
        }
        SnapshotStateList<LegState> snapshotStateList = this.legsStateMap.get(ud1.f202149g);
        if (snapshotStateList == null || (legState = (LegState) CollectionsKt.m123306I0(snapshotStateList)) == null) {
            return;
        }
        m206413C(legState, (LegData) CollectionsKt.m123304G0(this.legsDataList));
    }

    /* renamed from: x */
    public final LegState m206438x(@NotNull ud1 type, @NotNull FullScreenComponentConfig config) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(config, "config");
        List listM123527n = this.legsStateMap.get(type);
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        return (LegState) CollectionsKt.m123365x0(listM123527n, config.getIndex());
    }

    /* renamed from: y */
    public final InterfaceC53449i1<EgdsSearchFormLocationField> m206439y(@NotNull ud1 type, @NotNull FullScreenComponentConfig config) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(config, "config");
        SnapshotStateList<LegState> snapshotStateList = this.legsStateMap.get(type);
        LegState legState = snapshotStateList != null ? snapshotStateList.get(config.getIndex()) : null;
        int i14 = a.f264224a[config.getLocationDirection().ordinal()];
        if (i14 == 1) {
            if (legState != null) {
                return legState.m206408g();
            }
            return null;
        }
        if (i14 == 2 && legState != null) {
            return legState.m206405d();
        }
        return null;
    }

    /* renamed from: z */
    public final void m206440z(@NotNull ud1 flightsTripType, @NotNull FullScreenComponentConfig config, @NotNull EGDSOpenDatePickerActionFragment.DatePicker dateSelector) {
        EGDSSingleDatePickerFragment.SelectedStartDate selectedStartDate;
        EGDSDateRangePickerFragment.SelectedEndDate selectedEndDate;
        EGDSDateRangePickerFragment.SelectedStartDate selectedStartDate2;
        Intrinsics.checkNotNullParameter(flightsTripType, "flightsTripType");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(dateSelector, "dateSelector");
        ud1 ud1Var = ud1.f202151i;
        if (flightsTripType == ud1Var) {
            EGDSDateRangePickerFragment eGDSDateRangePickerFragment = dateSelector.getEGDSDateRangePickerFragment();
            Date date = (eGDSDateRangePickerFragment == null || (selectedStartDate2 = eGDSDateRangePickerFragment.getSelectedStartDate()) == null) ? null : selectedStartDate2.getDate();
            LegData legData = (LegData) CollectionsKt.m123365x0(this.legsDataList, config.getIndex());
            if (legData != null) {
                legData.m206400j(date);
            }
            if (eGDSDateRangePickerFragment != null && (selectedEndDate = eGDSDateRangePickerFragment.getSelectedEndDate()) != null) {
                date = selectedEndDate.getDate();
            }
            LegData legData2 = (LegData) CollectionsKt.m123365x0(this.legsDataList, config.getIndex());
            if (legData2 != null) {
                legData2.m206398h(date);
            }
        } else {
            EGDSSingleDatePickerFragment eGDSSingleDatePickerFragment = dateSelector.getEGDSSingleDatePickerFragment();
            Date date2 = (eGDSSingleDatePickerFragment == null || (selectedStartDate = eGDSSingleDatePickerFragment.getSelectedStartDate()) == null) ? null : selectedStartDate.getDate();
            LegData legData3 = (LegData) CollectionsKt.m123365x0(this.legsDataList, config.getIndex());
            if (legData3 != null) {
                legData3.m206400j(date2);
            }
            LegData legData4 = (LegData) CollectionsKt.m123365x0(this.legsDataList, config.getIndex());
            Date dateM206430p = m206430p(legData4 != null ? legData4.getEndDate() : null, date2);
            LegData legData5 = (LegData) CollectionsKt.m123365x0(this.legsDataList, config.getIndex());
            if (legData5 != null) {
                legData5.m206398h(dateM206430p);
            }
        }
        m206414D(ud1.f202150h);
        m206414D(ud1Var);
        m206414D(ud1.f202149g);
    }
}
