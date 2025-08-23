package com.expedia.bookings.fragment;

import android.os.Bundle;
import androidx.fragment.app.C4030r0;
import androidx.view.AbstractC4126q;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.C4124p0;
import androidx.view.C4151y;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.activity.OpenSourceLicenseWebViewViewModel;
import com.expedia.bookings.androidcommon.utils.HtmlUtils;
import com.expedia.bookings.androidcommon.utils.IoUtils;
import com.expedia.bookings.webview.WebViewConstants;
import du3.C23268a;
import java.io.IOException;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: OpenSourceLicenseWebViewFragment.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/fragment/OpenSourceLicenseWebViewFragment;", "Lcom/expedia/bookings/fragment/WebViewFragment;", "<init>", "()V", "activityViewModel", "Lcom/expedia/bookings/activity/OpenSourceLicenseWebViewViewModel;", "getActivityViewModel", "()Lcom/expedia/bookings/activity/OpenSourceLicenseWebViewViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class OpenSourceLicenseWebViewFragment extends WebViewFragment {

    /* renamed from: activityViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy activityViewModel;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: OpenSourceLicenseWebViewFragment.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/fragment/OpenSourceLicenseWebViewFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/expedia/bookings/fragment/OpenSourceLicenseWebViewFragment;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final OpenSourceLicenseWebViewFragment newInstance() {
            OpenSourceLicenseWebViewFragment openSourceLicenseWebViewFragment = new OpenSourceLicenseWebViewFragment();
            openSourceLicenseWebViewFragment.setArguments(new Bundle());
            return openSourceLicenseWebViewFragment;
        }

        private Companion() {
        }
    }

    /* compiled from: OpenSourceLicenseWebViewFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.fragment.OpenSourceLicenseWebViewFragment$onCreate$1", m123675f = "OpenSourceLicenseWebViewFragment.kt", m123676l = {WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.fragment.OpenSourceLicenseWebViewFragment$onCreate$1 */
    public static final class C112641 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: OpenSourceLicenseWebViewFragment.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.bookings.fragment.OpenSourceLicenseWebViewFragment$onCreate$1$1", m123675f = "OpenSourceLicenseWebViewFragment.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.fragment.OpenSourceLicenseWebViewFragment$onCreate$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ OpenSourceLicenseWebViewFragment this$0;

            /* compiled from: OpenSourceLicenseWebViewFragment.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.expedia.bookings.fragment.OpenSourceLicenseWebViewFragment$onCreate$1$1$1", m123675f = "OpenSourceLicenseWebViewFragment.kt", m123676l = {}, m123677m = "invokeSuspend")
            /* renamed from: com.expedia.bookings.fragment.OpenSourceLicenseWebViewFragment$onCreate$1$1$1, reason: invalid class name and collision with other inner class name */
            public static final class C893921 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ OpenSourceLicenseWebViewFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C893921(OpenSourceLicenseWebViewFragment openSourceLicenseWebViewFragment, Continuation<? super C893921> continuation) {
                    super(2, continuation);
                    this.this$0 = openSourceLicenseWebViewFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C893921(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    C23268a.m68194g();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    this.this$0.bind("");
                    this.this$0.getActivityViewModel().setLoading(false);
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((C893921) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(OpenSourceLicenseWebViewFragment openSourceLicenseWebViewFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = openSourceLicenseWebViewFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String strWrapInHeadAndBody;
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.L$0;
                this.this$0.getActivityViewModel().setLoading(true);
                OpenSourceLicenseWebViewFragment openSourceLicenseWebViewFragment = this.this$0;
                try {
                    strWrapInHeadAndBody = IoUtils.convertStreamToString(openSourceLicenseWebViewFragment.requireActivity().getAssets().open("open_source_licenses.html"));
                } catch (IOException unused) {
                    strWrapInHeadAndBody = HtmlUtils.wrapInHeadAndBody(this.this$0.getString(C9869R.string.open_source_software_licenses_error));
                }
                openSourceLicenseWebViewFragment.mHtmlData = strWrapInHeadAndBody;
                C84086k.m264625d(interfaceC84103o0, C84060e1.m264496c(), null, new C893921(this.this$0, null), 2, null);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C112641(Continuation<? super C112641> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OpenSourceLicenseWebViewFragment.this.new C112641(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                OpenSourceLicenseWebViewFragment openSourceLicenseWebViewFragment = OpenSourceLicenseWebViewFragment.this;
                AbstractC4126q.b bVar = AbstractC4126q.b.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(openSourceLicenseWebViewFragment, null);
                this.label = 1;
                if (C4124p0.m18742b(openSourceLicenseWebViewFragment, bVar, anonymousClass1, this) == objM68194g) {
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
            return ((C112641) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public OpenSourceLicenseWebViewFragment() {
        final Function0 function0 = null;
        this.activityViewModel = C4030r0.m18440b(this, Reflection.m123839c(OpenSourceLicenseWebViewViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.fragment.OpenSourceLicenseWebViewFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.fragment.OpenSourceLicenseWebViewFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function02 = function0;
                return (function02 == null || (abstractC78835a = (AbstractC78835a) function02.invoke()) == null) ? this.requireActivity().getDefaultViewModelCreationExtras() : abstractC78835a;
            }
        }, new Function0<C4095g1.c>() { // from class: com.expedia.bookings.fragment.OpenSourceLicenseWebViewFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4095g1.c invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OpenSourceLicenseWebViewViewModel getActivityViewModel() {
        return (OpenSourceLicenseWebViewViewModel) this.activityViewModel.getValue();
    }

    @JvmStatic
    @NotNull
    public static final OpenSourceLicenseWebViewFragment newInstance() {
        return INSTANCE.newInstance();
    }

    @Override // com.expedia.bookings.fragment.WebViewFragment, androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C84086k.m264625d(C4151y.m18797a(this), C84060e1.m264495b(), null, new C112641(null), 2, null);
    }
}
