package com.expedia.profile.settings;

import android.content.Intent;
import android.os.Bundle;
import androidx.view.AbstractC4126q;
import androidx.view.C4092f1;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.C4124p0;
import androidx.view.C4151y;
import androidx.view.result.ActivityResult;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity;
import com.expedia.profile.C17494R;
import com.expedia.profile.common.NavEvent;
import du3.C23268a;
import kotlin.C33720b;
import kotlin.C33747p;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p224f.AbstractC26144b;
import p224f.InterfaceC26143a;
import p255g.C28658m;
import p692w4.AbstractC78835a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: SettingsActivity.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bR(\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u0010\u0010\u0003\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u001a\u001a\u0010\u0012\f\u0012\n \u0019*\u0004\u0018\u00010\u00180\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Lcom/expedia/profile/settings/SettingsActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroidx/lifecycle/g1$c;", "viewModelProvider", "Landroidx/lifecycle/g1$c;", "getViewModelProvider", "()Landroidx/lifecycle/g1$c;", "setViewModelProvider", "(Landroidx/lifecycle/g1$c;)V", "getViewModelProvider$annotations", "Lcom/expedia/profile/settings/SettingsActivityViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/profile/settings/SettingsActivityViewModel;", "viewModel", "Lf/b;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "getResult", "Lf/b;", "Li7/p;", "getNavController", "()Li7/p;", "navController", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class SettingsActivity extends AbstractAppCompatActivity {
    public static final int $stable = 8;

    @NotNull
    private final AbstractC26144b<Intent> getResult;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    public C4095g1.c viewModelProvider;

    /* compiled from: SettingsActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.settings.SettingsActivity$onCreate$1", m123675f = "SettingsActivity.kt", m123676l = {43}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.settings.SettingsActivity$onCreate$1 */
    public static final class C177851 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: SettingsActivity.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.profile.settings.SettingsActivity$onCreate$1$1", m123675f = "SettingsActivity.kt", m123676l = {44}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.profile.settings.SettingsActivity$onCreate$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ SettingsActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(SettingsActivity settingsActivity, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = settingsActivity;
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
                    InterfaceC5604i interfaceC5604iM25652C = C5608k.m25652C(this.this$0.getViewModel().getNavState());
                    final SettingsActivity settingsActivity = this.this$0;
                    InterfaceC5606j interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.profile.settings.SettingsActivity.onCreate.1.1.1
                        @Override // aw3.InterfaceC5606j
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((NavEvent) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(NavEvent navEvent, Continuation<? super Unit> continuation) {
                            if (Intrinsics.m123810e(navEvent, NavEvent.Back.INSTANCE)) {
                                if (!settingsActivity.getNavController().m100283f0()) {
                                    settingsActivity.getOnBackPressedDispatcher().m4808l();
                                }
                            } else if (navEvent instanceof NavEvent.NavById) {
                                NavEvent.NavById navById = (NavEvent.NavById) navEvent;
                                settingsActivity.getNavController().m100270R(navById.getResId(), navById.getBundle(), null, navById.getExtras());
                            } else if (navEvent instanceof NavEvent.NavByIntent) {
                                settingsActivity.getResult.m77483a(((NavEvent.NavByIntent) navEvent).getIntent());
                            } else {
                                if (!(navEvent instanceof NavEvent.ShowDialog)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                NavEvent.ShowDialog showDialog = (NavEvent.ShowDialog) navEvent;
                                showDialog.getDialog().show(settingsActivity.getSupportFragmentManager(), showDialog.getTag());
                            }
                            settingsActivity.getViewModel().navConsumed();
                            return Unit.f159932a;
                        }
                    };
                    this.label = 1;
                    if (interfaceC5604iM25652C.collect(interfaceC5606j, this) == objM68194g) {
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
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C177851(Continuation<? super C177851> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsActivity.this.new C177851(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                SettingsActivity settingsActivity = SettingsActivity.this;
                AbstractC4126q.b bVar = AbstractC4126q.b.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(settingsActivity, null);
                this.label = 1;
                if (C4124p0.m18742b(settingsActivity, bVar, anonymousClass1, this) == objM68194g) {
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
            return ((C177851) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public SettingsActivity() {
        final Function0 function0 = null;
        this.viewModel = new C4092f1(Reflection.m123839c(SettingsActivityViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.profile.settings.SettingsActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.getViewModelStore();
            }
        }, new Function0() { // from class: com.expedia.profile.settings.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f54882d.getViewModelProvider();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.profile.settings.SettingsActivity$special$$inlined$viewModels$default$3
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
        AbstractC26144b<Intent> abstractC26144bRegisterForActivityResult = registerForActivityResult(new C28658m(), new InterfaceC26143a() { // from class: com.expedia.profile.settings.e
            @Override // p224f.InterfaceC26143a
            /* renamed from: a */
            public final void mo18211a(Object obj) {
                SettingsActivity.getResult$lambda$1(this.f54883a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC26144bRegisterForActivityResult, "registerForActivityResult(...)");
        this.getResult = abstractC26144bRegisterForActivityResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C33747p getNavController() {
        return C33720b.m100019a(this, C17494R.id.nav_host_fragment);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getResult$lambda$1(SettingsActivity settingsActivity, ActivityResult activityResult) {
        if (activityResult.m4785b() == 9191) {
            settingsActivity.getViewModel().getShouldRefresh().setValue(Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SettingsActivityViewModel getViewModel() {
        return (SettingsActivityViewModel) this.viewModel.getValue();
    }

    @NotNull
    public final C4095g1.c getViewModelProvider() {
        C4095g1.c cVar = this.viewModelProvider;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.m123828w("viewModelProvider");
        return null;
    }

    @Override // com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C17494R.layout.settings_base_page_activity_layout);
        C84086k.m264625d(C4151y.m18797a(this), null, null, new C177851(null), 3, null);
    }

    public final void setViewModelProvider(@NotNull C4095g1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelProvider = cVar;
    }

    public static /* synthetic */ void getViewModelProvider$annotations() {
    }
}
