package com.expedia.bookings.itin.confirmation.common.support.view;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.InterfaceC4149x;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.itin.confirmation.common.TripsAttachSavingsInput;
import com.expedia.bookings.itin.confirmation.common.TripsAttachSavingsViewModel;
import com.expedia.bookings.itin.confirmation.common.support.view.ItinConfirmBottomSheetWrapperView;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.trips.common.navigation.NavigatorImpl;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import ht2.C32986d;
import hz2.C33416e;
import ke.ClientSideAnalytics;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import wt2.C80866a;
import wt2.C80871f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: ItinConfirmBottomSheetWrapperView.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\u00020\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0014H\u0003¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010 \u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0014¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\r¢\u0006\u0004\b\"\u0010#R\"\u0010$\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b$\u0010#\"\u0004\b&\u0010\u0011R$\u0010(\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010.\u001a\u00020\u00188\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0017\u00105\u001a\u0002048\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0017\u00109\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010\f¨\u0006<"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/common/support/view/ItinConfirmBottomSheetWrapperView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroidx/compose/ui/platform/ComposeView;", "createCompose", "()Landroidx/compose/ui/platform/ComposeView;", "", "isClosed", "", "onBottomSheetClose", "(Z)V", "removeViewWithAnimation", "()V", "Lkotlin/Function0;", "viewItinerary", "FlexibleContent", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/itin/confirmation/common/TripsAttachSavingsViewModel;", "tripsSavingsViewModel", "Landroidx/lifecycle/x;", "lifecycleOwner", "setUpBottomSheetWrapperView", "(Lcom/expedia/bookings/itin/confirmation/common/TripsAttachSavingsViewModel;Landroidx/lifecycle/x;Lkotlin/jvm/functions/Function0;)V", "Lcom/expedia/bookings/itin/confirmation/common/TripsAttachSavingsInput;", "tripsAttachSavingsInput", "setContent", "(Lcom/expedia/bookings/itin/confirmation/common/TripsAttachSavingsInput;Lkotlin/jvm/functions/Function0;)V", "dismissBottomSheet", "()Z", "isBottomSheetVisible", "Z", "setBottomSheetVisible", "Lke/l;", "clientSideAnalytics", "Lke/l;", "getClientSideAnalytics", "()Lke/l;", "setClientSideAnalytics", "(Lke/l;)V", "viewModel", "Lcom/expedia/bookings/itin/confirmation/common/TripsAttachSavingsViewModel;", "getViewModel", "()Lcom/expedia/bookings/itin/confirmation/common/TripsAttachSavingsViewModel;", "setViewModel", "(Lcom/expedia/bookings/itin/confirmation/common/TripsAttachSavingsViewModel;)V", "Landroid/view/animation/Animation$AnimationListener;", "animationListner", "Landroid/view/animation/Animation$AnimationListener;", "getAnimationListner", "()Landroid/view/animation/Animation$AnimationListener;", "view", "Landroidx/compose/ui/platform/ComposeView;", "getView", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ItinConfirmBottomSheetWrapperView extends FrameLayout {
    public static final int $stable = 8;

    @NotNull
    private final Animation.AnimationListener animationListner;
    private ClientSideAnalytics clientSideAnalytics;
    private boolean isBottomSheetVisible;

    @NotNull
    private final ComposeView view;
    public TripsAttachSavingsViewModel viewModel;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ItinConfirmBottomSheetWrapperView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void FlexibleContent(final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1309942855);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1309942855, i15, -1, "com.expedia.bookings.itin.confirmation.common.support.view.ItinConfirmBottomSheetWrapperView.FlexibleContent (ItinConfirmBottomSheetWrapperView.kt:129)");
            }
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340254h, null, 2, null), null, C71330i.m223057b(C9867R.string.itin_confirmation_view_itinerary, interfaceC3048aMo12172C, 0), false, false, false, null, 122, null);
            interfaceC3048aMo12172C.mo12271u(-641131004);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this) | ((i15 & 14) == 4);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.bookings.itin.confirmation.common.support.view.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ItinConfirmBottomSheetWrapperView.FlexibleContent$lambda$2$lambda$1(this.f48520d, function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), null, interfaceC3048aMo12172C, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.itin.confirmation.common.support.view.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ItinConfirmBottomSheetWrapperView.FlexibleContent$lambda$3(this.f48522d, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlexibleContent$lambda$2$lambda$1(ItinConfirmBottomSheetWrapperView itinConfirmBottomSheetWrapperView, Function0 function0) {
        itinConfirmBottomSheetWrapperView.onBottomSheetClose(true);
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlexibleContent$lambda$3(ItinConfirmBottomSheetWrapperView itinConfirmBottomSheetWrapperView, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        itinConfirmBottomSheetWrapperView.FlexibleContent(function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final ComposeView createCompose() {
        removeAllViews();
        addView(this.view);
        return this.view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onBottomSheetClose(boolean isClosed) {
        this.isBottomSheetVisible = !isClosed;
        if (!isClosed || this.viewModel == null) {
            return;
        }
        getViewModel().trackBottomSheetDismiss(this.clientSideAnalytics);
    }

    private final void removeViewWithAnimation() throws Resources.NotFoundException {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), C10001R.anim.fade_out);
        animationLoadAnimation.setAnimationListener(this.animationListner);
        startAnimation(animationLoadAnimation);
        this.isBottomSheetVisible = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpBottomSheetWrapperView$lambda$0(ItinConfirmBottomSheetWrapperView itinConfirmBottomSheetWrapperView, Function0 function0, TripsAttachSavingsInput tripsAttachSavingsInput) {
        Intrinsics.m123812g(tripsAttachSavingsInput);
        itinConfirmBottomSheetWrapperView.setContent(tripsAttachSavingsInput, function0);
        return Unit.f159932a;
    }

    public final boolean dismissBottomSheet() throws Resources.NotFoundException {
        if (!this.isBottomSheetVisible) {
            return false;
        }
        if (this.viewModel != null) {
            getViewModel().trackBottomSheetDismiss(this.clientSideAnalytics);
        }
        removeViewWithAnimation();
        return true;
    }

    @NotNull
    public final Animation.AnimationListener getAnimationListner() {
        return this.animationListner;
    }

    public final ClientSideAnalytics getClientSideAnalytics() {
        return this.clientSideAnalytics;
    }

    @NotNull
    public final ComposeView getView() {
        return this.view;
    }

    @NotNull
    public final TripsAttachSavingsViewModel getViewModel() {
        TripsAttachSavingsViewModel tripsAttachSavingsViewModel = this.viewModel;
        if (tripsAttachSavingsViewModel != null) {
            return tripsAttachSavingsViewModel;
        }
        Intrinsics.m123828w("viewModel");
        return null;
    }

    /* renamed from: isBottomSheetVisible, reason: from getter */
    public final boolean getIsBottomSheetVisible() {
        return this.isBottomSheetVisible;
    }

    public final void setBottomSheetVisible(boolean z14) {
        this.isBottomSheetVisible = z14;
    }

    public final void setClientSideAnalytics(ClientSideAnalytics clientSideAnalytics) {
        this.clientSideAnalytics = clientSideAnalytics;
    }

    public final void setContent(@NotNull final TripsAttachSavingsInput tripsAttachSavingsInput, @NotNull final Function0<Unit> viewItinerary) {
        Intrinsics.checkNotNullParameter(tripsAttachSavingsInput, "tripsAttachSavingsInput");
        Intrinsics.checkNotNullParameter(viewItinerary, "viewItinerary");
        createCompose().setContent(C76975c.m241306c(186281184, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.itin.confirmation.common.support.view.ItinConfirmBottomSheetWrapperView.setContent.1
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
                    C3049b.m12472S(186281184, i14, -1, "com.expedia.bookings.itin.confirmation.common.support.view.ItinConfirmBottomSheetWrapperView.setContent.<anonymous> (ItinConfirmBottomSheetWrapperView.kt:71)");
                }
                final ItinConfirmBottomSheetWrapperView itinConfirmBottomSheetWrapperView = ItinConfirmBottomSheetWrapperView.this;
                final TripsAttachSavingsInput tripsAttachSavingsInput2 = tripsAttachSavingsInput;
                final Function0<Unit> function0 = viewItinerary;
                AppThemeKt.AppTheme(C76975c.m241308e(-2102462709, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.itin.confirmation.common.support.view.ItinConfirmBottomSheetWrapperView.setContent.1.1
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
                            C3049b.m12472S(-2102462709, i15, -1, "com.expedia.bookings.itin.confirmation.common.support.view.ItinConfirmBottomSheetWrapperView.setContent.<anonymous>.<anonymous> (ItinConfirmBottomSheetWrapperView.kt:72)");
                        }
                        C33416e c33416e = C33416e.f126056a;
                        final ItinConfirmBottomSheetWrapperView itinConfirmBottomSheetWrapperView2 = itinConfirmBottomSheetWrapperView;
                        final TripsAttachSavingsInput tripsAttachSavingsInput3 = tripsAttachSavingsInput2;
                        final Function0<Unit> function02 = function0;
                        c33416e.m99020b(C76975c.m241308e(-1533240653, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.itin.confirmation.common.support.view.ItinConfirmBottomSheetWrapperView.setContent.1.1.1

                            /* compiled from: ItinConfirmBottomSheetWrapperView.kt */
                            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                            @SourceDebugExtension
                            /* renamed from: com.expedia.bookings.itin.confirmation.common.support.view.ItinConfirmBottomSheetWrapperView$setContent$1$1$1$1, reason: invalid class name and collision with other inner class name */
                            public static final class C893971 implements Function2<InterfaceC3048a, Integer, Unit> {
                                final /* synthetic */ TripsAttachSavingsInput $tripsAttachSavingsInput;
                                final /* synthetic */ Function0<Unit> $viewItinerary;
                                final /* synthetic */ ItinConfirmBottomSheetWrapperView this$0;

                                public C893971(TripsAttachSavingsInput tripsAttachSavingsInput, ItinConfirmBottomSheetWrapperView itinConfirmBottomSheetWrapperView, Function0<Unit> function0) {
                                    this.$tripsAttachSavingsInput = tripsAttachSavingsInput;
                                    this.this$0 = itinConfirmBottomSheetWrapperView;
                                    this.$viewItinerary = function0;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$1$lambda$0(ItinConfirmBottomSheetWrapperView itinConfirmBottomSheetWrapperView, boolean z14) {
                                    itinConfirmBottomSheetWrapperView.onBottomSheetClose(z14);
                                    return Unit.f159932a;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$3$lambda$2(ItinConfirmBottomSheetWrapperView itinConfirmBottomSheetWrapperView, ClientSideAnalytics it) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    itinConfirmBottomSheetWrapperView.setClientSideAnalytics(it);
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
                                        C3049b.m12472S(-2089050637, i14, -1, "com.expedia.bookings.itin.confirmation.common.support.view.ItinConfirmBottomSheetWrapperView.setContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ItinConfirmBottomSheetWrapperView.kt:80)");
                                    }
                                    String tripID = this.$tripsAttachSavingsInput.getTripID();
                                    AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                                    AbstractC46506w0.Present presentM146518b = companion.m146518b(this.$tripsAttachSavingsInput.getOrderID());
                                    long displayDelay = this.$tripsAttachSavingsInput.getDisplayDelay();
                                    C80866a c80866a = C80866a.f334067a;
                                    AbstractC46506w0.Present presentM146518b2 = companion.m146518b(this.$tripsAttachSavingsInput.getLob());
                                    AbstractC46506w0.Present presentM146518b3 = companion.m146518b(this.$tripsAttachSavingsInput.getVariant());
                                    interfaceC3048a.mo12271u(-1825136814);
                                    boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                                    final ItinConfirmBottomSheetWrapperView itinConfirmBottomSheetWrapperView = this.this$0;
                                    Object objMo12199O = interfaceC3048a.mo12199O();
                                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                        objMo12199O = new Function1() { // from class: com.expedia.bookings.itin.confirmation.common.support.view.d
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return ItinConfirmBottomSheetWrapperView.C114391.AnonymousClass1.C893961.C893971.invoke$lambda$1$lambda$0(itinConfirmBottomSheetWrapperView, ((Boolean) obj).booleanValue());
                                            }
                                        };
                                        interfaceC3048a.mo12187I(objMo12199O);
                                    }
                                    Function1 function1 = (Function1) objMo12199O;
                                    interfaceC3048a.mo12262r();
                                    interfaceC3048a.mo12271u(-1825141004);
                                    boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.this$0);
                                    final ItinConfirmBottomSheetWrapperView itinConfirmBottomSheetWrapperView2 = this.this$0;
                                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                                    if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                                        objMo12199O2 = new Function1() { // from class: com.expedia.bookings.itin.confirmation.common.support.view.e
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return ItinConfirmBottomSheetWrapperView.C114391.AnonymousClass1.C893961.C893971.invoke$lambda$3$lambda$2(itinConfirmBottomSheetWrapperView2, (ClientSideAnalytics) obj);
                                            }
                                        };
                                        interfaceC3048a.mo12187I(objMo12199O2);
                                    }
                                    interfaceC3048a.mo12262r();
                                    final ItinConfirmBottomSheetWrapperView itinConfirmBottomSheetWrapperView3 = this.this$0;
                                    final Function0<Unit> function0 = this.$viewItinerary;
                                    C32986d.m97847b(null, tripID, presentM146518b, presentM146518b2, presentM146518b3, null, null, null, false, null, null, null, displayDelay, c80866a, function1, (Function1) objMo12199O2, C76975c.m241308e(1635204254, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.itin.confirmation.common.support.view.ItinConfirmBottomSheetWrapperView.setContent.1.1.1.1.3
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
                                                C3049b.m12472S(1635204254, i15, -1, "com.expedia.bookings.itin.confirmation.common.support.view.ItinConfirmBottomSheetWrapperView.setContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ItinConfirmBottomSheetWrapperView.kt:94)");
                                            }
                                            itinConfirmBottomSheetWrapperView3.FlexibleContent(function0, interfaceC3048a2, 0);
                                            if (C3049b.m12463J()) {
                                                C3049b.m12471R();
                                            }
                                        }
                                    }, interfaceC3048a, 54), interfaceC3048a, 0, (C80866a.f334068b << 9) | 1572864, 4065);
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
                                    C3049b.m12472S(-1533240653, i16, -1, "com.expedia.bookings.itin.confirmation.common.support.view.ItinConfirmBottomSheetWrapperView.setContent.<anonymous>.<anonymous>.<anonymous> (ItinConfirmBottomSheetWrapperView.kt:73)");
                                }
                                C53482q.m167585a(C80871f.m255875f().m167645d(new NavigatorImpl(itinConfirmBottomSheetWrapperView2.getViewModel().getTripsNavigator(), (Context) interfaceC3048a3.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), false)), C76975c.m241308e(-2089050637, true, new C893971(tripsAttachSavingsInput3, itinConfirmBottomSheetWrapperView2, function02), interfaceC3048a3, 54), interfaceC3048a3, C53504v1.f214261i | 48);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }

    public final void setUpBottomSheetWrapperView(@NotNull TripsAttachSavingsViewModel tripsSavingsViewModel, @NotNull InterfaceC4149x lifecycleOwner, @NotNull final Function0<Unit> viewItinerary) {
        Intrinsics.checkNotNullParameter(tripsSavingsViewModel, "tripsSavingsViewModel");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewItinerary, "viewItinerary");
        setViewModel(tripsSavingsViewModel);
        getViewModel().getLoadBottomSheet().m18669j(lifecycleOwner, new C11438x8ed6ee38(new Function1() { // from class: com.expedia.bookings.itin.confirmation.common.support.view.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ItinConfirmBottomSheetWrapperView.setUpBottomSheetWrapperView$lambda$0(this.f48518d, viewItinerary, (TripsAttachSavingsInput) obj);
            }
        }));
    }

    public final void setViewModel(@NotNull TripsAttachSavingsViewModel tripsAttachSavingsViewModel) {
        Intrinsics.checkNotNullParameter(tripsAttachSavingsViewModel, "<set-?>");
        this.viewModel = tripsAttachSavingsViewModel;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ItinConfirmBottomSheetWrapperView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ItinConfirmBottomSheetWrapperView(Context context, AttributeSet attributeSet, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i15 & 2) != 0 ? null : attributeSet, (i15 & 4) != 0 ? 0 : i14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ItinConfirmBottomSheetWrapperView(@NotNull Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        Intrinsics.checkNotNullParameter(context, "context");
        this.animationListner = new Animation.AnimationListener() { // from class: com.expedia.bookings.itin.confirmation.common.support.view.ItinConfirmBottomSheetWrapperView$animationListner$1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                this.this$0.removeAllViews();
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        };
        this.view = new ComposeView(context, attributeSet, i14);
    }
}
