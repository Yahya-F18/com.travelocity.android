package px1;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.p063eg.shareduicomponents.dealdiscovery.searchForm.data.typeahead.DealsTypeaheadConfiguration;
import com.p063eg.shareduicomponents.dealdiscovery.searchForm.data.typeahead.DealsTypeaheadData;
import com.p063eg.shareduicomponents.dealdiscovery.searchForm.data.typeahead.DealsTypeaheadSuggestionManager;
import com.p063eg.shareduicomponents.dealdiscovery.searchForm.data.typeahead.Suggestion;
import gx1.C31005c;
import java.util.ArrayList;
import java.util.List;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lx1.AbstractC45586a;
import n10.EgdsSearchFormLocationField;
import n10.OpenTypeaheadActionFragment;
import n10.TypeaheadInfoFragment;
import od3.EGDSTypeaheadList;
import od3.InterfaceC57374c;
import org.jetbrains.annotations.NotNull;

/* compiled from: DealsTypeaheadViewModel.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000b0\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000e0(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R<\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0.0(2\u0012\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0.0(8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b1\u0010*\u001a\u0004\b2\u0010,R0\u00105\u001a\b\u0012\u0004\u0012\u00020\u00060(2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00060(8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b4\u0010*\u001a\u0004\b5\u0010,R!\u0010=\u001a\u0002068FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b7\u00108\u0012\u0004\b;\u0010<\u001a\u0004\b9\u0010:R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00120>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006B"}, m122960d2 = {"Lpx1/b;", "Landroidx/lifecycle/d1;", "Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/DealsTypeaheadData;", "typeaheadData", "Lgx1/c;", "suggestionRepo", "", "supportPlayback", "<init>", "(Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/DealsTypeaheadData;Lgx1/c;Z)V", "firstCall", "", "s3", "(Z)V", "", "inputText", "onInputChanged", "(Ljava/lang/String;)V", "Lod3/c;", "typeaheadItem", "Lkotlin/Function1;", "Llx1/a;", "eventHandler", "u3", "(Lod3/c;Lkotlin/jvm/functions/Function1;)V", "Ln10/e0;", "r3", "()Ln10/e0;", "d", "Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/DealsTypeaheadData;", "t3", "()Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/DealsTypeaheadData;", "e", "Lgx1/c;", "getSuggestionRepo", "()Lgx1/c;", PhoneLaunchActivity.TAG, "Z", "getSupportPlayback", "()Z", "Ln0/i1;", "g", "Ln0/i1;", "getInputValue", "()Ln0/i1;", "inputValue", "", "Lod3/d;", "value", "h", "getDefaultItems", "defaultItems", "i", "isGoogle", "Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/DealsTypeaheadSuggestionManager;", "j", "Lkotlin/Lazy;", "q3", "()Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/DealsTypeaheadSuggestionManager;", "getDealsTypeaheadSuggestionManager$annotations", "()V", "dealsTypeaheadSuggestionManager", "", "k", "Ljava/util/List;", "removedItems", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: px1.b */
/* loaded from: classes18.dex */
public final class C61537b extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final DealsTypeaheadData typeaheadData;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C31005c suggestionRepo;

    /* renamed from: f, reason: from kotlin metadata */
    public final boolean supportPlayback;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<String> inputValue;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public InterfaceC53449i1<List<EGDSTypeaheadList>> defaultItems;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public InterfaceC53449i1<Boolean> isGoogle;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy dealsTypeaheadSuggestionManager;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC57374c> removedItems;

    public C61537b(@NotNull DealsTypeaheadData typeaheadData, @NotNull C31005c suggestionRepo, boolean z14) {
        Intrinsics.checkNotNullParameter(typeaheadData, "typeaheadData");
        Intrinsics.checkNotNullParameter(suggestionRepo, "suggestionRepo");
        this.typeaheadData = typeaheadData;
        this.suggestionRepo = suggestionRepo;
        this.supportPlayback = z14;
        this.inputValue = C53513x2.m167685f(typeaheadData.getInputValue(), null, 2, null);
        this.defaultItems = C53513x2.m167685f(C41063f.m123527n(), null, 2, null);
        this.isGoogle = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
        this.dealsTypeaheadSuggestionManager = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: px1.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C61537b.m192152p3(this.f244670d);
            }
        });
        this.removedItems = new ArrayList();
    }

    /* renamed from: p3 */
    public static final DealsTypeaheadSuggestionManager m192152p3(C61537b c61537b) {
        Integer debounceRate;
        TypeaheadInfoFragment typeaheadInfoFragmentM192154r3 = c61537b.m192154r3();
        EgdsSearchFormLocationField locationField = c61537b.typeaheadData.getLocationField();
        return new DealsTypeaheadSuggestionManager(new DealsTypeaheadConfiguration(typeaheadInfoFragmentM192154r3, null, false, false, false, false, false, true, false, false, false, true, (locationField == null || (debounceRate = locationField.getDebounceRate()) == null) ? 0L : debounceRate.intValue(), true, false, false, 2, null), c61537b.suggestionRepo);
    }

    @NotNull
    public final InterfaceC53449i1<List<EGDSTypeaheadList>> getDefaultItems() {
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

    @NotNull
    /* renamed from: q3 */
    public final DealsTypeaheadSuggestionManager m192153q3() {
        return (DealsTypeaheadSuggestionManager) this.dealsTypeaheadSuggestionManager.getValue();
    }

    /* renamed from: r3 */
    public final TypeaheadInfoFragment m192154r3() {
        EgdsSearchFormLocationField.Action action;
        OpenTypeaheadActionFragment.Info info;
        EgdsSearchFormLocationField locationField = this.typeaheadData.getLocationField();
        if (locationField != null && (action = locationField.getAction()) != null) {
            OpenTypeaheadActionFragment openTypeaheadActionFragment = action.getOpenTypeaheadActionFragment();
            TypeaheadInfoFragment typeaheadInfoFragment = (openTypeaheadActionFragment == null || (info = openTypeaheadActionFragment.getInfo()) == null) ? null : info.getTypeaheadInfoFragment();
            if (typeaheadInfoFragment != null) {
                return typeaheadInfoFragment;
            }
        }
        return new TypeaheadInfoFragment(null, true, "FLIGHTS", 10, null, false, 1, null, "nearby_airport|ta_hierarchy|consistent_display", null);
    }

    /* renamed from: s3 */
    public final void m192155s3(boolean firstCall) {
        m192153q3().getSuggestionsV4(this.inputValue.getValue(), this.typeaheadData, this.defaultItems, C4089e1.m18680a(this), this.isGoogle, this.supportPlayback, firstCall, this.removedItems);
    }

    @NotNull
    /* renamed from: t3, reason: from getter */
    public final DealsTypeaheadData getTypeaheadData() {
        return this.typeaheadData;
    }

    /* renamed from: u3 */
    public final void m192157u3(@NotNull InterfaceC57374c typeaheadItem, @NotNull Function1<? super AbstractC45586a, Unit> eventHandler) {
        Intrinsics.checkNotNullParameter(typeaheadItem, "typeaheadItem");
        Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
        Suggestion suggestionFindSelectedSuggestionsV4 = m192153q3().findSelectedSuggestionsV4(typeaheadItem);
        eventHandler.invoke(new AbstractC45586a.a(Suggestion.copy$default(suggestionFindSelectedSuggestionsV4, null, null, null, null, null, null, null, null, null, null, null, m192153q3().findPopularFilter(suggestionFindSelectedSuggestionsV4, typeaheadItem), 2047, null)));
    }
}
