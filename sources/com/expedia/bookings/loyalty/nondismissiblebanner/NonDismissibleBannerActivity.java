package com.expedia.bookings.loyalty.nondismissiblebanner;

import android.net.Uri;
import android.os.Bundle;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.FragmentActivity;
import androidx.view.AbstractC4126q;
import androidx.view.C4124p0;
import androidx.view.C4151y;
import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerActivity;
import com.expedia.bookings.utils.navigation.NavUtilsWrapper;
import com.expedia.bookings.utils.theme.AppThemeKt;
import du3.C23268a;
import hz2.C33416e;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p163d.C21020d;
import p163d.C21021e;
import p658v0.C76975c;
import q30.UILinkActionFragment;
import re.LoyaltyBlockingScreenButtonFragment;
import re.LoyaltyHeritageBlockingScreenFragment;
import ti2.C72601i;
import xt3.InterfaceC83974a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: NonDismissibleBannerActivity.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R(\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010%\u001a\u00020\u00178\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006+"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/nondismissiblebanner/NonDismissibleBannerActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "", "onLoading", "onError", "Lre/h00;", "data", "showNonDismissibleBanner", "(Lre/h00;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "viewModelFactory", "Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "getViewModelFactory", "()Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "setViewModelFactory", "(Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;)V", "Lxt3/a;", "Lcom/expedia/bookings/loyalty/nondismissiblebanner/NonDismissibleBannerViewModel;", "nonDismissibleBannerViewModelProvider", "Lxt3/a;", "getNonDismissibleBannerViewModelProvider", "()Lxt3/a;", "setNonDismissibleBannerViewModelProvider", "(Lxt3/a;)V", "Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;", "navUtilsWrapper", "Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;", "getNavUtilsWrapper", "()Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;", "setNavUtilsWrapper", "(Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;)V", "viewModel", "Lcom/expedia/bookings/loyalty/nondismissiblebanner/NonDismissibleBannerViewModel;", "getViewModel", "()Lcom/expedia/bookings/loyalty/nondismissiblebanner/NonDismissibleBannerViewModel;", "setViewModel", "(Lcom/expedia/bookings/loyalty/nondismissiblebanner/NonDismissibleBannerViewModel;)V", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class NonDismissibleBannerActivity extends Hilt_NonDismissibleBannerActivity {
    public static final int $stable = 8;
    public NavUtilsWrapper navUtilsWrapper;
    public InterfaceC83974a<NonDismissibleBannerViewModel> nonDismissibleBannerViewModelProvider;
    public NonDismissibleBannerViewModel viewModel;
    public ViewModelFactory viewModelFactory;

    /* compiled from: NonDismissibleBannerActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerActivity$onCreate$1", m123675f = "NonDismissibleBannerActivity.kt", m123676l = {47}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerActivity$onCreate$1 */
    public static final class C119271 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: NonDismissibleBannerActivity.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerActivity$onCreate$1$1", m123675f = "NonDismissibleBannerActivity.kt", m123676l = {48, 49}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerActivity$onCreate$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ NonDismissibleBannerActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(NonDismissibleBannerActivity nonDismissibleBannerActivity, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = nonDismissibleBannerActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0047, code lost:
            
                if (r5.collect(r1, r4) == r0) goto L15;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                /*
                    r4 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r4.label
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1e
                    if (r1 == r3) goto L1a
                    if (r1 != r2) goto L12
                    kotlin.ResultKt.m122984b(r5)
                    goto L4a
                L12:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L1a:
                    kotlin.ResultKt.m122984b(r5)
                    goto L30
                L1e:
                    kotlin.ResultKt.m122984b(r5)
                    com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerActivity r5 = r4.this$0
                    com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerViewModel r5 = r5.getViewModel()
                    r4.label = r3
                    java.lang.Object r5 = r5.fetchNonDismissibleBannerData(r4)
                    if (r5 != r0) goto L30
                    goto L49
                L30:
                    com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerActivity r5 = r4.this$0
                    com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerViewModel r5 = r5.getViewModel()
                    aw3.i r5 = r5.getNonDismissibleBannerData()
                    com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerActivity$onCreate$1$1$1 r1 = new com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerActivity$onCreate$1$1$1
                    com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerActivity r3 = r4.this$0
                    r1.<init>()
                    r4.label = r2
                    java.lang.Object r4 = r5.collect(r1, r4)
                    if (r4 != r0) goto L4a
                L49:
                    return r0
                L4a:
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerActivity.C119271.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C119271(Continuation<? super C119271> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NonDismissibleBannerActivity.this.new C119271(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                NonDismissibleBannerActivity nonDismissibleBannerActivity = NonDismissibleBannerActivity.this;
                AbstractC4126q.b bVar = AbstractC4126q.b.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(nonDismissibleBannerActivity, null);
                this.label = 1;
                if (C4124p0.m18742b(nonDismissibleBannerActivity, bVar, anonymousClass1, this) == objM68194g) {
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
            return ((C119271) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: NonDismissibleBannerActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerActivity$showNonDismissibleBanner$1 */
    public static final class C119281 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ LoyaltyHeritageBlockingScreenFragment $data;
        final /* synthetic */ NonDismissibleBannerActivity this$0;

        public C119281(LoyaltyHeritageBlockingScreenFragment loyaltyHeritageBlockingScreenFragment, NonDismissibleBannerActivity nonDismissibleBannerActivity) {
            this.$data = loyaltyHeritageBlockingScreenFragment;
            this.this$0 = nonDismissibleBannerActivity;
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
                C3049b.m12472S(2139269851, i14, -1, "com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerActivity.showNonDismissibleBanner.<anonymous> (NonDismissibleBannerActivity.kt:88)");
            }
            C33416e c33416e = C33416e.f126056a;
            final LoyaltyHeritageBlockingScreenFragment loyaltyHeritageBlockingScreenFragment = this.$data;
            final NonDismissibleBannerActivity nonDismissibleBannerActivity = this.this$0;
            c33416e.m99020b(C76975c.m241308e(1839341619, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerActivity.showNonDismissibleBanner.1.1

                /* compiled from: NonDismissibleBannerActivity.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerActivity$showNonDismissibleBanner$1$1$1, reason: invalid class name and collision with other inner class name */
                public static final class C894041 implements Function2<InterfaceC3048a, Integer, Unit> {
                    final /* synthetic */ LoyaltyHeritageBlockingScreenFragment $data;
                    final /* synthetic */ NonDismissibleBannerActivity this$0;

                    public C894041(LoyaltyHeritageBlockingScreenFragment loyaltyHeritageBlockingScreenFragment, NonDismissibleBannerActivity nonDismissibleBannerActivity) {
                        this.$data = loyaltyHeritageBlockingScreenFragment;
                        this.this$0 = nonDismissibleBannerActivity;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(LoyaltyHeritageBlockingScreenFragment loyaltyHeritageBlockingScreenFragment, NonDismissibleBannerActivity nonDismissibleBannerActivity) {
                        UILinkActionFragment uILinkActionFragment;
                        UILinkActionFragment.Resource resource;
                        LoyaltyBlockingScreenButtonFragment.Action action = loyaltyHeritageBlockingScreenFragment.getPrimaryButton().getLoyaltyBlockingScreenButtonFragment().getAction();
                        Uri uri = Uri.parse((action == null || (uILinkActionFragment = action.getUILinkActionFragment()) == null || (resource = uILinkActionFragment.getResource()) == null) ? null : resource.getValue());
                        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                        nonDismissibleBannerActivity.getViewModel().onPrimaryButtonCLicked(nonDismissibleBannerActivity, uri);
                        return Unit.f159932a;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2(NonDismissibleBannerActivity nonDismissibleBannerActivity, String str) {
                        nonDismissibleBannerActivity.getViewModel().onTripsLinkCLicked(nonDismissibleBannerActivity, str);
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
                            C3049b.m12472S(-34950296, i14, -1, "com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerActivity.showNonDismissibleBanner.<anonymous>.<anonymous>.<anonymous> (NonDismissibleBannerActivity.kt:90)");
                        }
                        final String value = this.$data.getPrimaryLink().getLoyaltyEgdsStandardLinkFragment().getAction().getUILinkActionFragment().getResource().getValue();
                        LoyaltyHeritageBlockingScreenFragment loyaltyHeritageBlockingScreenFragment = this.$data;
                        interfaceC3048a.mo12271u(-194538313);
                        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$data) | interfaceC3048a.mo12203Q(this.this$0);
                        final LoyaltyHeritageBlockingScreenFragment loyaltyHeritageBlockingScreenFragment2 = this.$data;
                        final NonDismissibleBannerActivity nonDismissibleBannerActivity = this.this$0;
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function0() { // from class: com.expedia.bookings.loyalty.nondismissiblebanner.b
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return NonDismissibleBannerActivity.C119281.AnonymousClass1.C894041.invoke$lambda$1$lambda$0(loyaltyHeritageBlockingScreenFragment2, nonDismissibleBannerActivity);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O);
                        }
                        Function0 function0 = (Function0) objMo12199O;
                        interfaceC3048a.mo12262r();
                        interfaceC3048a.mo12271u(-194524748);
                        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12268t(value);
                        final NonDismissibleBannerActivity nonDismissibleBannerActivity2 = this.this$0;
                        Object objMo12199O2 = interfaceC3048a.mo12199O();
                        if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new Function0() { // from class: com.expedia.bookings.loyalty.nondismissiblebanner.c
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return NonDismissibleBannerActivity.C119281.AnonymousClass1.C894041.invoke$lambda$3$lambda$2(nonDismissibleBannerActivity2, value);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O2);
                        }
                        interfaceC3048a.mo12262r();
                        C72601i.m228764i(loyaltyHeritageBlockingScreenFragment, function0, (Function0) objMo12199O2, interfaceC3048a, LoyaltyHeritageBlockingScreenFragment.f257174j, 0);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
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
                        C3049b.m12472S(1839341619, i15, -1, "com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerActivity.showNonDismissibleBanner.<anonymous>.<anonymous> (NonDismissibleBannerActivity.kt:89)");
                    }
                    AppThemeKt.AppTheme(C76975c.m241308e(-34950296, true, new C894041(loyaltyHeritageBlockingScreenFragment, nonDismissibleBannerActivity), interfaceC3048a2, 54), interfaceC3048a2, 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
            interfaceC3048a.mo12271u(280844140);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.bookings.loyalty.nondismissiblebanner.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.f159932a;
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C21020d.m61607a(false, (Function0) objMo12199O, interfaceC3048a, 48, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onError() {
        getNavUtilsWrapper().goToLaunchScreen(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onLoading() {
        C21021e.m61612b(this, null, ComposableSingletons$NonDismissibleBannerActivityKt.INSTANCE.m279882getLambda2$project_travelocityRelease(), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showNonDismissibleBanner(LoyaltyHeritageBlockingScreenFragment data) {
        C21021e.m61612b(this, null, C76975c.m241306c(2139269851, true, new C119281(data, this)), 1, null);
    }

    @NotNull
    public final NavUtilsWrapper getNavUtilsWrapper() {
        NavUtilsWrapper navUtilsWrapper = this.navUtilsWrapper;
        if (navUtilsWrapper != null) {
            return navUtilsWrapper;
        }
        Intrinsics.m123828w("navUtilsWrapper");
        return null;
    }

    @NotNull
    public final InterfaceC83974a<NonDismissibleBannerViewModel> getNonDismissibleBannerViewModelProvider() {
        InterfaceC83974a<NonDismissibleBannerViewModel> interfaceC83974a = this.nonDismissibleBannerViewModelProvider;
        if (interfaceC83974a != null) {
            return interfaceC83974a;
        }
        Intrinsics.m123828w("nonDismissibleBannerViewModelProvider");
        return null;
    }

    @NotNull
    public final NonDismissibleBannerViewModel getViewModel() {
        NonDismissibleBannerViewModel nonDismissibleBannerViewModel = this.viewModel;
        if (nonDismissibleBannerViewModel != null) {
            return nonDismissibleBannerViewModel;
        }
        Intrinsics.m123828w("viewModel");
        return null;
    }

    @NotNull
    public final ViewModelFactory getViewModelFactory() {
        ViewModelFactory viewModelFactory = this.viewModelFactory;
        if (viewModelFactory != null) {
            return viewModelFactory;
        }
        Intrinsics.m123828w("viewModelFactory");
        return null;
    }

    @Override // com.expedia.bookings.loyalty.nondismissiblebanner.Hilt_NonDismissibleBannerActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setViewModel((NonDismissibleBannerViewModel) getViewModelFactory().newViewModel((FragmentActivity) this, (InterfaceC83974a) getNonDismissibleBannerViewModelProvider()));
        C84086k.m264625d(C4151y.m18797a(this), null, null, new C119271(null), 3, null);
    }

    public final void setNavUtilsWrapper(@NotNull NavUtilsWrapper navUtilsWrapper) {
        Intrinsics.checkNotNullParameter(navUtilsWrapper, "<set-?>");
        this.navUtilsWrapper = navUtilsWrapper;
    }

    public final void setNonDismissibleBannerViewModelProvider(@NotNull InterfaceC83974a<NonDismissibleBannerViewModel> interfaceC83974a) {
        Intrinsics.checkNotNullParameter(interfaceC83974a, "<set-?>");
        this.nonDismissibleBannerViewModelProvider = interfaceC83974a;
    }

    public final void setViewModel(@NotNull NonDismissibleBannerViewModel nonDismissibleBannerViewModel) {
        Intrinsics.checkNotNullParameter(nonDismissibleBannerViewModel, "<set-?>");
        this.viewModel = nonDismissibleBannerViewModel;
    }

    public final void setViewModelFactory(@NotNull ViewModelFactory viewModelFactory) {
        Intrinsics.checkNotNullParameter(viewModelFactory, "<set-?>");
        this.viewModelFactory = viewModelFactory;
    }
}
