package com.expedia.bookingservicing;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.utils.navigation.DeepLinkActionHandler;
import com.expedia.bookingservicing.common.action.BookingServicingAction;
import com.expedia.bookingservicing.shared.p104vm.BookingServicingVm;
import com.expedia.flights.search.FlightsSearchHandler;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.navigation.FlightsNavigationSourceProviderFactory;
import kotlin.AbstractC33737j0;
import kotlin.C33721b0;
import kotlin.C33747p;
import kotlin.Function0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p338j7.C36208j;
import p595s4.C67895a;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;

/* compiled from: BookingServicingFragment.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u001d\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0000¢\u0006\u0002\b*R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006+"}, m122960d2 = {"Lcom/expedia/bookingservicing/BookingServicingFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "searchHandler", "Lcom/expedia/flights/search/FlightsSearchHandler;", "getSearchHandler", "()Lcom/expedia/flights/search/FlightsSearchHandler;", "setSearchHandler", "(Lcom/expedia/flights/search/FlightsSearchHandler;)V", "deeeplinkActionHandler", "Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", "getDeeeplinkActionHandler", "()Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", "setDeeeplinkActionHandler", "(Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;)V", "nonFatalLogger", "Lcom/expedia/bookings/services/NonFatalLogger;", "getNonFatalLogger", "()Lcom/expedia/bookings/services/NonFatalLogger;", "setNonFatalLogger", "(Lcom/expedia/bookings/services/NonFatalLogger;)V", "flightsNavigationSourceProviderFactory", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSourceProviderFactory;", "getFlightsNavigationSourceProviderFactory", "()Lcom/expedia/flights/shared/navigation/FlightsNavigationSourceProviderFactory;", "setFlightsNavigationSourceProviderFactory", "(Lcom/expedia/flights/shared/navigation/FlightsNavigationSourceProviderFactory;)V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "goToFlightsCko", "", "context", "Landroid/content/Context;", "uri", "", "goToFlightsCko$BookingServicing_release", "BookingServicing_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class BookingServicingFragment extends Fragment {
    public static final int $stable = 8;
    public DeepLinkActionHandler deeeplinkActionHandler;
    public FlightsNavigationSourceProviderFactory flightsNavigationSourceProviderFactory;
    public NonFatalLogger nonFatalLogger;
    public FlightsSearchHandler searchHandler;

    @NotNull
    public final DeepLinkActionHandler getDeeeplinkActionHandler() {
        DeepLinkActionHandler deepLinkActionHandler = this.deeeplinkActionHandler;
        if (deepLinkActionHandler != null) {
            return deepLinkActionHandler;
        }
        Intrinsics.m123828w("deeeplinkActionHandler");
        return null;
    }

    @NotNull
    public final FlightsNavigationSourceProviderFactory getFlightsNavigationSourceProviderFactory() {
        FlightsNavigationSourceProviderFactory flightsNavigationSourceProviderFactory = this.flightsNavigationSourceProviderFactory;
        if (flightsNavigationSourceProviderFactory != null) {
            return flightsNavigationSourceProviderFactory;
        }
        Intrinsics.m123828w("flightsNavigationSourceProviderFactory");
        return null;
    }

    @NotNull
    public final NonFatalLogger getNonFatalLogger() {
        NonFatalLogger nonFatalLogger = this.nonFatalLogger;
        if (nonFatalLogger != null) {
            return nonFatalLogger;
        }
        Intrinsics.m123828w("nonFatalLogger");
        return null;
    }

    @NotNull
    public final FlightsSearchHandler getSearchHandler() {
        FlightsSearchHandler flightsSearchHandler = this.searchHandler;
        if (flightsSearchHandler != null) {
            return flightsSearchHandler;
        }
        Intrinsics.m123828w("searchHandler");
        return null;
    }

    public final void goToFlightsCko$BookingServicing_release(@NotNull Context context, @NotNull String uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        getFlightsNavigationSourceProviderFactory().getFlightsNavSourceProvider(context).navigateToWebCKO(uri);
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C10637Ui.setFullScreen(getContext(), false);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        final ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
        composeView.setContent(C76975c.m241306c(1254061078, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.BookingServicingFragment$onCreateView$1$1

            /* compiled from: BookingServicingFragment.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookingservicing.BookingServicingFragment$onCreateView$1$1$1 */
            public static final class C129771 implements Function2<InterfaceC3048a, Integer, Unit> {
                final /* synthetic */ ComposeView $this_apply;
                final /* synthetic */ BookingServicingFragment this$0;

                public C129771(BookingServicingFragment bookingServicingFragment, ComposeView composeView) {
                    this.this$0 = bookingServicingFragment;
                    this.$this_apply = composeView;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$5$lambda$4(C33721b0 c33721b0, final BookingServicingFragment bookingServicingFragment, BookingServicingVm bookingServicingVm, final ComposeView composeView, BookingServicingAction it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    Function1 function1 = 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0007: CONSTRUCTOR (r3v0 'function1' kotlin.jvm.functions.Function1) = 
                          (r11v0 'bookingServicingFragment' com.expedia.bookingservicing.BookingServicingFragment A[DONT_INLINE])
                          (r13v0 'composeView' androidx.compose.ui.platform.ComposeView A[DONT_INLINE])
                         A[DECLARE_VAR, MD:(com.expedia.bookingservicing.BookingServicingFragment, androidx.compose.ui.platform.ComposeView):void (m)] (LINE:8) call: com.expedia.bookingservicing.b.<init>(com.expedia.bookingservicing.BookingServicingFragment, androidx.compose.ui.platform.ComposeView):void type: CONSTRUCTOR in method: com.expedia.bookingservicing.BookingServicingFragment$onCreateView$1$1.1.invoke$lambda$5$lambda$4(i7.b0, com.expedia.bookingservicing.BookingServicingFragment, com.expedia.bookingservicing.shared.vm.BookingServicingVm, androidx.compose.ui.platform.ComposeView, com.expedia.bookingservicing.common.action.BookingServicingAction):kotlin.Unit, file: classes5.dex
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
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.bookingservicing.b, state: NOT_LOADED
                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                        	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                        	... 15 more
                        */
                    /*
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                        com.expedia.bookingservicing.b r3 = new com.expedia.bookingservicing.b
                        r3.<init>(r11, r13)
                        com.expedia.bookingservicing.c r4 = new com.expedia.bookingservicing.c
                        r4.<init>(r11)
                        com.expedia.bookingservicing.d r5 = new com.expedia.bookingservicing.d
                        r5.<init>(r11)
                        com.expedia.flights.search.FlightsSearchHandler r6 = r11.getSearchHandler()
                        com.expedia.bookings.utils.navigation.DeepLinkActionHandler r7 = r11.getDeeeplinkActionHandler()
                        com.expedia.bookingservicing.BookingServicingFragment$onCreateView$1$1$1$1$1$4 r8 = new com.expedia.bookingservicing.BookingServicingFragment$onCreateView$1$1$1$1$1$4
                        r8.<init>(r12)
                        android.content.Context r9 = r11.requireContext()
                        java.lang.String r11 = "requireContext(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r11)
                        r2 = r10
                        r1 = r14
                        com.expedia.bookingservicing.common.action.BookingServicingActionHandlerKt.handleServicingAction(r1, r2, r3, r4, r5, r6, r7, r8, r9)
                        kotlin.Unit r10 = kotlin.Unit.f159932a
                        return r10
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookingservicing.BookingServicingFragment$onCreateView$1$1.C129771.invoke$lambda$5$lambda$4(i7.b0, com.expedia.bookingservicing.BookingServicingFragment, com.expedia.bookingservicing.shared.vm.BookingServicingVm, androidx.compose.ui.platform.ComposeView, com.expedia.bookingservicing.common.action.BookingServicingAction):kotlin.Unit");
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$5$lambda$4$lambda$0(BookingServicingFragment bookingServicingFragment, ComposeView composeView, String uri) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    Context context = composeView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    bookingServicingFragment.goToFlightsCko$BookingServicing_release(context, uri);
                    return Unit.f159932a;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$5$lambda$4$lambda$2(BookingServicingFragment bookingServicingFragment, int i14) {
                    bookingServicingFragment.getNonFatalLogger().log("Instance ID: BookingServicingFragment - Search Handler: " + bookingServicingFragment.getSearchHandler().getClass().hashCode());
                    C33747p c33747pM22033c = NavHostFragment.INSTANCE.m22033c(bookingServicingFragment);
                    int i15 = C12979R.id.action_flightSearchFragment_to_flights_module_navigation;
                    Bundle bundle = new Bundle();
                    bundle.putInt(FlightsConstants.LEG_NUMBER, i14);
                    Unit unit = Unit.f159932a;
                    c33747pM22033c.m100268P(i15, bundle);
                    return Unit.f159932a;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$5$lambda$4$lambda$3(BookingServicingFragment bookingServicingFragment) {
                    bookingServicingFragment.requireActivity().getOnBackPressedDispatcher().m4808l();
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
                        C3049b.m12472S(-109431285, i14, -1, "com.expedia.bookingservicing.BookingServicingFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (BookingServicingFragment.kt:50)");
                    }
                    final C33721b0 c33721b0M108295e = C36208j.m108295e(new AbstractC33737j0[0], interfaceC3048a, 0);
                    interfaceC3048a.mo12197N(1890788296);
                    InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, C81550a.f337112c);
                    if (interfaceC4101i1M258235a == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    C4095g1.c cVarM213168a = C67895a.m213168a(interfaceC4101i1M258235a, interfaceC3048a, 8);
                    interfaceC3048a.mo12197N(1729797275);
                    AbstractC4086d1 abstractC4086d1M258241d = C81552c.m258241d(BookingServicingVm.class, interfaceC4101i1M258235a, null, cVarM213168a, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 36936, 0);
                    interfaceC3048a.mo12221Z();
                    interfaceC3048a.mo12221Z();
                    final BookingServicingVm bookingServicingVm = (BookingServicingVm) abstractC4086d1M258241d;
                    Bundle arguments = this.this$0.getArguments();
                    Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "BookingServicingView");
                    interfaceC3048a.mo12271u(-1420842269);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(c33721b0M108295e) | interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12203Q(this.$this_apply) | interfaceC3048a.mo12203Q(bookingServicingVm);
                    final BookingServicingFragment bookingServicingFragment = this.this$0;
                    final ComposeView composeView = this.$this_apply;
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = 
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x00a7: CONSTRUCTOR (r0v5 'objMo12199O' java.lang.Object) = 
                              (r1v1 'c33721b0M108295e' i7.b0 A[DONT_INLINE])
                              (r12v15 'bookingServicingFragment' com.expedia.bookingservicing.BookingServicingFragment A[DONT_INLINE])
                              (r4v2 'bookingServicingVm' com.expedia.bookingservicing.shared.vm.BookingServicingVm A[DONT_INLINE])
                              (r10v2 'composeView' androidx.compose.ui.platform.ComposeView A[DONT_INLINE])
                             A[MD:(i7.b0, com.expedia.bookingservicing.BookingServicingFragment, com.expedia.bookingservicing.shared.vm.BookingServicingVm, androidx.compose.ui.platform.ComposeView):void (m)] (LINE:21) call: com.expedia.bookingservicing.a.<init>(i7.b0, com.expedia.bookingservicing.BookingServicingFragment, com.expedia.bookingservicing.shared.vm.BookingServicingVm, androidx.compose.ui.platform.ComposeView):void type: CONSTRUCTOR in method: com.expedia.bookingservicing.BookingServicingFragment$onCreateView$1$1.1.invoke(androidx.compose.runtime.a, int):void, file: classes5.dex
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
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.bookingservicing.a, state: NOT_LOADED
                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                            	... 29 more
                            */
                        /*
                            this = this;
                            r0 = r12 & 3
                            r1 = 2
                            if (r0 != r1) goto L10
                            boolean r0 = r11.mo12229d()
                            if (r0 != 0) goto Lc
                            goto L10
                        Lc:
                            r11.mo12256p()
                            return
                        L10:
                            boolean r0 = androidx.compose.runtime.C3049b.m12463J()
                            if (r0 == 0) goto L1f
                            r0 = -1
                            java.lang.String r1 = "com.expedia.bookingservicing.BookingServicingFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (BookingServicingFragment.kt:50)"
                            r2 = -109431285(0xfffffffff97a360b, float:-8.1198146E34)
                            androidx.compose.runtime.C3049b.m12472S(r2, r12, r0, r1)
                        L1f:
                            r12 = 0
                            i7.j0[] r0 = new kotlin.AbstractC33737j0[r12]
                            i7.b0 r1 = p338j7.C36208j.m108295e(r0, r11, r12)
                            r12 = 1890788296(0x70b323c8, float:4.435286E29)
                            r11.mo12197N(r12)
                            x4.a r12 = p727x4.C81550a.f337110a
                            int r0 = p727x4.C81550a.f337112c
                            androidx.lifecycle.i1 r3 = r12.m258235a(r11, r0)
                            if (r3 == 0) goto Lc3
                            r12 = 8
                            androidx.lifecycle.g1$c r5 = p595s4.C67895a.m213168a(r3, r11, r12)
                            r12 = 1729797275(0x671a9c9b, float:7.301333E23)
                            r11.mo12197N(r12)
                            boolean r12 = r3 instanceof androidx.view.InterfaceC4121o
                            if (r12 == 0) goto L4f
                            r12 = r3
                            androidx.lifecycle.o r12 = (androidx.view.InterfaceC4121o) r12
                            w4.a r12 = r12.getDefaultViewModelCreationExtras()
                        L4d:
                            r6 = r12
                            goto L52
                        L4f:
                            w4.a$a r12 = p692w4.AbstractC78835a.a.f323498b
                            goto L4d
                        L52:
                            r8 = 36936(0x9048, float:5.1758E-41)
                            r9 = 0
                            java.lang.Class<com.expedia.bookingservicing.shared.vm.BookingServicingVm> r2 = com.expedia.bookingservicing.shared.p104vm.BookingServicingVm.class
                            r4 = 0
                            r7 = r11
                            androidx.lifecycle.d1 r11 = p727x4.C81552c.m258241d(r2, r3, r4, r5, r6, r7, r8, r9)
                            r6 = r7
                            r6.mo12221Z()
                            r6.mo12221Z()
                            r4 = r11
                            com.expedia.bookingservicing.shared.vm.BookingServicingVm r4 = (com.expedia.bookingservicing.shared.p104vm.BookingServicingVm) r4
                            com.expedia.bookingservicing.BookingServicingFragment r11 = r10.this$0
                            android.os.Bundle r3 = r11.getArguments()
                            androidx.compose.ui.Modifier$Companion r11 = androidx.compose.p019ui.Modifier.INSTANCE
                            java.lang.String r12 = "BookingServicingView"
                            androidx.compose.ui.Modifier r2 = androidx.compose.p019ui.platform.C3519q2.m15206a(r11, r12)
                            r11 = -1420842269(0xffffffffab4faae3, float:-7.3778326E-13)
                            r6.mo12271u(r11)
                            boolean r11 = r6.mo12203Q(r1)
                            com.expedia.bookingservicing.BookingServicingFragment r12 = r10.this$0
                            boolean r12 = r6.mo12203Q(r12)
                            r11 = r11 | r12
                            androidx.compose.ui.platform.ComposeView r12 = r10.$this_apply
                            boolean r12 = r6.mo12203Q(r12)
                            r11 = r11 | r12
                            boolean r12 = r6.mo12203Q(r4)
                            r11 = r11 | r12
                            com.expedia.bookingservicing.BookingServicingFragment r12 = r10.this$0
                            androidx.compose.ui.platform.ComposeView r10 = r10.$this_apply
                            java.lang.Object r0 = r6.mo12199O()
                            if (r11 != 0) goto La5
                            androidx.compose.runtime.a$a r11 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                            java.lang.Object r11 = r11.m12453a()
                            if (r0 != r11) goto Lad
                        La5:
                            com.expedia.bookingservicing.a r0 = new com.expedia.bookingservicing.a
                            r0.<init>(r1, r12, r4, r10)
                            r6.mo12187I(r0)
                        Lad:
                            r5 = r0
                            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
                            r6.mo12262r()
                            r7 = 48
                            r8 = 0
                            com.expedia.bookingservicing.navigation.compose.BookingServicingNavHostKt.BookingServicingNavHost(r1, r2, r3, r4, r5, r6, r7, r8)
                            boolean r10 = androidx.compose.runtime.C3049b.m12463J()
                            if (r10 == 0) goto Lc2
                            androidx.compose.runtime.C3049b.m12471R()
                        Lc2:
                            return
                        Lc3:
                            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                            java.lang.String r11 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
                            r10.<init>(r11)
                            throw r10
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookingservicing.BookingServicingFragment$onCreateView$1$1.C129771.invoke(androidx.compose.runtime.a, int):void");
                    }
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
                        C3049b.m12472S(1254061078, i14, -1, "com.expedia.bookingservicing.BookingServicingFragment.onCreateView.<anonymous>.<anonymous> (BookingServicingFragment.kt:49)");
                    }
                    Function0.m31514c(C76975c.m241308e(-109431285, true, new C129771(this.this$0, composeView), interfaceC3048a, 54), interfaceC3048a, 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }));
            return composeView;
        }

        public final void setDeeeplinkActionHandler(@NotNull DeepLinkActionHandler deepLinkActionHandler) {
            Intrinsics.checkNotNullParameter(deepLinkActionHandler, "<set-?>");
            this.deeeplinkActionHandler = deepLinkActionHandler;
        }

        public final void setFlightsNavigationSourceProviderFactory(@NotNull FlightsNavigationSourceProviderFactory flightsNavigationSourceProviderFactory) {
            Intrinsics.checkNotNullParameter(flightsNavigationSourceProviderFactory, "<set-?>");
            this.flightsNavigationSourceProviderFactory = flightsNavigationSourceProviderFactory;
        }

        public final void setNonFatalLogger(@NotNull NonFatalLogger nonFatalLogger) {
            Intrinsics.checkNotNullParameter(nonFatalLogger, "<set-?>");
            this.nonFatalLogger = nonFatalLogger;
        }

        public final void setSearchHandler(@NotNull FlightsSearchHandler flightsSearchHandler) {
            Intrinsics.checkNotNullParameter(flightsSearchHandler, "<set-?>");
            this.searchHandler = flightsSearchHandler;
        }
    }
