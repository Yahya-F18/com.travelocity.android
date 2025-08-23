package com.expedia.bookings.androidcommon.filters.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4126q;
import androidx.view.C4124p0;
import androidx.view.C4151y;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import br2.InterfaceC6925j;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.filters.adapter.ShoppingCompositeFilterAdapterKt;
import com.expedia.bookings.androidcommon.filters.utils.FilterExtensionsKt;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterAction;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterAnalytics;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterOptions;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterSearchSuggestionViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.SelectedSuggestion;
import com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.TextInputFilterOptions;
import com.expedia.bookings.androidcommon.filters.widget.SortAndFilterView;
import com.expedia.bookings.androidcommon.navigation.NavigationSource;
import com.expedia.bookings.androidcommon.navigation.NavigationSourceProvider;
import com.expedia.bookings.androidcommon.search.suggestion.SearchSuggestionFragment;
import com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.FragmentBackPress;
import com.expedia.bookings.androidcommon.utils.suggestion.SearchSuggestion;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.util.Optional;
import com.google.android.material.bottomsheet.C18874b;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import du3.C23268a;
import hz2.C33416e;
import ie.TypeaheadInfo;
import kotlin.C53493s2;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.PropertySearchCriteriaInput;
import md0.ShoppingSearchCriteriaInput;
import md0.oe3;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p813zj.ShoppingSortAndFilterAction;
import p813zj.ShoppingSortAndFilters;
import p813zj.ShoppingTextInputField;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zq2.AbstractC88319h;
import zq2.C88329j;
import zs3.InterfaceC88517g;

