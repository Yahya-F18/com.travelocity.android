package com.expedia.profile.activity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.AbstractC4020m0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.C4117m;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSFloatingLoader;
import com.expedia.android.design.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.SpaceDecoration;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.profile.C17494R;
import com.expedia.profile.personalinfo.ProfileActivityViewModel;
import com.google.android.material.snackbar.Snackbar;
import j23.AbstractC36062d;
import j23.C36070l;
import java.util.List;
import jr3.C37921a;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import nd3.AbstractC54976y;
import nd3.EnumC54971t;
import nd3.EnumC54973v;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: ProfileActivity.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003J#\u0010\u0011\u001a\u00020\u00062\u0012\u0010\u0010\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\u001c\u0010\u0003J\r\u0010\u001d\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u001eR\u001d\u0010$\u001a\u0004\u0018\u00010\u001f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020%8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020*8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b,\u0010-R\u001b\u00103\u001a\u00020/8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b0\u0010!\u001a\u0004\b1\u00102R\"\u00105\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0016\u0010<\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006>"}, m122960d2 = {"Lcom/expedia/profile/activity/ProfileActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "", GrowthMobileProviderImpl.MESSAGE, "", "showSnackbar", "(Ljava/lang/String;)V", "", "position", "scrollToPosition", "(I)V", "setupToolBar", "", "Lj23/d;", "items", "submitList", "(Ljava/util/List;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/MotionEvent;", "ev", "", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "onBackPressed", "getCloseIconContentDescription", "()Ljava/lang/String;", "Landroidx/compose/ui/platform/ComposeView;", "toolbarComposeView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getToolbarComposeView", "()Landroidx/compose/ui/platform/ComposeView;", "toolbarComposeView", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView$delegate", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/expedia/android/design/component/UDSFloatingLoader;", "loader$delegate", "getLoader", "()Lcom/expedia/android/design/component/UDSFloatingLoader;", "loader", "Landroid/view/View;", "containerView$delegate", "getContainerView", "()Landroid/view/View;", "containerView", "Lcom/expedia/profile/personalinfo/ProfileActivityViewModel;", "viewModel", "Lcom/expedia/profile/personalinfo/ProfileActivityViewModel;", "getViewModel", "()Lcom/expedia/profile/personalinfo/ProfileActivityViewModel;", "setViewModel", "(Lcom/expedia/profile/personalinfo/ProfileActivityViewModel;)V", "Lj23/l;", "egcAdapter", "Lj23/l;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ProfileActivity extends AbstractAppCompatActivity {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(ProfileActivity.class, "toolbarComposeView", "getToolbarComposeView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(ProfileActivity.class, "recyclerView", "getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;", 0)), Reflection.m123848l(new PropertyReference1Impl(ProfileActivity.class, "loader", "getLoader()Lcom/expedia/android/design/component/UDSFloatingLoader;", 0)), Reflection.m123848l(new PropertyReference1Impl(ProfileActivity.class, "containerView", "getContainerView()Landroid/view/View;", 0))};
    public static final int $stable = 8;
    private C36070l egcAdapter;
    public ProfileActivityViewModel viewModel;

    /* renamed from: toolbarComposeView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty toolbarComposeView = KotterKnifeKt.bindOptionalView(this, C17494R.id.toolbar_composeView);

    /* renamed from: recyclerView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty recyclerView = KotterKnifeKt.bindView(this, C17494R.id.recycler_view);

    /* renamed from: loader$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty loader = KotterKnifeKt.bindView(this, C17494R.id.loader);

    /* renamed from: containerView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty containerView = KotterKnifeKt.bindView(this, C17494R.id.container);

    /* compiled from: ProfileActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.profile.activity.ProfileActivity$onCreate$2 */
    public /* synthetic */ class C175212 extends FunctionReferenceImpl implements Function1<List<? extends AbstractC36062d<?>>, Unit> {
        public C175212(Object obj) {
            super(1, obj, ProfileActivity.class, "submitList", "submitList(Ljava/util/List;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends AbstractC36062d<?>> list) {
            invoke2(list);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<? extends AbstractC36062d<?>> list) {
            ((ProfileActivity) this.receiver).submitList(list);
        }
    }

    /* compiled from: ProfileActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.profile.activity.ProfileActivity$onCreate$3 */
    public /* synthetic */ class C175223 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        public C175223(Object obj) {
            super(1, obj, ViewExtensionsKt.class, "setVisibility", "setVisibility(Landroid/view/View;Z)V", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.f159932a;
        }

        public final void invoke(boolean z14) {
            ViewExtensionsKt.setVisibility((View) this.receiver, z14);
        }
    }

    /* compiled from: ProfileActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.profile.activity.ProfileActivity$onCreate$4 */
    public /* synthetic */ class C175234 extends FunctionReferenceImpl implements Function1<String, Unit> {
        public C175234(Object obj) {
            super(1, obj, ProfileActivity.class, "showSnackbar", "showSnackbar(Ljava/lang/String;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((ProfileActivity) this.receiver).showSnackbar(p04);
        }
    }

    /* compiled from: ProfileActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.profile.activity.ProfileActivity$onCreate$5 */
    public /* synthetic */ class C175245 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
        public C175245(Object obj) {
            super(1, obj, ProfileActivity.class, "scrollToPosition", "scrollToPosition(I)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(int i14) {
            ((ProfileActivity) this.receiver).scrollToPosition(i14);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scrollToPosition(int position) {
        getRecyclerView().smoothScrollToPosition(position);
    }

    private final void setupToolBar() {
        ComposeView toolbarComposeView = getToolbarComposeView();
        if (toolbarComposeView != null) {
            toolbarComposeView.setContent(C76975c.m241306c(-641429826, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.activity.ProfileActivity$setupToolBar$1$1

                /* compiled from: ProfileActivity.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: com.expedia.profile.activity.ProfileActivity$setupToolBar$1$1$1 */
                public static final class C175251 implements Function2<InterfaceC3048a, Integer, Unit> {
                    final /* synthetic */ ProfileActivity this$0;

                    public C175251(ProfileActivity profileActivity) {
                        this.this$0 = profileActivity;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(ProfileActivity profileActivity) {
                        profileActivity.onBackPressed();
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
                            C3049b.m12472S(-1650175383, i14, -1, "com.expedia.profile.activity.ProfileActivity.setupToolBar.<anonymous>.<anonymous>.<anonymous> (ProfileActivity.kt:94)");
                        }
                        AbstractC54976y.a aVar = new AbstractC54976y.a(EnumC54973v.f217488e);
                        EnumC54971t enumC54971t = EnumC54971t.f217476f;
                        String toolbarTitle = this.this$0.getViewModel().getToolbarTitle();
                        String closeIconContentDescription = this.this$0.getCloseIconContentDescription();
                        interfaceC3048a.mo12271u(1332982583);
                        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                        final ProfileActivity profileActivity = this.this$0;
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = 
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x005d: CONSTRUCTOR (r5v1 'objMo12199O' java.lang.Object) = (r0v1 'profileActivity' com.expedia.profile.activity.ProfileActivity A[DONT_INLINE]) A[MD:(com.expedia.profile.activity.ProfileActivity):void (m)] (LINE:11) call: com.expedia.profile.activity.a.<init>(com.expedia.profile.activity.ProfileActivity):void type: CONSTRUCTOR in method: com.expedia.profile.activity.ProfileActivity$setupToolBar$1$1.1.invoke(androidx.compose.runtime.a, int):void, file: classes6.dex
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
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.profile.activity.a, state: NOT_LOADED
                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                	... 25 more
                                */
                            /*
                                this = this;
                                r0 = r17
                                r13 = r18
                                r1 = r19
                                r2 = r1 & 3
                                r3 = 2
                                if (r2 != r3) goto L16
                                boolean r2 = r13.mo12229d()
                                if (r2 != 0) goto L12
                                goto L16
                            L12:
                                r13.mo12256p()
                                return
                            L16:
                                boolean r2 = androidx.compose.runtime.C3049b.m12463J()
                                if (r2 == 0) goto L25
                                r2 = -1
                                java.lang.String r3 = "com.expedia.profile.activity.ProfileActivity.setupToolBar.<anonymous>.<anonymous>.<anonymous> (ProfileActivity.kt:94)"
                                r4 = -1650175383(0xffffffff9da45269, float:-4.349565E-21)
                                androidx.compose.runtime.C3049b.m12472S(r4, r1, r2, r3)
                            L25:
                                nd3.y$a r1 = new nd3.y$a
                                nd3.v r2 = nd3.EnumC54973v.f217488e
                                r1.<init>(r2)
                                r2 = r1
                                nd3.t r1 = nd3.EnumC54971t.f217476f
                                com.expedia.profile.activity.ProfileActivity r3 = r0.this$0
                                com.expedia.profile.personalinfo.ProfileActivityViewModel r3 = r3.getViewModel()
                                java.lang.String r4 = r3.getToolbarTitle()
                                com.expedia.profile.activity.ProfileActivity r3 = r0.this$0
                                java.lang.String r8 = r3.getCloseIconContentDescription()
                                r3 = 1332982583(0x4f73b337, float:4.08860851E9)
                                r13.mo12271u(r3)
                                com.expedia.profile.activity.ProfileActivity r3 = r0.this$0
                                boolean r3 = r13.mo12203Q(r3)
                                com.expedia.profile.activity.ProfileActivity r0 = r0.this$0
                                java.lang.Object r5 = r13.mo12199O()
                                if (r3 != 0) goto L5b
                                androidx.compose.runtime.a$a r3 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                                java.lang.Object r3 = r3.m12453a()
                                if (r5 != r3) goto L63
                            L5b:
                                com.expedia.profile.activity.a r5 = new com.expedia.profile.activity.a
                                r5.<init>(r0)
                                r13.mo12187I(r5)
                            L63:
                                kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
                                r13.mo12262r()
                                int r0 = nd3.AbstractC54976y.a.f217507d
                                r14 = r0 | 48
                                r15 = 0
                                r16 = 7912(0x1ee8, float:1.1087E-41)
                                r3 = 0
                                r0 = r2
                                r2 = r5
                                r5 = 0
                                r6 = 0
                                r7 = 0
                                r9 = 0
                                r10 = 0
                                r11 = 0
                                r12 = 0
                                gb3.C29279h.m87161b(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
                                boolean r0 = androidx.compose.runtime.C3049b.m12463J()
                                if (r0 == 0) goto L85
                                androidx.compose.runtime.C3049b.m12471R()
                            L85:
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.expedia.profile.activity.ProfileActivity$setupToolBar$1$1.C175251.invoke(androidx.compose.runtime.a, int):void");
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
                            C3049b.m12472S(-641429826, i14, -1, "com.expedia.profile.activity.ProfileActivity.setupToolBar.<anonymous>.<anonymous> (ProfileActivity.kt:93)");
                        }
                        AppThemeKt.AppTheme(C76975c.m241308e(-1650175383, true, new C175251(this.this$0), interfaceC3048a, 54), interfaceC3048a, 6);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void showSnackbar(String message) {
            Snackbar.m51575o0(getContainerView(), message, 0).mo51544a0();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void submitList(List<? extends AbstractC36062d<?>> items) {
            C36070l c36070l = this.egcAdapter;
            if (c36070l == null) {
                Intrinsics.m123828w("egcAdapter");
                c36070l = null;
            }
            c36070l.submitList(items);
            getViewModel().setPosition(items);
        }

        @Override // android.app.Activity, android.view.Window.Callback
        public boolean dispatchTouchEvent(MotionEvent ev4) {
            View currentFocus = getCurrentFocus();
            if (currentFocus != null) {
                Object systemService = getSystemService("input_method");
                Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                ((InputMethodManager) systemService).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
                currentFocus.clearFocus();
            }
            return super.dispatchTouchEvent(ev4);
        }

        @NotNull
        public final String getCloseIconContentDescription() {
            C37921a c37921aM113651c = C37921a.m113651c(this, C9671R.string.toolbar_nav_icon_close_cont_desc_TEMPLATE);
            c37921aM113651c.m113662l("toolbar_title", getViewModel().getToolbarTitle());
            return c37921aM113651c.m113657b().toString();
        }

        @NotNull
        public final View getContainerView() {
            return (View) this.containerView.getValue(this, $$delegatedProperties[3]);
        }

        @NotNull
        public final UDSFloatingLoader getLoader() {
            return (UDSFloatingLoader) this.loader.getValue(this, $$delegatedProperties[2]);
        }

        @NotNull
        public final RecyclerView getRecyclerView() {
            return (RecyclerView) this.recyclerView.getValue(this, $$delegatedProperties[1]);
        }

        public final ComposeView getToolbarComposeView() {
            return (ComposeView) this.toolbarComposeView.getValue(this, $$delegatedProperties[0]);
        }

        @NotNull
        public final ProfileActivityViewModel getViewModel() {
            ProfileActivityViewModel profileActivityViewModel = this.viewModel;
            if (profileActivityViewModel != null) {
                return profileActivityViewModel;
            }
            Intrinsics.m123828w("viewModel");
            return null;
        }

        @Override // androidx.view.ComponentActivity, android.app.Activity
        @Deprecated
        @SuppressLint({"MissingSuperCall"})
        public void onBackPressed() {
            List<Fragment> listM18090D0 = getSupportFragmentManager().m18090D0();
            Intrinsics.checkNotNullExpressionValue(listM18090D0, "getFragments(...)");
            if (listM18090D0.size() == 0) {
                getOnBackPressedDispatcher().m4808l();
                return;
            }
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            AbstractC4020m0 abstractC4020m0M18184r = supportFragmentManager.m18184r();
            Intrinsics.checkNotNullExpressionValue(abstractC4020m0M18184r, "beginTransaction()");
            abstractC4020m0M18184r.mo18257q((Fragment) CollectionsKt.m123304G0(listM18090D0));
            abstractC4020m0M18184r.mo18250i();
        }

        @Override // com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
        public void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(C17494R.layout.profile_layout);
            setupToolBar();
            this.egcAdapter = getViewModel().getEgcAdapter();
            RecyclerView recyclerView = getRecyclerView();
            C36070l c36070l = this.egcAdapter;
            if (c36070l == null) {
                Intrinsics.m123828w("egcAdapter");
                c36070l = null;
            }
            recyclerView.setAdapter(c36070l);
            recyclerView.addItemDecoration(new SpaceDecoration(0, getViewModel().getRecyclerViewSpacing(), 0, 0, 0, 0, 0, 0, 253, null));
            C4117m.m18719c(getViewModel().getEgcItems(), null, 0L, 3, null).m18669j(this, new ProfileActivity$sam$androidx_lifecycle_Observer$0(new C175212(this)));
            C4117m.m18719c(getViewModel().getLoadingFlow(), null, 0L, 3, null).m18669j(this, new ProfileActivity$sam$androidx_lifecycle_Observer$0(new C175223(getLoader())));
            C4117m.m18719c(getViewModel().getShowSnackbar(), null, 0L, 3, null).m18669j(this, new ProfileActivity$sam$androidx_lifecycle_Observer$0(new C175234(this)));
            C4117m.m18719c(getViewModel().getPositionFlow(), null, 0L, 3, null).m18669j(this, new ProfileActivity$sam$androidx_lifecycle_Observer$0(new C175245(this)));
            getViewModel().getData();
        }

        public final void setViewModel(@NotNull ProfileActivityViewModel profileActivityViewModel) {
            Intrinsics.checkNotNullParameter(profileActivityViewModel, "<set-?>");
            this.viewModel = profileActivityViewModel;
        }
    }
