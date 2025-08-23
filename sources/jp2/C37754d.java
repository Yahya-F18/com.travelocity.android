package jp2;

import android.content.res.Resources;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.analytics.Analytics;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.RegionNames;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.TypeAheadRepository;
import ef3.EGDSTeamTypeaheadCustomList;
import ef3.EGDSTeamTypeaheadCustomListItem;
import ef3.InterfaceC24699c;
import ie.TypeaheadInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC27767l2;
import kotlin.C27805x1;
import kotlin.C27808y1;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.C73824t;
import kotlin.InterfaceC53449i1;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeaheadData;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n10.EgdsSearchFormLocationField;
import n10.EgdsSearchFormSelectedLocation;
import n10.OpenTypeaheadActionFragment;
import n10.SearchLocationAnalyticsFragment;
import n10.SearchLocationFragment;
import n10.TypeaheadInfoFragment;
import od3.EGDSTypeaheadListItem;
import od3.InterfaceC57374c;
import org.jetbrains.annotations.NotNull;
import p760y0.SnapshotStateList;
import qp2.C62891e;
import tz2.AbstractC74583o;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import w12.EnumC78671a;

/* compiled from: TypeaheadViewModel.kt */
@Metadata(m122959d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\tH\u0002¢\u0006\u0004\b \u0010\u001eJ\u000f\u0010!\u001a\u00020\tH\u0002¢\u0006\u0004\b!\u0010\u001eJ\u000f\u0010\"\u001a\u00020\tH\u0002¢\u0006\u0004\b\"\u0010\u001eJ\u000f\u0010#\u001a\u00020\tH\u0002¢\u0006\u0004\b#\u0010\u001eJ\u000f\u0010$\u001a\u00020\tH\u0002¢\u0006\u0004\b$\u0010\u001eJ\u000f\u0010%\u001a\u00020\tH\u0002¢\u0006\u0004\b%\u0010\u001eJ\u001d\u0010*\u001a\u00020)2\u0006\u0010&\u001a\u00020\t2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b*\u0010+J\u0015\u0010.\u001a\u00020)2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\tH\u0007¢\u0006\u0004\b0\u0010\u001eJ1\u00106\u001a\u00020)2\u0006\u00102\u001a\u0002012\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020)032\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b6\u00107J\u001d\u00109\u001a\u00020)2\u0006\u00102\u001a\u0002082\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020)¢\u0006\u0004\b;\u0010<J\u001f\u0010A\u001a\u00020)2\u0006\u0010>\u001a\u00020=2\b\u0010@\u001a\u0004\u0018\u00010?¢\u0006\u0004\bA\u0010BJ\r\u0010C\u001a\u00020)¢\u0006\u0004\bC\u0010<J)\u0010E\u001a\u00020)2\u0006\u0010>\u001a\u00020=2\b\u0010D\u001a\u0004\u0018\u00010?2\b\u0010@\u001a\u0004\u0018\u00010?¢\u0006\u0004\bE\u0010FR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010\u001eR\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u001d\u0010e\u001a\b\u0012\u0004\u0012\u00020,0`8\u0006¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR#\u0010j\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020g0f0`8\u0006¢\u0006\f\n\u0004\bh\u0010b\u001a\u0004\bi\u0010dR\u001d\u0010l\u001a\b\u0012\u0004\u0012\u00020\t0`8\u0006¢\u0006\f\n\u0004\bk\u0010b\u001a\u0004\bl\u0010dR\u0014\u0010p\u001a\u00020m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR!\u0010v\u001a\u00020q8@X\u0081\u0084\u0002¢\u0006\u0012\n\u0004\br\u0010P\u0012\u0004\bu\u0010<\u001a\u0004\bs\u0010tR\u001d\u0010|\u001a\b\u0012\u0004\u0012\u0002010w8\u0006¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{R\u001b\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u0002080}8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007f¨\u0006\u0081\u0001"}, m122960d2 = {"Ljp2/d;", "Landroidx/lifecycle/d1;", "Lfp2/m2;", "typeaheadData", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/TypeAheadRepository;", "suggestionRepo", "Lkotlin/Lazy;", "Lqp2/e;", "googlePlacesRepository", "", "supportPlayback", "Lie/v0;", "typeaheadInfo", "Ltz2/o;", "experimentProvider", "Lfp2/y1;", "stringComposer", "Ltz2/v;", "tracking", "Ltz2/u;", "telemetryProvider", "<init>", "(Lfp2/m2;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/TypeAheadRepository;Lkotlin/Lazy;ZLie/v0;Ltz2/o;Lfp2/y1;Ltz2/v;Ltz2/u;)V", "Ln10/e0;", "q3", "()Ln10/e0;", "Ln10/a0;", "p3", "()Ln10/a0;", "C3", "()Z", "E3", "x3", "w3", "z3", "y3", "v3", "B3", "firstCall", "Landroid/content/res/Resources;", "resources", "", "t3", "(ZLandroid/content/res/Resources;)V", "", "inputText", "onInputChanged", "(Ljava/lang/String;)V", "A3", "Lod3/c;", "typeaheadItem", "Lkotlin/Function1;", "Lfp2/l2;", "eventHandler", "onItemClick", "(Lod3/c;Lkotlin/jvm/functions/Function1;Landroid/content/res/Resources;)V", "Lef3/c;", "D3", "(Lef3/c;Landroid/content/res/Resources;)V", "H3", "()V", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "suggestionV4", "", "position", "J3", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Ljava/lang/Integer;)V", "G3", "suggestionsListSize", "I3", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Ljava/lang/Integer;Ljava/lang/Integer;)V", "d", "Lfp2/m2;", "u3", "()Lfp2/m2;", "e", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/TypeAheadRepository;", "getSuggestionRepo", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/TypeAheadRepository;", PhoneLaunchActivity.TAG, "Lkotlin/Lazy;", "getGooglePlacesRepository", "()Lkotlin/Lazy;", "g", "Z", "getSupportPlayback", "h", "Lie/v0;", "i", "Ltz2/o;", "j", "Lfp2/y1;", "k", "Ltz2/v;", "l", "Ltz2/u;", "Ln0/i1;", "m", "Ln0/i1;", "getInputValue", "()Ln0/i1;", "inputValue", "", "Lef3/d;", "n", "getDefaultItems", "defaultItems", "o", "isGoogle", "Lfp2/x1;", "p", "Lfp2/x1;", "tracker", "Ljp2/a;", "q", "s3", "()Ljp2/a;", "getSuggestionManagerV4$search_tools_productionRelease$annotations", "suggestionManagerV4", "Ly0/v;", "r", "Ly0/v;", "r3", "()Ly0/v;", "prefilledSelectedItems", "", "s", "Ljava/util/List;", "removedItems", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jp2.d */
/* loaded from: classes2.dex */
public final class C37754d extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final TypeaheadData typeaheadData;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final TypeAheadRepository suggestionRepo;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Lazy<C62891e> googlePlacesRepository;

    /* renamed from: g, reason: from kotlin metadata */
    public final boolean supportPlayback;

    /* renamed from: h, reason: from kotlin metadata */
    public final TypeaheadInfo typeaheadInfo;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final AbstractC74583o experimentProvider;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final C27808y1 stringComposer;

    /* renamed from: k, reason: from kotlin metadata */
    public final InterfaceC74590v tracking;

    /* renamed from: l, reason: from kotlin metadata */
    public final InterfaceC74589u telemetryProvider;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<String> inputValue;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<List<EGDSTeamTypeaheadCustomList>> defaultItems;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> isGoogle;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final C27805x1 tracker;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Lazy suggestionManagerV4;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final SnapshotStateList<InterfaceC57374c> prefilledSelectedItems;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC24699c> removedItems;

    public /* synthetic */ C37754d(TypeaheadData typeaheadData, TypeAheadRepository typeAheadRepository, Lazy lazy, boolean z14, TypeaheadInfo typeaheadInfo, AbstractC74583o abstractC74583o, C27808y1 c27808y1, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeaheadData, typeAheadRepository, lazy, z14, (i14 & 16) != 0 ? null : typeaheadInfo, abstractC74583o, (i14 & 64) != 0 ? new C27808y1() : c27808y1, (i14 & 128) != 0 ? null : interfaceC74590v, (i14 & 256) != 0 ? null : interfaceC74589u);
    }

    /* renamed from: F3 */
    public static final C37751a m113051F3(C37754d c37754d) {
        Integer debounceRate;
        TypeaheadInfoFragment typeaheadInfoFragmentM113053q3 = c37754d.m113053q3();
        SearchLocationFragment searchLocationFragmentM113063p3 = c37754d.m113063p3();
        boolean zM113054A3 = c37754d.m113054A3();
        boolean zM113072z3 = c37754d.m113072z3();
        boolean zM113058E3 = c37754d.m113058E3();
        boolean zM113054A32 = c37754d.m113054A3();
        boolean zM113071y3 = c37754d.m113071y3();
        boolean zM113068v3 = c37754d.m113068v3();
        boolean zM113070x3 = c37754d.m113070x3();
        boolean isBasicTravelerSelector = c37754d.typeaheadData.getIsBasicTravelerSelector();
        EgdsSearchFormLocationField locationField = c37754d.typeaheadData.getLocationField();
        return new C37751a(new TypeaheadConfigurationV4(typeaheadInfoFragmentM113053q3, searchLocationFragmentM113063p3, zM113054A3, zM113072z3, zM113058E3, zM113054A32, zM113071y3, zM113068v3, zM113070x3, isBasicTravelerSelector, (locationField == null || (debounceRate = locationField.getDebounceRate()) == null) ? 0L : debounceRate.intValue(), true, c37754d.m113054A3() || c37754d.m113069w3(), c37754d.m113054A3()), c37754d.suggestionRepo, c37754d.stringComposer, c37754d.tracking, c37754d.telemetryProvider);
    }

    /* renamed from: q3 */
    private final TypeaheadInfoFragment m113053q3() {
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

    /* renamed from: A3 */
    public final boolean m113054A3() {
        TypeaheadInfoFragment typeaheadInfoFragment = this.typeaheadData.getTypeaheadInfoFragment();
        return Intrinsics.m123810e(typeaheadInfoFragment != null ? typeaheadInfoFragment.getLineOfBusiness() : null, "HOTELS");
    }

    /* renamed from: B3 */
    public final boolean m113055B3() {
        if (m113071y3()) {
            return true;
        }
        TypeaheadInfoFragment typeaheadInfoFragment = this.typeaheadData.getTypeaheadInfoFragment();
        if (Intrinsics.m123810e(typeaheadInfoFragment != null ? typeaheadInfoFragment.getLineOfBusiness() : null, Analytics.CARS_LOB)) {
            return true;
        }
        TypeaheadInfoFragment typeaheadInfoFragment2 = this.typeaheadData.getTypeaheadInfoFragment();
        if (Intrinsics.m123810e(typeaheadInfoFragment2 != null ? typeaheadInfoFragment2.getLineOfBusiness() : null, Constants.PACKAGES_LOB_SURVEY)) {
            return true;
        }
        TypeaheadInfoFragment typeaheadInfoFragment3 = this.typeaheadData.getTypeaheadInfoFragment();
        return Intrinsics.m123810e(typeaheadInfoFragment3 != null ? typeaheadInfoFragment3.getLineOfBusiness() : null, "ACTIVITIES");
    }

    /* renamed from: C3 */
    public final boolean m113056C3() {
        return m113054A3() && (this.typeaheadData.getIsPopularDestinationsOn() || this.experimentProvider.resolveExperimentAndLog(EnumC78671a.f322361A.getId()).isVariant1());
    }

    /* renamed from: D3 */
    public final void m113057D3(@NotNull InterfaceC24699c typeaheadItem, @NotNull Resources resources) throws Resources.NotFoundException {
        Object next;
        Intrinsics.checkNotNullParameter(typeaheadItem, "typeaheadItem");
        Intrinsics.checkNotNullParameter(resources, "resources");
        String strM113029q = m113065s3().m113029q(resources);
        Iterator<T> it = this.typeaheadData.m82738s().getValue().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.m123810e(((EGDSTeamTypeaheadCustomList) next).getListTitle(), strM113029q)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        EGDSTeamTypeaheadCustomList eGDSTeamTypeaheadCustomList = (EGDSTeamTypeaheadCustomList) next;
        List<EGDSTeamTypeaheadCustomListItem> listM73057f = eGDSTeamTypeaheadCustomList != null ? eGDSTeamTypeaheadCustomList.m73057f() : null;
        List<EGDSTeamTypeaheadCustomList> value = this.typeaheadData.m82738s().getValue();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(value, 10));
        for (EGDSTeamTypeaheadCustomList eGDSTeamTypeaheadCustomList2 : value) {
            List<EGDSTeamTypeaheadCustomListItem> listM73057f2 = eGDSTeamTypeaheadCustomList2.m73057f();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listM73057f2) {
                if (!Intrinsics.m123810e((EGDSTeamTypeaheadCustomListItem) obj, typeaheadItem)) {
                    arrayList2.add(obj);
                }
            }
            arrayList.add((arrayList2.isEmpty() && eGDSTeamTypeaheadCustomList2.m73057f().size() == 1) ? null : EGDSTeamTypeaheadCustomList.m73052b(eGDSTeamTypeaheadCustomList2, null, arrayList2, 0, null, null, 29, null));
        }
        List<EGDSTeamTypeaheadCustomList> listS0 = CollectionsKt.m123355s0(arrayList);
        this.typeaheadData.m82738s().setValue(listS0);
        this.defaultItems.setValue(listS0);
        this.removedItems.add(typeaheadItem);
        Pair<SuggestionV4, Integer> pairM113026n = m113065s3().m113026n(C73824t.m232875g(typeaheadItem), this.typeaheadData.getDateFormat(), resources);
        SuggestionV4 suggestionV4M122967a = pairM113026n.m122967a();
        m113061I3(suggestionV4M122967a, listM73057f != null ? Integer.valueOf(listM73057f.size()) : null, pairM113026n.m122968b());
        C37751a c37751aM113065s3 = m113065s3();
        String gaiaId = suggestionV4M122967a.getGaiaId();
        if (gaiaId == null) {
            gaiaId = "";
        }
        c37751aM113065s3.m113024l(C41062e.m123518e(gaiaId), this.typeaheadData, C4089e1.m18680a(this));
    }

    /* renamed from: E3 */
    public final boolean m113058E3() {
        return this.typeaheadData.getIsSearchFormCalledFromHome() && m113056C3();
    }

    /* renamed from: G3 */
    public final void m113059G3() {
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

    /* renamed from: H3 */
    public final void m113060H3() {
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

    /* renamed from: I3 */
    public final void m113061I3(@NotNull SuggestionV4 suggestionV4, Integer suggestionsListSize, Integer position) {
        Intrinsics.checkNotNullParameter(suggestionV4, "suggestionV4");
        C27805x1 c27805x1 = this.tracker;
        TypeaheadInfoFragment typeaheadInfoFragment = this.typeaheadData.getTypeaheadInfoFragment();
        String strValueOf = String.valueOf(typeaheadInfoFragment != null ? typeaheadInfoFragment.getClient() : null);
        TypeaheadInfoFragment typeaheadInfoFragment2 = this.typeaheadData.getTypeaheadInfoFragment();
        c27805x1.m82908g(strValueOf, String.valueOf(typeaheadInfoFragment2 != null ? typeaheadInfoFragment2.getLineOfBusiness() : null), suggestionV4, suggestionsListSize, position);
    }

    /* renamed from: J3 */
    public final void m113062J3(@NotNull SuggestionV4 suggestionV4, Integer position) {
        SearchLocationFragment.Analytics analytics;
        SearchLocationAnalyticsFragment searchLocationAnalyticsFragment;
        Intrinsics.checkNotNullParameter(suggestionV4, "suggestionV4");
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
        c27805x1.m82909h(strValueOf, strValueOf2, isDestination, itemSelected, this.inputValue.getValue(), suggestionV4, position);
    }

    @NotNull
    public final InterfaceC53449i1<List<EGDSTeamTypeaheadCustomList>> getDefaultItems() {
        return this.defaultItems;
    }

    @NotNull
    public final InterfaceC53449i1<String> getInputValue() {
        return this.inputValue;
    }

    @NotNull
    public final InterfaceC53449i1<Boolean> isGoogle() {
        return this.isGoogle;
    }

    public final void onInputChanged(@NotNull String inputText) {
        Intrinsics.checkNotNullParameter(inputText, "inputText");
        this.inputValue.setValue(inputText);
    }

    public final void onItemClick(@NotNull InterfaceC57374c typeaheadItem, @NotNull Function1<? super AbstractC27767l2, Unit> eventHandler, @NotNull Resources resources) {
        Intrinsics.checkNotNullParameter(typeaheadItem, "typeaheadItem");
        Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Pair<SuggestionV4, Integer> pairM113026n = m113065s3().m113026n(typeaheadItem, this.typeaheadData.getDateFormat(), resources);
        SuggestionV4 suggestionV4M122967a = pairM113026n.m122967a();
        Integer numM122968b = pairM113026n.m122968b();
        m113065s3().m113016H(suggestionV4M122967a, numM122968b);
        m113062J3(suggestionV4M122967a, numM122968b);
        SuggestionV4 suggestionV4Copy$default = SuggestionV4.copy$default(suggestionV4M122967a, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, m113065s3().m113025m(suggestionV4M122967a, typeaheadItem), null, 98303, null);
        eventHandler.invoke(new AbstractC27767l2.a(suggestionV4Copy$default));
        RegionNames regionNames = suggestionV4Copy$default.getRegionNames();
        String primaryDisplayName = regionNames != null ? regionNames.getPrimaryDisplayName() : null;
        if (primaryDisplayName == null) {
            primaryDisplayName = "";
        }
        onInputChanged(primaryDisplayName);
    }

    /* renamed from: p3 */
    public final SearchLocationFragment m113063p3() {
        SearchLocationFragment searchLocation = this.typeaheadData.getSearchLocation();
        return searchLocation == null ? new SearchLocationFragment(null, null) : searchLocation;
    }

    @NotNull
    /* renamed from: r3 */
    public final SnapshotStateList<InterfaceC57374c> m113064r3() {
        return this.prefilledSelectedItems;
    }

    @NotNull
    /* renamed from: s3 */
    public final C37751a m113065s3() {
        return (C37751a) this.suggestionManagerV4.getValue();
    }

    /* renamed from: t3 */
    public final void m113066t3(boolean firstCall, @NotNull Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        m113065s3().m113034v(this.inputValue.getValue(), this.typeaheadData, this.defaultItems, C4089e1.m18680a(this), this.isGoogle, this.googlePlacesRepository, this.supportPlayback, firstCall, resources, this.removedItems);
    }

    @NotNull
    /* renamed from: u3, reason: from getter */
    public final TypeaheadData getTypeaheadData() {
        return this.typeaheadData;
    }

    /* renamed from: v3 */
    public final boolean m113068v3() {
        TypeaheadInfoFragment typeaheadInfoFragment = this.typeaheadData.getTypeaheadInfoFragment();
        return Intrinsics.m123810e(typeaheadInfoFragment != null ? typeaheadInfoFragment.getLineOfBusiness() : null, Analytics.CARS_LOB);
    }

    /* renamed from: w3 */
    public final boolean m113069w3() {
        return m113055B3() && this.experimentProvider.resolveExperimentAndLog(EnumC78671a.f322521h.getId()).isVariant1();
    }

    /* renamed from: x3 */
    public final boolean m113070x3() {
        return m113054A3() && this.experimentProvider.resolveExperimentAndLog(EnumC78671a.f322366B.getId()).isVariant1();
    }

    /* renamed from: y3 */
    public final boolean m113071y3() {
        TypeaheadInfoFragment typeaheadInfoFragment = this.typeaheadData.getTypeaheadInfoFragment();
        return Intrinsics.m123810e(typeaheadInfoFragment != null ? typeaheadInfoFragment.getLineOfBusiness() : null, "FLIGHTS");
    }

    /* renamed from: z3 */
    public final boolean m113072z3() {
        return m113054A3() && !this.typeaheadData.getIsRecentSearchesWithNights();
    }

    public C37754d(@NotNull TypeaheadData typeaheadData, @NotNull TypeAheadRepository suggestionRepo, @NotNull Lazy<C62891e> googlePlacesRepository, boolean z14, TypeaheadInfo typeaheadInfo, @NotNull AbstractC74583o experimentProvider, @NotNull C27808y1 stringComposer, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u) {
        List listM123527n;
        Intrinsics.checkNotNullParameter(typeaheadData, "typeaheadData");
        Intrinsics.checkNotNullParameter(suggestionRepo, "suggestionRepo");
        Intrinsics.checkNotNullParameter(googlePlacesRepository, "googlePlacesRepository");
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        Intrinsics.checkNotNullParameter(stringComposer, "stringComposer");
        this.typeaheadData = typeaheadData;
        this.suggestionRepo = suggestionRepo;
        this.googlePlacesRepository = googlePlacesRepository;
        this.supportPlayback = z14;
        this.typeaheadInfo = typeaheadInfo;
        this.experimentProvider = experimentProvider;
        this.stringComposer = stringComposer;
        this.tracking = interfaceC74590v;
        this.telemetryProvider = interfaceC74589u;
        this.inputValue = C53513x2.m167685f(typeaheadData.getInputValue(), null, 2, null);
        this.defaultItems = C53513x2.m167685f(C41063f.m123527n(), null, 2, null);
        this.isGoogle = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
        this.tracker = new C27805x1(interfaceC74590v);
        this.suggestionManagerV4 = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: jp2.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C37754d.m113051F3(this.f144976d);
            }
        });
        SnapshotStateList<InterfaceC57374c> snapshotStateListM167619f = C53493s2.m167619f();
        this.prefilledSelectedItems = snapshotStateListM167619f;
        this.removedItems = new ArrayList();
        List<EgdsSearchFormSelectedLocation> listM82730k = typeaheadData.m82730k();
        if (listM82730k != null) {
            List<EgdsSearchFormSelectedLocation> list = listM82730k;
            listM123527n = new ArrayList<>(C41064g.m123540y(list, 10));
            for (EgdsSearchFormSelectedLocation egdsSearchFormSelectedLocation : list) {
                listM123527n.add(new EGDSTypeaheadListItem(egdsSearchFormSelectedLocation.getText(), egdsSearchFormSelectedLocation.getValue(), null, 4, null));
            }
        } else {
            listM123527n = C41063f.m123527n();
        }
        snapshotStateListM167619f.addAll(listM123527n);
    }
}