/* compiled from: SortAndFilterFragment.kt */
@Metadata(m122959d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u00072\u000e\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0007H\u0016¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R\"\u0010&\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010-\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u00104\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010;\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R%\u0010C\u001a\u0010\u0012\f\u0012\n B*\u0004\u0018\u00010\u00070\u00070A8\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0014\u0010H\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010K\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010L¨\u0006M"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/activity/SortAndFilterFragment;", "Lcom/expedia/bookings/androidcommon/utils/FragmentBackPress;", "Lcom/google/android/material/bottomsheet/b;", "<init>", "()V", "Landroidx/compose/ui/platform/ComposeView;", "view", "", "createSortAndFilter", "(Landroidx/compose/ui/platform/ComposeView;)V", "Lzj/wb;", "field", "showSearchSuggestionBottomSheet", "(Lzj/wb;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Law3/e0;", "textInput", "setupSearchSuggestionDismissCallBack", "(Law3/e0;)V", "onDestroy", "", "onBackPressed", "()Z", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterViewModel;", "viewModel", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterViewModel;", "getViewModel", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterViewModel;", "setViewModel", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterViewModel;)V", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterViewModel;", "sortAndFilterViewModel", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterViewModel;", "getSortAndFilterViewModel", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterViewModel;", "setSortAndFilterViewModel", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterViewModel;)V", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterSharedUIViewModel;", "sharedUIViewModel", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterSharedUIViewModel;", "getSharedUIViewModel", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterSharedUIViewModel;", "setSharedUIViewModel", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterSharedUIViewModel;)V", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterSearchSuggestionViewModel;", "searchSuggestionViewModel", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterSearchSuggestionViewModel;", "getSearchSuggestionViewModel", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterSearchSuggestionViewModel;", "setSearchSuggestionViewModel", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterSearchSuggestionViewModel;)V", "Lvt3/b;", "kotlin.jvm.PlatformType", "dismissListener", "Lvt3/b;", "getDismissListener", "()Lvt3/b;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Lcom/expedia/bookings/androidcommon/search/suggestion/SearchSuggestionFragment;", "bottomSheet", "Lcom/expedia/bookings/androidcommon/search/suggestion/SearchSuggestionFragment;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SortAndFilterFragment extends C18874b implements FragmentBackPress {
    public static final int $stable = 8;
    private SearchSuggestionFragment bottomSheet;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final C78332b<Unit> dismissListener;
    public FilterSearchSuggestionViewModel searchSuggestionViewModel;
    public SortAndFilterSharedUIViewModel sharedUIViewModel;
    public SortAndFilterViewModel sortAndFilterViewModel;
    public FilterViewModel viewModel;

    public SortAndFilterFragment() {
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.dismissListener = c78332bM246056c;
        this.compositeDisposable = new C83961b();
    }

    private final void createSortAndFilter(ComposeView view) {
        InterfaceC83962c interfaceC83962cSubscribe = getSharedUIViewModel().getNavigationBackPressed().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment.createSortAndFilter.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                Context context = SortAndFilterFragment.this.getContext();
                Activity activity = context instanceof Activity ? (Activity) context : null;
                if (activity != null) {
                    activity.onBackPressed();
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        AppThemeKt.setAppContent(view, C76975c.m241306c(854392596, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment$createSortAndFilter$2$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(854392596, i14, -1, "com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment.createSortAndFilter.<anonymous>.<anonymous> (SortAndFilterFragment.kt:153)");
                }
                final ShoppingSearchCriteriaInput searchCriteria = this.this$0.getSharedUIViewModel().getSearchCriteria();
                final ShoppingSortAndFilters sortAndFilters = this.this$0.getSharedUIViewModel().getSortAndFilters();
                final SortAndFilterFragment sortAndFilterFragment = this.this$0;
                if (searchCriteria != null && sortAndFilters != null) {
                    final InterfaceC5597e0<ShoppingTextInputField> interfaceC5597e0M25784a = C5629u0.m25784a(null);
                    sortAndFilterFragment.setupSearchSuggestionDismissCallBack(interfaceC5597e0M25784a);
                    C33416e.f126056a.m99020b(C76975c.m241308e(-1760444575, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment$createSortAndFilter$2$1$1$1

                        /* compiled from: SortAndFilterFragment.kt */
                        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                        @SourceDebugExtension
                        /* renamed from: com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment$createSortAndFilter$2$1$1$1$1 */
                        public static final class C102461 implements Function2<InterfaceC3048a, Integer, Unit> {
                            final /* synthetic */ ShoppingSearchCriteriaInput $criteria;
                            final /* synthetic */ ShoppingSortAndFilters $sortAndFilter;
                            final /* synthetic */ InterfaceC5597e0<ShoppingTextInputField> $textInput;
                            final /* synthetic */ SortAndFilterFragment this$0;

                            public C102461(InterfaceC5597e0<ShoppingTextInputField> interfaceC5597e0, SortAndFilterFragment sortAndFilterFragment, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, ShoppingSortAndFilters shoppingSortAndFilters) {
                                this.$textInput = interfaceC5597e0;
                                this.this$0 = sortAndFilterFragment;
                                this.$criteria = shoppingSearchCriteriaInput;
                                this.$sortAndFilter = shoppingSortAndFilters;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(SortAndFilterFragment sortAndFilterFragment) {
                                sortAndFilterFragment.getSharedUIViewModel().navigateBack();
                                return Unit.f159932a;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$4$lambda$3(final SortAndFilterFragment sortAndFilterFragment, final AbstractC46506w0 searchCriteria, boolean z14) {
                                Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
                                sortAndFilterFragment.requireActivity().runOnUiThread(
                                /*  JADX ERROR: Method code generation error
                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x000f: INVOKE 
                                      (wrap:androidx.fragment.app.FragmentActivity:0x0006: INVOKE (r1v0 'sortAndFilterFragment' com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment) VIRTUAL call: androidx.fragment.app.Fragment.requireActivity():androidx.fragment.app.FragmentActivity A[MD:():androidx.fragment.app.FragmentActivity (m), WRAPPED] (LINE:7))
                                      (wrap:java.lang.Runnable:0x000c: CONSTRUCTOR 
                                      (r1v0 'sortAndFilterFragment' com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment A[DONT_INLINE])
                                      (r2v0 'searchCriteria' ma.w0 A[DONT_INLINE])
                                     A[MD:(com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment, ma.w0):void (m), WRAPPED] (LINE:13) call: com.expedia.bookings.androidcommon.filters.activity.a.<init>(com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment, ma.w0):void type: CONSTRUCTOR)
                                     VIRTUAL call: android.app.Activity.runOnUiThread(java.lang.Runnable):void A[MD:(java.lang.Runnable):void (c)] (LINE:16) in method: com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment$createSortAndFilter$2$1$1$1.1.invoke$lambda$4$lambda$3(com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment, ma.w0, boolean):kotlin.Unit, file: classes3.dex
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.bookings.androidcommon.filters.activity.a, state: NOT_LOADED
                                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                    	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                    	... 15 more
                                    */
                                /*
                                    java.lang.String r3 = "searchCriteria"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r3)
                                    androidx.fragment.app.FragmentActivity r3 = r1.requireActivity()
                                    com.expedia.bookings.androidcommon.filters.activity.a r0 = new com.expedia.bookings.androidcommon.filters.activity.a
                                    r0.<init>(r1, r2)
                                    r3.runOnUiThread(r0)
                                    kotlin.Unit r1 = kotlin.Unit.f159932a
                                    return r1
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment$createSortAndFilter$2$1$1$1.C102461.invoke$lambda$4$lambda$3(com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment, ma.w0, boolean):kotlin.Unit");
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final void invoke$lambda$4$lambda$3$lambda$2(SortAndFilterFragment sortAndFilterFragment, AbstractC46506w0 abstractC46506w0) {
                                sortAndFilterFragment.getSearchSuggestionViewModel().applyDestination();
                                sortAndFilterFragment.getSharedUIViewModel().filtersApplied((ShoppingSearchCriteriaInput) abstractC46506w0.m146515a());
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$6$lambda$5(SortAndFilterFragment sortAndFilterFragment, InterfaceC5597e0 interfaceC5597e0, ShoppingTextInputField field, AbstractC88319h inputType) {
                                Intrinsics.checkNotNullParameter(field, "field");
                                Intrinsics.checkNotNullParameter(inputType, "inputType");
                                if (Intrinsics.m123810e(inputType, C88329j.f365537a)) {
                                    sortAndFilterFragment.showSearchSuggestionBottomSheet(field);
                                    interfaceC5597e0.setValue(field);
                                }
                                return Unit.f159932a;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                                invoke(interfaceC3048a, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                                    interfaceC3048a.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(-1660415594, i14, -1, "com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment.createSortAndFilter.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SortAndFilterFragment.kt:161)");
                                }
                                InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(this.$textInput, null, interfaceC3048a, 0, 1);
                                InterfaceC6925j dynamicFooterProvider = this.this$0.getSharedUIViewModel().getDynamicFooterProvider();
                                PropertySearchCriteriaInput propertySearchCriteriaInput = this.this$0.getSharedUIViewModel().getPropertySearchCriteriaInput();
                                ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = this.$criteria;
                                ShoppingSortAndFilters shoppingSortAndFilters = this.$sortAndFilter;
                                interfaceC3048a.mo12271u(-488705600);
                                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                                final SortAndFilterFragment sortAndFilterFragment = this.this$0;
                                Object objMo12199O = interfaceC3048a.mo12199O();
                                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O = 
                                    /*  JADX ERROR: Method code generation error
                                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x005e: CONSTRUCTOR (r6v1 'objMo12199O' java.lang.Object) = (r5v0 'sortAndFilterFragment' com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment A[DONT_INLINE]) A[MD:(com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment):void (m)] (LINE:14) call: com.expedia.bookings.androidcommon.filters.activity.b.<init>(com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment):void type: CONSTRUCTOR in method: com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment$createSortAndFilter$2$1$1$1.1.invoke(androidx.compose.runtime.a, int):void, file: classes3.dex
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.bookings.androidcommon.filters.activity.b, state: NOT_LOADED
                                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                                        	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                        	... 25 more
                                        */
                                    /*
                                        this = this;
                                        r2 = r15 & 3
                                        r3 = 2
                                        if (r2 != r3) goto L10
                                        boolean r2 = r14.mo12229d()
                                        if (r2 != 0) goto Lc
                                        goto L10
                                    Lc:
                                        r14.mo12256p()
                                        return
                                    L10:
                                        boolean r2 = androidx.compose.runtime.C3049b.m12463J()
                                        if (r2 == 0) goto L1f
                                        r2 = -1
                                        java.lang.String r3 = "com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment.createSortAndFilter.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SortAndFilterFragment.kt:161)"
                                        r4 = -1660415594(0xffffffff9d081196, float:-1.8008542E-21)
                                        androidx.compose.runtime.C3049b.m12472S(r4, r15, r2, r3)
                                    L1f:
                                        aw3.e0<zj.wb> r1 = r13.$textInput
                                        r2 = 0
                                        r3 = 1
                                        r4 = 0
                                        n0.d3 r3 = kotlin.C53493s2.m167615b(r1, r4, r14, r2, r3)
                                        com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment r1 = r13.this$0
                                        com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel r1 = r1.getSharedUIViewModel()
                                        br2.j r7 = r1.getDynamicFooterProvider()
                                        com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment r1 = r13.this$0
                                        com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel r1 = r1.getSharedUIViewModel()
                                        md0.w23 r8 = r1.getPropertySearchCriteriaInput()
                                        md0.ge3 r1 = r13.$criteria
                                        zj.cb r2 = r13.$sortAndFilter
                                        r4 = -488705600(0xffffffffe2def1c0, float:-2.0562986E21)
                                        r14.mo12271u(r4)
                                        com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment r4 = r13.this$0
                                        boolean r4 = r14.mo12203Q(r4)
                                        com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment r5 = r13.this$0
                                        java.lang.Object r6 = r14.mo12199O()
                                        if (r4 != 0) goto L5c
                                        androidx.compose.runtime.a$a r4 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                                        java.lang.Object r4 = r4.m12453a()
                                        if (r6 != r4) goto L64
                                    L5c:
                                        com.expedia.bookings.androidcommon.filters.activity.b r6 = new com.expedia.bookings.androidcommon.filters.activity.b
                                        r6.<init>(r5)
                                        r14.mo12187I(r6)
                                    L64:
                                        r4 = r6
                                        kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
                                        r14.mo12262r()
                                        r5 = -488700383(0xffffffffe2df0621, float:-2.0570328E21)
                                        r14.mo12271u(r5)
                                        com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment r5 = r13.this$0
                                        boolean r5 = r14.mo12203Q(r5)
                                        com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment r6 = r13.this$0
                                        java.lang.Object r9 = r14.mo12199O()
                                        if (r5 != 0) goto L86
                                        androidx.compose.runtime.a$a r5 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                                        java.lang.Object r5 = r5.m12453a()
                                        if (r9 != r5) goto L8e
                                    L86:
                                        com.expedia.bookings.androidcommon.filters.activity.c r9 = new com.expedia.bookings.androidcommon.filters.activity.c
                                        r9.<init>(r6)
                                        r14.mo12187I(r9)
                                    L8e:
                                        r5 = r9
                                        kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
                                        r14.mo12262r()
                                        r6 = -488681689(0xffffffffe2df4f27, float:-2.0596637E21)
                                        r14.mo12271u(r6)
                                        com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment r6 = r13.this$0
                                        boolean r6 = r14.mo12203Q(r6)
                                        aw3.e0<zj.wb> r9 = r13.$textInput
                                        boolean r9 = r14.mo12203Q(r9)
                                        r6 = r6 | r9
                                        com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment r9 = r13.this$0
                                        aw3.e0<zj.wb> r0 = r13.$textInput
                                        java.lang.Object r11 = r14.mo12199O()
                                        if (r6 != 0) goto Lb9
                                        androidx.compose.runtime.a$a r6 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                                        java.lang.Object r6 = r6.m12453a()
                                        if (r11 != r6) goto Lc1
                                    Lb9:
                                        com.expedia.bookings.androidcommon.filters.activity.d r11 = new com.expedia.bookings.androidcommon.filters.activity.d
                                        r11.<init>(r9, r0)
                                        r14.mo12187I(r11)
                                    Lc1:
                                        r6 = r11
                                        kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
                                        r14.mo12262r()
                                        r11 = 0
                                        r12 = 513(0x201, float:7.19E-43)
                                        r0 = 0
                                        r9 = 0
                                        r10 = r14
                                        zq2.C88367q2.m277976D(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
                                        boolean r0 = androidx.compose.runtime.C3049b.m12463J()
                                        if (r0 == 0) goto Ld9
                                        androidx.compose.runtime.C3049b.m12471R()
                                    Ld9:
                                        return
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment$createSortAndFilter$2$1$1$1.C102461.invoke(androidx.compose.runtime.a, int):void");
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                                invoke(interfaceC3048a2, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                                if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                                    interfaceC3048a2.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(-1760444575, i15, -1, "com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment.createSortAndFilter.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SortAndFilterFragment.kt:160)");
                                }
                                AppThemeKt.AppTheme(C76975c.m241308e(-1660415594, true, new C102461(interfaceC5597e0M25784a, sortAndFilterFragment, searchCriteria, sortAndFilters), interfaceC3048a2, 54), interfaceC3048a2, 6);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }));
            getSharedUIViewModel().trackFilterPageLoad();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void showSearchSuggestionBottomSheet(ShoppingTextInputField field) {
            TypeaheadInfo typeaheadInfo;
            ShoppingSortAndFilterAction shoppingSortAndFilterAction;
            oe3 actionType;
            SearchSuggestionFragment searchSuggestionFragment = new SearchSuggestionFragment();
            this.bottomSheet = searchSuggestionFragment;
            FilterSearchSuggestionViewModel searchSuggestionViewModel = getSearchSuggestionViewModel();
            String id4 = field.getId();
            String label = field.getLabel();
            if (label == null) {
                label = "";
            }
            String placeholder = field.getPlaceholder();
            if (placeholder == null) {
                placeholder = "";
            }
            ShoppingTextInputField.Action action = field.getAction();
            FilterAction filterAction = (action == null || (shoppingSortAndFilterAction = action.getShoppingSortAndFilterAction()) == null || (actionType = shoppingSortAndFilterAction.getActionType()) == null) ? null : ShoppingCompositeFilterAdapterKt.toFilterAction(actionType);
            String selected = field.getSelected();
            if (selected == null) {
                selected = "";
            }
            ShoppingTextInputField.TypeaheadInfo typeaheadInfo2 = field.getTypeaheadInfo();
            searchSuggestionFragment.setAdapter(searchSuggestionViewModel.getSearchSuggestionAdapter(new TextInputFilterOptions(id4, label, placeholder, selected, filterAction, FilterExtensionsKt.toFilterAnalytics(field.getAnalytics().getClientSideAnalytics()), (typeaheadInfo2 == null || (typeaheadInfo = typeaheadInfo2.getTypeaheadInfo()) == null) ? false : typeaheadInfo.getIsDestination())));
            SearchSuggestionFragment searchSuggestionFragment2 = this.bottomSheet;
            if (searchSuggestionFragment2 != null) {
                searchSuggestionFragment2.show(requireActivity().getSupportFragmentManager(), (String) null);
            }
        }

        @NotNull
        public final C78332b<Unit> getDismissListener() {
            return this.dismissListener;
        }

        @NotNull
        public final FilterSearchSuggestionViewModel getSearchSuggestionViewModel() {
            FilterSearchSuggestionViewModel filterSearchSuggestionViewModel = this.searchSuggestionViewModel;
            if (filterSearchSuggestionViewModel != null) {
                return filterSearchSuggestionViewModel;
            }
            Intrinsics.m123828w("searchSuggestionViewModel");
            return null;
        }

        @NotNull
        public final SortAndFilterSharedUIViewModel getSharedUIViewModel() {
            SortAndFilterSharedUIViewModel sortAndFilterSharedUIViewModel = this.sharedUIViewModel;
            if (sortAndFilterSharedUIViewModel != null) {
                return sortAndFilterSharedUIViewModel;
            }
            Intrinsics.m123828w("sharedUIViewModel");
            return null;
        }

        @NotNull
        public final SortAndFilterViewModel getSortAndFilterViewModel() {
            SortAndFilterViewModel sortAndFilterViewModel = this.sortAndFilterViewModel;
            if (sortAndFilterViewModel != null) {
                return sortAndFilterViewModel;
            }
            Intrinsics.m123828w("sortAndFilterViewModel");
            return null;
        }

        @NotNull
        public final FilterViewModel getViewModel() {
            FilterViewModel filterViewModel = this.viewModel;
            if (filterViewModel != null) {
                return filterViewModel;
            }
            Intrinsics.m123828w("viewModel");
            return null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
        public void onAttach(@NotNull Context context) {
            NavigationSource navigationSource;
            Intrinsics.checkNotNullParameter(context, "context");
            super.onAttach(context);
            NavigationSourceProvider navigationSourceProvider = context instanceof NavigationSourceProvider ? (NavigationSourceProvider) context : null;
            if (navigationSourceProvider == null || (navigationSource = navigationSourceProvider.getNavigationSource()) == null) {
                return;
            }
            navigationSource.setFragmentArguments(getArguments());
            getSharedUIViewModel().setNavigationSource(navigationSource);
        }

        @Override // com.expedia.bookings.androidcommon.utils.FragmentBackPress
        public boolean onBackPressed() {
            return true;
        }

        @Override // androidx.fragment.app.Fragment
        @NotNull
        public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            if (getSharedUIViewModel().isSortAndFilterSharedUIEnabled()) {
                View viewInflate = inflater.inflate(C10001R.layout.sort_filter_fragment, container, false);
                Intrinsics.m123812g(viewInflate);
                return viewInflate;
            }
            C10637Ui.setFullScreen(getContext(), false);
            View viewInflate2 = inflater.inflate(C10001R.layout.filters_activity_view, container, false);
            Intrinsics.m123812g(viewInflate2);
            return viewInflate2;
        }

        @Override // androidx.fragment.app.Fragment
        public void onDestroy() {
            this.dismissListener.onNext(Unit.f159932a);
            this.compositeDisposable.dispose();
            getViewModel().destroy();
            this.bottomSheet = null;
            super.onDestroy();
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
            C78332b<SearchSuggestion> suggestionSelectedSubject;
            InterfaceC83962c interfaceC83962cSubscribe;
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            getSearchSuggestionViewModel().setRegionId();
            if (view instanceof ComposeView) {
                createSortAndFilter((ComposeView) view);
                return;
            }
            ((SortAndFilterView) view.findViewById(C10001R.id.sort_and_filter_view)).setViewModel(getSortAndFilterViewModel());
            getViewModel().getCompositeFilterOptions().subscribe(getSortAndFilterViewModel().getCompositeFilterOptions());
            InterfaceC83962c interfaceC83962cSubscribe2 = getSortAndFilterViewModel().getDoneButtonClick().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment.onViewCreated.1
                @Override // zs3.InterfaceC88517g
                public final void accept(Optional<? extends FilterAnalytics> optional) {
                    SortAndFilterFragment.this.getSearchSuggestionViewModel().applyDestination();
                    SortAndFilterFragment.this.getViewModel().getFiltersApplied().onNext(SortAndFilterFragment.this.getSortAndFilterViewModel().getSelectedFilterOptions());
                    SortAndFilterFragment.this.getViewModel().trackOnFiltersApplied(SortAndFilterFragment.this.getSortAndFilterViewModel().getAnalyticsOnFiltersApplied());
                    SortAndFilterFragment.this.getViewModel().trackFilterApplyButtonClick(optional.getValue());
                    SortAndFilterFragment.this.dismiss();
                }
            });
            Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.compositeDisposable);
            InterfaceC83962c interfaceC83962cSubscribe3 = getSortAndFilterViewModel().getClearButtonClick().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment.onViewCreated.2
                @Override // zs3.InterfaceC88517g
                public final void accept(Optional<? extends FilterAnalytics> optional) {
                    SortAndFilterFragment.this.getViewModel().trackFilterClearButtonClick(optional.getValue());
                }
            });
            Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, this.compositeDisposable);
            BaseSuggestionAdapterViewModel suggestionAdapterViewModel = getSearchSuggestionViewModel().getSuggestionAdapterViewModel();
            if (suggestionAdapterViewModel != null && (suggestionSelectedSubject = suggestionAdapterViewModel.getSuggestionSelectedSubject()) != null && (interfaceC83962cSubscribe = suggestionSelectedSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment.onViewCreated.3
                @Override // zs3.InterfaceC88517g
                public final void accept(SearchSuggestion searchSuggestion) {
                    BaseSuggestionAdapterViewModel suggestionAdapterViewModel2 = SortAndFilterFragment.this.getSearchSuggestionViewModel().getSuggestionAdapterViewModel();
                    FilterOptions clickedFilterOption = suggestionAdapterViewModel2 != null ? suggestionAdapterViewModel2.getClickedFilterOption() : null;
                    if (clickedFilterOption != null) {
                        if (clickedFilterOption instanceof TextInputFilterOptions) {
                            TextInputFilterOptions textInputFilterOptions = (TextInputFilterOptions) clickedFilterOption;
                            if (textInputFilterOptions.isDestination()) {
                                SortAndFilterFragment.this.getSearchSuggestionViewModel().setDestination(textInputFilterOptions.getId(), searchSuggestion.getSuggestionV4());
                            }
                        }
                        C78332b<SelectedSuggestion> suggestionSelectedSubject2 = SortAndFilterFragment.this.getSortAndFilterViewModel().getSuggestionSelectedSubject();
                        String shortName = searchSuggestion.getSuggestionV4().regionNames.shortName;
                        Intrinsics.checkNotNullExpressionValue(shortName, "shortName");
                        suggestionSelectedSubject2.onNext(new SelectedSuggestion(clickedFilterOption, shortName));
                    }
                    SearchSuggestionFragment searchSuggestionFragment = SortAndFilterFragment.this.bottomSheet;
                    if (searchSuggestionFragment != null) {
                        searchSuggestionFragment.dismiss();
                    }
                    SortAndFilterFragment.this.bottomSheet = null;
                }
            })) != null) {
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
            }
            InterfaceC83962c interfaceC83962cSubscribe4 = getSortAndFilterViewModel().getFilterFieldClick().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment.onViewCreated.4
                @Override // zs3.InterfaceC88517g
                public final void accept(FilterOptions filterOptions) {
                    if (filterOptions.getAction() == FilterAction.OPEN_MODAL) {
                        SortAndFilterFragment.this.bottomSheet = new SearchSuggestionFragment();
                        SearchSuggestionFragment searchSuggestionFragment = SortAndFilterFragment.this.bottomSheet;
                        if (searchSuggestionFragment != null) {
                            FilterSearchSuggestionViewModel searchSuggestionViewModel = SortAndFilterFragment.this.getSearchSuggestionViewModel();
                            Intrinsics.m123812g(filterOptions);
                            searchSuggestionFragment.setAdapter(searchSuggestionViewModel.getSearchSuggestionAdapter(filterOptions));
                        }
                        SearchSuggestionFragment searchSuggestionFragment2 = SortAndFilterFragment.this.bottomSheet;
                        if (searchSuggestionFragment2 != null) {
                            searchSuggestionFragment2.show(SortAndFilterFragment.this.requireActivity().getSupportFragmentManager(), (String) null);
                        }
                    }
                }
            });
            Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe4, "subscribe(...)");
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe4, this.compositeDisposable);
            InterfaceC83962c interfaceC83962cSubscribe5 = getSortAndFilterViewModel().getCancelButtonClick().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment.onViewCreated.5
                @Override // zs3.InterfaceC88517g
                public final void accept(Optional<? extends FilterAnalytics> optional) {
                    SortAndFilterFragment.this.getViewModel().trackFilterCancelButtonClick(optional.getValue());
                    SortAndFilterFragment.this.dismiss();
                }
            });
            Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe5, "subscribe(...)");
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe5, this.compositeDisposable);
            InterfaceC83962c interfaceC83962cSubscribe6 = getSortAndFilterViewModel().getAnalyticsSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment.onViewCreated.6
                @Override // zs3.InterfaceC88517g
                public final void accept(FilterAnalytics filterAnalytics) {
                    FilterViewModel viewModel = SortAndFilterFragment.this.getViewModel();
                    Intrinsics.m123812g(filterAnalytics);
                    viewModel.trackFiltersStateChange(filterAnalytics);
                }
            });
            Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe6, "subscribe(...)");
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe6, this.compositeDisposable);
            getViewModel().initializeFilters();
            getViewModel().trackFilterPageLoad();
        }

        public final void setSearchSuggestionViewModel(@NotNull FilterSearchSuggestionViewModel filterSearchSuggestionViewModel) {
            Intrinsics.checkNotNullParameter(filterSearchSuggestionViewModel, "<set-?>");
            this.searchSuggestionViewModel = filterSearchSuggestionViewModel;
        }

        public final void setSharedUIViewModel(@NotNull SortAndFilterSharedUIViewModel sortAndFilterSharedUIViewModel) {
            Intrinsics.checkNotNullParameter(sortAndFilterSharedUIViewModel, "<set-?>");
            this.sharedUIViewModel = sortAndFilterSharedUIViewModel;
        }

        public final void setSortAndFilterViewModel(@NotNull SortAndFilterViewModel sortAndFilterViewModel) {
            Intrinsics.checkNotNullParameter(sortAndFilterViewModel, "<set-?>");
            this.sortAndFilterViewModel = sortAndFilterViewModel;
        }

        public final void setViewModel(@NotNull FilterViewModel filterViewModel) {
            Intrinsics.checkNotNullParameter(filterViewModel, "<set-?>");
            this.viewModel = filterViewModel;
        }

        public final void setupSearchSuggestionDismissCallBack(@NotNull final InterfaceC5597e0<ShoppingTextInputField> textInput) {
            C78332b<SearchSuggestion> suggestionSelectedSubject;
            InterfaceC83962c interfaceC83962cSubscribe;
            Intrinsics.checkNotNullParameter(textInput, "textInput");
            BaseSuggestionAdapterViewModel suggestionAdapterViewModel = getSearchSuggestionViewModel().getSuggestionAdapterViewModel();
            if (suggestionAdapterViewModel == null || (suggestionSelectedSubject = suggestionAdapterViewModel.getSuggestionSelectedSubject()) == null || (interfaceC83962cSubscribe = suggestionSelectedSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment.setupSearchSuggestionDismissCallBack.1

                /* compiled from: SortAndFilterFragment.kt */
                @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
                @DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment$setupSearchSuggestionDismissCallBack$1$2", m123675f = "SortAndFilterFragment.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SERVICE_SPECIFIC_OFF}, m123677m = "invokeSuspend")
                /* renamed from: com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment$setupSearchSuggestionDismissCallBack$1$2, reason: invalid class name */
                public static final class AnonymousClass2 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
                    final /* synthetic */ SearchSuggestion $it;
                    final /* synthetic */ InterfaceC5597e0<ShoppingTextInputField> $textInput;
                    int label;
                    final /* synthetic */ SortAndFilterFragment this$0;

                    /* compiled from: SortAndFilterFragment.kt */
                    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
                    @DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment$setupSearchSuggestionDismissCallBack$1$2$1", m123675f = "SortAndFilterFragment.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SYNC_FAILED}, m123677m = "invokeSuspend")
                    /* renamed from: com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment$setupSearchSuggestionDismissCallBack$1$2$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
                        final /* synthetic */ SearchSuggestion $it;
                        final /* synthetic */ InterfaceC5597e0<ShoppingTextInputField> $textInput;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(InterfaceC5597e0<ShoppingTextInputField> interfaceC5597e0, SearchSuggestion searchSuggestion, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$textInput = interfaceC5597e0;
                            this.$it = searchSuggestion;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass1(this.$textInput, this.$it, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            Object objM68194g = C23268a.m68194g();
                            int i14 = this.label;
                            if (i14 == 0) {
                                ResultKt.m122984b(obj);
                                InterfaceC5597e0<ShoppingTextInputField> interfaceC5597e0 = this.$textInput;
                                ShoppingTextInputField value = interfaceC5597e0.getValue();
                                ShoppingTextInputField shoppingTextInputFieldM276277a = value != null ? value.m276277a((65407 & 1) != 0 ? value.__typename : null, (65407 & 2) != 0 ? value.action : null, (65407 & 4) != 0 ? value.id : null, (65407 & 8) != 0 ? value.label : null, (65407 & 16) != 0 ? value.placeholder : null, (65407 & 32) != 0 ? value.primary : null, (65407 & 64) != 0 ? value.secondary : null, (65407 & 128) != 0 ? value.selected : this.$it.getSuggestionV4().regionNames.shortName, (65407 & 256) != 0 ? value.typeaheadInfo : null, (65407 & 512) != 0 ? value.icon : null, (65407 & 1024) != 0 ? value.analytics : null, (65407 & 2048) != 0 ? value.multiSelections : null, (65407 & 4096) != 0 ? value.autoSuggest : null, (65407 & Segment.SIZE) != 0 ? value.textInputReceivers : null, (65407 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? value.textInputEmitters : null, (65407 & 32768) != 0 ? value.shoppingSortAndFilterCommonFields : null) : null;
                                this.label = 1;
                                if (interfaceC5597e0.emit(shoppingTextInputFieldM276277a, this) == objM68194g) {
                                    return objM68194g;
                                }
                            } else {
                                if (i14 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.m122984b(obj);
                            }
                            return Unit.f159932a;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                            return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass2(SortAndFilterFragment sortAndFilterFragment, InterfaceC5597e0<ShoppingTextInputField> interfaceC5597e0, SearchSuggestion searchSuggestion, Continuation<? super AnonymousClass2> continuation) {
                        super(2, continuation);
                        this.this$0 = sortAndFilterFragment;
                        this.$textInput = interfaceC5597e0;
                        this.$it = searchSuggestion;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass2(this.this$0, this.$textInput, this.$it, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object objM68194g = C23268a.m68194g();
                        int i14 = this.label;
                        if (i14 == 0) {
                            ResultKt.m122984b(obj);
                            SortAndFilterFragment sortAndFilterFragment = this.this$0;
                            AbstractC4126q.b bVar = AbstractC4126q.b.STARTED;
                            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$textInput, this.$it, null);
                            this.label = 1;
                            if (C4124p0.m18742b(sortAndFilterFragment, bVar, anonymousClass1, this) == objM68194g) {
                                return objM68194g;
                            }
                        } else {
                            if (i14 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.m122984b(obj);
                        }
                        return Unit.f159932a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                        return ((AnonymousClass2) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                    }
                }

                @Override // zs3.InterfaceC88517g
                public final void accept(SearchSuggestion searchSuggestion) {
                    TypeaheadInfo typeaheadInfo;
                    ShoppingTextInputField value = textInput.getValue();
                    if (value != null) {
                        SortAndFilterFragment sortAndFilterFragment = this;
                        ShoppingTextInputField.TypeaheadInfo typeaheadInfo2 = value.getTypeaheadInfo();
                        if (typeaheadInfo2 != null && (typeaheadInfo = typeaheadInfo2.getTypeaheadInfo()) != null && typeaheadInfo.getIsDestination()) {
                            sortAndFilterFragment.getSearchSuggestionViewModel().setDestination(value.getId(), searchSuggestion.getSuggestionV4());
                        }
                    }
                    C84086k.m264625d(C4151y.m18797a(this), null, null, new AnonymousClass2(this, textInput, searchSuggestion, null), 3, null);
                    SearchSuggestionFragment searchSuggestionFragment = this.bottomSheet;
                    if (searchSuggestionFragment != null) {
                        searchSuggestionFragment.dismiss();
                    }
                    this.bottomSheet = null;
                }
            })) == null) {
                return;
            }
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        }
    }
