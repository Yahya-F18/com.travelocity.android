package com.expedia.bookings.androidcommon.fragments;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.C4030r0;
import androidx.fragment.app.Fragment;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.dialog.FullScreenDialogFragment;
import com.expedia.bookings.androidcommon.viewmodel.BlockingBannerDialogViewModel;
import com.expedia.bookings.utils.theme.AppThemeKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import p692w4.AbstractC78835a;

/* compiled from: BlockingBannerDialogFragment.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R(\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u0015\u0010\u0016\u0012\u0004\b\u001b\u0010\u0003\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/fragments/BlockingBannerDialogFragment;", "Lcom/expedia/bookings/androidcommon/dialog/FullScreenDialogFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "vrboAppLink", "Ljava/lang/String;", "vrboHelpLink", "Landroidx/lifecycle/g1$c;", "viewModelFactory", "Landroidx/lifecycle/g1$c;", "getViewModelFactory", "()Landroidx/lifecycle/g1$c;", "setViewModelFactory", "(Landroidx/lifecycle/g1$c;)V", "getViewModelFactory$annotations", "Lcom/expedia/bookings/androidcommon/viewmodel/BlockingBannerDialogViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/bookings/androidcommon/viewmodel/BlockingBannerDialogViewModel;", "viewModel", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class BlockingBannerDialogFragment extends FullScreenDialogFragment {
    public static final int $stable = 8;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    public C4095g1.c viewModelFactory;

    @NotNull
    private final String vrboAppLink = "https://t.vrbo.io/T8iQZtJ3k1";

    @NotNull
    private final String vrboHelpLink = "https://help.vrbo.com/?t=traveler";

    public BlockingBannerDialogFragment() {
        Function0 function0 = new Function0() { // from class: com.expedia.bookings.androidcommon.fragments.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f47657d.getViewModelFactory();
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.expedia.bookings.androidcommon.fragments.BlockingBannerDialogFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazyM122955a = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, new Function0<InterfaceC4101i1>() { // from class: com.expedia.bookings.androidcommon.fragments.BlockingBannerDialogFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InterfaceC4101i1 invoke() {
                return (InterfaceC4101i1) function02.invoke();
            }
        });
        final Function0 function03 = null;
        this.viewModel = C4030r0.m18440b(this, Reflection.m123839c(BlockingBannerDialogViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.androidcommon.fragments.BlockingBannerDialogFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                C4098h1 viewModelStore = C4030r0.m18441c(lazyM122955a).getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "owner.viewModelStore");
                return viewModelStore;
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.androidcommon.fragments.BlockingBannerDialogFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function04 = function03;
                if (function04 != null && (abstractC78835a = (AbstractC78835a) function04.invoke()) != null) {
                    return abstractC78835a;
                }
                InterfaceC4101i1 interfaceC4101i1M18441c = C4030r0.m18441c(lazyM122955a);
                InterfaceC4121o interfaceC4121o = interfaceC4101i1M18441c instanceof InterfaceC4121o ? (InterfaceC4121o) interfaceC4101i1M18441c : null;
                AbstractC78835a defaultViewModelCreationExtras = interfaceC4121o != null ? interfaceC4121o.getDefaultViewModelCreationExtras() : null;
                return defaultViewModelCreationExtras == null ? AbstractC78835a.a.f323498b : defaultViewModelCreationExtras;
            }
        }, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BlockingBannerDialogViewModel getViewModel() {
        return (BlockingBannerDialogViewModel) this.viewModel.getValue();
    }

    @NotNull
    public final C4095g1.c getViewModelFactory() {
        C4095g1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.m123828w("viewModelFactory");
        return null;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setCancelable(false);
        getViewModel().onBannerPresented();
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        final ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setContent(C76975c.m241306c(1192169780, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.fragments.BlockingBannerDialogFragment$onCreateView$1$1

            /* compiled from: BlockingBannerDialogFragment.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.androidcommon.fragments.BlockingBannerDialogFragment$onCreateView$1$1$1 */
            public static final class C103011 implements Function2<InterfaceC3048a, Integer, Unit> {
                final /* synthetic */ ComposeView $this_apply;
                final /* synthetic */ BlockingBannerDialogFragment this$0;

                public C103011(BlockingBannerDialogFragment blockingBannerDialogFragment, ComposeView composeView) {
                    this.this$0 = blockingBannerDialogFragment;
                    this.$this_apply = composeView;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$1$lambda$0(BlockingBannerDialogFragment blockingBannerDialogFragment, ComposeView composeView) {
                    blockingBannerDialogFragment.getViewModel().onAppDownloadSelected();
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(blockingBannerDialogFragment.vrboAppLink));
                    Context context = composeView.getContext();
                    if (context != null) {
                        context.startActivity(intent);
                    }
                    return Unit.f159932a;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$3$lambda$2(BlockingBannerDialogFragment blockingBannerDialogFragment, ComposeView composeView) {
                    blockingBannerDialogFragment.getViewModel().onHelpSelected();
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(blockingBannerDialogFragment.vrboHelpLink));
                    Context context = composeView.getContext();
                    if (context != null) {
                        context.startActivity(intent);
                    }
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                    invoke(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-737115095, i14, -1, "com.expedia.bookings.androidcommon.fragments.BlockingBannerDialogFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (BlockingBannerDialogFragment.kt:42)");
                    }
                    String strM223057b = C71330i.m223057b(C10001R.string.blocking_banner_head, interfaceC3048a, 0);
                    String strM223057b2 = C71330i.m223057b(C10001R.string.blocking_banner_bottom_link, interfaceC3048a, 0);
                    String strM223057b3 = C71330i.m223057b(C10001R.string.blocking_banner_description, interfaceC3048a, 0);
                    interfaceC3048a.mo12271u(-610460908);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12203Q(this.$this_apply);
                    final BlockingBannerDialogFragment blockingBannerDialogFragment = this.this$0;
                    final ComposeView composeView = this.$this_apply;
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = 
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0059: CONSTRUCTOR (r5v1 'objMo12199O' java.lang.Object) = 
                              (r0v5 'blockingBannerDialogFragment' com.expedia.bookings.androidcommon.fragments.BlockingBannerDialogFragment A[DONT_INLINE])
                              (r4v0 'composeView' androidx.compose.ui.platform.ComposeView A[DONT_INLINE])
                             A[MD:(com.expedia.bookings.androidcommon.fragments.BlockingBannerDialogFragment, androidx.compose.ui.platform.ComposeView):void (m)] (LINE:11) call: com.expedia.bookings.androidcommon.fragments.b.<init>(com.expedia.bookings.androidcommon.fragments.BlockingBannerDialogFragment, androidx.compose.ui.platform.ComposeView):void type: CONSTRUCTOR in method: com.expedia.bookings.androidcommon.fragments.BlockingBannerDialogFragment$onCreateView$1$1.1.invoke(androidx.compose.runtime.a, int):void, file: classes3.dex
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
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.bookings.androidcommon.fragments.b, state: NOT_LOADED
                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                            	... 25 more
                            */
                        /*
                            this = this;
                            r0 = r10 & 3
                            r1 = 2
                            if (r0 != r1) goto L10
                            boolean r0 = r9.mo12229d()
                            if (r0 != 0) goto Lc
                            goto L10
                        Lc:
                            r9.mo12256p()
                            return
                        L10:
                            boolean r0 = androidx.compose.runtime.C3049b.m12463J()
                            if (r0 == 0) goto L1f
                            r0 = -1
                            java.lang.String r1 = "com.expedia.bookings.androidcommon.fragments.BlockingBannerDialogFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (BlockingBannerDialogFragment.kt:42)"
                            r2 = -737115095(0xffffffffd4108429, float:-2.48277028E12)
                            androidx.compose.runtime.C3049b.m12472S(r2, r10, r0, r1)
                        L1f:
                            int r10 = com.expedia.bookings.androidcommon.C10001R.string.blocking_banner_head
                            r0 = 0
                            java.lang.String r1 = p607t1.C71330i.m223057b(r10, r9, r0)
                            int r10 = com.expedia.bookings.androidcommon.C10001R.string.blocking_banner_bottom_link
                            java.lang.String r2 = p607t1.C71330i.m223057b(r10, r9, r0)
                            int r10 = com.expedia.bookings.androidcommon.C10001R.string.blocking_banner_description
                            java.lang.String r3 = p607t1.C71330i.m223057b(r10, r9, r0)
                            r10 = -610460908(0xffffffffdb9d1b14, float:-8.8442688E16)
                            r9.mo12271u(r10)
                            com.expedia.bookings.androidcommon.fragments.BlockingBannerDialogFragment r10 = r8.this$0
                            boolean r10 = r9.mo12203Q(r10)
                            androidx.compose.ui.platform.ComposeView r0 = r8.$this_apply
                            boolean r0 = r9.mo12203Q(r0)
                            r10 = r10 | r0
                            com.expedia.bookings.androidcommon.fragments.BlockingBannerDialogFragment r0 = r8.this$0
                            androidx.compose.ui.platform.ComposeView r4 = r8.$this_apply
                            java.lang.Object r5 = r9.mo12199O()
                            if (r10 != 0) goto L57
                            androidx.compose.runtime.a$a r10 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                            java.lang.Object r10 = r10.m12453a()
                            if (r5 != r10) goto L5f
                        L57:
                            com.expedia.bookings.androidcommon.fragments.b r5 = new com.expedia.bookings.androidcommon.fragments.b
                            r5.<init>(r0, r4)
                            r9.mo12187I(r5)
                        L5f:
                            r4 = r5
                            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
                            r9.mo12262r()
                            r10 = -610448946(0xffffffffdb9d49ce, float:-8.8545441E16)
                            r9.mo12271u(r10)
                            com.expedia.bookings.androidcommon.fragments.BlockingBannerDialogFragment r10 = r8.this$0
                            boolean r10 = r9.mo12203Q(r10)
                            androidx.compose.ui.platform.ComposeView r0 = r8.$this_apply
                            boolean r0 = r9.mo12203Q(r0)
                            r10 = r10 | r0
                            com.expedia.bookings.androidcommon.fragments.BlockingBannerDialogFragment r0 = r8.this$0
                            androidx.compose.ui.platform.ComposeView r8 = r8.$this_apply
                            java.lang.Object r5 = r9.mo12199O()
                            if (r10 != 0) goto L8a
                            androidx.compose.runtime.a$a r10 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                            java.lang.Object r10 = r10.m12453a()
                            if (r5 != r10) goto L92
                        L8a:
                            com.expedia.bookings.androidcommon.fragments.c r5 = new com.expedia.bookings.androidcommon.fragments.c
                            r5.<init>(r0, r8)
                            r9.mo12187I(r5)
                        L92:
                            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
                            r9.mo12262r()
                            r7 = 0
                            r6 = r9
                            com.expedia.bookings.androidcommon.composer.BlockingBannerComposerKt.BlockingBannerComponent(r1, r2, r3, r4, r5, r6, r7)
                            boolean r8 = androidx.compose.runtime.C3049b.m12463J()
                            if (r8 == 0) goto La5
                            androidx.compose.runtime.C3049b.m12471R()
                        La5:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.androidcommon.fragments.BlockingBannerDialogFragment$onCreateView$1$1.C103011.invoke(androidx.compose.runtime.a, int):void");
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
                        C3049b.m12472S(1192169780, i14, -1, "com.expedia.bookings.androidcommon.fragments.BlockingBannerDialogFragment.onCreateView.<anonymous>.<anonymous> (BlockingBannerDialogFragment.kt:41)");
                    }
                    AppThemeKt.AppTheme(C76975c.m241308e(-737115095, true, new C103011(this.this$0, composeView), interfaceC3048a, 54), interfaceC3048a, 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }));
            return composeView;
        }

        public final void setViewModelFactory(@NotNull C4095g1.c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "<set-?>");
            this.viewModelFactory = cVar;
        }

        public static /* synthetic */ void getViewModelFactory$annotations() {
        }
    }
