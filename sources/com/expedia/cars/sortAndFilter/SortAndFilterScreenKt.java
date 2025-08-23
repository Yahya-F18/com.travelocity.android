package com.expedia.cars.sortAndFilter;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.cars.utils.Navigation;
import kotlin.C53482q;
import kotlin.C53498u;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p813zj.ShoppingSortAndFilters;
import rz2.C66903q;
import tz2.InterfaceC74591w;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: SortAndFilterScreen.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a-\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"", Navigation.NAV_FROM_MAP_SCREEN, "Lcom/expedia/cars/sortAndFilter/CarsSortAndFilterSharedUIViewModel;", "sharedUIViewModel", "Lkotlin/Function0;", "", "onBackPressed", "SortAndFilterScreen", "(ZLcom/expedia/cars/sortAndFilter/CarsSortAndFilterSharedUIViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class SortAndFilterScreenKt {
    public static final void SortAndFilterScreen(final boolean z14, @NotNull final CarsSortAndFilterSharedUIViewModel sharedUIViewModel, @NotNull final Function0<Unit> onBackPressed, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(sharedUIViewModel, "sharedUIViewModel");
        Intrinsics.checkNotNullParameter(onBackPressed, "onBackPressed");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(340359434);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(sharedUIViewModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onBackPressed) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(340359434, i15, -1, "com.expedia.cars.sortAndFilter.SortAndFilterScreen (SortAndFilterScreen.kt:23)");
            }
            interfaceC3048aMo12172C.mo12271u(688648323);
            final ShoppingSearchCriteriaInput searchCriteria = sharedUIViewModel.getSearchCriteria();
            ShoppingSortAndFilters sortAndFilters = sharedUIViewModel.getSortAndFilters();
            if (searchCriteria != null && sortAndFilters != null) {
                interfaceC3048aMo12172C.mo12271u(1391472131);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    if (z14) {
                        sortAndFilters = ShoppingSortAndFilters.m275024b(sortAndFilters, null, null, null, null, null, null, null, null, null, null, 991, null);
                    }
                    interfaceC3048aMo12172C.mo12187I(sortAndFilters);
                    objMo12199O = sortAndFilters;
                }
                final ShoppingSortAndFilters shoppingSortAndFilters = (ShoppingSortAndFilters) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                kotlin.Function0.m31516e(C76975c.m241308e(-498633063, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.sortAndFilter.SortAndFilterScreenKt$SortAndFilterScreen$1$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                        invoke(interfaceC3048a2, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                        if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-498633063, i16, -1, "com.expedia.cars.sortAndFilter.SortAndFilterScreen.<anonymous>.<anonymous> (SortAndFilterScreen.kt:34)");
                        }
                        C53504v1<InterfaceC74591w> c53504v1M167645d = C66903q.m209722U().m167645d(sharedUIViewModel.getTrackingProvider());
                        final ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = searchCriteria;
                        final ShoppingSortAndFilters shoppingSortAndFilters2 = shoppingSortAndFilters;
                        final Function0<Unit> function0 = onBackPressed;
                        final CarsSortAndFilterSharedUIViewModel carsSortAndFilterSharedUIViewModel = sharedUIViewModel;
                        C53482q.m167585a(c53504v1M167645d, C76975c.m241308e(1460087641, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.sortAndFilter.SortAndFilterScreenKt$SortAndFilterScreen$1$1.1

                            /* compiled from: SortAndFilterScreen.kt */
                            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                            @SourceDebugExtension
                            /* renamed from: com.expedia.cars.sortAndFilter.SortAndFilterScreenKt$SortAndFilterScreen$1$1$1$1, reason: invalid class name */
                            public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                                final /* synthetic */ ShoppingSearchCriteriaInput $criteria;
                                final /* synthetic */ Function0<Unit> $onBackPressed;
                                final /* synthetic */ CarsSortAndFilterSharedUIViewModel $sharedUIViewModel;
                                final /* synthetic */ ShoppingSortAndFilters $snf;

                                public AnonymousClass1(ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, ShoppingSortAndFilters shoppingSortAndFilters, Function0<Unit> function0, CarsSortAndFilterSharedUIViewModel carsSortAndFilterSharedUIViewModel) {
                                    this.$criteria = shoppingSearchCriteriaInput;
                                    this.$snf = shoppingSortAndFilters;
                                    this.$onBackPressed = function0;
                                    this.$sharedUIViewModel = carsSortAndFilterSharedUIViewModel;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$1$lambda$0(Function0 function0) {
                                    function0.invoke();
                                    return Unit.f159932a;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$3$lambda$2(InterfaceC84103o0 interfaceC84103o0, CarsSortAndFilterSharedUIViewModel carsSortAndFilterSharedUIViewModel, Function0 function0, AbstractC46506w0 searchCriteria, boolean z14) {
                                    Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
                                    C84086k.m264625d(interfaceC84103o0, null, null, new SortAndFilterScreenKt$SortAndFilterScreen$1$1$1$1$2$1$1(carsSortAndFilterSharedUIViewModel, searchCriteria, function0, null), 3, null);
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
                                        C3049b.m12472S(941661070, i14, -1, "com.expedia.cars.sortAndFilter.SortAndFilterScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SortAndFilterScreen.kt:38)");
                                    }
                                    Object objMo12199O = interfaceC3048a.mo12199O();
                                    InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                                    if (objMo12199O == companion.m12453a()) {
                                        Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
                                        interfaceC3048a.mo12187I(c53498u);
                                        objMo12199O = c53498u;
                                    }
                                    final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
                                    ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = this.$criteria;
                                    ShoppingSortAndFilters shoppingSortAndFilters = this.$snf;
                                    interfaceC3048a.mo12271u(1732499963);
                                    boolean zMo12268t = interfaceC3048a.mo12268t(this.$onBackPressed);
                                    final Function0<Unit> function0 = this.$onBackPressed;
                                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                                    if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                                        objMo12199O2 = 
                                        /*  JADX ERROR: Method code generation error
                                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0061: CONSTRUCTOR (r7v1 'objMo12199O2' java.lang.Object) = (r6v0 'function0' kotlin.jvm.functions.Function0<kotlin.Unit> A[DONT_INLINE]) A[MD:(kotlin.jvm.functions.Function0):void (m)] (LINE:18) call: com.expedia.cars.sortAndFilter.b.<init>(kotlin.jvm.functions.Function0):void type: CONSTRUCTOR in method: com.expedia.cars.sortAndFilter.SortAndFilterScreenKt.SortAndFilterScreen.1.1.1.1.invoke(androidx.compose.runtime.a, int):void, file: classes5.dex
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
                                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.cars.sortAndFilter.b, state: NOT_LOADED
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
                                            java.lang.String r3 = "com.expedia.cars.sortAndFilter.SortAndFilterScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SortAndFilterScreen.kt:38)"
                                            r4 = 941661070(0x38209b8e, float:3.8291844E-5)
                                            androidx.compose.runtime.C3049b.m12472S(r4, r15, r2, r3)
                                        L1f:
                                            java.lang.Object r1 = r14.mo12199O()
                                            androidx.compose.runtime.a$a r2 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                                            java.lang.Object r3 = r2.m12453a()
                                            if (r1 != r3) goto L3a
                                            kotlin.coroutines.EmptyCoroutineContext r1 = kotlin.coroutines.EmptyCoroutineContext.f160155d
                                            xv3.o0 r1 = kotlin.C90423g0.m167431k(r1, r14)
                                            n0.u r3 = new n0.u
                                            r3.<init>(r1)
                                            r14.mo12187I(r3)
                                            r1 = r3
                                        L3a:
                                            n0.u r1 = (kotlin.C53498u) r1
                                            xv3.o0 r1 = r1.getCoroutineScope()
                                            md0.ge3 r3 = r13.$criteria
                                            r4 = r2
                                            zj.cb r2 = r13.$snf
                                            r5 = 1732499963(0x6743d9fb, float:9.248825E23)
                                            r14.mo12271u(r5)
                                            kotlin.jvm.functions.Function0<kotlin.Unit> r5 = r13.$onBackPressed
                                            boolean r5 = r14.mo12268t(r5)
                                            kotlin.jvm.functions.Function0<kotlin.Unit> r6 = r13.$onBackPressed
                                            java.lang.Object r7 = r14.mo12199O()
                                            if (r5 != 0) goto L5f
                                            java.lang.Object r5 = r4.m12453a()
                                            if (r7 != r5) goto L67
                                        L5f:
                                            com.expedia.cars.sortAndFilter.b r7 = new com.expedia.cars.sortAndFilter.b
                                            r7.<init>(r6)
                                            r14.mo12187I(r7)
                                        L67:
                                            kotlin.jvm.functions.Function0 r7 = (kotlin.jvm.functions.Function0) r7
                                            r14.mo12262r()
                                            r5 = 1732503715(0x6743e8a3, float:9.2515285E23)
                                            r14.mo12271u(r5)
                                            boolean r5 = r14.mo12203Q(r1)
                                            com.expedia.cars.sortAndFilter.CarsSortAndFilterSharedUIViewModel r6 = r13.$sharedUIViewModel
                                            boolean r6 = r14.mo12203Q(r6)
                                            r5 = r5 | r6
                                            kotlin.jvm.functions.Function0<kotlin.Unit> r6 = r13.$onBackPressed
                                            boolean r6 = r14.mo12268t(r6)
                                            r5 = r5 | r6
                                            com.expedia.cars.sortAndFilter.CarsSortAndFilterSharedUIViewModel r6 = r13.$sharedUIViewModel
                                            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r13.$onBackPressed
                                            java.lang.Object r8 = r14.mo12199O()
                                            if (r5 != 0) goto L94
                                            java.lang.Object r4 = r4.m12453a()
                                            if (r8 != r4) goto L9c
                                        L94:
                                            com.expedia.cars.sortAndFilter.c r8 = new com.expedia.cars.sortAndFilter.c
                                            r8.<init>(r1, r6, r0)
                                            r14.mo12187I(r8)
                                        L9c:
                                            r5 = r8
                                            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
                                            r14.mo12262r()
                                            r11 = 0
                                            r12 = 969(0x3c9, float:1.358E-42)
                                            r0 = 0
                                            r1 = r3
                                            r3 = 0
                                            r6 = 0
                                            r4 = r7
                                            r7 = 0
                                            r8 = 0
                                            r9 = 0
                                            r10 = r14
                                            zq2.C88367q2.m277976D(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
                                            boolean r0 = androidx.compose.runtime.C3049b.m12463J()
                                            if (r0 == 0) goto Lba
                                            androidx.compose.runtime.C3049b.m12471R()
                                        Lba:
                                            return
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.sortAndFilter.SortAndFilterScreenKt$SortAndFilterScreen$1$1.C140751.AnonymousClass1.invoke(androidx.compose.runtime.a, int):void");
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                                    invoke(interfaceC3048a3, num.intValue());
                                    return Unit.f159932a;
                                }

                                public final void invoke(InterfaceC3048a interfaceC3048a3, int i17) {
                                    if ((i17 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                        interfaceC3048a3.mo12256p();
                                        return;
                                    }
                                    if (C3049b.m12463J()) {
                                        C3049b.m12472S(1460087641, i17, -1, "com.expedia.cars.sortAndFilter.SortAndFilterScreen.<anonymous>.<anonymous>.<anonymous> (SortAndFilterScreen.kt:37)");
                                    }
                                    AppThemeKt.AppTheme(C76975c.m241308e(941661070, true, new AnonymousClass1(shoppingSearchCriteriaInput, shoppingSortAndFilters2, function0, carsSortAndFilterSharedUIViewModel), interfaceC3048a3, 54), interfaceC3048a3, 6);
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
                interfaceC3048aMo12172C.mo12271u(688687942);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(sharedUIViewModel);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new SortAndFilterScreenKt$SortAndFilterScreen$2$1(sharedUIViewModel, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(sharedUIViewModel, (Function2) objMo12199O2, interfaceC3048aMo12172C, (i15 >> 3) & 14);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
            InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
            if (interfaceC53450i2Mo12181F != null) {
                interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.sortAndFilter.a
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SortAndFilterScreenKt.SortAndFilterScreen$lambda$3(z14, sharedUIViewModel, onBackPressed, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit SortAndFilterScreen$lambda$3(boolean z14, CarsSortAndFilterSharedUIViewModel carsSortAndFilterSharedUIViewModel, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            SortAndFilterScreen(z14, carsSortAndFilterSharedUIViewModel, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
            return Unit.f159932a;
        }
    }
