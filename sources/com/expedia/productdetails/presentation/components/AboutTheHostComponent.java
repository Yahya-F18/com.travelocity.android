package com.expedia.productdetails.presentation.components;

import ah1.ChoreographyConfig;
import android.view.View;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.trips.TripsViewDataHandler;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.platformfeatures.user.UserLoginClosedListener;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.productdetails.data.UniversalDetailsInputState;
import com.expedia.productdetails.data.UniversalDetailsInputStateKt;
import com.expedia.productdetails.data.UniversalDetailsState;
import com.expedia.productdetails.presentation.DevicePaddingModifiersKt;
import com.expedia.productdetails.presentation.ProductDetailsAction;
import com.expedia.productdetails.presentation.ProductDetailsIdentifiers;
import com.expedia.productdetails.presentation.components.AboutTheHostComponent;
import com.expedia.productdetails.template.ProductDetailsComponent;
import com.expedia.productdetails.template.ProductDetailsComponentId;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.p063eg.shareduicomponents.common.preparecheckout.LodgingNavigateToCheckoutData;
import kb2.TripsViewData;
import kf2.C40402q0;
import kf2.InterfaceC40369a;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ProductIdentifierInput;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import tv2.C74239g0;
import ui2.AbstractC75743k0;
import ui2.C75768s1;
import ui2.EnumC75771t1;
import vj0.InterfaceC77835d;
import vq1.C78233p;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: AboutTheHostComponent.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001.B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ;\u0010\u0017\u001a\u00020\u00132\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0019\u0010\u001aJO\u0010!\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010 \u001a\u00020\u001f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0017¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010%R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010&R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010'R\u0014\u0010+\u001a\u00020(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006/"}, m122960d2 = {"Lcom/expedia/productdetails/presentation/components/AboutTheHostComponent;", "Lcom/expedia/productdetails/template/ProductDetailsComponent;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "tripsViewDataHandler", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/bookings/platformfeatures/user/UserLoginClosedListener;", "userLoginStateCloseListener", "Lvj0/d;", "signalProvider", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/bookings/platformfeatures/user/UserLoginClosedListener;Lvj0/d;)V", "Ln0/d3;", "Lcom/expedia/productdetails/data/UniversalDetailsInputState;", "detailsParamState", "Lkotlin/Function1;", "Lcom/expedia/productdetails/presentation/ProductDetailsAction;", "", "onAction", "", "showInquiryViewDirectly", "ContactHostButton", "(Ln0/d3;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;II)V", "AboutTheHostEmptyBox", "(Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "Lcom/expedia/productdetails/data/UniversalDetailsState;", "detailsState", "Lah1/d;", "choreographyConfig", "ComponentView", "(Landroidx/compose/ui/Modifier;Ln0/d3;Ln0/d3;Lah1/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "Lcom/expedia/bookings/platformfeatures/user/UserLoginClosedListener;", "Lvj0/d;", "Lcom/expedia/productdetails/template/ProductDetailsComponentId;", "getIdentifier", "()Lcom/expedia/productdetails/template/ProductDetailsComponentId;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "isEnabled", "()Z", "Companion", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class AboutTheHostComponent extends ProductDetailsComponent {

    @NotNull
    private final InterfaceC77835d signalProvider;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final TripsViewDataHandler tripsViewDataHandler;

    @NotNull
    private final UserLoginStateChangeListener userLoginStateChangeListener;

    @NotNull
    private final UserLoginClosedListener userLoginStateCloseListener;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: AboutTheHostComponent.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/productdetails/presentation/components/AboutTheHostComponent$Companion;", "", "<init>", "()V", "Lui2/k0;", "action", "Lkotlin/Function1;", "Lcom/expedia/productdetails/presentation/ProductDetailsAction;", "", "onAction", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "tripsViewDataHandler", "Landroid/view/View;", "view", "", "propertyId", "Lvj0/d;", "signalProvider", "handleOffersInquiryAction$product_details_release", "(Lui2/k0;Lkotlin/jvm/functions/Function1;Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;Landroid/view/View;Ljava/lang/String;Lvj0/d;)V", "handleOffersInquiryAction", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit handleOffersInquiryAction$lambda$0(InterfaceC77835d interfaceC77835d, String str) {
            interfaceC77835d.publish(new C74239g0(new C74239g0.Payload(str, Constants.PDP_SUBSCRIBER_ID)));
            return Unit.f159932a;
        }

        public final void handleOffersInquiryAction$product_details_release(@NotNull AbstractC75743k0 action, @NotNull Function1<? super ProductDetailsAction, Unit> onAction, @NotNull TripsViewDataHandler tripsViewDataHandler, @NotNull View view, @NotNull final String propertyId, @NotNull final InterfaceC77835d signalProvider) {
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(onAction, "onAction");
            Intrinsics.checkNotNullParameter(tripsViewDataHandler, "tripsViewDataHandler");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(propertyId, "propertyId");
            Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
            if (action instanceof AbstractC75743k0.DatesChanged) {
                onAction.invoke(new ProductDetailsAction.UpdateDates(((AbstractC75743k0.DatesChanged) action).getInput()));
                return;
            }
            if (action instanceof AbstractC75743k0.TravelersChanged) {
                AbstractC75743k0.TravelersChanged travelersChanged = (AbstractC75743k0.TravelersChanged) action;
                onAction.invoke(new ProductDetailsAction.UpdateTravelers(travelersChanged.getAdults(), travelersChanged.m237327b(), travelersChanged.getTravelingWithPets()));
            } else if (action instanceof AbstractC75743k0.PropertySaved) {
                tripsViewDataHandler.handle(view, null, TripsViewData.m116738b(((AbstractC75743k0.PropertySaved) action).getTripsViewData(), null, null, null, new Function0() { // from class: com.expedia.productdetails.presentation.components.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AboutTheHostComponent.Companion.handleOffersInquiryAction$lambda$0(signalProvider, propertyId);
                    }
                }, 7, null));
            } else {
                if (!(action instanceof AbstractC75743k0.ReserveRequested)) {
                    throw new NoWhenBranchMatchedException();
                }
                LodgingNavigateToCheckoutData data = ((AbstractC75743k0.ReserveRequested) action).getData();
                if (data != null) {
                    onAction.invoke(new ProductDetailsAction.NavigateToCheckout(data));
                }
            }
        }

        private Companion() {
        }
    }

    public AboutTheHostComponent(@NotNull TnLEvaluator tnLEvaluator, @NotNull TripsViewDataHandler tripsViewDataHandler, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull UserLoginClosedListener userLoginStateCloseListener, @NotNull InterfaceC77835d signalProvider) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(tripsViewDataHandler, "tripsViewDataHandler");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(userLoginStateCloseListener, "userLoginStateCloseListener");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        this.tnLEvaluator = tnLEvaluator;
        this.tripsViewDataHandler = tripsViewDataHandler;
        this.userLoginStateChangeListener = userLoginStateChangeListener;
        this.userLoginStateCloseListener = userLoginStateCloseListener;
        this.signalProvider = signalProvider;
    }

    private final void AboutTheHostEmptyBox(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2057699620);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2057699620, i15, -1, "com.expedia.productdetails.presentation.components.AboutTheHostComponent.AboutTheHostEmptyBox (AboutTheHostComponent.kt:227)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(C2043r1.m7574i(Modifier.INSTANCE, C42759h.m134762p(1)), 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(-1632578206);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.productdetails.presentation.components.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AboutTheHostComponent.AboutTheHostEmptyBox$lambda$13$lambda$12(this.f54254d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            BoxKt.m7200a(C3519q2.m15206a(C78233p.m245735z(modifierM7573h, ProductDetailsIdentifiers.TEST_TAG_ABOUT_THE_HOST, null, false, true, false, null, (Function0) objMo12199O, 54, null), "AboutTheHostEmptyBox"), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.productdetails.presentation.components.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AboutTheHostComponent.AboutTheHostEmptyBox$lambda$14(this.f54264d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AboutTheHostEmptyBox$lambda$13$lambda$12(AboutTheHostComponent aboutTheHostComponent) {
        aboutTheHostComponent.tnLEvaluator.evaluateAndLog(TnLMVTValue.PDP_ABOUT_THE_HOST_NEW_SECTION.getExperimentId());
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AboutTheHostEmptyBox$lambda$14(AboutTheHostComponent aboutTheHostComponent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        aboutTheHostComponent.AboutTheHostEmptyBox(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComponentView$lambda$1$lambda$0(AboutTheHostComponent aboutTheHostComponent) {
        aboutTheHostComponent.tnLEvaluator.evaluateAndLog(TnLMVTValue.PDP_ABOUT_THE_HOST_NEW_SECTION.getExperimentId());
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComponentView$lambda$3$lambda$2(Function1 function1, InterfaceC40369a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof InterfaceC40369a.OpenLink) {
            function1.invoke(new ProductDetailsAction.NavigateToLink(((InterfaceC40369a.OpenLink) it).getUrl()));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:121:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ContactHostButton(final kotlin.InterfaceC53426d3<com.expedia.productdetails.data.UniversalDetailsInputState> r21, final kotlin.jvm.functions.Function1<? super com.expedia.productdetails.presentation.ProductDetailsAction, kotlin.Unit> r22, boolean r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 799
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.productdetails.presentation.components.AboutTheHostComponent.ContactHostButton(n0.d3, kotlin.jvm.functions.Function1, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactHostButton$lambda$10$lambda$9(AboutTheHostComponent aboutTheHostComponent, C75768s1 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (signal.getTopic() == EnumC75771t1.f306873d) {
            final C83961b c83961b = new C83961b();
            InterfaceC83962c interfaceC83962cSubscribe = aboutTheHostComponent.userLoginStateChangeListener.getUserLoginStateChanged().subscribe(new InterfaceC88517g() { // from class: com.expedia.productdetails.presentation.components.AboutTheHostComponent$ContactHostButton$3$1$1
                @Override // zs3.InterfaceC88517g
                public final void accept(Boolean it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    c83961b.dispose();
                }
            });
            Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, c83961b);
            InterfaceC83962c interfaceC83962cSubscribe2 = aboutTheHostComponent.userLoginStateCloseListener.getClosed().subscribe(new InterfaceC88517g() { // from class: com.expedia.productdetails.presentation.components.AboutTheHostComponent$ContactHostButton$3$1$2
                @Override // zs3.InterfaceC88517g
                public final void accept(Unit it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    c83961b.dispose();
                }
            });
            Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, c83961b);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactHostButton$lambda$11(AboutTheHostComponent aboutTheHostComponent, InterfaceC53426d3 interfaceC53426d3, Function1 function1, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        aboutTheHostComponent.ContactHostButton(interfaceC53426d3, function1, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactHostButton$lambda$5(AboutTheHostComponent aboutTheHostComponent, InterfaceC53426d3 interfaceC53426d3, Function1 function1, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        aboutTheHostComponent.ContactHostButton(interfaceC53426d3, function1, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactHostButton$lambda$8$lambda$7$lambda$6(Function1 function1, AboutTheHostComponent aboutTheHostComponent, View view, String str, AbstractC75743k0 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        INSTANCE.handleOffersInquiryAction$product_details_release(action, function1, aboutTheHostComponent.tripsViewDataHandler, view, str, aboutTheHostComponent.signalProvider);
        return Unit.f159932a;
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    public void ComponentView(@NotNull Modifier modifier, @NotNull InterfaceC53426d3<UniversalDetailsState> detailsState, @NotNull final InterfaceC53426d3<UniversalDetailsInputState> detailsParamState, @NotNull ChoreographyConfig choreographyConfig, @NotNull final Function1<? super ProductDetailsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(detailsState, "detailsState");
        Intrinsics.checkNotNullParameter(detailsParamState, "detailsParamState");
        Intrinsics.checkNotNullParameter(choreographyConfig, "choreographyConfig");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(814041495);
        if (C3049b.m12463J()) {
            C3049b.m12472S(814041495, i14, -1, "com.expedia.productdetails.presentation.components.AboutTheHostComponent.ComponentView (AboutTheHostComponent.kt:71)");
        }
        interfaceC3048a.mo12271u(1574165814);
        if (TnLEvaluator.DefaultImpls.isControl$default(this.tnLEvaluator, TnLMVTValue.PDP_ABOUT_THE_HOST_NEW_SECTION, false, 2, null)) {
            AboutTheHostEmptyBox(interfaceC3048a, (i14 >> 15) & 14);
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return;
        }
        interfaceC3048a.mo12262r();
        Modifier modifierM7573h = C2043r1.m7573h(DevicePaddingModifiersKt.m280044pdpContainerComponentHorizontalPadding3ABfNKs$default(modifier, 0.0f, 1, null), 0.0f, 1, null);
        interfaceC3048a.mo12271u(1574179856);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: com.expedia.productdetails.presentation.components.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AboutTheHostComponent.ComponentView$lambda$1$lambda$0(this.f54241d);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        Modifier modifierM15206a = C3519q2.m15206a(C78233p.m245735z(modifierM7573h, ProductDetailsIdentifiers.TEST_TAG_ABOUT_THE_HOST, null, false, true, false, null, (Function0) objMo12199O, 54, null), ProductDetailsIdentifiers.TEST_TAG_ABOUT_THE_HOST);
        ProductIdentifierInput productIdentifierInput = UniversalDetailsInputStateKt.getProductIdentifierInput(detailsParamState.getValue());
        interfaceC3048a.mo12271u(1574199909);
        boolean z14 = (((57344 & i14) ^ 24576) > 16384 && interfaceC3048a.mo12268t(onAction)) || (i14 & 24576) == 16384;
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function1() { // from class: com.expedia.productdetails.presentation.components.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AboutTheHostComponent.ComponentView$lambda$3$lambda$2(onAction, (InterfaceC40369a) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C40402q0.m121306b(null, productIdentifierInput, null, null, null, false, choreographyConfig, null, null, null, modifierM15206a, (Function1) objMo12199O2, C76975c.m241308e(-1337135575, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.productdetails.presentation.components.AboutTheHostComponent.ComponentView.3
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
                    C3049b.m12472S(-1337135575, i15, -1, "com.expedia.productdetails.presentation.components.AboutTheHostComponent.ComponentView.<anonymous> (AboutTheHostComponent.kt:103)");
                }
                AboutTheHostComponent.this.ContactHostButton(detailsParamState, onAction, false, interfaceC3048a2, 0, 4);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }, interfaceC3048a, 54), interfaceC3048a, (ChoreographyConfig.f4220e << 18) | ((i14 << 9) & 3670016), 384, 957);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    @NotNull
    public ProductDetailsComponentId getIdentifier() {
        return ProductDetailsComponentId.ABOUT_THE_HOST;
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    /* renamed from: isEnabled */
    public boolean getIsEnabled() {
        return true;
    }
}
