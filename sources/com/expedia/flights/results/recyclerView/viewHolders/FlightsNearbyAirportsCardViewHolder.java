package com.expedia.flights.results.recyclerView.viewHolders;

import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.flights.C14424R;
import com.expedia.flights.results.tracking.FlightsResultsTracking;
import com.expedia.flights.search.FlightsSearchHandler;
import com.expedia.flights.search.params.FlightSearchTriggerSource;
import com.expedia.flights.search.params.FlightsMetaParams;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import e52.C24080m0;
import hz2.C33416e;
import j62.NearbyAirportsCardData;
import java.util.List;
import k62.NearbyAirportsSheetData;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.Function0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.InsuranceCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p760y0.SnapshotStateMap;
import p813zj.ShoppingContext;
import p819zq.FlightSearchMultiItemShoppingAction;
import p819zq.NearbyAirportOptionsFragment;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: FlightsNearbyAirportsCardViewHolder.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u001a\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001e¨\u0006!²\u0006\u000e\u0010 \u001a\u00020\u001f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsNearbyAirportsCardViewHolder;", "Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsResultsViewHolder;", "Landroidx/compose/ui/platform/ComposeView;", "root", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "flightsNavigationSource", "Lcom/expedia/flights/search/FlightsSearchHandler;", "flightsSearchHandler", "Lcom/expedia/flights/results/tracking/FlightsResultsTracking;", "flightsResultsTracking", "<init>", "(Landroidx/compose/ui/platform/ComposeView;Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;Lcom/expedia/flights/search/FlightsSearchHandler;Lcom/expedia/flights/results/tracking/FlightsResultsTracking;)V", "", "data", "", "bind", "(Ljava/lang/Object;)V", "SetUpNearbyAirportsCardComposableComponent$flights_release", "(Ljava/lang/Object;Landroidx/compose/runtime/a;I)V", "SetUpNearbyAirportsCardComposableComponent", "Lzq/v0$d;", "action", "Landroid/content/Context;", "context", "handleNewAirportSelection$flights_release", "(Lzq/v0$d;Landroid/content/Context;)V", "handleNewAirportSelection", "Landroidx/compose/ui/platform/ComposeView;", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "Lcom/expedia/flights/search/FlightsSearchHandler;", "Lcom/expedia/flights/results/tracking/FlightsResultsTracking;", "", "isVisible", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsNearbyAirportsCardViewHolder extends FlightsResultsViewHolder {
    public static final int $stable = 8;

    @NotNull
    private final FlightsNavigationSource flightsNavigationSource;

    @NotNull
    private final FlightsResultsTracking flightsResultsTracking;

    @NotNull
    private final FlightsSearchHandler flightsSearchHandler;

    @NotNull
    private final ComposeView root;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightsNearbyAirportsCardViewHolder(@NotNull ComposeView root, @NotNull FlightsNavigationSource flightsNavigationSource, @NotNull FlightsSearchHandler flightsSearchHandler, @NotNull FlightsResultsTracking flightsResultsTracking) {
        super(root);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(flightsNavigationSource, "flightsNavigationSource");
        Intrinsics.checkNotNullParameter(flightsSearchHandler, "flightsSearchHandler");
        Intrinsics.checkNotNullParameter(flightsResultsTracking, "flightsResultsTracking");
        this.root = root;
        this.flightsNavigationSource = flightsNavigationSource;
        this.flightsSearchHandler = flightsSearchHandler;
        this.flightsResultsTracking = flightsResultsTracking;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SetUpNearbyAirportsCardComposableComponent$lambda$0(FlightsNearbyAirportsCardViewHolder flightsNearbyAirportsCardViewHolder, Object obj, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        flightsNearbyAirportsCardViewHolder.SetUpNearbyAirportsCardComposableComponent$flights_release(obj, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public final void SetUpNearbyAirportsCardComposableComponent$flights_release(@NotNull final Object data, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(30275610);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(30275610, i15, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsNearbyAirportsCardViewHolder.SetUpNearbyAirportsCardComposableComponent (FlightsNearbyAirportsCardViewHolder.kt:50)");
            }
            if (data instanceof Pair) {
                Function0.m31514c(C76975c.m241308e(-457992694, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsNearbyAirportsCardViewHolder$SetUpNearbyAirportsCardComposableComponent$1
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
                            C3049b.m12472S(-457992694, i16, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsNearbyAirportsCardViewHolder.SetUpNearbyAirportsCardComposableComponent.<anonymous> (FlightsNearbyAirportsCardViewHolder.kt:53)");
                        }
                        C33416e c33416e = C33416e.f126056a;
                        final FlightsNearbyAirportsCardViewHolder flightsNearbyAirportsCardViewHolder = this.this$0;
                        final Object obj = data;
                        c33416e.m99020b(C76975c.m241308e(-211377230, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsNearbyAirportsCardViewHolder$SetUpNearbyAirportsCardComposableComponent$1.1

                            /* compiled from: FlightsNearbyAirportsCardViewHolder.kt */
                            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                            @SourceDebugExtension
                            /* renamed from: com.expedia.flights.results.recyclerView.viewHolders.FlightsNearbyAirportsCardViewHolder$SetUpNearbyAirportsCardComposableComponent$1$1$1, reason: invalid class name and collision with other inner class name */
                            public static final class C894831 implements Function2<InterfaceC3048a, Integer, Unit> {
                                final /* synthetic */ Context $context;
                                final /* synthetic */ Object $data;
                                final /* synthetic */ SnapshotStateMap<String, Boolean> $dialogState;
                                final /* synthetic */ InterfaceC53449i1<Boolean> $isVisible$delegate;
                                final /* synthetic */ InterfaceC74590v $tracking;
                                final /* synthetic */ FlightsNearbyAirportsCardViewHolder this$0;

                                /* compiled from: FlightsNearbyAirportsCardViewHolder.kt */
                                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                                @SourceDebugExtension
                                /* renamed from: com.expedia.flights.results.recyclerView.viewHolders.FlightsNearbyAirportsCardViewHolder$SetUpNearbyAirportsCardComposableComponent$1$1$1$5, reason: invalid class name */
                                public static final class AnonymousClass5 implements Function2<InterfaceC3048a, Integer, Unit> {
                                    final /* synthetic */ Context $context;
                                    final /* synthetic */ Object $data;
                                    final /* synthetic */ SnapshotStateMap<String, Boolean> $dialogState;
                                    final /* synthetic */ FlightsNearbyAirportsCardViewHolder this$0;

                                    public AnonymousClass5(Object obj, FlightsNearbyAirportsCardViewHolder flightsNearbyAirportsCardViewHolder, Context context, SnapshotStateMap<String, Boolean> snapshotStateMap) {
                                        this.$data = obj;
                                        this.this$0 = flightsNearbyAirportsCardViewHolder;
                                        this.$context = context;
                                        this.$dialogState = snapshotStateMap;
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$1$lambda$0(FlightsNearbyAirportsCardViewHolder flightsNearbyAirportsCardViewHolder, Context context, SnapshotStateMap snapshotStateMap, NearbyAirportOptionsFragment.MultiItemShoppingAction multiItemShoppingAction) throws Throwable {
                                        flightsNearbyAirportsCardViewHolder.handleNewAirportSelection$flights_release(multiItemShoppingAction, context);
                                        snapshotStateMap.put(FlightsConstants.PACKAGES_NEARBY_AIRPORTS_SHEET, Boolean.FALSE);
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
                                            C3049b.m12472S(577266385, i14, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsNearbyAirportsCardViewHolder.SetUpNearbyAirportsCardComposableComponent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightsNearbyAirportsCardViewHolder.kt:90)");
                                        }
                                        Object objM122971f = ((Pair) this.$data).m122971f();
                                        Intrinsics.m123813h(objM122971f, "null cannot be cast to non-null type com.eg.shareduicomponents.flights.nearbyAirports.sheet.NearbyAirportsSheetData");
                                        NearbyAirportsSheetData nearbyAirportsSheetData = (NearbyAirportsSheetData) objM122971f;
                                        interfaceC3048a.mo12271u(143037182);
                                        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12203Q(this.$context);
                                        final FlightsNearbyAirportsCardViewHolder flightsNearbyAirportsCardViewHolder = this.this$0;
                                        final Context context = this.$context;
                                        final SnapshotStateMap<String, Boolean> snapshotStateMap = this.$dialogState;
                                        Object objMo12199O = interfaceC3048a.mo12199O();
                                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                            objMo12199O = 
                                            /*  JADX ERROR: Method code generation error
                                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0058: CONSTRUCTOR (r3v1 'objMo12199O' java.lang.Object) = 
                                                  (r0v5 'flightsNearbyAirportsCardViewHolder' com.expedia.flights.results.recyclerView.viewHolders.FlightsNearbyAirportsCardViewHolder A[DONT_INLINE])
                                                  (r1v1 'context' android.content.Context A[DONT_INLINE])
                                                  (r7v1 'snapshotStateMap' y0.x<java.lang.String, java.lang.Boolean> A[DONT_INLINE])
                                                 A[MD:(com.expedia.flights.results.recyclerView.viewHolders.FlightsNearbyAirportsCardViewHolder, android.content.Context, y0.x):void (m)] (LINE:9) call: com.expedia.flights.results.recyclerView.viewHolders.z.<init>(com.expedia.flights.results.recyclerView.viewHolders.FlightsNearbyAirportsCardViewHolder, android.content.Context, y0.x):void type: CONSTRUCTOR in method: com.expedia.flights.results.recyclerView.viewHolders.FlightsNearbyAirportsCardViewHolder.SetUpNearbyAirportsCardComposableComponent.1.1.1.5.invoke(androidx.compose.runtime.a, int):void, file: classes5.dex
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
                                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.flights.results.recyclerView.viewHolders.z, state: NOT_LOADED
                                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                                	... 25 more
                                                */
                                            /*
                                                this = this;
                                                r0 = r9 & 3
                                                r1 = 2
                                                if (r0 != r1) goto L10
                                                boolean r0 = r8.mo12229d()
                                                if (r0 != 0) goto Lc
                                                goto L10
                                            Lc:
                                                r8.mo12256p()
                                                return
                                            L10:
                                                boolean r0 = androidx.compose.runtime.C3049b.m12463J()
                                                if (r0 == 0) goto L1f
                                                r0 = -1
                                                java.lang.String r1 = "com.expedia.flights.results.recyclerView.viewHolders.FlightsNearbyAirportsCardViewHolder.SetUpNearbyAirportsCardComposableComponent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightsNearbyAirportsCardViewHolder.kt:90)"
                                                r2 = 577266385(0x226862d1, float:3.1494176E-18)
                                                androidx.compose.runtime.C3049b.m12472S(r2, r9, r0, r1)
                                            L1f:
                                                java.lang.Object r9 = r7.$data
                                                kotlin.Pair r9 = (kotlin.Pair) r9
                                                java.lang.Object r9 = r9.m122971f()
                                                java.lang.String r0 = "null cannot be cast to non-null type com.eg.shareduicomponents.flights.nearbyAirports.sheet.NearbyAirportsSheetData"
                                                kotlin.jvm.internal.Intrinsics.m123813h(r9, r0)
                                                r2 = r9
                                                k62.b r2 = (k62.NearbyAirportsSheetData) r2
                                                r9 = 143037182(0x88692fe, float:8.099389E-34)
                                                r8.mo12271u(r9)
                                                com.expedia.flights.results.recyclerView.viewHolders.FlightsNearbyAirportsCardViewHolder r9 = r7.this$0
                                                boolean r9 = r8.mo12203Q(r9)
                                                android.content.Context r0 = r7.$context
                                                boolean r0 = r8.mo12203Q(r0)
                                                r9 = r9 | r0
                                                com.expedia.flights.results.recyclerView.viewHolders.FlightsNearbyAirportsCardViewHolder r0 = r7.this$0
                                                android.content.Context r1 = r7.$context
                                                y0.x<java.lang.String, java.lang.Boolean> r7 = r7.$dialogState
                                                java.lang.Object r3 = r8.mo12199O()
                                                if (r9 != 0) goto L56
                                                androidx.compose.runtime.a$a r9 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                                                java.lang.Object r9 = r9.m12453a()
                                                if (r3 != r9) goto L5e
                                            L56:
                                                com.expedia.flights.results.recyclerView.viewHolders.z r3 = new com.expedia.flights.results.recyclerView.viewHolders.z
                                                r3.<init>(r0, r1, r7)
                                                r8.mo12187I(r3)
                                            L5e:
                                                kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
                                                r8.mo12262r()
                                                int r7 = k62.NearbyAirportsSheetData.f150034b
                                                int r5 = r7 << 3
                                                r6 = 1
                                                r1 = 0
                                                r4 = r8
                                                k62.C38786j.m115962p(r1, r2, r3, r4, r5, r6)
                                                boolean r7 = androidx.compose.runtime.C3049b.m12463J()
                                                if (r7 == 0) goto L76
                                                androidx.compose.runtime.C3049b.m12471R()
                                            L76:
                                                return
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.results.recyclerView.viewHolders.C14981x9f079dc2.AnonymousClass1.C894831.AnonymousClass5.invoke(androidx.compose.runtime.a, int):void");
                                        }
                                    }

                                    public C894831(Object obj, SnapshotStateMap<String, Boolean> snapshotStateMap, InterfaceC74590v interfaceC74590v, InterfaceC53449i1<Boolean> interfaceC53449i1, FlightsNearbyAirportsCardViewHolder flightsNearbyAirportsCardViewHolder, Context context) {
                                        this.$data = obj;
                                        this.$dialogState = snapshotStateMap;
                                        this.$tracking = interfaceC74590v;
                                        this.$isVisible$delegate = interfaceC53449i1;
                                        this.this$0 = flightsNearbyAirportsCardViewHolder;
                                        this.$context = context;
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$1$lambda$0(SnapshotStateMap snapshotStateMap) {
                                        snapshotStateMap.put(FlightsConstants.PACKAGES_NEARBY_AIRPORTS_SHEET, Boolean.TRUE);
                                        return Unit.f159932a;
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$3$lambda$2(InterfaceC53449i1 interfaceC53449i1) {
                                        AnonymousClass1.invoke$lambda$3(interfaceC53449i1, false);
                                        return Unit.f159932a;
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$7$lambda$6(InterfaceC74590v interfaceC74590v, Object obj) {
                                        Object objM122971f = ((Pair) obj).m122971f();
                                        Intrinsics.m123813h(objM122971f, "null cannot be cast to non-null type com.eg.shareduicomponents.flights.nearbyAirports.sheet.NearbyAirportsSheetData");
                                        C68042r.m213549l(interfaceC74590v, FlightsNearbyAirportsCardViewHolderKt.toClientSideAnalytics((NearbyAirportsSheetData) objM122971f));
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
                                            C3049b.m12472S(-1434331322, i14, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsNearbyAirportsCardViewHolder.SetUpNearbyAirportsCardComposableComponent.<anonymous>.<anonymous>.<anonymous> (FlightsNearbyAirportsCardViewHolder.kt:61)");
                                        }
                                        Object objM122970e = ((Pair) this.$data).m122970e();
                                        Intrinsics.m123813h(objM122970e, "null cannot be cast to non-null type com.eg.shareduicomponents.flights.nearbyAirports.NearbyAirportsCardData");
                                        NearbyAirportsCardData nearbyAirportsCardData = (NearbyAirportsCardData) objM122970e;
                                        boolean zInvoke$lambda$2 = AnonymousClass1.invoke$lambda$2(this.$isVisible$delegate);
                                        interfaceC3048a.mo12271u(-1100084725);
                                        final SnapshotStateMap<String, Boolean> snapshotStateMap = this.$dialogState;
                                        Object objMo12199O = interfaceC3048a.mo12199O();
                                        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                                        if (objMo12199O == companion.m12453a()) {
                                            objMo12199O = 
                                            /*  JADX ERROR: Method code generation error
                                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0050: CONSTRUCTOR (r4v14 'objMo12199O' java.lang.Object) = (r3v2 'snapshotStateMap' y0.x<java.lang.String, java.lang.Boolean> A[DONT_INLINE]) A[MD:(y0.x):void (m)] (LINE:10) call: com.expedia.flights.results.recyclerView.viewHolders.v.<init>(y0.x):void type: CONSTRUCTOR in method: com.expedia.flights.results.recyclerView.viewHolders.FlightsNearbyAirportsCardViewHolder.SetUpNearbyAirportsCardComposableComponent.1.1.1.invoke(androidx.compose.runtime.a, int):void, file: classes5.dex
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
                                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.flights.results.recyclerView.viewHolders.v, state: NOT_LOADED
                                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                                	... 25 more
                                                */
                                            /*
                                                Method dump skipped, instructions count: 302
                                                To view this dump add '--comments-level debug' option
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.results.recyclerView.viewHolders.C14981x9f079dc2.AnonymousClass1.C894831.invoke(androidx.compose.runtime.a, int):void");
                                        }
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final boolean invoke$lambda$2(InterfaceC53449i1<Boolean> interfaceC53449i1) {
                                        return interfaceC53449i1.getValue().booleanValue();
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final void invoke$lambda$3(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
                                        interfaceC53449i1.setValue(Boolean.valueOf(z14));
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
                                            C3049b.m12472S(-211377230, i17, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsNearbyAirportsCardViewHolder.SetUpNearbyAirportsCardComposableComponent.<anonymous>.<anonymous> (FlightsNearbyAirportsCardViewHolder.kt:54)");
                                        }
                                        Object objMo12231e = interfaceC3048a3.mo12231e(C66903q.m209722U());
                                        if (objMo12231e == null) {
                                            throw new IllegalArgumentException("Required value was null.");
                                        }
                                        InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
                                        Object objMo12231e2 = interfaceC3048a3.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
                                        if (objMo12231e2 == null) {
                                            throw new IllegalArgumentException("Required value was null.");
                                        }
                                        Context context = (Context) objMo12231e2;
                                        interfaceC3048a3.mo12271u(-1244907192);
                                        Object objMo12199O = interfaceC3048a3.mo12199O();
                                        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                                        if (objMo12199O == companion.m12453a()) {
                                            objMo12199O = C24080m0.f85030a.m70969b();
                                            interfaceC3048a3.mo12187I(objMo12199O);
                                        }
                                        SnapshotStateMap snapshotStateMap = (SnapshotStateMap) objMo12199O;
                                        interfaceC3048a3.mo12262r();
                                        interfaceC3048a3.mo12271u(-1244903990);
                                        Object objMo12199O2 = interfaceC3048a3.mo12199O();
                                        if (objMo12199O2 == companion.m12453a()) {
                                            objMo12199O2 = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                                            interfaceC3048a3.mo12187I(objMo12199O2);
                                        }
                                        interfaceC3048a3.mo12262r();
                                        C66903q.m209707F(flightsNearbyAirportsCardViewHolder.flightsResultsTracking, C76975c.m241308e(-1434331322, true, new C894831(obj, snapshotStateMap, tracking, (InterfaceC53449i1) objMo12199O2, flightsNearbyAirportsCardViewHolder, context), interfaceC3048a3, 54), interfaceC3048a3, 48);
                                        if (C3049b.m12463J()) {
                                            C3049b.m12471R();
                                        }
                                    }
                                }, interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.results.recyclerView.viewHolders.u
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FlightsNearbyAirportsCardViewHolder.SetUpNearbyAirportsCardComposableComponent$lambda$0(this.f52326d, data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }

            @Override // com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsViewHolder
            public void bind(@NotNull final Object data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.root.setContent(C76975c.m241306c(-1865213417, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsNearbyAirportsCardViewHolder.bind.1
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
                            C3049b.m12472S(-1865213417, i14, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsNearbyAirportsCardViewHolder.bind.<anonymous> (FlightsNearbyAirportsCardViewHolder.kt:44)");
                        }
                        FlightsNearbyAirportsCardViewHolder.this.SetUpNearbyAirportsCardComposableComponent$flights_release(data, interfaceC3048a, 0);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }));
            }

            public final void handleNewAirportSelection$flights_release(NearbyAirportOptionsFragment.MultiItemShoppingAction action, @NotNull Context context) throws Throwable {
                FlightSearchMultiItemShoppingAction flightSearchMultiItemShoppingAction;
                FlightSearchMultiItemShoppingAction.Flight flight;
                FlightSearchMultiItemShoppingAction.Primary primary;
                FlightSearchParams flightSearchParamsBuildParamsWithUpdatedDateForNearbyAirport;
                Intrinsics.checkNotNullParameter(context, "context");
                if (action == null || (flightSearchMultiItemShoppingAction = action.getFlightSearchMultiItemShoppingAction()) == null) {
                    return;
                }
                ShoppingContext.MultiItem multiItem = flightSearchMultiItemShoppingAction.getShoppingContext().getShoppingContext().getMultiItem();
                if (multiItem != null) {
                    this.flightsSearchHandler.setNearByAirportSessionId(multiItem.getId(), multiItem.getPackageType());
                }
                int integer = context.getResources().getInteger(C14424R.integer.calendar_max_duration_range_flight);
                List<FlightSearchMultiItemShoppingAction.Flight> listM277601b = flightSearchMultiItemShoppingAction.getMultiItemSearchContext().m277601b();
                if (listM277601b == null || (flight = (FlightSearchMultiItemShoppingAction.Flight) CollectionsKt.firstOrNull(listM277601b)) == null || (primary = flight.getPrimary()) == null) {
                    return;
                }
                FlightSearchMultiItemShoppingAction.JourneyCriteria journeyCriteria = (FlightSearchMultiItemShoppingAction.JourneyCriteria) CollectionsKt.m123361v0(primary.m277604a());
                SuggestionV4 airportSuggestion = FlightsNearbyAirportsCardViewHolderKt.toAirportSuggestion(journeyCriteria.getFlightsJourneyCriteria().getOrigin());
                SuggestionV4 airportSuggestion2 = FlightsNearbyAirportsCardViewHolderKt.toAirportSuggestion(journeyCriteria.getFlightsJourneyCriteria().getDestination());
                FlightSearchParams searchParams = this.flightsSearchHandler.getSearchParams();
                if (searchParams == null || (flightSearchParamsBuildParamsWithUpdatedDateForNearbyAirport = searchParams.buildParamsWithUpdatedDateForNearbyAirport(integer, integer, airportSuggestion, airportSuggestion2)) == null) {
                    return;
                }
                FlightsSearchHandler.doFlightSearch$default(this.flightsSearchHandler, 0, flightSearchParamsBuildParamsWithUpdatedDateForNearbyAirport, FlightSearchTriggerSource.NEARBY_AIRPORT_SEARCH, false, (FlightsMetaParams) null, (InsuranceCriteriaInput) null, (String) null, false, 248, (Object) null);
                this.flightsNavigationSource.handleNearbyAirportChange(0);
            }
        }
