package com.expedia.packages.psr.sortAndFilter.compose;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5597e0;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.packages.psr.sortAndFilter.p133vm.PSRSortAndFilterViewModel;
import kotlin.C53482q;
import kotlin.C53493s2;
import kotlin.C53498u;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p813zj.ShoppingSortAndFilters;
import p813zj.ShoppingTextInputField;
import rz2.C66903q;
import tz2.InterfaceC74591w;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zq2.AbstractC88319h;
import zq2.C88329j;

/* compiled from: SortAndFilterScreen.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aY\u0010\n\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u001c\b\u0002\u0010\b\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0004\u0012\u00020\u00030\u00052\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0005H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/packages/psr/sortAndFilter/vm/PSRSortAndFilterViewModel;", "viewModel", "Lkotlin/Function0;", "", "onBackPressed", "Lkotlin/Function1;", "Law3/e0;", "Lzj/wb;", "setupSearchSuggestionDismissCallBack", "showSearchSuggestionBottomSheet", "SortAndFilterScreen", "(Lcom/expedia/packages/psr/sortAndFilter/vm/PSRSortAndFilterViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class SortAndFilterScreenKt {
    public static final void SortAndFilterScreen(@NotNull final PSRSortAndFilterViewModel viewModel, @NotNull final Function0<Unit> onBackPressed, Function1<? super InterfaceC5597e0<ShoppingTextInputField>, Unit> function1, Function1<? super ShoppingTextInputField, Unit> function12, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Function1<? super InterfaceC5597e0<ShoppingTextInputField>, Unit> function13;
        final Function1<? super ShoppingTextInputField, Unit> function14;
        final Function1<? super ShoppingTextInputField, Unit> function15;
        final Function1<? super InterfaceC5597e0<ShoppingTextInputField>, Unit> function16;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onBackPressed, "onBackPressed");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1489058390);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onBackPressed) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        int i18 = i15 & 8;
        if (i18 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 2048 : 1024;
        }
        int i19 = i16;
        if ((i19 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function16 = function1;
            function15 = function12;
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(1644392878);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.packages.psr.sortAndFilter.compose.m
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SortAndFilterScreenKt.SortAndFilterScreen$lambda$1$lambda$0((InterfaceC5597e0) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                function13 = (Function1) objMo12199O;
            } else {
                function13 = function1;
            }
            if (i18 != 0) {
                interfaceC3048aMo12172C.mo12271u(1644395342);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: com.expedia.packages.psr.sortAndFilter.compose.n
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SortAndFilterScreenKt.SortAndFilterScreen$lambda$3$lambda$2((ShoppingTextInputField) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                function14 = (Function1) objMo12199O2;
            } else {
                function14 = function12;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1489058390, i19, -1, "com.expedia.packages.psr.sortAndFilter.compose.SortAndFilterScreen (SortAndFilterScreen.kt:26)");
            }
            interfaceC3048aMo12172C.mo12271u(1644397738);
            final ShoppingSearchCriteriaInput searchCriteria = viewModel.getSearchCriteria();
            final ShoppingSortAndFilters sortAndFilters = viewModel.getSortAndFilters();
            if (searchCriteria != null && sortAndFilters != null) {
                final InterfaceC5597e0<ShoppingTextInputField> textInput = viewModel.getTextInput();
                interfaceC3048aMo12172C.mo12271u(-375758793);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(searchCriteria) | interfaceC3048aMo12172C.mo12203Q(textInput);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new SortAndFilterScreenKt$SortAndFilterScreen$3$1$1(searchCriteria, textInput, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(viewModel, (Function2) objMo12199O3, interfaceC3048aMo12172C, i19 & 14);
                function13.invoke(textInput);
                kotlin.Function0.m31516e(C76975c.m241308e(-362518597, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.psr.sortAndFilter.compose.SortAndFilterScreenKt$SortAndFilterScreen$3$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                        invoke(interfaceC3048a2, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a2, int i24) {
                        if ((i24 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-362518597, i24, -1, "com.expedia.packages.psr.sortAndFilter.compose.SortAndFilterScreen.<anonymous>.<anonymous> (SortAndFilterScreen.kt:41)");
                        }
                        C53504v1<InterfaceC74591w> c53504v1M167645d = C66903q.m209722U().m167645d(viewModel.getTrackingProvider());
                        final InterfaceC5597e0<ShoppingTextInputField> interfaceC5597e0 = textInput;
                        final ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = searchCriteria;
                        final ShoppingSortAndFilters shoppingSortAndFilters = sortAndFilters;
                        final Function0<Unit> function0 = onBackPressed;
                        final PSRSortAndFilterViewModel pSRSortAndFilterViewModel = viewModel;
                        final Function1<ShoppingTextInputField, Unit> function17 = function14;
                        C53482q.m167585a(c53504v1M167645d, C76975c.m241308e(1801517819, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.psr.sortAndFilter.compose.SortAndFilterScreenKt$SortAndFilterScreen$3$2.1

                            /* compiled from: SortAndFilterScreen.kt */
                            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                            @SourceDebugExtension
                            /* renamed from: com.expedia.packages.psr.sortAndFilter.compose.SortAndFilterScreenKt$SortAndFilterScreen$3$2$1$1, reason: invalid class name */
                            public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                                final /* synthetic */ ShoppingSearchCriteriaInput $criteria;
                                final /* synthetic */ Function0<Unit> $onBackPressed;
                                final /* synthetic */ Function1<ShoppingTextInputField, Unit> $showSearchSuggestionBottomSheet;
                                final /* synthetic */ ShoppingSortAndFilters $sortAndFilter;
                                final /* synthetic */ InterfaceC5597e0<ShoppingTextInputField> $textInput;
                                final /* synthetic */ PSRSortAndFilterViewModel $viewModel;

                                /* JADX WARN: Multi-variable type inference failed */
                                public AnonymousClass1(InterfaceC5597e0<ShoppingTextInputField> interfaceC5597e0, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, ShoppingSortAndFilters shoppingSortAndFilters, Function0<Unit> function0, PSRSortAndFilterViewModel pSRSortAndFilterViewModel, Function1<? super ShoppingTextInputField, Unit> function1) {
                                    this.$textInput = interfaceC5597e0;
                                    this.$criteria = shoppingSearchCriteriaInput;
                                    this.$sortAndFilter = shoppingSortAndFilters;
                                    this.$onBackPressed = function0;
                                    this.$viewModel = pSRSortAndFilterViewModel;
                                    this.$showSearchSuggestionBottomSheet = function1;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$1$lambda$0(InterfaceC84103o0 interfaceC84103o0, Function0 function0, InterfaceC5597e0 interfaceC5597e0) {
                                    C84086k.m264625d(interfaceC84103o0, null, null, new SortAndFilterScreenKt$SortAndFilterScreen$3$2$1$1$1$1$1(interfaceC5597e0, null), 3, null);
                                    function0.invoke();
                                    return Unit.f159932a;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$3$lambda$2(InterfaceC84103o0 interfaceC84103o0, PSRSortAndFilterViewModel pSRSortAndFilterViewModel, InterfaceC5597e0 interfaceC5597e0, Function0 function0, AbstractC46506w0 searchCriteria, boolean z14) {
                                    Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
                                    C84086k.m264625d(interfaceC84103o0, null, null, new SortAndFilterScreenKt$SortAndFilterScreen$3$2$1$1$2$1$1(pSRSortAndFilterViewModel, searchCriteria, interfaceC5597e0, function0, null), 3, null);
                                    return Unit.f159932a;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$5$lambda$4(InterfaceC5597e0 interfaceC5597e0, Function1 function1, ShoppingTextInputField field, AbstractC88319h inputType) {
                                    Intrinsics.checkNotNullParameter(field, "field");
                                    Intrinsics.checkNotNullParameter(inputType, "inputType");
                                    if (Intrinsics.m123810e(inputType, C88329j.f365537a)) {
                                        interfaceC5597e0.setValue(field);
                                        function1.invoke(field);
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
                                        C3049b.m12472S(-1678578522, i14, -1, "com.expedia.packages.psr.sortAndFilter.compose.SortAndFilterScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SortAndFilterScreen.kt:45)");
                                    }
                                    Object objMo12199O = interfaceC3048a.mo12199O();
                                    InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                                    if (objMo12199O == companion.m12453a()) {
                                        Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
                                        interfaceC3048a.mo12187I(c53498u);
                                        objMo12199O = c53498u;
                                    }
                                    final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
                                    InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(this.$textInput, null, interfaceC3048a, 0, 1);
                                    ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = this.$criteria;
                                    ShoppingSortAndFilters shoppingSortAndFilters = this.$sortAndFilter;
                                    interfaceC3048a.mo12271u(-1825149259);
                                    boolean zMo12203Q = interfaceC3048a.mo12203Q(coroutineScope) | interfaceC3048a.mo12203Q(this.$textInput) | interfaceC3048a.mo12268t(this.$onBackPressed);
                                    final Function0<Unit> function0 = this.$onBackPressed;
                                    final InterfaceC5597e0<ShoppingTextInputField> interfaceC5597e0 = this.$textInput;
                                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                                    if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                                        objMo12199O2 = 
                                        /*  JADX ERROR: Method code generation error
                                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0078: CONSTRUCTOR (r9v1 'objMo12199O2' java.lang.Object) = 
                                              (r1v3 'coroutineScope' xv3.o0 A[DONT_INLINE])
                                              (r7v4 'function0' kotlin.jvm.functions.Function0<kotlin.Unit> A[DONT_INLINE])
                                              (r8v0 'interfaceC5597e0' aw3.e0<zj.wb> A[DONT_INLINE])
                                             A[MD:(xv3.o0, kotlin.jvm.functions.Function0, aw3.e0):void (m)] (LINE:20) call: com.expedia.packages.psr.sortAndFilter.compose.p.<init>(xv3.o0, kotlin.jvm.functions.Function0, aw3.e0):void type: CONSTRUCTOR in method: com.expedia.packages.psr.sortAndFilter.compose.SortAndFilterScreenKt.SortAndFilterScreen.3.2.1.1.invoke(androidx.compose.runtime.a, int):void, file: classes6.dex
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
                                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.packages.psr.sortAndFilter.compose.p, state: NOT_LOADED
                                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                            	... 25 more
                                            */
                                        /*
                                            Method dump skipped, instructions count: 266
                                            To view this dump add '--comments-level debug' option
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.expedia.packages.psr.sortAndFilter.compose.SortAndFilterScreenKt$SortAndFilterScreen$3$2.C168151.AnonymousClass1.invoke(androidx.compose.runtime.a, int):void");
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                                    invoke(interfaceC3048a3, num.intValue());
                                    return Unit.f159932a;
                                }

                                public final void invoke(InterfaceC3048a interfaceC3048a3, int i25) {
                                    if ((i25 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                        interfaceC3048a3.mo12256p();
                                        return;
                                    }
                                    if (C3049b.m12463J()) {
                                        C3049b.m12472S(1801517819, i25, -1, "com.expedia.packages.psr.sortAndFilter.compose.SortAndFilterScreen.<anonymous>.<anonymous>.<anonymous> (SortAndFilterScreen.kt:44)");
                                    }
                                    AppThemeKt.AppTheme(C76975c.m241308e(-1678578522, true, new AnonymousClass1(interfaceC5597e0, shoppingSearchCriteriaInput, shoppingSortAndFilters, function0, pSRSortAndFilterViewModel, function17), interfaceC3048a3, 54), interfaceC3048a3, 6);
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }, interfaceC3048a2, 54), interfaceC3048a2, C53504v1.f214261i | 48);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1644461722);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(viewModel);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new SortAndFilterScreenKt$SortAndFilterScreen$4$1(viewModel, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(viewModel, (Function2) objMo12199O4, interfaceC3048aMo12172C, i19 & 14);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                function15 = function14;
                function16 = function13;
            }
            InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
            if (interfaceC53450i2Mo12181F != null) {
                interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.psr.sortAndFilter.compose.o
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SortAndFilterScreenKt.SortAndFilterScreen$lambda$7(viewModel, onBackPressed, function16, function15, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit SortAndFilterScreen$lambda$1$lambda$0(InterfaceC5597e0 it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit SortAndFilterScreen$lambda$3$lambda$2(ShoppingTextInputField it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit SortAndFilterScreen$lambda$7(PSRSortAndFilterViewModel pSRSortAndFilterViewModel, Function0 function0, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
            SortAndFilterScreen(pSRSortAndFilterViewModel, function0, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
            return Unit.f159932a;
        }
    }
