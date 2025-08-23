package com.expedia.packages.psr.sortAndFilter.p133vm;

import androidx.view.C4089e1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import br2.InterfaceC6925j;
import com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel;
import com.expedia.bookings.androidcommon.navigation.NavigationSource;
import com.expedia.packages.common.BaseViewModel;
import com.expedia.packages.psr.search.shared.PSRSortAndFilterSharedStateHandler;
import com.expedia.packages.psr.sortAndFilter.tracking.PSRSortAndFilterTracking;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import du3.C23268a;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ProductShoppingCriteriaInput;
import md0.PropertySearchCriteriaInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingSortAndFilters;
import p813zj.ShoppingTextInputField;
import vt3.C78332b;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: PSRSortAndFilterViewModel.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u00016B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ5\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0014H\u0016¢\u0006\u0004\b!\u0010\u001dJ\u0017\u0010$\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010&R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b(\u0010)R\u001f\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\"\u00100\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010/8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020\u00140/8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00103¨\u00067"}, m122960d2 = {"Lcom/expedia/packages/psr/sortAndFilter/vm/PSRSortAndFilterViewModel;", "Lcom/expedia/packages/common/BaseViewModel;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterSharedUIViewModel;", "Lcom/expedia/packages/psr/search/shared/PSRSortAndFilterSharedStateHandler;", "sharedStateHandler", "Lcom/expedia/packages/psr/sortAndFilter/tracking/PSRSortAndFilterTracking;", "trackingProvider", "<init>", "(Lcom/expedia/packages/psr/search/shared/PSRSortAndFilterSharedStateHandler;Lcom/expedia/packages/psr/sortAndFilter/tracking/PSRSortAndFilterTracking;)V", "", Element.JSON_PROPERTY_KEY, "Lmd0/t93;", "selectedValueInput", "", "data", "", "updateSelectedInput", "(Ljava/lang/String;Lmd0/t93;Ljava/util/List;)Ljava/util/List;", "Lmd0/ge3;", "newSearchCriteria", "", "filtersApplied", "(Lmd0/ge3;)V", "Lzj/cb;", "getSortAndFilters", "()Lzj/cb;", "getSearchCriteria", "()Lmd0/ge3;", "trackFilterPageLoad", "()V", "", "isSortAndFilterSharedUIEnabled", "()Z", "navigateBack", "Lzj/wb;", "field", "onSuggestionSelected", "(Lzj/wb;)V", "Lcom/expedia/packages/psr/search/shared/PSRSortAndFilterSharedStateHandler;", "Lcom/expedia/packages/psr/sortAndFilter/tracking/PSRSortAndFilterTracking;", "getTrackingProvider", "()Lcom/expedia/packages/psr/sortAndFilter/tracking/PSRSortAndFilterTracking;", "Law3/e0;", "textInput", "Law3/e0;", "getTextInput", "()Law3/e0;", "Lvt3/b;", "doneClicked", "Lvt3/b;", "getDoneClicked", "()Lvt3/b;", "getNavigationBackPressed", "navigationBackPressed", "PSRFilterConstants", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PSRSortAndFilterViewModel extends BaseViewModel implements SortAndFilterSharedUIViewModel {
    public static final int $stable = 8;
    private final C78332b<Unit> doneClicked;

    @NotNull
    private final PSRSortAndFilterSharedStateHandler sharedStateHandler;

    @NotNull
    private final InterfaceC5597e0<ShoppingTextInputField> textInput;

    @NotNull
    private final PSRSortAndFilterTracking trackingProvider;

    /* compiled from: PSRSortAndFilterViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/packages/psr/sortAndFilter/vm/PSRSortAndFilterViewModel$PSRFilterConstants;", "", "<init>", "()V", "HOTEL_NAME_FILTER", "", "HOTEL_ID_FILTER", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class PSRFilterConstants {
        public static final int $stable = 0;

        @NotNull
        public static final String HOTEL_ID_FILTER = "pinnedPropertyId";

        @NotNull
        public static final String HOTEL_NAME_FILTER = "lodging:property_name";

        @NotNull
        public static final PSRFilterConstants INSTANCE = new PSRFilterConstants();

        private PSRFilterConstants() {
        }
    }

    /* compiled from: PSRSortAndFilterViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.psr.sortAndFilter.vm.PSRSortAndFilterViewModel$onSuggestionSelected$1", m123675f = "PSRSortAndFilterViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.psr.sortAndFilter.vm.PSRSortAndFilterViewModel$onSuggestionSelected$1 */
    public static final class C168491 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ ShoppingTextInputField $field;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C168491(ShoppingTextInputField shoppingTextInputField, Continuation<? super C168491> continuation) {
            super(2, continuation);
            this.$field = shoppingTextInputField;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PSRSortAndFilterViewModel.this.new C168491(this.$field, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            PSRSortAndFilterViewModel.this.getTextInput().mo25601h(this.$field);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C168491) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public PSRSortAndFilterViewModel(@NotNull PSRSortAndFilterSharedStateHandler sharedStateHandler, @NotNull PSRSortAndFilterTracking trackingProvider) {
        Intrinsics.checkNotNullParameter(sharedStateHandler, "sharedStateHandler");
        Intrinsics.checkNotNullParameter(trackingProvider, "trackingProvider");
        this.sharedStateHandler = sharedStateHandler;
        this.trackingProvider = trackingProvider;
        this.textInput = C5629u0.m25784a(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean filtersApplied$lambda$5$lambda$4$lambda$2(SelectedValueInput it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.m123810e(it.getId(), PSRFilterConstants.HOTEL_ID_FILTER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean filtersApplied$lambda$5$lambda$4$lambda$3(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean filtersApplied$lambda$8$lambda$6(SelectedValueInput it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.m123810e(it.getId(), PSRFilterConstants.HOTEL_ID_FILTER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean filtersApplied$lambda$8$lambda$7(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    private final List<SelectedValueInput> updateSelectedInput(String key, SelectedValueInput selectedValueInput, List<SelectedValueInput> data) {
        if (data != null) {
            Iterator<SelectedValueInput> it = data.iterator();
            int i14 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i14 = -1;
                    break;
                }
                if (Intrinsics.m123810e(it.next().getId(), key)) {
                    break;
                }
                i14++;
            }
            if (i14 == -1) {
                data.add(selectedValueInput);
            } else {
                data.set(i14, selectedValueInput);
            }
        }
        List<SelectedValueInput> listQ1 = data != null ? CollectionsKt.m123352q1(data) : null;
        return listQ1 == null ? C41063f.m123527n() : listQ1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d3  */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [T] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [T] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.List] */
    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void filtersApplied(md0.ShoppingSearchCriteriaInput r11) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.packages.psr.sortAndFilter.p133vm.PSRSortAndFilterViewModel.filtersApplied(md0.ge3):void");
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public C78332b<Unit> getDoneClicked() {
        return this.doneClicked;
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public InterfaceC6925j getDynamicFooterProvider() {
        return SortAndFilterSharedUIViewModel.DefaultImpls.getDynamicFooterProvider(this);
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    @NotNull
    public C78332b<Unit> getNavigationBackPressed() {
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        return c78332bM246056c;
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public ProductShoppingCriteriaInput getProductShoppingSearchCriteriaInput() {
        return SortAndFilterSharedUIViewModel.DefaultImpls.getProductShoppingSearchCriteriaInput(this);
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public PropertySearchCriteriaInput getPropertySearchCriteriaInput() {
        return SortAndFilterSharedUIViewModel.DefaultImpls.getPropertySearchCriteriaInput(this);
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    @NotNull
    public ShoppingSearchCriteriaInput getSearchCriteria() {
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = this.sharedStateHandler.getViewState().getValue().getShoppingSearchCriteriaInput();
        return shoppingSearchCriteriaInput == null ? new ShoppingSearchCriteriaInput(null, null, null, null, null, 31, null) : shoppingSearchCriteriaInput;
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public ShoppingSortAndFilters getSortAndFilters() {
        return this.sharedStateHandler.getViewState().getValue().getSortAndFilters();
    }

    @NotNull
    public final InterfaceC5597e0<ShoppingTextInputField> getTextInput() {
        return this.textInput;
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public boolean isSortAndFilterSharedUIEnabled() {
        return true;
    }

    public final void onSuggestionSelected(ShoppingTextInputField field) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C168491(field, null), 3, null);
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public void setNavigationSource(@NotNull NavigationSource navigationSource) {
        SortAndFilterSharedUIViewModel.DefaultImpls.setNavigationSource(this, navigationSource);
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public void trackFilterPageLoad() {
        getTrackingProvider().trackSortAndFilterPageLoad(getSortAndFilters());
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    @NotNull
    public PSRSortAndFilterTracking getTrackingProvider() {
        return this.trackingProvider;
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public void navigateBack() {
    }
}
