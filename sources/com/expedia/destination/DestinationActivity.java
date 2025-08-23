package com.expedia.destination;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.C4151y;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import com.expedia.bookings.androidcommon.navigation.DeepLinkIntentFactory;
import com.expedia.bookings.androidcommon.receiver.ActivityKillReceiver;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.destination.DestinationActivity;
import com.expedia.destination.jacoco.NoTestCoverageGenerated;
import com.expedia.destination.navigation.DestinationNavigationKt;
import com.expedia.destination.viewmodel.DestinationViewModel;
import du3.C23268a;
import kotlin.C53493s2;
import kotlin.C53498u;
import kotlin.C90423g0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p163d.C21021e;
import p423m3.C46079q1;
import p658v0.C76975c;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: DestinationActivity.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000f\u0010\u0003R\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, m122960d2 = {"Lcom/expedia/destination/DestinationActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "", "openExternally", "", "uri", "", "onLinkClicked", "(ZLjava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;", "deepLinkIntentFactory", "Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;", "getDeepLinkIntentFactory", "()Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;", "setDeepLinkIntentFactory", "(Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;)V", "Lcom/expedia/destination/viewmodel/DestinationViewModel;", "viewModel", "Lcom/expedia/destination/viewmodel/DestinationViewModel;", "getViewModel", "()Lcom/expedia/destination/viewmodel/DestinationViewModel;", "setViewModel", "(Lcom/expedia/destination/viewmodel/DestinationViewModel;)V", "Law3/e0;", "fitSystemWindows", "Law3/e0;", "Lcom/expedia/bookings/androidcommon/receiver/ActivityKillReceiver;", "killReceiver", "Lcom/expedia/bookings/androidcommon/receiver/ActivityKillReceiver;", "Companion", "destination_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class DestinationActivity extends Hilt_DestinationActivity {

    @NotNull
    public static final String DESTINATION_CATEGORY_ID = "categoryId";

    @NotNull
    public static final String DESTINATION_PLACE_ID = "DESTINATION_PLACE_ID";

    @NoTestCoverageGenerated
    public DeepLinkIntentFactory deepLinkIntentFactory;

    @NotNull
    private InterfaceC5597e0<Boolean> fitSystemWindows = C5629u0.m25784a(Boolean.TRUE);
    private ActivityKillReceiver killReceiver;

    @NoTestCoverageGenerated
    public DestinationViewModel viewModel;
    public static final int $stable = 8;

    /* compiled from: DestinationActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.destination.DestinationActivity$onCreate$1", m123675f = "DestinationActivity.kt", m123676l = {43}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.destination.DestinationActivity$onCreate$1 */
    public static final class C143211 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: DestinationActivity.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", "it", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.expedia.destination.DestinationActivity$onCreate$1$1", m123675f = "DestinationActivity.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.destination.DestinationActivity$onCreate$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
            /* synthetic */ boolean Z$0;
            int label;
            final /* synthetic */ DestinationActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(DestinationActivity destinationActivity, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = destinationActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                return invoke(bool.booleanValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                C46079q1.m145380b(this.this$0.getWindow(), this.Z$0);
                return Unit.f159932a;
            }

            public final Object invoke(boolean z14, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(Boolean.valueOf(z14), continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C143211(Continuation<? super C143211> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DestinationActivity.this.new C143211(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0 interfaceC5597e0 = DestinationActivity.this.fitSystemWindows;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(DestinationActivity.this, null);
                this.label = 1;
                if (C5608k.m25696k(interfaceC5597e0, anonymousClass1, this) == objM68194g) {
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
            return ((C143211) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DestinationActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.destination.DestinationActivity$onCreate$2 */
    public static final class C143222 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ String $categoryId;
        final /* synthetic */ String $placeId;

        /* compiled from: DestinationActivity.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: com.expedia.destination.DestinationActivity$onCreate$2$1, reason: invalid class name */
        public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
            final /* synthetic */ String $categoryId;
            final /* synthetic */ String $placeId;
            final /* synthetic */ Function1<Boolean, Unit> $setFitSystemWindows;
            final /* synthetic */ DestinationActivity this$0;

            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(String str, String str2, DestinationActivity destinationActivity, Function1<? super Boolean, Unit> function1) {
                this.$placeId = str;
                this.$categoryId = str2;
                this.this$0 = destinationActivity;
                this.$setFitSystemWindows = function1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(DestinationActivity destinationActivity) {
                destinationActivity.getOnBackPressedDispatcher().m4808l();
                return Unit.f159932a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$5$lambda$4(DestinationActivity destinationActivity) {
                destinationActivity.getViewModel().navigateToVacChat(destinationActivity);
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
                    C3049b.m12472S(530478686, i14, -1, "com.expedia.destination.DestinationActivity.onCreate.<anonymous>.<anonymous> (DestinationActivity.kt:56)");
                }
                String str = this.$placeId;
                String str2 = this.$categoryId;
                boolean z14 = !((Boolean) C53493s2.m167615b(this.this$0.fitSystemWindows, null, interfaceC3048a, 0, 1).getValue()).booleanValue();
                interfaceC3048a.mo12271u(1334722908);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                final DestinationActivity destinationActivity = this.this$0;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: com.expedia.destination.b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DestinationActivity.C143222.AnonymousClass1.invoke$lambda$1$lambda$0(destinationActivity);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                Function0 function0 = (Function0) objMo12199O;
                interfaceC3048a.mo12262r();
                DestinationActivity destinationActivity2 = this.this$0;
                interfaceC3048a.mo12271u(1334725472);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(destinationActivity2);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new DestinationActivity$onCreate$2$1$2$1(destinationActivity2);
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                Function2 function2 = (Function2) ((KFunction) objMo12199O2);
                DestinationViewModel viewModel = this.this$0.getViewModel();
                Function1<Boolean, Unit> function1 = this.$setFitSystemWindows;
                DestinationActivity destinationActivity3 = this.this$0;
                interfaceC3048a.mo12271u(1334730397);
                boolean zMo12203Q3 = interfaceC3048a.mo12203Q(destinationActivity3);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new DestinationActivity$onCreate$2$1$3$1(destinationActivity3);
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                Function0 function02 = (Function0) ((KFunction) objMo12199O3);
                interfaceC3048a.mo12271u(1334732086);
                boolean zMo12203Q4 = interfaceC3048a.mo12203Q(this.this$0);
                final DestinationActivity destinationActivity4 = this.this$0;
                Object objMo12199O4 = interfaceC3048a.mo12199O();
                if (zMo12203Q4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: com.expedia.destination.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DestinationActivity.C143222.AnonymousClass1.invoke$lambda$5$lambda$4(destinationActivity4);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O4);
                }
                interfaceC3048a.mo12262r();
                DestinationNavigationKt.DestinationNavigation(str, str2, z14, function0, function2, viewModel, function1, function02, (Function0) objMo12199O4, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        public C143222(String str, String str2) {
            this.$placeId = str;
            this.$categoryId = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(InterfaceC84103o0 interfaceC84103o0, DestinationActivity destinationActivity, boolean z14) {
            C84086k.m264625d(interfaceC84103o0, null, null, new DestinationActivity$onCreate$2$setFitSystemWindows$1$1$1(destinationActivity, z14, null), 3, null);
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
                C3049b.m12472S(-1587497549, i14, -1, "com.expedia.destination.DestinationActivity.onCreate.<anonymous> (DestinationActivity.kt:50)");
            }
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
                interfaceC3048a.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            interfaceC3048a.mo12271u(-1802032059);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(coroutineScope) | interfaceC3048a.mo12203Q(DestinationActivity.this);
            final DestinationActivity destinationActivity = DestinationActivity.this;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.destination.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DestinationActivity.C143222.invoke$lambda$1$lambda$0(coroutineScope, destinationActivity, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            AppThemeKt.AppTheme(C76975c.m241308e(530478686, true, new AnonymousClass1(this.$placeId, this.$categoryId, DestinationActivity.this, (Function1) objMo12199O2), interfaceC3048a, 54), interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NoTestCoverageGenerated
    public final void onLinkClicked(boolean openExternally, String uri) {
        if (StringsKt.m130301U(uri, "aiagent", false, 2, null)) {
            uri = uri + "&launchViaVacActivity=true";
        }
        Intent intentCreate$default = DeepLinkIntentFactory.DefaultImpls.create$default(getDeepLinkIntentFactory(), this, Uri.parse(uri), openExternally, true, false, false, 48, null);
        if (intentCreate$default.resolveActivity(getPackageManager()) != null) {
            startActivity(intentCreate$default);
        }
    }

    @NotNull
    public final DeepLinkIntentFactory getDeepLinkIntentFactory() {
        DeepLinkIntentFactory deepLinkIntentFactory = this.deepLinkIntentFactory;
        if (deepLinkIntentFactory != null) {
            return deepLinkIntentFactory;
        }
        Intrinsics.m123828w("deepLinkIntentFactory");
        return null;
    }

    @NotNull
    public final DestinationViewModel getViewModel() {
        DestinationViewModel destinationViewModel = this.viewModel;
        if (destinationViewModel != null) {
            return destinationViewModel;
        }
        Intrinsics.m123828w("viewModel");
        return null;
    }

    @Override // com.expedia.destination.Hilt_DestinationActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C84086k.m264625d(C4151y.m18797a(this), null, null, new C143211(null), 3, null);
        C21021e.m61612b(this, null, C76975c.m241306c(-1587497549, true, new C143222(getIntent().getStringExtra(DESTINATION_PLACE_ID), getIntent().getStringExtra("categoryId"))), 1, null);
        ActivityKillReceiver activityKillReceiver = new ActivityKillReceiver(this);
        this.killReceiver = activityKillReceiver;
        activityKillReceiver.onCreate();
    }

    @Override // com.expedia.destination.Hilt_DestinationActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ActivityKillReceiver activityKillReceiver = this.killReceiver;
        if (activityKillReceiver == null) {
            Intrinsics.m123828w("killReceiver");
            activityKillReceiver = null;
        }
        activityKillReceiver.onDestroy();
    }

    public final void setDeepLinkIntentFactory(@NotNull DeepLinkIntentFactory deepLinkIntentFactory) {
        Intrinsics.checkNotNullParameter(deepLinkIntentFactory, "<set-?>");
        this.deepLinkIntentFactory = deepLinkIntentFactory;
    }

    public final void setViewModel(@NotNull DestinationViewModel destinationViewModel) {
        Intrinsics.checkNotNullParameter(destinationViewModel, "<set-?>");
        this.viewModel = destinationViewModel;
    }
}
