package hp2;

import android.content.res.Resources;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.RegionNames;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4Category;
import gp2.C30540b;
import gp2.C30545g;
import gp2.DebounceInfo;
import gp2.SearchLocationCriteriaInputInternal;
import gp2.SearchLocationDeleteRecentSearchMutationCriteria;
import hp2.InterfaceC32704a;
import ie.TypeaheadInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp2.C37758h;
import jp2.TypeaheadConfigurationV4;
import kotlin.AbstractC27767l2;
import kotlin.C27805x1;
import kotlin.C27808y1;
import kotlin.C73824t;
import kotlin.InterfaceC27756j;
import kotlin.InterfaceC27760k;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.SearchLocationItem;
import kotlin.SearchLocationItemsGroup;
import kotlin.TuplesKt;
import kotlin.TypeaheadData;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.q83;
import md0.y73;
import md0.zl2;
import n10.EgdsSearchFormLocationField;
import n10.OpenTypeaheadActionFragment;
import n10.SearchLocationAnalyticsFragment;
import n10.SearchLocationFragment;
import n10.TypeaheadInfoFragment;
import org.jetbrains.annotations.NotNull;
import q00.SearchLocationQuery;
import s00.SearchLocationItemFragment;
import tj0.EnumC72665t;
import tj0.InterfaceC72640c0;
import tj0.InterfaceC72669x;
import tj0.SingleAction;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;

