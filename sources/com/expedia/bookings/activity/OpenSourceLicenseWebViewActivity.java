package com.expedia.bookings.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.view.AbstractC4126q;
import androidx.view.C4092f1;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.C4124p0;
import androidx.view.C4151y;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.fragment.OpenSourceLicenseWebViewFragment;
import com.expedia.bookings.fragment.WebViewFragment;
import du3.C23268a;
import kotlin.Function;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: OpenSourceLicenseWebViewActivity.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016JF\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0012H\u0014R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/activity/OpenSourceLicenseWebViewActivity;", "Lcom/expedia/bookings/activity/WebViewActivity;", "<init>", "()V", "viewModel", "Lcom/expedia/bookings/activity/OpenSourceLicenseWebViewViewModel;", "getViewModel", "()Lcom/expedia/bookings/activity/OpenSourceLicenseWebViewViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "createWebViewFragment", "Lcom/expedia/bookings/fragment/WebViewFragment;", "extras", "allowMobileRedirects", "", "name", "", "handleBack", "retryOnError", "enableDomStorage", "useWideViewPort", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class OpenSourceLicenseWebViewActivity extends WebViewActivity {

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: OpenSourceLicenseWebViewActivity.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/activity/OpenSourceLicenseWebViewActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) OpenSourceLicenseWebViewActivity.class);
            intent.putExtras(new Bundle());
            return intent;
        }

        private Companion() {
        }
    }

    /* compiled from: OpenSourceLicenseWebViewActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.activity.OpenSourceLicenseWebViewActivity$onCreate$1", m123675f = "OpenSourceLicenseWebViewActivity.kt", m123676l = {30}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.activity.OpenSourceLicenseWebViewActivity$onCreate$1 */
    public static final class C99281 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: OpenSourceLicenseWebViewActivity.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.bookings.activity.OpenSourceLicenseWebViewActivity$onCreate$1$1", m123675f = "OpenSourceLicenseWebViewActivity.kt", m123676l = {31}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.activity.OpenSourceLicenseWebViewActivity$onCreate$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ OpenSourceLicenseWebViewActivity this$0;

            /* compiled from: OpenSourceLicenseWebViewActivity.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: com.expedia.bookings.activity.OpenSourceLicenseWebViewActivity$onCreate$1$1$1, reason: invalid class name and collision with other inner class name */
            public /* synthetic */ class C893821 implements InterfaceC5606j, FunctionAdapter {
                final /* synthetic */ OpenSourceLicenseWebViewActivity $tmp0;

                public C893821(OpenSourceLicenseWebViewActivity openSourceLicenseWebViewActivity) {
                    this.$tmp0 = openSourceLicenseWebViewActivity;
                }

                @Override // aw3.InterfaceC5606j
                public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    return emit(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) continuation);
                }

                public final boolean equals(Object obj) {
                    if ((obj instanceof InterfaceC5606j) && (obj instanceof FunctionAdapter)) {
                        return Intrinsics.m123810e(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                    }
                    return false;
                }

                @Override // kotlin.jvm.internal.FunctionAdapter
                public final Function<?> getFunctionDelegate() {
                    return new AdaptedFunctionReference(2, this.$tmp0, OpenSourceLicenseWebViewActivity.class, "setLoading", "setLoading(Z)V", 4);
                }

                public final int hashCode() {
                    return getFunctionDelegate().hashCode();
                }

                public final Object emit(boolean z14, Continuation<? super Unit> continuation) {
                    Object objInvokeSuspend$setLoading = AnonymousClass1.invokeSuspend$setLoading(this.$tmp0, z14, continuation);
                    return objInvokeSuspend$setLoading == C23268a.m68194g() ? objInvokeSuspend$setLoading : Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(OpenSourceLicenseWebViewActivity openSourceLicenseWebViewActivity, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = openSourceLicenseWebViewActivity;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ Object invokeSuspend$setLoading(OpenSourceLicenseWebViewActivity openSourceLicenseWebViewActivity, boolean z14, Continuation continuation) {
                openSourceLicenseWebViewActivity.setLoading(z14);
                return Unit.f159932a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5625s0<Boolean> loadingState = this.this$0.getViewModel().getLoadingState();
                    C893821 c893821 = new C893821(this.this$0);
                    this.label = 1;
                    if (loadingState.collect(c893821, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                throw new KotlinNothingValueException();
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C99281(Continuation<? super C99281> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OpenSourceLicenseWebViewActivity.this.new C99281(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                OpenSourceLicenseWebViewActivity openSourceLicenseWebViewActivity = OpenSourceLicenseWebViewActivity.this;
                AbstractC4126q.b bVar = AbstractC4126q.b.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(openSourceLicenseWebViewActivity, null);
                this.label = 1;
                if (C4124p0.m18742b(openSourceLicenseWebViewActivity, bVar, anonymousClass1, this) == objM68194g) {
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
            return ((C99281) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public OpenSourceLicenseWebViewActivity() {
        final Function0 function0 = null;
        this.viewModel = new C4092f1(Reflection.m123839c(OpenSourceLicenseWebViewViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.activity.OpenSourceLicenseWebViewActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.getViewModelStore();
            }
        }, new Function0<C4095g1.c>() { // from class: com.expedia.bookings.activity.OpenSourceLicenseWebViewActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4095g1.c invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.activity.OpenSourceLicenseWebViewActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function02 = function0;
                return (function02 == null || (abstractC78835a = (AbstractC78835a) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : abstractC78835a;
            }
        });
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context) {
        return INSTANCE.createIntent(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OpenSourceLicenseWebViewViewModel getViewModel() {
        return (OpenSourceLicenseWebViewViewModel) this.viewModel.getValue();
    }

    @Override // com.expedia.bookings.activity.WebViewActivity
    public WebViewFragment createWebViewFragment(Bundle extras, boolean allowMobileRedirects, String name, boolean handleBack, boolean retryOnError, boolean enableDomStorage, boolean useWideViewPort) {
        return OpenSourceLicenseWebViewFragment.INSTANCE.newInstance();
    }

    @Override // com.expedia.bookings.activity.WebViewActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C84086k.m264625d(C4151y.m18797a(this), null, null, new C99281(null), 3, null);
    }
}
