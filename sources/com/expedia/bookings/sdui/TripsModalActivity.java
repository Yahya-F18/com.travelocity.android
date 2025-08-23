package com.expedia.bookings.sdui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import androidx.view.C4092f1;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.C4151y;
import androidx.view.InterfaceC4106k0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.android.design.C9671R;
import com.expedia.android.trips.C9867R;
import com.expedia.android.trips.databinding.ActivityTripsModalBinding;
import com.expedia.bookings.androidcommon.chatbot.ChatBotDialogListener;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.androidcommon.snackbar.SnackbarShower;
import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModel;
import com.expedia.bookings.androidcommon.socialshare.ShareParams;
import com.expedia.bookings.androidcommon.socialshare.utils.IShareUtils;
import com.expedia.bookings.androidcommon.trips.TripsShareDialogListener;
import com.expedia.bookings.androidcommon.utils.ChatBotWebViewLauncher;
import com.expedia.bookings.androidcommon.utils.Event;
import com.expedia.bookings.androidcommon.utils.SnackbarProvider;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.Log;
import com.expedia.bookings.sdui.multipane.TripsMultiPaneViewModel;
import com.expedia.bookings.sdui.navigation.TripsRouter;
import com.expedia.bookings.tabletmap.TripData;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.intent.EGIntentFactory;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.trips.common.navigation.NavigatorImpl;
import com.expedia.trips.common.navigation.TripsNavigator;
import com.google.android.material.snackbar.Snackbar;
import du3.C23268a;
import java.util.List;
import kotlin.C33744n;
import kotlin.C33747p;
import kotlin.C33755x;
import kotlin.C53482q;
import kotlin.C53493s2;
import kotlin.C53504v1;
import kotlin.InterfaceC53426d3;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import rw3.C66213f;
import sw3.AbstractC70099b;
import uz2.EnumC76865f;
import wt2.C80871f;
import wt2.InterfaceC80867b;
import wz2.EnumC81214a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zw2.C88795i;

