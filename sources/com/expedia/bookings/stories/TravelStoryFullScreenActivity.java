package com.expedia.bookings.stories;

import android.os.Bundle;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.C4092f1;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity;
import com.expedia.bookings.androidcommon.tracking.TravelStoryTracking;
import com.expedia.bookings.stories.TravelStoryFullScreenActivity;
import kotlin.C53482q;
import kotlin.C53493s2;
import kotlin.C53504v1;
import kotlin.C77084n0;
import kotlin.C90457e;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p163d.C21021e;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import rz2.C66903q;
import uz2.AbstractC76863d;

/* compiled from: TravelStoryFullScreenActivity.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0015¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR(\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0017\u0010\u0003\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/stories/TravelStoryFullScreenActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/expedia/bookings/androidcommon/tracking/TravelStoryTracking;", "tracking", "Lcom/expedia/bookings/androidcommon/tracking/TravelStoryTracking;", "getTracking", "()Lcom/expedia/bookings/androidcommon/tracking/TravelStoryTracking;", "setTracking", "(Lcom/expedia/bookings/androidcommon/tracking/TravelStoryTracking;)V", "Landroidx/lifecycle/g1$c;", "viewModelFactory", "Landroidx/lifecycle/g1$c;", "getViewModelFactory", "()Landroidx/lifecycle/g1$c;", "setViewModelFactory", "(Landroidx/lifecycle/g1$c;)V", "getViewModelFactory$annotations", "Lcom/expedia/bookings/stories/TravelStoryFullScreenActivityViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/bookings/stories/TravelStoryFullScreenActivityViewModel;", "viewModel", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class TravelStoryFullScreenActivity extends AbstractAppCompatActivity {
    public static final int $stable = 8;
    public TravelStoryTracking tracking;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    public C4095g1.c viewModelFactory;

    public TravelStoryFullScreenActivity() {
        final Function0 function0 = null;
        this.viewModel = new C4092f1(Reflection.m123839c(TravelStoryFullScreenActivityViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.stories.TravelStoryFullScreenActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.getViewModelStore();
            }
        }, new Function0() { // from class: com.expedia.bookings.stories.t
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f49405d.getViewModelFactory();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.stories.TravelStoryFullScreenActivity$special$$inlined$viewModels$default$3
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
    public final TravelStoryFullScreenActivityViewModel getViewModel() {
        return (TravelStoryFullScreenActivityViewModel) this.viewModel.getValue();
    }

    @NotNull
    public final TravelStoryTracking getTracking() {
        TravelStoryTracking travelStoryTracking = this.tracking;
        if (travelStoryTracking != null) {
            return travelStoryTracking;
        }
        Intrinsics.m123828w("tracking");
        return null;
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

    @Override // com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getViewModel().fetchTravelStoryVlogsQuery();
        C21021e.m61612b(this, null, C76975c.m241306c(614929154, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.stories.TravelStoryFullScreenActivity.onCreate.1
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
                    C3049b.m12472S(614929154, i14, -1, "com.expedia.bookings.stories.TravelStoryFullScreenActivity.onCreate.<anonymous> (TravelStoryFullScreenActivity.kt:37)");
                }
                final TravelStoryFullScreenActivity travelStoryFullScreenActivity = TravelStoryFullScreenActivity.this;
                kotlin.Function0.m31514c(C76975c.m241308e(1871435959, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.stories.TravelStoryFullScreenActivity.onCreate.1.1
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
                            C3049b.m12472S(1871435959, i15, -1, "com.expedia.bookings.stories.TravelStoryFullScreenActivity.onCreate.<anonymous>.<anonymous> (TravelStoryFullScreenActivity.kt:38)");
                        }
                        final TravelStoryFullScreenActivity travelStoryFullScreenActivity2 = travelStoryFullScreenActivity;
                        kotlin.Function0.m31516e(C76975c.m241308e(-1008443183, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.stories.TravelStoryFullScreenActivity.onCreate.1.1.1

                            /* compiled from: TravelStoryFullScreenActivity.kt */
                            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                            @SourceDebugExtension
                            /* renamed from: com.expedia.bookings.stories.TravelStoryFullScreenActivity$onCreate$1$1$1$1, reason: invalid class name and collision with other inner class name */
                            public static final class C894271 implements Function2<InterfaceC3048a, Integer, Unit> {
                                final /* synthetic */ TravelStoryFullScreenActivity this$0;

                                public C894271(TravelStoryFullScreenActivity travelStoryFullScreenActivity) {
                                    this.this$0 = travelStoryFullScreenActivity;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$1$lambda$0(TravelStoryFullScreenActivity travelStoryFullScreenActivity) {
                                    travelStoryFullScreenActivity.finish();
                                    return Unit.f159932a;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$3$lambda$2(TravelStoryFullScreenActivity travelStoryFullScreenActivity) {
                                    travelStoryFullScreenActivity.getViewModel().fetchTravelStoryVlogsQuery();
                                    return Unit.f159932a;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$5$lambda$4(TravelStoryFullScreenActivity travelStoryFullScreenActivity, String deeplink) {
                                    Intrinsics.checkNotNullParameter(deeplink, "deeplink");
                                    travelStoryFullScreenActivity.getViewModel().clickedSearchButton(deeplink, travelStoryFullScreenActivity);
                                    return Unit.f159932a;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$7$lambda$6(TravelStoryFullScreenActivity travelStoryFullScreenActivity) {
                                    travelStoryFullScreenActivity.finish();
                                    return Unit.f159932a;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$9$lambda$8(TravelStoryFullScreenActivity travelStoryFullScreenActivity) {
                                    travelStoryFullScreenActivity.getViewModel().fetchTravelStoryVlogsQuery();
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
                                        C3049b.m12472S(-1635912303, i14, -1, "com.expedia.bookings.stories.TravelStoryFullScreenActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TravelStoryFullScreenActivity.kt:42)");
                                    }
                                    if (((Boolean) C53493s2.m167615b(this.this$0.getViewModel().getEgNetworkStatusSubject().isOnline(), null, interfaceC3048a, 0, 1).getValue()).booleanValue()) {
                                        interfaceC3048a.mo12271u(-881468069);
                                        AbstractC76863d abstractC76863d = (AbstractC76863d) C53493s2.m167615b(this.this$0.getViewModel().getTravelStoryFullScreenData(), null, interfaceC3048a, 0, 1).getValue();
                                        interfaceC3048a.mo12271u(941404116);
                                        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                                        final TravelStoryFullScreenActivity travelStoryFullScreenActivity = this.this$0;
                                        Object objMo12199O = interfaceC3048a.mo12199O();
                                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                            objMo12199O = new Function0() { // from class: com.expedia.bookings.stories.u
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return TravelStoryFullScreenActivity.C127261.AnonymousClass1.C894261.C894271.invoke$lambda$1$lambda$0(travelStoryFullScreenActivity);
                                                }
                                            };
                                            interfaceC3048a.mo12187I(objMo12199O);
                                        }
                                        Function0 function0 = (Function0) objMo12199O;
                                        interfaceC3048a.mo12262r();
                                        interfaceC3048a.mo12271u(941405874);
                                        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.this$0);
                                        final TravelStoryFullScreenActivity travelStoryFullScreenActivity2 = this.this$0;
                                        Object objMo12199O2 = interfaceC3048a.mo12199O();
                                        if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                                            objMo12199O2 = new Function0() { // from class: com.expedia.bookings.stories.v
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return TravelStoryFullScreenActivity.C127261.AnonymousClass1.C894261.C894271.invoke$lambda$3$lambda$2(travelStoryFullScreenActivity2);
                                                }
                                            };
                                            interfaceC3048a.mo12187I(objMo12199O2);
                                        }
                                        Function0 function02 = (Function0) objMo12199O2;
                                        interfaceC3048a.mo12262r();
                                        interfaceC3048a.mo12271u(941408905);
                                        boolean zMo12203Q3 = interfaceC3048a.mo12203Q(this.this$0);
                                        final TravelStoryFullScreenActivity travelStoryFullScreenActivity3 = this.this$0;
                                        Object objMo12199O3 = interfaceC3048a.mo12199O();
                                        if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                                            objMo12199O3 = new Function1() { // from class: com.expedia.bookings.stories.w
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return TravelStoryFullScreenActivity.C127261.AnonymousClass1.C894261.C894271.invoke$lambda$5$lambda$4(travelStoryFullScreenActivity3, (String) obj);
                                                }
                                            };
                                            interfaceC3048a.mo12187I(objMo12199O3);
                                        }
                                        interfaceC3048a.mo12262r();
                                        C77084n0.m241823q(abstractC76863d, function0, function02, (Function1) objMo12199O3, interfaceC3048a, AbstractC76863d.f311893d);
                                        interfaceC3048a.mo12262r();
                                    } else {
                                        interfaceC3048a.mo12271u(-880903187);
                                        interfaceC3048a.mo12271u(941417908);
                                        boolean zMo12203Q4 = interfaceC3048a.mo12203Q(this.this$0);
                                        final TravelStoryFullScreenActivity travelStoryFullScreenActivity4 = this.this$0;
                                        Object objMo12199O4 = interfaceC3048a.mo12199O();
                                        if (zMo12203Q4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                                            objMo12199O4 = new Function0() { // from class: com.expedia.bookings.stories.x
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return TravelStoryFullScreenActivity.C127261.AnonymousClass1.C894261.C894271.invoke$lambda$7$lambda$6(travelStoryFullScreenActivity4);
                                                }
                                            };
                                            interfaceC3048a.mo12187I(objMo12199O4);
                                        }
                                        Function0 function03 = (Function0) objMo12199O4;
                                        interfaceC3048a.mo12262r();
                                        interfaceC3048a.mo12271u(941419314);
                                        boolean zMo12203Q5 = interfaceC3048a.mo12203Q(this.this$0);
                                        final TravelStoryFullScreenActivity travelStoryFullScreenActivity5 = this.this$0;
                                        Object objMo12199O5 = interfaceC3048a.mo12199O();
                                        if (zMo12203Q5 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                                            objMo12199O5 = new Function0() { // from class: com.expedia.bookings.stories.y
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return TravelStoryFullScreenActivity.C127261.AnonymousClass1.C894261.C894271.invoke$lambda$9$lambda$8(travelStoryFullScreenActivity5);
                                                }
                                            };
                                            interfaceC3048a.mo12187I(objMo12199O5);
                                        }
                                        interfaceC3048a.mo12262r();
                                        C90457e.m241747b(function03, (Function0) objMo12199O5, interfaceC3048a, 0);
                                        interfaceC3048a.mo12262r();
                                    }
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                                invoke(interfaceC3048a3, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(InterfaceC3048a interfaceC3048a3, int i16) {
                                if ((i16 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                    interfaceC3048a3.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(-1008443183, i16, -1, "com.expedia.bookings.stories.TravelStoryFullScreenActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (TravelStoryFullScreenActivity.kt:39)");
                                }
                                C53482q.m167585a(C66903q.m209722U().m167645d(travelStoryFullScreenActivity2.getTracking()), C76975c.m241308e(-1635912303, true, new C894271(travelStoryFullScreenActivity2), interfaceC3048a3, 54), interfaceC3048a3, C53504v1.f214261i | 48);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a2, 54), interfaceC3048a2, 6);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 1, null);
    }

    public final void setTracking(@NotNull TravelStoryTracking travelStoryTracking) {
        Intrinsics.checkNotNullParameter(travelStoryTracking, "<set-?>");
        this.tracking = travelStoryTracking;
    }

    public final void setViewModelFactory(@NotNull C4095g1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public static /* synthetic */ void getViewModelFactory$annotations() {
    }
}
