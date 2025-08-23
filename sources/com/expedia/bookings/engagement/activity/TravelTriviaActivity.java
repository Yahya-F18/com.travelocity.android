package com.expedia.bookings.engagement.activity;

import android.os.Bundle;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity;
import com.expedia.bookings.engagement.activity.TravelTriviaActivity;
import com.expedia.bookings.engagement.activity.receiver.ShareTravelTriviaBroadcastReceiver;
import com.expedia.bookings.engagement.viewmodel.TravelTriviaActivityViewModel;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import kotlin.C90440l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import org.jetbrains.annotations.NotNull;
import p163d.C21021e;
import p658v0.C76975c;

/* compiled from: TravelTriviaActivity.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0012H\u0014R\u001e\u0010\u0004\u001a\u00020\u00058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\n\u001a\u00020\u000b8\u0000@\u0000X\u0081.¢\u0006\u0014\n\u0000\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/engagement/activity/TravelTriviaActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "viewModel", "Lcom/expedia/bookings/engagement/viewmodel/TravelTriviaActivityViewModel;", "getViewModel$engagement_release", "()Lcom/expedia/bookings/engagement/viewmodel/TravelTriviaActivityViewModel;", "setViewModel$engagement_release", "(Lcom/expedia/bookings/engagement/viewmodel/TravelTriviaActivityViewModel;)V", "navUtils", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "getNavUtils$engagement_release$annotations", "getNavUtils$engagement_release", "()Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "setNavUtils$engagement_release", "(Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TravelTriviaActivity extends AbstractAppCompatActivity {
    public static final int $stable = 8;
    public INavUtilsWrapper navUtils;
    public TravelTriviaActivityViewModel viewModel;

    @NotNull
    public final INavUtilsWrapper getNavUtils$engagement_release() {
        INavUtilsWrapper iNavUtilsWrapper = this.navUtils;
        if (iNavUtilsWrapper != null) {
            return iNavUtilsWrapper;
        }
        Intrinsics.m123828w("navUtils");
        return null;
    }

    @NotNull
    public final TravelTriviaActivityViewModel getViewModel$engagement_release() {
        TravelTriviaActivityViewModel travelTriviaActivityViewModel = this.viewModel;
        if (travelTriviaActivityViewModel != null) {
            return travelTriviaActivityViewModel;
        }
        Intrinsics.m123828w("viewModel");
        return null;
    }

    @Override // com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C21021e.m61612b(this, null, C76975c.m241306c(-1674259343, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.engagement.activity.TravelTriviaActivity.onCreate.1

            /* compiled from: TravelTriviaActivity.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.engagement.activity.TravelTriviaActivity$onCreate$1$1, reason: invalid class name */
            public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                final /* synthetic */ TravelTriviaActivity this$0;

                public AnonymousClass1(TravelTriviaActivity travelTriviaActivity) {
                    this.this$0 = travelTriviaActivity;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$3$lambda$2(TravelTriviaActivity travelTriviaActivity, String shareText, final Function0 completion) {
                    Intrinsics.checkNotNullParameter(shareText, "shareText");
                    Intrinsics.checkNotNullParameter(completion, "completion");
                    new ShareTravelTriviaBroadcastReceiver().shareDialog(travelTriviaActivity, shareText, new Function1() { // from class: com.expedia.bookings.engagement.activity.c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TravelTriviaActivity.C111781.AnonymousClass1.invoke$lambda$3$lambda$2$lambda$1(completion, (String) obj);
                        }
                    });
                    return Unit.f159932a;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$3$lambda$2$lambda$1(Function0 function0, String str) {
                    function0.invoke();
                    return Unit.f159932a;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$5$lambda$4(TravelTriviaActivity travelTriviaActivity, Function0 completion) {
                    Intrinsics.checkNotNullParameter(completion, "completion");
                    if (travelTriviaActivity.getViewModel$engagement_release().isUserAuthenticated()) {
                        completion.invoke();
                    } else {
                        travelTriviaActivity.getViewModel$engagement_release().onLoginAttemptTerminated(new TravelTriviaActivity$onCreate$1$1$3$1$1(travelTriviaActivity));
                        travelTriviaActivity.getViewModel$engagement_release().onLoginAttemptComplete(completion, new TravelTriviaActivity$onCreate$1$1$3$1$2(travelTriviaActivity));
                        travelTriviaActivity.getNavUtils$engagement_release().showAccountSignIn(travelTriviaActivity);
                    }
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
                        C3049b.m12472S(-211044213, i14, -1, "com.expedia.bookings.engagement.activity.TravelTriviaActivity.onCreate.<anonymous>.<anonymous> (TravelTriviaActivity.kt:26)");
                    }
                    TravelTriviaActivity travelTriviaActivity = this.this$0;
                    interfaceC3048a.mo12271u(-1442230358);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(travelTriviaActivity);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new TravelTriviaActivity$onCreate$1$1$1$1(travelTriviaActivity);
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    Function0 function0 = (Function0) ((KFunction) objMo12199O);
                    interfaceC3048a.mo12271u(-1442228623);
                    boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.this$0);
                    final TravelTriviaActivity travelTriviaActivity2 = this.this$0;
                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                    if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function2() { // from class: com.expedia.bookings.engagement.activity.a
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return TravelTriviaActivity.C111781.AnonymousClass1.invoke$lambda$3$lambda$2(travelTriviaActivity2, (String) obj, (Function0) obj2);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O2);
                    }
                    Function2 function2 = (Function2) objMo12199O2;
                    interfaceC3048a.mo12262r();
                    interfaceC3048a.mo12271u(-1442216667);
                    boolean zMo12203Q3 = interfaceC3048a.mo12203Q(this.this$0);
                    final TravelTriviaActivity travelTriviaActivity3 = this.this$0;
                    Object objMo12199O3 = interfaceC3048a.mo12199O();
                    if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O3 = new Function1() { // from class: com.expedia.bookings.engagement.activity.b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return TravelTriviaActivity.C111781.AnonymousClass1.invoke$lambda$5$lambda$4(travelTriviaActivity3, (Function0) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O3);
                    }
                    interfaceC3048a.mo12262r();
                    C90440l.m210142h(function0, function2, (Function1) objMo12199O3, null, null, interfaceC3048a, 0, 24);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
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
                    C3049b.m12472S(-1674259343, i14, -1, "com.expedia.bookings.engagement.activity.TravelTriviaActivity.onCreate.<anonymous> (TravelTriviaActivity.kt:25)");
                }
                kotlin.Function0.m31516e(C76975c.m241308e(-211044213, true, new AnonymousClass1(TravelTriviaActivity.this), interfaceC3048a, 54), interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 1, null);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        getViewModel$engagement_release().onDestroy();
        super.onDestroy();
    }

    public final void setNavUtils$engagement_release(@NotNull INavUtilsWrapper iNavUtilsWrapper) {
        Intrinsics.checkNotNullParameter(iNavUtilsWrapper, "<set-?>");
        this.navUtils = iNavUtilsWrapper;
    }

    public final void setViewModel$engagement_release(@NotNull TravelTriviaActivityViewModel travelTriviaActivityViewModel) {
        Intrinsics.checkNotNullParameter(travelTriviaActivityViewModel, "<set-?>");
        this.viewModel = travelTriviaActivityViewModel;
    }

    public static /* synthetic */ void getNavUtils$engagement_release$annotations() {
    }
}
