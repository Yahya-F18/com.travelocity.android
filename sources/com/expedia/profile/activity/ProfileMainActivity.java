package com.expedia.profile.activity;

import android.os.Bundle;
import androidx.view.AbstractC4126q;
import androidx.view.C4092f1;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.C4124p0;
import androidx.view.C4151y;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5606j;
import com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity;
import com.expedia.profile.C17494R;
import com.expedia.profile.fragment.ProfileNavigationViewModel;
import com.expedia.profile.utils.ActivityEvent;
import du3.C23268a;
import kotlin.Function;
import kotlin.KotlinNothingValueException;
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
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ProfileMainActivity.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fR(\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u000e\u0010\u000f\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/profile/activity/ProfileMainActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "Lcom/expedia/profile/utils/ActivityEvent;", "event", "", "activityEvents", "(Lcom/expedia/profile/utils/ActivityEvent;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroidx/lifecycle/g1$c;", "viewModelProvider", "Landroidx/lifecycle/g1$c;", "getViewModelProvider", "()Landroidx/lifecycle/g1$c;", "setViewModelProvider", "(Landroidx/lifecycle/g1$c;)V", "getViewModelProvider$annotations", "Lcom/expedia/profile/fragment/ProfileNavigationViewModel;", "navViewModel$delegate", "Lkotlin/Lazy;", "getNavViewModel", "()Lcom/expedia/profile/fragment/ProfileNavigationViewModel;", "navViewModel", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ProfileMainActivity extends AbstractAppCompatActivity {
    public static final int $stable = 8;

    /* renamed from: navViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy navViewModel;
    public C4095g1.c viewModelProvider;

    /* compiled from: ProfileMainActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.activity.ProfileMainActivity$onCreate$1", m123675f = "ProfileMainActivity.kt", m123676l = {30}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.activity.ProfileMainActivity$onCreate$1 */
    public static final class C175261 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: ProfileMainActivity.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.profile.activity.ProfileMainActivity$onCreate$1$1", m123675f = "ProfileMainActivity.kt", m123676l = {31}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.profile.activity.ProfileMainActivity$onCreate$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ ProfileMainActivity this$0;

            /* compiled from: ProfileMainActivity.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: com.expedia.profile.activity.ProfileMainActivity$onCreate$1$1$1, reason: invalid class name and collision with other inner class name */
            public /* synthetic */ class C895451 implements InterfaceC5606j, FunctionAdapter {
                final /* synthetic */ ProfileMainActivity $tmp0;

                public C895451(ProfileMainActivity profileMainActivity) {
                    this.$tmp0 = profileMainActivity;
                }

                public final Object emit(ActivityEvent activityEvent, Continuation<? super Unit> continuation) {
                    Object objInvokeSuspend$activityEvents = AnonymousClass1.invokeSuspend$activityEvents(this.$tmp0, activityEvent, continuation);
                    return objInvokeSuspend$activityEvents == C23268a.m68194g() ? objInvokeSuspend$activityEvents : Unit.f159932a;
                }

                public final boolean equals(Object obj) {
                    if ((obj instanceof InterfaceC5606j) && (obj instanceof FunctionAdapter)) {
                        return Intrinsics.m123810e(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                    }
                    return false;
                }

                @Override // kotlin.jvm.internal.FunctionAdapter
                public final Function<?> getFunctionDelegate() {
                    return new AdaptedFunctionReference(2, this.$tmp0, ProfileMainActivity.class, "activityEvents", "activityEvents(Lcom/expedia/profile/utils/ActivityEvent;)V", 4);
                }

                public final int hashCode() {
                    return getFunctionDelegate().hashCode();
                }

                @Override // aw3.InterfaceC5606j
                public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    return emit((ActivityEvent) obj, (Continuation<? super Unit>) continuation);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ProfileMainActivity profileMainActivity, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = profileMainActivity;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ Object invokeSuspend$activityEvents(ProfileMainActivity profileMainActivity, ActivityEvent activityEvent, Continuation continuation) {
                profileMainActivity.activityEvents(activityEvent);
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
                    InterfaceC5595d0<ActivityEvent> activityEventState = this.this$0.getNavViewModel().getActivityEventState();
                    C895451 c895451 = new C895451(this.this$0);
                    this.label = 1;
                    if (activityEventState.collect(c895451, this) == objM68194g) {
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

        public C175261(Continuation<? super C175261> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProfileMainActivity.this.new C175261(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                ProfileMainActivity profileMainActivity = ProfileMainActivity.this;
                AbstractC4126q.b bVar = AbstractC4126q.b.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(profileMainActivity, null);
                this.label = 1;
                if (C4124p0.m18742b(profileMainActivity, bVar, anonymousClass1, this) == objM68194g) {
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
            return ((C175261) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public ProfileMainActivity() {
        final Function0 function0 = null;
        this.navViewModel = new C4092f1(Reflection.m123839c(ProfileNavigationViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.profile.activity.ProfileMainActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.getViewModelStore();
            }
        }, new Function0() { // from class: com.expedia.profile.activity.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f54694d.getViewModelProvider();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.profile.activity.ProfileMainActivity$special$$inlined$viewModels$default$3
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void activityEvents(ActivityEvent event) {
        if (Intrinsics.m123810e(event, ActivityEvent.Finish.INSTANCE)) {
            finish();
        } else {
            if (!(event instanceof ActivityEvent.Home)) {
                throw new NoWhenBranchMatchedException();
            }
            finish();
            startActivity(((ActivityEvent.Home) event).getIntent());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProfileNavigationViewModel getNavViewModel() {
        return (ProfileNavigationViewModel) this.navViewModel.getValue();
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
        setContentView(C17494R.layout.main_activity_layout);
        C84086k.m264625d(C4151y.m18797a(this), null, null, new C175261(null), 3, null);
    }

    public final void setViewModelProvider(@NotNull C4095g1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelProvider = cVar;
    }

    public static /* synthetic */ void getViewModelProvider$annotations() {
    }
}