/* compiled from: TripsModalActivity.kt */
@Metadata(m122959d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u0083\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002\u0083\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0006J\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u0006J\u0019\u0010\u001e\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0007H\u0014¢\u0006\u0004\b \u0010\u0006J\u000f\u0010!\u001a\u00020\u0007H\u0016¢\u0006\u0004\b!\u0010\u0006J\u000f\u0010\"\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\"\u0010\u0006J\u0019\u0010%\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010#H\u0014¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u00072\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J;\u00101\u001a\u00020\u00072\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010-\u001a\u00020\u00122\u0006\u0010.\u001a\u00020\u00122\u0006\u0010/\u001a\u00020\u00122\b\u00100\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b1\u00102J!\u00105\u001a\u00020\u00072\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J!\u00109\u001a\u00020\u00072\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b9\u0010:J!\u0010;\u001a\u00020\u00072\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b;\u00106R\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\"\u0010@\u001a\u00020?8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010G\u001a\u00020F8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010N\u001a\u00020M8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010U\u001a\u00020T8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010\\\u001a\u00020[8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010c\u001a\u00020b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010j\u001a\u00020i8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\u001b\u0010u\u001a\u00020p8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bq\u0010r\u001a\u0004\bs\u0010tR(\u0010w\u001a\u00020v8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bw\u0010x\u0012\u0004\b}\u0010\u0006\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R\u001e\u0010\u0082\u0001\u001a\u00020~8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0004\b\u007f\u0010r\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001¨\u0006\u0087\u0001²\u0006\r\u0010\u0084\u0001\u001a\u00020\u000b8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0086\u0001\u001a\u00030\u0085\u00018\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsModalActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "Lcom/expedia/bookings/androidcommon/chatbot/ChatBotDialogListener;", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarShower;", "Lcom/expedia/bookings/androidcommon/trips/TripsShareDialogListener;", "<init>", "()V", "", "setUpSecondaryPaneIfApplicable", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "action", "", "popToDestinationIfAlreadyExists", "(Lcom/expedia/bookings/androidcommon/navigation/TripsAction;)Z", "setUpMapComponent", "showSecondaryPane", "updatePanesForLargerDevices", "(Z)V", "", "tripsViewActionJson", "setupNavHost", "(Ljava/lang/String;)V", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "args", "", "getStartDestination", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;)I", "refreshActivityConditionally", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "finish", "onBackPressed", "Landroid/content/Intent;", CancelUrlParams.intent, "onNewIntent", "(Landroid/content/Intent;)V", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarViewModel;", "snackbar", "showSnackbar", "(Lcom/expedia/bookings/androidcommon/snackbar/SnackbarViewModel;)V", "Landroid/content/DialogInterface;", "dialog", "url", "title", "pageName", "trackingPageName", "onChatBotUrlLoaded", "(Landroid/content/DialogInterface;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "t", "onError", "(Landroid/content/DialogInterface;Ljava/lang/Throwable;)V", "Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;", "shareParams", "onTripsInviteFetched", "(Landroid/content/DialogInterface;Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;)V", "onTripsError", "Lcom/expedia/android/trips/databinding/ActivityTripsModalBinding;", "binding", "Lcom/expedia/android/trips/databinding/ActivityTripsModalBinding;", "Lcom/expedia/bookings/androidcommon/utils/ChatBotWebViewLauncher;", "chatBotWebViewLauncher", "Lcom/expedia/bookings/androidcommon/utils/ChatBotWebViewLauncher;", "getChatBotWebViewLauncher", "()Lcom/expedia/bookings/androidcommon/utils/ChatBotWebViewLauncher;", "setChatBotWebViewLauncher", "(Lcom/expedia/bookings/androidcommon/utils/ChatBotWebViewLauncher;)V", "Lcom/expedia/bookings/androidcommon/utils/SnackbarProvider;", "snackbarProvider", "Lcom/expedia/bookings/androidcommon/utils/SnackbarProvider;", "getSnackbarProvider", "()Lcom/expedia/bookings/androidcommon/utils/SnackbarProvider;", "setSnackbarProvider", "(Lcom/expedia/bookings/androidcommon/utils/SnackbarProvider;)V", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "tripsNavigationEventProducer", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "getTripsNavigationEventProducer", "()Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "setTripsNavigationEventProducer", "(Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;)V", "Lcom/expedia/bookings/sdui/navigation/TripsRouter;", "tripsRouter", "Lcom/expedia/bookings/sdui/navigation/TripsRouter;", "getTripsRouter", "()Lcom/expedia/bookings/sdui/navigation/TripsRouter;", "setTripsRouter", "(Lcom/expedia/bookings/sdui/navigation/TripsRouter;)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "testEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTestEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "setTestEvaluator", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;", "shareUtils", "Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;", "getShareUtils", "()Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;", "setShareUtils", "(Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;)V", "Lcom/expedia/trips/common/navigation/TripsNavigator;", "tripsNavigator", "Lcom/expedia/trips/common/navigation/TripsNavigator;", "getTripsNavigator", "()Lcom/expedia/trips/common/navigation/TripsNavigator;", "setTripsNavigator", "(Lcom/expedia/trips/common/navigation/TripsNavigator;)V", "Li7/p;", "navController$delegate", "Lkotlin/Lazy;", "getNavController", "()Li7/p;", "navController", "Landroidx/lifecycle/g1$c;", "viewModelFactory", "Landroidx/lifecycle/g1$c;", "getViewModelFactory", "()Landroidx/lifecycle/g1$c;", "setViewModelFactory", "(Landroidx/lifecycle/g1$c;)V", "getViewModelFactory$annotations", "Lcom/expedia/bookings/sdui/multipane/TripsMultiPaneViewModel;", "multiPaneViewModel$delegate", "getMultiPaneViewModel", "()Lcom/expedia/bookings/sdui/multipane/TripsMultiPaneViewModel;", "multiPaneViewModel", "Companion", "isMultiPaneApplicableForPage", "Lcom/expedia/bookings/tabletmap/TripData;", "tripData", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsModalActivity extends Hilt_TripsModalActivity implements ChatBotDialogListener, SnackbarShower, TripsShareDialogListener {

    @NotNull
    public static final String ARG_TRIPS_VIEW_ACTION = "args.trips_view_action";
    private ActivityTripsModalBinding binding;
    public ChatBotWebViewLauncher chatBotWebViewLauncher;

    /* renamed from: multiPaneViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy multiPaneViewModel;

    /* renamed from: navController$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy navController = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.sdui.l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TripsModalActivity.navController_delegate$lambda$0(this.f49055d);
        }
    });
    public IShareUtils shareUtils;
    public SnackbarProvider snackbarProvider;
    public TnLEvaluator testEvaluator;
    public TripsNavigationEventProducer tripsNavigationEventProducer;
    public TripsNavigator tripsNavigator;
    public TripsRouter tripsRouter;
    public C4095g1.c viewModelFactory;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: TripsModalActivity.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsModalActivity$Companion;", "", "<init>", "()V", "ARG_TRIPS_VIEW_ACTION", "", "createIntent", "Landroid/content/Intent;", "intentFactory", "Lcom/expedia/bookings/utils/intent/EGIntentFactory;", "context", "Landroid/content/Context;", "tripsAction", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent createIntent(@NotNull EGIntentFactory intentFactory, @NotNull Context context, @NotNull TripsAction tripsAction) {
            Intrinsics.checkNotNullParameter(intentFactory, "intentFactory");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(tripsAction, "tripsAction");
            Intent intentCreate = intentFactory.create(context, TripsModalActivity.class);
            if (tripsAction instanceof TripsAction.TripsViewAction) {
                AbstractC70099b.Companion aVar = AbstractC70099b.INSTANCE;
                aVar.getSerializersModule();
                intentCreate.putExtra(TripsModalActivity.ARG_TRIPS_VIEW_ACTION, aVar.mo175549c(TripsAction.TripsViewAction.INSTANCE.serializer(), tripsAction));
            }
            return intentCreate;
        }

        private Companion() {
        }
    }

    /* compiled from: TripsModalActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.sdui.TripsModalActivity$setUpMapComponent$1 */
    public static final class C121901 implements Function2<InterfaceC3048a, Integer, Unit> {
        public C121901() {
        }

        private static final boolean invoke$lambda$0(InterfaceC53426d3<Boolean> interfaceC53426d3) {
            return interfaceC53426d3.getValue().booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final TripData invoke$lambda$1(InterfaceC53426d3<TripData> interfaceC53426d3) {
            return interfaceC53426d3.getValue();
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
                C3049b.m12472S(1606709613, i14, -1, "com.expedia.bookings.sdui.TripsModalActivity.setUpMapComponent.<anonymous> (TripsModalActivity.kt:143)");
            }
            if (invoke$lambda$0(C53493s2.m167615b(TripsModalActivity.this.getMultiPaneViewModel().isMultiPaneApplicableForPage(), null, interfaceC3048a, 0, 1))) {
                final InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(TripsModalActivity.this.getMultiPaneViewModel().getTripData(), null, interfaceC3048a, 0, 1);
                final TripsModalActivity tripsModalActivity = TripsModalActivity.this;
                kotlin.Function0.m31516e(C76975c.m241308e(-1767378526, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.sdui.TripsModalActivity.setUpMapComponent.1.1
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
                            C3049b.m12472S(-1767378526, i15, -1, "com.expedia.bookings.sdui.TripsModalActivity.setUpMapComponent.<anonymous>.<anonymous> (TripsModalActivity.kt:147)");
                        }
                        C53504v1<InterfaceC80867b> c53504v1M167645d = C80871f.m255875f().m167645d(new NavigatorImpl(tripsModalActivity.getTripsNavigator(), tripsModalActivity, true));
                        final InterfaceC53426d3<TripData> interfaceC53426d3 = interfaceC53426d3M167615b;
                        C53482q.m167585a(c53504v1M167645d, C76975c.m241308e(-1016224158, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.sdui.TripsModalActivity.setUpMapComponent.1.1.1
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
                                    C3049b.m12472S(-1016224158, i16, -1, "com.expedia.bookings.sdui.TripsModalActivity.setUpMapComponent.<anonymous>.<anonymous>.<anonymous> (TripsModalActivity.kt:154)");
                                }
                                C88795i.m279052b(null, C121901.invoke$lambda$1(interfaceC53426d3).getTripId(), AbstractC46506w0.INSTANCE.m146519c(C121901.invoke$lambda$1(interfaceC53426d3).getTripItemId()), EnumC81214a.f335356f, EnumC76865f.f311916h, null, false, null, null, null, Modifier.INSTANCE, null, interfaceC3048a3, 27648, 54, 993);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a2, 54), interfaceC3048a2, C53504v1.f214261i | 48);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, 6);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: TripsModalActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.TripsModalActivity$setUpSecondaryPaneIfApplicable$1", m123675f = "TripsModalActivity.kt", m123676l = {Constants.SWIPE_MIN_DISTANCE}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.TripsModalActivity$setUpSecondaryPaneIfApplicable$1 */
    public static final class C121911 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C121911(Continuation<? super C121911> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripsModalActivity.this.new C121911(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<Boolean> interfaceC5625s0IsMultiPaneEnabled = TripsModalActivity.this.getMultiPaneViewModel().isMultiPaneEnabled();
                final TripsModalActivity tripsModalActivity = TripsModalActivity.this;
                InterfaceC5606j<? super Boolean> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.sdui.TripsModalActivity.setUpSecondaryPaneIfApplicable.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z14, Continuation<? super Unit> continuation) {
                        tripsModalActivity.updatePanesForLargerDevices(z14);
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5625s0IsMultiPaneEnabled.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C121911) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public TripsModalActivity() {
        final Function0 function0 = null;
        this.multiPaneViewModel = new C4092f1(Reflection.m123839c(TripsMultiPaneViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.sdui.TripsModalActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.getViewModelStore();
            }
        }, new Function0() { // from class: com.expedia.bookings.sdui.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f49058d.getViewModelFactory();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.sdui.TripsModalActivity$special$$inlined$viewModels$default$3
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
    public final TripsMultiPaneViewModel getMultiPaneViewModel() {
        return (TripsMultiPaneViewModel) this.multiPaneViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C33747p getNavController() {
        return (C33747p) this.navController.getValue();
    }

    private final int getStartDestination(TripsViewArgs args) {
        if (args instanceof TripsViewArgs.Overview) {
            return C9867R.id.trips_template_view_fragment_v2;
        }
        if (args instanceof TripsViewArgs.ItemDetails) {
            return C9867R.id.trips_template_view_fragment_v2;
        }
        if (args instanceof TripsViewArgs.TripAssist) {
            return C9867R.id.trips_template_view_fragment_v2;
        }
        if (args instanceof TripsViewArgs.TripItineary) {
            return C9867R.id.trips_itineary_fragment;
        }
        if (!(args instanceof TripsViewArgs.Trips)) {
            return C9867R.id.trips_fragment;
        }
        Integer numValueOf = Integer.valueOf(C9867R.id.trips_template_view_fragment_v2);
        if (!getTestEvaluator().isVariantOne(TnLMVTValue.TRIP_LISTING_TEMPLATE_RENDERER_V2, true)) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : C9867R.id.trips_fragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C33747p navController_delegate$lambda$0(TripsModalActivity tripsModalActivity) {
        Fragment fragmentM18174n0 = tripsModalActivity.getSupportFragmentManager().m18174n0(C9867R.id.fragment_container_view);
        Intrinsics.m123813h(fragmentM18174n0, "null cannot be cast to non-null type androidx.navigation.fragment.NavHostFragment");
        return ((NavHostFragment) fragmentM18174n0).getNavController();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean popToDestinationIfAlreadyExists(TripsAction action) {
        String string;
        if (!(action instanceof TripsAction.TripsViewAction)) {
            return false;
        }
        for (C33744n c33744n : getNavController().m100304w()) {
            Bundle arguments = c33744n.getArguments();
            if (arguments != null && (string = arguments.getString("actionJson")) != null) {
                AbstractC70099b.Companion aVar = AbstractC70099b.INSTANCE;
                aVar.getSerializersModule();
                if (Intrinsics.m123810e(((TripsAction.TripsViewAction) action).getArgs(), ((TripsAction.TripsViewAction) aVar.mo175548b(TripsAction.TripsViewAction.INSTANCE.serializer(), string)).getArgs())) {
                    getNavController().m100284g0(c33744n.getDestination().getId(), true);
                    setupNavHost(string);
                    return true;
                }
            }
        }
        return false;
    }

    private final void refreshActivityConditionally() {
        String string;
        if (Intrinsics.m123810e(getNavController().m100262I(), getNavController().m100249A())) {
            return;
        }
        C33744n c33744nM100249A = getNavController().m100249A();
        Bundle arguments = c33744nM100249A != null ? c33744nM100249A.getArguments() : null;
        if (arguments == null || !arguments.containsKey("actionJson") || (string = arguments.getString("actionJson")) == null) {
            return;
        }
        AbstractC70099b.Companion aVar = AbstractC70099b.INSTANCE;
        aVar.getSerializersModule();
        if (((TripsAction.TripsViewAction) aVar.mo175548b(TripsAction.TripsViewAction.INSTANCE.serializer(), string)).getArgs() instanceof TripsViewArgs.TripAssist) {
            setupNavHost(string);
        }
    }

    private final void setUpMapComponent() {
        ActivityTripsModalBinding activityTripsModalBinding = this.binding;
        if (activityTripsModalBinding == null) {
            Intrinsics.m123828w("binding");
            activityTripsModalBinding = null;
        }
        ComposeView composeView = activityTripsModalBinding.detailContainer;
        if (composeView != null) {
            composeView.setContent(C76975c.m241306c(1606709613, true, new C121901()));
        }
    }

    private final void setUpSecondaryPaneIfApplicable() {
        TripsMultiPaneViewModel multiPaneViewModel = getMultiPaneViewModel();
        ActivityTripsModalBinding activityTripsModalBinding = this.binding;
        if (activityTripsModalBinding == null) {
            Intrinsics.m123828w("binding");
            activityTripsModalBinding = null;
        }
        multiPaneViewModel.setSecondaryPaneAvailability(activityTripsModalBinding.detailContainer != null);
        setUpMapComponent();
        C84086k.m264625d(C4151y.m18797a(this), null, null, new C121911(null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setupNavHost(String tripsViewActionJson) {
        C33755x c33755xM100046b = getNavController().m100260G().m100046b(C9867R.navigation.trips_sdui_nav_graph);
        if (tripsViewActionJson != null) {
            Bundle bundle = new TripsFragmentArgs(tripsViewActionJson, true).toBundle();
            AbstractC70099b.Companion aVar = AbstractC70099b.INSTANCE;
            aVar.getSerializersModule();
            c33755xM100046b.m100418V(getStartDestination(((TripsAction.TripsViewAction) aVar.mo175548b(TripsAction.TripsViewAction.INSTANCE.serializer(), tripsViewActionJson)).getArgs()));
            getNavController().m100307x0(c33755xM100046b, bundle);
            return;
        }
        AbstractC70099b.Companion aVar2 = AbstractC70099b.INSTANCE;
        boolean z14 = false;
        List listM123518e = C41062e.m123518e(new TripsViewArgs.Trips((List) null, z14, 3, (DefaultConstructorMarker) (0 == true ? 1 : 0)));
        aVar2.getSerializersModule();
        getNavController().m100307x0(c33755xM100046b, new TripsHomeFragmentArgs(aVar2.mo175549c(new C66213f(TripsViewArgs.Trips.INSTANCE.serializer()), listM123518e), z14, 2, 0 == true ? 1 : 0).toBundle());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updatePanesForLargerDevices(boolean showSecondaryPane) {
        ActivityTripsModalBinding activityTripsModalBinding = null;
        if (showSecondaryPane) {
            ActivityTripsModalBinding activityTripsModalBinding2 = this.binding;
            if (activityTripsModalBinding2 == null) {
                Intrinsics.m123828w("binding");
            } else {
                activityTripsModalBinding = activityTripsModalBinding2;
            }
            ComposeView composeView = activityTripsModalBinding.detailContainer;
            if (composeView != null) {
                composeView.setVisibility(0);
                return;
            }
            return;
        }
        ActivityTripsModalBinding activityTripsModalBinding3 = this.binding;
        if (activityTripsModalBinding3 == null) {
            Intrinsics.m123828w("binding");
        } else {
            activityTripsModalBinding = activityTripsModalBinding3;
        }
        ComposeView composeView2 = activityTripsModalBinding.detailContainer;
        if (composeView2 != null) {
            composeView2.setVisibility(8);
        }
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, C9671R.anim.slide_down);
    }

    @NotNull
    public final ChatBotWebViewLauncher getChatBotWebViewLauncher() {
        ChatBotWebViewLauncher chatBotWebViewLauncher = this.chatBotWebViewLauncher;
        if (chatBotWebViewLauncher != null) {
            return chatBotWebViewLauncher;
        }
        Intrinsics.m123828w("chatBotWebViewLauncher");
        return null;
    }

    @NotNull
    public final IShareUtils getShareUtils() {
        IShareUtils iShareUtils = this.shareUtils;
        if (iShareUtils != null) {
            return iShareUtils;
        }
        Intrinsics.m123828w("shareUtils");
        return null;
    }

    @NotNull
    public final SnackbarProvider getSnackbarProvider() {
        SnackbarProvider snackbarProvider = this.snackbarProvider;
        if (snackbarProvider != null) {
            return snackbarProvider;
        }
        Intrinsics.m123828w("snackbarProvider");
        return null;
    }

    @NotNull
    public final TnLEvaluator getTestEvaluator() {
        TnLEvaluator tnLEvaluator = this.testEvaluator;
        if (tnLEvaluator != null) {
            return tnLEvaluator;
        }
        Intrinsics.m123828w("testEvaluator");
        return null;
    }

    @NotNull
    public final TripsNavigationEventProducer getTripsNavigationEventProducer() {
        TripsNavigationEventProducer tripsNavigationEventProducer = this.tripsNavigationEventProducer;
        if (tripsNavigationEventProducer != null) {
            return tripsNavigationEventProducer;
        }
        Intrinsics.m123828w("tripsNavigationEventProducer");
        return null;
    }

    @NotNull
    public final TripsNavigator getTripsNavigator() {
        TripsNavigator tripsNavigator = this.tripsNavigator;
        if (tripsNavigator != null) {
            return tripsNavigator;
        }
        Intrinsics.m123828w("tripsNavigator");
        return null;
    }

    @NotNull
    public final TripsRouter getTripsRouter() {
        TripsRouter tripsRouter = this.tripsRouter;
        if (tripsRouter != null) {
            return tripsRouter;
        }
        Intrinsics.m123828w("tripsRouter");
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

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        refreshActivityConditionally();
    }

    @Override // com.expedia.bookings.androidcommon.chatbot.ChatBotDialogListener
    public void onChatBotUrlLoaded(DialogInterface dialog, @NotNull String url, @NotNull String title, @NotNull String pageName, String trackingPageName) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        if (dialog != null) {
            dialog.dismiss();
        }
        getChatBotWebViewLauncher().launchChatBotWebView(this, url, title, pageName, trackingPageName);
    }

    @Override // com.expedia.bookings.sdui.Hilt_TripsModalActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String stringExtra = getIntent().getStringExtra(ARG_TRIPS_VIEW_ACTION);
        ActivityTripsModalBinding activityTripsModalBindingInflate = ActivityTripsModalBinding.inflate(getLayoutInflater());
        this.binding = activityTripsModalBindingInflate;
        if (activityTripsModalBindingInflate == null) {
            Intrinsics.m123828w("binding");
            activityTripsModalBindingInflate = null;
        }
        setContentView(activityTripsModalBindingInflate.getRoot());
        setupNavHost(stringExtra);
        getTripsNavigationEventProducer().getNavigateToTrips().m18669j(this, new InterfaceC4106k0() { // from class: com.expedia.bookings.sdui.TripsModalActivity$onCreate$$inlined$observeEvent$1
            @Override // androidx.view.InterfaceC4106k0
            public final void onChanged(Event<? extends T> event) {
                Intrinsics.checkNotNullParameter(event, "event");
                T contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    TripsAction tripsAction = (TripsAction) contentIfNotHandled;
                    if (Intrinsics.m123810e(tripsAction, TripsAction.ReturnToTripsHomeScreenAction.INSTANCE) && !this.this$0.getNavController().m100284g0(C9867R.id.trips_fragment, true)) {
                        this.this$0.finish();
                    } else {
                        if (this.this$0.popToDestinationIfAlreadyExists(tripsAction)) {
                            return;
                        }
                        this.this$0.getTripsRouter().navigate(tripsAction, this.this$0.getNavController(), this.this$0, true);
                    }
                }
            }
        });
        setUpSecondaryPaneIfApplicable();
    }

    @Override // com.expedia.bookings.androidcommon.chatbot.ChatBotDialogListener
    public void onError(DialogInterface dialog, @NotNull Throwable t14) {
        Intrinsics.checkNotNullParameter(t14, "t");
        if (dialog != null) {
            dialog.dismiss();
        }
        showSnackbar(new SnackbarViewModel(null, Integer.valueOf(C9867R.string.sdui_snackbar_error_default), 0, null, null, null, 61, null));
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        String stringExtra;
        super.onNewIntent(intent);
        if (intent == null || (stringExtra = intent.getStringExtra(ARG_TRIPS_VIEW_ACTION)) == null) {
            return;
        }
        TripsNavigationEventProducer tripsNavigationEventProducer = getTripsNavigationEventProducer();
        AbstractC70099b.Companion aVar = AbstractC70099b.INSTANCE;
        aVar.getSerializersModule();
        tripsNavigationEventProducer.navigate((TripsAction) aVar.mo175548b(TripsAction.TripsViewAction.INSTANCE.serializer(), stringExtra));
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        refreshActivityConditionally();
    }

    @Override // com.expedia.bookings.androidcommon.trips.TripsShareDialogListener
    public void onTripsError(DialogInterface dialog, @NotNull Throwable t14) {
        Intrinsics.checkNotNullParameter(t14, "t");
        showSnackbar(new SnackbarViewModel(null, Integer.valueOf(C9867R.string.sdui_snackbar_error_default), 0, null, null, null, 61, null));
        Log.m41491e("TripsShareError", t14);
        if (dialog != null) {
            dialog.dismiss();
        }
        getMultiPaneViewModel().trackInviteToYourTripError();
    }

    @Override // com.expedia.bookings.androidcommon.trips.TripsShareDialogListener
    public void onTripsInviteFetched(DialogInterface dialog, @NotNull ShareParams shareParams) {
        Unit unit;
        Intrinsics.checkNotNullParameter(shareParams, "shareParams");
        Intent growthShareIntent$default = IShareUtils.DefaultImpls.getGrowthShareIntent$default(getShareUtils(), this, shareParams, null, 4, null);
        if (growthShareIntent$default != null) {
            growthShareIntent$default.setFlags(268435456);
            startActivity(growthShareIntent$default);
            if (dialog != null) {
                dialog.dismiss();
                unit = Unit.f159932a;
            } else {
                unit = null;
            }
            if (unit != null) {
                return;
            }
        }
        onTripsError(dialog, new Throwable("Null intent: could not launch sharing invite"));
    }

    public final void setChatBotWebViewLauncher(@NotNull ChatBotWebViewLauncher chatBotWebViewLauncher) {
        Intrinsics.checkNotNullParameter(chatBotWebViewLauncher, "<set-?>");
        this.chatBotWebViewLauncher = chatBotWebViewLauncher;
    }

    public final void setShareUtils(@NotNull IShareUtils iShareUtils) {
        Intrinsics.checkNotNullParameter(iShareUtils, "<set-?>");
        this.shareUtils = iShareUtils;
    }

    public final void setSnackbarProvider(@NotNull SnackbarProvider snackbarProvider) {
        Intrinsics.checkNotNullParameter(snackbarProvider, "<set-?>");
        this.snackbarProvider = snackbarProvider;
    }

    public final void setTestEvaluator(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "<set-?>");
        this.testEvaluator = tnLEvaluator;
    }

    public final void setTripsNavigationEventProducer(@NotNull TripsNavigationEventProducer tripsNavigationEventProducer) {
        Intrinsics.checkNotNullParameter(tripsNavigationEventProducer, "<set-?>");
        this.tripsNavigationEventProducer = tripsNavigationEventProducer;
    }

    public final void setTripsNavigator(@NotNull TripsNavigator tripsNavigator) {
        Intrinsics.checkNotNullParameter(tripsNavigator, "<set-?>");
        this.tripsNavigator = tripsNavigator;
    }

    public final void setTripsRouter(@NotNull TripsRouter tripsRouter) {
        Intrinsics.checkNotNullParameter(tripsRouter, "<set-?>");
        this.tripsRouter = tripsRouter;
    }

    public final void setViewModelFactory(@NotNull C4095g1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    @Override // com.expedia.bookings.androidcommon.snackbar.SnackbarShower
    public void showSnackbar(@NotNull SnackbarViewModel snackbar) {
        Intrinsics.checkNotNullParameter(snackbar, "snackbar");
        SnackbarProvider snackbarProvider = getSnackbarProvider();
        ActivityTripsModalBinding activityTripsModalBinding = this.binding;
        if (activityTripsModalBinding == null) {
            Intrinsics.m123828w("binding");
            activityTripsModalBinding = null;
        }
        View root = activityTripsModalBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        Snackbar snackbarMake = snackbarProvider.make(root, snackbar);
        if (snackbarMake != null) {
            snackbarMake.mo51544a0();
        }
    }

    public static /* synthetic */ void getViewModelFactory$annotations() {
    }
}