/* compiled from: SearchLocationViewModel.kt */
@Metadata(m122959d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00162\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020 2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b$\u0010%J+\u0010+\u001a\u00020\u00162\u0006\u0010'\u001a\u00020&2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00160(H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\u00162\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\u00162\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0016H\u0002¢\u0006\u0004\b5\u00106J)\u0010<\u001a\u00020\u00162\u0006\u00107\u001a\u00020\u001c2\u0006\u00109\u001a\u0002082\b\u0010;\u001a\u0004\u0018\u00010:H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0016H\u0002¢\u0006\u0004\b>\u00106J\u001d\u0010A\u001a\u00020\u00162\f\u0010@\u001a\b\u0012\u0004\u0012\u0002080?H\u0002¢\u0006\u0004\bA\u0010BJ!\u0010D\u001a\u00020\u00162\u0006\u0010C\u001a\u0002082\b\u0010;\u001a\u0004\u0018\u00010:H\u0002¢\u0006\u0004\bD\u0010EJ+\u0010G\u001a\u00020\u00162\u0006\u00109\u001a\u0002082\b\u0010F\u001a\u0004\u0018\u00010:2\b\u0010;\u001a\u0004\u0018\u00010:H\u0002¢\u0006\u0004\bG\u0010HJ\u001f\u0010L\u001a\u00020\u00162\u0006\u0010J\u001a\u00020I2\u0006\u0010K\u001a\u00020:H\u0002¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\u0019H\u0002¢\u0006\u0004\bN\u0010\u001bJ\u000f\u0010O\u001a\u00020\u0019H\u0002¢\u0006\u0004\bO\u0010\u001bJ\u000f\u0010Q\u001a\u00020PH\u0002¢\u0006\u0004\bQ\u0010RR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bQ\u0010S\u001a\u0004\bT\u0010UR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010XR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010YR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010ZR\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010[R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\\R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010]R\u001a\u0010a\u001a\b\u0012\u0004\u0012\u00020_0^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010`R\u001d\u0010e\u001a\b\u0012\u0004\u0012\u00020_0b8\u0006¢\u0006\f\n\u0004\b+\u0010c\u001a\u0004\bV\u0010dR\u0017\u0010j\u001a\u00020f8\u0006¢\u0006\f\n\u0004\b\"\u0010g\u001a\u0004\bh\u0010iR\u0014\u0010m\u001a\u00020k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010lR\u0018\u0010o\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010nR0\u0010s\u001a\b\u0012\u0004\u0012\u0002080?2\f\u0010@\u001a\b\u0012\u0004\u0012\u0002080?8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bp\u0010q\"\u0004\br\u0010B¨\u0006t"}, m122960d2 = {"Lhp2/c;", "", "Lfp2/m2;", "typeaheadData", "Lie/v0;", "typeaheadInfo", "Ltz2/o;", "experimentProvider", "Lfp2/y1;", "stringComposer", "Ltz2/v;", "tracking", "Ltj0/c0;", "performanceProvider", "Lgp2/b;", "searchLocationContextWrapper", "Lmd0/zl2;", "pageLocation", "<init>", "(Lfp2/m2;Lie/v0;Ltz2/o;Lfp2/y1;Ltz2/v;Ltj0/c0;Lgp2/b;Lmd0/zl2;)V", "Lhp2/a;", "action", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lhp2/a;)V", "", PhoneLaunchActivity.TAG, "()Z", "", "input", "i", "(Ljava/lang/String;)V", "Lq00/c$f;", "searchLocationInput", "k", "(Lq00/c$f;)V", "s", "(Lq00/c$f;)Lq00/c$f;", "Lfp2/k;", "searchLocationBasicItem", "Lkotlin/Function1;", "Lfp2/l2;", "eventHandler", "j", "(Lfp2/k;Lkotlin/jvm/functions/Function1;)V", "Lfp2/j;", "searchLocationItem", "g", "(Lfp2/j;)V", "Lmd0/y73;", "status", "h", "(Lmd0/y73;)V", "p", "()V", "queryInput", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "suggestionV4", "", "position", "r", "(Ljava/lang/String;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Ljava/lang/Integer;)V", "o", "", "suggestions", "m", "(Ljava/util/List;)V", "suggestion", "l", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Ljava/lang/Integer;)V", "suggestionsListSize", "q", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Ljava/lang/Integer;Ljava/lang/Integer;)V", "", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "termLength", "n", "(JI)V", "e", "d", "Ln10/e0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ln10/e0;", "Lfp2/m2;", "getTypeaheadData", "()Lfp2/m2;", "b", "Lie/v0;", "Ltz2/o;", "Lfp2/y1;", "Ltz2/v;", "Ltj0/c0;", "Lgp2/b;", "Lmd0/zl2;", "Law3/e0;", "Lhp2/b;", "Law3/e0;", "_searchLocationState", "Law3/s0;", "Law3/s0;", "()Law3/s0;", "searchLocationState", "Lgp2/g;", "Lgp2/g;", "getSearchLocationManager", "()Lgp2/g;", "searchLocationManager", "Lfp2/x1;", "Lfp2/x1;", "tracker", "Ljava/lang/String;", "rid", "getSearchLocationSuggestions", "()Ljava/util/List;", "t", "searchLocationSuggestions", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hp2.c */
/* loaded from: classes2.dex */
public final class C32706c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final TypeaheadData typeaheadData;

    /* renamed from: b, reason: from kotlin metadata */
    public final TypeaheadInfo typeaheadInfo;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AbstractC74583o experimentProvider;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C27808y1 stringComposer;

    /* renamed from: e, reason: from kotlin metadata */
    public final InterfaceC74590v tracking;

    /* renamed from: f, reason: from kotlin metadata */
    public final InterfaceC72640c0 performanceProvider;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C30540b searchLocationContextWrapper;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final zl2 pageLocation;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<SearchLocationState> _searchLocationState;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<SearchLocationState> searchLocationState;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final C30545g searchLocationManager;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C27805x1 tracker;

    /* renamed from: m, reason: from kotlin metadata */
    public String rid;

    /* compiled from: SearchLocationViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hp2.c$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f123015a;

        static {
            int[] iArr = new int[y73.values().length];
            try {
                iArr[y73.f206596h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f123015a = iArr;
        }
    }

    public C32706c(@NotNull TypeaheadData typeaheadData, TypeaheadInfo typeaheadInfo, @NotNull AbstractC74583o experimentProvider, @NotNull C27808y1 stringComposer, InterfaceC74590v interfaceC74590v, InterfaceC72640c0 interfaceC72640c0, @NotNull C30540b searchLocationContextWrapper, @NotNull zl2 pageLocation) {
        SearchLocationState value;
        SearchLocationState searchLocationState;
        SearchLocationCriteriaInputInternal searchLocationCriteriaInputInternalM91115b;
        List<SearchLocationItemsGroup> listM91143e;
        String inputValue;
        SearchLocationDeleteRecentSearchMutationCriteria searchLocationDeleteRecentSearchMutationCriteriaM91124b;
        DebounceInfo debounceInfo;
        boolean zM96896d;
        EgdsSearchFormLocationField locationField;
        Integer debounceRate;
        String lineOfBusiness;
        String lineOfBusiness2;
        Integer debounceRate2;
        Intrinsics.checkNotNullParameter(typeaheadData, "typeaheadData");
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        Intrinsics.checkNotNullParameter(stringComposer, "stringComposer");
        Intrinsics.checkNotNullParameter(searchLocationContextWrapper, "searchLocationContextWrapper");
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        this.typeaheadData = typeaheadData;
        this.typeaheadInfo = typeaheadInfo;
        this.experimentProvider = experimentProvider;
        this.stringComposer = stringComposer;
        this.tracking = interfaceC74590v;
        this.performanceProvider = interfaceC72640c0;
        this.searchLocationContextWrapper = searchLocationContextWrapper;
        this.pageLocation = pageLocation;
        InterfaceC5597e0<SearchLocationState> interfaceC5597e0M25784a = C5629u0.m25784a(new SearchLocationState(null, null, null, false, null, null, null, 127, null));
        this._searchLocationState = interfaceC5597e0M25784a;
        this.searchLocationState = interfaceC5597e0M25784a;
        TypeaheadInfoFragment typeaheadInfoFragmentM96893a = m96893a();
        boolean zM96898f = m96898f();
        boolean zM96897e = m96897e();
        boolean zM96898f2 = m96898f();
        boolean isBasicTravelerSelector = typeaheadData.getIsBasicTravelerSelector();
        EgdsSearchFormLocationField locationField2 = typeaheadData.getLocationField();
        this.searchLocationManager = new C30545g(new TypeaheadConfigurationV4(typeaheadInfoFragmentM96893a, null, zM96898f, zM96897e, false, zM96898f2, false, false, false, isBasicTravelerSelector, (locationField2 == null || (debounceRate2 = locationField2.getDebounceRate()) == null) ? 0L : debounceRate2.intValue(), true, false, m96898f()), stringComposer, searchLocationContextWrapper);
        this.tracker = new C27805x1(interfaceC74590v);
        do {
            value = interfaceC5597e0M25784a.getValue();
            searchLocationState = value;
            SearchLocationCriteriaInputInternal searchLocationCriteriaInput = this._searchLocationState.getValue().getSearchLocationCriteriaInput();
            Boolean boolValueOf = Boolean.valueOf(this.typeaheadData.getIsDestination());
            TypeaheadInfoFragment typeaheadInfoFragment = this.typeaheadData.getTypeaheadInfoFragment();
            String str = "";
            searchLocationCriteriaInputInternalM91115b = SearchLocationCriteriaInputInternal.m91115b(searchLocationCriteriaInput, boolValueOf, null, null, (typeaheadInfoFragment == null || (lineOfBusiness2 = typeaheadInfoFragment.getLineOfBusiness()) == null) ? "" : lineOfBusiness2, this.pageLocation, this.typeaheadData.getIsCurrentLocation() ? "" : this.typeaheadData.getInputValue(), 6, null);
            listM91143e = this.searchLocationManager.m91143e(this.typeaheadData.m82738s().getValue());
            inputValue = this.typeaheadData.getIsCurrentLocation() ? "" : this.typeaheadData.getInputValue();
            SearchLocationDeleteRecentSearchMutationCriteria searchLocationDeleteRecentSearchMutationCriteria = this._searchLocationState.getValue().getSearchLocationDeleteRecentSearchMutationCriteria();
            TypeaheadInfoFragment typeaheadInfoFragment2 = this.typeaheadData.getTypeaheadInfoFragment();
            if (typeaheadInfoFragment2 != null && (lineOfBusiness = typeaheadInfoFragment2.getLineOfBusiness()) != null) {
                str = lineOfBusiness;
            }
            searchLocationDeleteRecentSearchMutationCriteriaM91124b = SearchLocationDeleteRecentSearchMutationCriteria.m91124b(searchLocationDeleteRecentSearchMutationCriteria, null, str, null, null, 13, null);
            debounceInfo = this._searchLocationState.getValue().getDebounceInfo();
            zM96896d = m96896d();
            locationField = this.typeaheadData.getLocationField();
        } while (!interfaceC5597e0M25784a.compareAndSet(value, SearchLocationState.m96884b(searchLocationState, searchLocationCriteriaInputInternalM91115b, listM91143e, inputValue, false, null, searchLocationDeleteRecentSearchMutationCriteriaM91124b, DebounceInfo.m91102b(debounceInfo, false, zM96896d, (locationField == null || (debounceRate = locationField.getDebounceRate()) == null) ? 0L : debounceRate.intValue(), 1, null), 24, null)));
    }

    /* renamed from: a */
    public final TypeaheadInfoFragment m96893a() {
        EgdsSearchFormLocationField.Action action;
        OpenTypeaheadActionFragment openTypeaheadActionFragment;
        OpenTypeaheadActionFragment.Info info;
        TypeaheadInfoFragment typeaheadInfoFragment;
        EgdsSearchFormLocationField locationField = this.typeaheadData.getLocationField();
        if (locationField != null && (action = locationField.getAction()) != null && (openTypeaheadActionFragment = action.getOpenTypeaheadActionFragment()) != null && (info = openTypeaheadActionFragment.getInfo()) != null && (typeaheadInfoFragment = info.getTypeaheadInfoFragment()) != null) {
            return typeaheadInfoFragment;
        }
        TypeaheadInfo typeaheadInfo = this.typeaheadInfo;
        return typeaheadInfo != null ? C37758h.m113078a(typeaheadInfo) : new TypeaheadInfoFragment(null, true, null, null, null, false, null, null, null, null);
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC5625s0<SearchLocationState> m96894b() {
        return this.searchLocationState;
    }

    /* renamed from: c */
    public final void m96895c(@NotNull InterfaceC32704a action) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof InterfaceC32704a.c) {
            m96901i(((InterfaceC32704a.c) action).getInput());
            return;
        }
        if (action instanceof InterfaceC32704a.e) {
            m96903k(((InterfaceC32704a.e) action).getSearchLocationData());
            return;
        }
        if (action instanceof InterfaceC32704a.d) {
            InterfaceC32704a.d dVar = (InterfaceC32704a.d) action;
            m96902j(dVar.getSearchLocationBasicItem(), dVar.m96879a());
            return;
        }
        if (action instanceof InterfaceC32704a.a) {
            m96899g(((InterfaceC32704a.a) action).getSearchLocationItem());
            return;
        }
        if (action instanceof InterfaceC32704a.b) {
            m96900h(((InterfaceC32704a.b) action).getStatus());
            return;
        }
        if (action instanceof InterfaceC32704a.h) {
            m96908p();
            return;
        }
        if (action instanceof InterfaceC32704a.g) {
            m96907o();
        } else {
            if (!(action instanceof InterfaceC32704a.f)) {
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC32704a.f fVar = (InterfaceC32704a.f) action;
            m96906n(fVar.getDuration(), fVar.getTermLength());
        }
    }

    /* renamed from: d */
    public final boolean m96896d() {
        return this.experimentProvider.resolveExperimentAndLog(" ").isVariant1() || this.experimentProvider.resolveExperimentAndLog("55386").isVariant1();
    }

    /* renamed from: e */
    public final boolean m96897e() {
        return m96898f() && !this.typeaheadData.getIsRecentSearchesWithNights();
    }

    /* renamed from: f */
    public final boolean m96898f() {
        TypeaheadInfoFragment typeaheadInfoFragment = this.typeaheadData.getTypeaheadInfoFragment();
        return Intrinsics.m123810e(typeaheadInfoFragment != null ? typeaheadInfoFragment.getLineOfBusiness() : null, "HOTELS");
    }

    /* renamed from: g */
    public final void m96899g(InterfaceC27756j searchLocationItem) {
        SearchLocationState value;
        Pair<SuggestionV4, Integer> pairM91145g = this.searchLocationManager.m91145g(C73824t.m232877i(searchLocationItem), this.typeaheadData.getDateFormat());
        SuggestionV4 suggestionV4M122967a = pairM91145g.m122967a();
        Integer numM122968b = pairM91145g.m122968b();
        InterfaceC5597e0<SearchLocationState> interfaceC5597e0 = this._searchLocationState;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, SearchLocationState.m96884b(value, null, null, null, false, null, SearchLocationDeleteRecentSearchMutationCriteria.m91124b(this._searchLocationState.getValue().getSearchLocationDeleteRecentSearchMutationCriteria(), suggestionV4M122967a.getGaiaId() == null ? C41063f.m123527n() : C41062e.m123518e(suggestionV4M122967a.getGaiaId()), null, C41062e.m123518e(searchLocationItem), numM122968b == null ? C41063f.m123527n() : C41062e.m123518e(numM122968b), 2, null), null, 95, null)));
    }

    /* renamed from: h */
    public final void m96900h(y73 status) throws Resources.NotFoundException {
        SearchLocationState value;
        InterfaceC27756j interfaceC27756j;
        Object next;
        SearchLocationState value2;
        if (a.f123015a[status.ordinal()] == 1 && (interfaceC27756j = (InterfaceC27756j) CollectionsKt.firstOrNull(this._searchLocationState.getValue().getSearchLocationDeleteRecentSearchMutationCriteria().m91127d())) != null) {
            String strM91109c = this.searchLocationContextWrapper.m91109c();
            Iterator<T> it = this._searchLocationState.getValue().m96891h().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.m123810e(((SearchLocationItemsGroup) next).getTitle(), strM91109c)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            SearchLocationItemsGroup searchLocationItemsGroup = (SearchLocationItemsGroup) next;
            List<SearchLocationItem> listM82678c = searchLocationItemsGroup != null ? searchLocationItemsGroup.m82678c() : null;
            List<SearchLocationItemsGroup> listM96891h = this._searchLocationState.getValue().m96891h();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM96891h, 10));
            for (SearchLocationItemsGroup searchLocationItemsGroup2 : listM96891h) {
                List<SearchLocationItem> listM82678c2 = searchLocationItemsGroup2.m82678c();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listM82678c2) {
                    if (!Intrinsics.m123810e((SearchLocationItem) obj, interfaceC27756j)) {
                        arrayList2.add(obj);
                    }
                }
                arrayList.add((arrayList2.isEmpty() && searchLocationItemsGroup2.m82678c().size() == 1) ? null : SearchLocationItemsGroup.m82676b(searchLocationItemsGroup2, null, arrayList2, 1, null));
            }
            List<SearchLocationItemsGroup> listS0 = CollectionsKt.m123355s0(arrayList);
            InterfaceC5597e0<SearchLocationState> interfaceC5597e0 = this._searchLocationState;
            do {
                value2 = interfaceC5597e0.getValue();
            } while (!interfaceC5597e0.compareAndSet(value2, SearchLocationState.m96884b(value2, null, listS0, null, false, listS0, null, null, 109, null)));
            this.typeaheadData.m82738s().setValue(this.searchLocationManager.m91142d(listS0));
            Pair<SuggestionV4, Integer> pairM91145g = this.searchLocationManager.m91145g(C73824t.m232877i(interfaceC27756j), this.typeaheadData.getDateFormat());
            m96909q(pairM91145g.m122967a(), listM82678c != null ? Integer.valueOf(listM82678c.size()) : null, pairM91145g.m122968b());
        }
        InterfaceC5597e0<SearchLocationState> interfaceC5597e02 = this._searchLocationState;
        do {
            value = interfaceC5597e02.getValue();
        } while (!interfaceC5597e02.compareAndSet(value, SearchLocationState.m96884b(value, null, null, null, false, null, SearchLocationDeleteRecentSearchMutationCriteria.m91124b(this._searchLocationState.getValue().getSearchLocationDeleteRecentSearchMutationCriteria(), C41063f.m123527n(), null, C41063f.m123527n(), C41063f.m123527n(), 2, null), null, 95, null)));
    }

    /* renamed from: i */
    public final void m96901i(String input) {
        InterfaceC5597e0<SearchLocationState> interfaceC5597e0 = this._searchLocationState;
        while (true) {
            SearchLocationState value = interfaceC5597e0.getValue();
            String str = input;
            if (interfaceC5597e0.compareAndSet(value, SearchLocationState.m96884b(value, SearchLocationCriteriaInputInternal.m91115b(this._searchLocationState.getValue().getSearchLocationCriteriaInput(), null, null, null, null, null, str, 31, null), null, str, false, null, null, null, 122, null))) {
                return;
            } else {
                input = str;
            }
        }
    }

    /* renamed from: j */
    public final void m96902j(InterfaceC27760k searchLocationBasicItem, Function1<? super AbstractC27767l2, Unit> eventHandler) {
        Pair<SuggestionV4, Integer> pairM91145g = this.searchLocationManager.m91145g(searchLocationBasicItem, this.typeaheadData.getDateFormat());
        SuggestionV4 suggestionV4M122967a = pairM91145g.m122967a();
        Integer numM122968b = pairM91145g.m122968b();
        m96904l(suggestionV4M122967a, numM122968b);
        m96910r(this._searchLocationState.getValue().getInputValue(), suggestionV4M122967a, numM122968b);
        if (suggestionV4M122967a.getLink() != null) {
            eventHandler.invoke(new AbstractC27767l2.b(suggestionV4M122967a.getLink()));
            return;
        }
        SuggestionV4 suggestionV4Copy$default = SuggestionV4.copy$default(suggestionV4M122967a, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, this.searchLocationManager.m91144f(suggestionV4M122967a, searchLocationBasicItem), null, 98303, null);
        eventHandler.invoke(new AbstractC27767l2.a(suggestionV4Copy$default));
        RegionNames regionNames = suggestionV4Copy$default.getRegionNames();
        String primaryDisplayName = regionNames != null ? regionNames.getPrimaryDisplayName() : null;
        if (primaryDisplayName == null) {
            primaryDisplayName = "";
        }
        m96901i(primaryDisplayName);
    }

    /* renamed from: k */
    public final void m96903k(SearchLocationQuery.SearchLocation searchLocationInput) {
        String lineOfBusiness;
        SearchLocationState value;
        SearchLocationQuery.SearchLocation searchLocationM96911s = !this.typeaheadData.getShowLinkItems() ? m96911s(searchLocationInput) : searchLocationInput;
        List<SearchLocationItemsGroup> listM91146h = this.searchLocationManager.m91146h(searchLocationM96911s, this.typeaheadData.getDateFormat());
        C30545g c30545g = this.searchLocationManager;
        TypeaheadInfoFragment typeaheadInfoFragment = this.typeaheadData.getTypeaheadInfoFragment();
        if (typeaheadInfoFragment == null || (lineOfBusiness = typeaheadInfoFragment.getLineOfBusiness()) == null) {
            lineOfBusiness = "";
        }
        List<SuggestionV4> listM91147i = c30545g.m91147i(searchLocationM96911s, lineOfBusiness);
        InterfaceC5597e0<SearchLocationState> interfaceC5597e0 = this._searchLocationState;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, SearchLocationState.m96884b(value, null, listM91146h, null, searchLocationM96911s.getPoweredBy() == q83.f198238h, listM91146h, null, DebounceInfo.m91102b(this._searchLocationState.getValue().getDebounceInfo(), false, m96896d(), 0L, 4, null), 37, null)));
        m96912t(listM91147i);
        this.typeaheadData.m82738s().setValue(this.searchLocationManager.m91142d(listM91146h));
        this.rid = searchLocationM96911s.getAnalyticsInfo().getSearchLocationResultsAnalyticsFragment().getResultId();
        m96905m(listM91147i);
    }

    /* renamed from: l */
    public final void m96904l(SuggestionV4 suggestion, Integer position) {
        SearchLocationFragment.Analytics analytics;
        SearchLocationAnalyticsFragment searchLocationAnalyticsFragment;
        if (Intrinsics.m123810e(suggestion.getCategory(), SuggestionV4Category.ALTERNATE.getCategory()) || Intrinsics.m123810e(suggestion.getCategory(), SuggestionV4Category.POPULAR.getCategory())) {
            C27805x1 c27805x1 = this.tracker;
            TypeaheadInfoFragment typeaheadInfoFragment = this.typeaheadData.getTypeaheadInfoFragment();
            String recommendationSelected = null;
            String strValueOf = String.valueOf(typeaheadInfoFragment != null ? typeaheadInfoFragment.getClient() : null);
            SearchLocationFragment searchLocation = this.typeaheadData.getSearchLocation();
            if (searchLocation != null && (analytics = searchLocation.getAnalytics()) != null && (searchLocationAnalyticsFragment = analytics.getSearchLocationAnalyticsFragment()) != null) {
                recommendationSelected = searchLocationAnalyticsFragment.getRecommendationSelected();
            }
            c27805x1.m82904c(strValueOf, recommendationSelected, this.rid, suggestion, position);
        }
    }

    /* renamed from: m */
    public final void m96905m(List<SuggestionV4> suggestions) {
        SearchLocationFragment.Analytics analytics;
        SearchLocationAnalyticsFragment searchLocationAnalyticsFragment;
        ArrayList arrayList = new ArrayList();
        for (Object obj : suggestions) {
            SuggestionV4 suggestionV4 = (SuggestionV4) obj;
            if (Intrinsics.m123810e(suggestionV4.getCategory(), SuggestionV4Category.ALTERNATE.getCategory()) || Intrinsics.m123810e(suggestionV4.getCategory(), SuggestionV4Category.POPULAR.getCategory())) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        C27805x1 c27805x1 = this.tracker;
        TypeaheadInfoFragment typeaheadInfoFragment = this.typeaheadData.getTypeaheadInfoFragment();
        String recommendationsPresented = null;
        String strValueOf = String.valueOf(typeaheadInfoFragment != null ? typeaheadInfoFragment.getClient() : null);
        SearchLocationFragment searchLocation = this.typeaheadData.getSearchLocation();
        if (searchLocation != null && (analytics = searchLocation.getAnalytics()) != null && (searchLocationAnalyticsFragment = analytics.getSearchLocationAnalyticsFragment()) != null) {
            recommendationsPresented = searchLocationAnalyticsFragment.getRecommendationsPresented();
        }
        c27805x1.m82905d(strValueOf, recommendationsPresented, this.rid, arrayList);
    }

    /* renamed from: n */
    public final void m96906n(long duration, int termLength) {
        InterfaceC72640c0 interfaceC72640c0 = this.performanceProvider;
        if (interfaceC72640c0 != null) {
            interfaceC72640c0.trackEvent(new SingleAction("SearchLocationComponent", EnumC72665t.f293440i, "WITH_SEARCH_TERM", C41076s.m123584f(TuplesKt.m122991a(InterfaceC72669x.a.f293467g, C41077t.m123594n(TuplesKt.m122991a(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, String.valueOf(duration)), TuplesKt.m122991a("termLength", String.valueOf(termLength)))))));
        }
    }

    /* renamed from: o */
    public final void m96907o() {
        SearchLocationFragment.Analytics analytics;
        SearchLocationAnalyticsFragment searchLocationAnalyticsFragment;
        C27805x1 c27805x1 = this.tracker;
        TypeaheadInfoFragment typeaheadInfoFragment = this.typeaheadData.getTypeaheadInfoFragment();
        String close = null;
        String strValueOf = String.valueOf(typeaheadInfoFragment != null ? typeaheadInfoFragment.getClient() : null);
        TypeaheadInfoFragment typeaheadInfoFragment2 = this.typeaheadData.getTypeaheadInfoFragment();
        String strValueOf2 = String.valueOf(typeaheadInfoFragment2 != null ? typeaheadInfoFragment2.getLineOfBusiness() : null);
        boolean isDestination = this.typeaheadData.getIsDestination();
        SearchLocationFragment searchLocation = this.typeaheadData.getSearchLocation();
        if (searchLocation != null && (analytics = searchLocation.getAnalytics()) != null && (searchLocationAnalyticsFragment = analytics.getSearchLocationAnalyticsFragment()) != null) {
            close = searchLocationAnalyticsFragment.getClose();
        }
        c27805x1.m82906e(strValueOf, strValueOf2, isDestination, close);
    }

    /* renamed from: p */
    public final void m96908p() {
        SearchLocationFragment.Analytics analytics;
        SearchLocationAnalyticsFragment searchLocationAnalyticsFragment;
        C27805x1 c27805x1 = this.tracker;
        TypeaheadInfoFragment typeaheadInfoFragment = this.typeaheadData.getTypeaheadInfoFragment();
        String open = null;
        String strValueOf = String.valueOf(typeaheadInfoFragment != null ? typeaheadInfoFragment.getClient() : null);
        TypeaheadInfoFragment typeaheadInfoFragment2 = this.typeaheadData.getTypeaheadInfoFragment();
        String strValueOf2 = String.valueOf(typeaheadInfoFragment2 != null ? typeaheadInfoFragment2.getLineOfBusiness() : null);
        boolean isDestination = this.typeaheadData.getIsDestination();
        SearchLocationFragment searchLocation = this.typeaheadData.getSearchLocation();
        if (searchLocation != null && (analytics = searchLocation.getAnalytics()) != null && (searchLocationAnalyticsFragment = analytics.getSearchLocationAnalyticsFragment()) != null) {
            open = searchLocationAnalyticsFragment.getOpen();
        }
        c27805x1.m82907f(strValueOf, strValueOf2, isDestination, open);
    }

    /* renamed from: q */
    public final void m96909q(SuggestionV4 suggestionV4, Integer suggestionsListSize, Integer position) {
        C27805x1 c27805x1 = this.tracker;
        TypeaheadInfoFragment typeaheadInfoFragment = this.typeaheadData.getTypeaheadInfoFragment();
        String strValueOf = String.valueOf(typeaheadInfoFragment != null ? typeaheadInfoFragment.getClient() : null);
        TypeaheadInfoFragment typeaheadInfoFragment2 = this.typeaheadData.getTypeaheadInfoFragment();
        c27805x1.m82908g(strValueOf, String.valueOf(typeaheadInfoFragment2 != null ? typeaheadInfoFragment2.getLineOfBusiness() : null), suggestionV4, suggestionsListSize, position);
    }

    /* renamed from: r */
    public final void m96910r(String queryInput, SuggestionV4 suggestionV4, Integer position) {
        SearchLocationFragment.Analytics analytics;
        SearchLocationAnalyticsFragment searchLocationAnalyticsFragment;
        C27805x1 c27805x1 = this.tracker;
        TypeaheadInfoFragment typeaheadInfoFragment = this.typeaheadData.getTypeaheadInfoFragment();
        String itemSelected = null;
        String strValueOf = String.valueOf(typeaheadInfoFragment != null ? typeaheadInfoFragment.getClient() : null);
        TypeaheadInfoFragment typeaheadInfoFragment2 = this.typeaheadData.getTypeaheadInfoFragment();
        String strValueOf2 = String.valueOf(typeaheadInfoFragment2 != null ? typeaheadInfoFragment2.getLineOfBusiness() : null);
        boolean isDestination = this.typeaheadData.getIsDestination();
        SearchLocationFragment searchLocation = this.typeaheadData.getSearchLocation();
        if (searchLocation != null && (analytics = searchLocation.getAnalytics()) != null && (searchLocationAnalyticsFragment = analytics.getSearchLocationAnalyticsFragment()) != null) {
            itemSelected = searchLocationAnalyticsFragment.getItemSelected();
        }
        c27805x1.m82909h(strValueOf, strValueOf2, isDestination, itemSelected, queryInput, suggestionV4, position);
    }

    /* renamed from: s */
    public final SearchLocationQuery.SearchLocation m96911s(SearchLocationQuery.SearchLocation searchLocationInput) {
        SearchLocationItemFragment searchLocationItemFragment;
        List<SearchLocationQuery.ItemsGroup> listM192559d = searchLocationInput.m192559d();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM192559d) {
            SearchLocationQuery.Item item = (SearchLocationQuery.Item) CollectionsKt.firstOrNull(((SearchLocationQuery.ItemsGroup) obj).m192554a());
            if (((item == null || (searchLocationItemFragment = item.getSearchLocationItemFragment()) == null) ? null : searchLocationItemFragment.getSearchLocationItemWithLinkFragment()) == null) {
                arrayList.add(obj);
            }
        }
        return SearchLocationQuery.SearchLocation.m192556b(searchLocationInput, null, arrayList, null, 5, null);
    }

    /* renamed from: t */
    public final void m96912t(@NotNull List<SuggestionV4> suggestions) {
        Intrinsics.checkNotNullParameter(suggestions, "suggestions");
        this.searchLocationManager.m91152n(suggestions);
    }

    public /* synthetic */ C32706c(TypeaheadData typeaheadData, TypeaheadInfo typeaheadInfo, AbstractC74583o abstractC74583o, C27808y1 c27808y1, InterfaceC74590v interfaceC74590v, InterfaceC72640c0 interfaceC72640c0, C30540b c30540b, zl2 zl2Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeaheadData, (i14 & 2) != 0 ? null : typeaheadInfo, abstractC74583o, (i14 & 8) != 0 ? new C27808y1() : c27808y1, (i14 & 16) != 0 ? null : interfaceC74590v, (i14 & 32) != 0 ? null : interfaceC72640c0, c30540b, (i14 & 128) != 0 ? zl2.f207716l : zl2Var);
    }
}
