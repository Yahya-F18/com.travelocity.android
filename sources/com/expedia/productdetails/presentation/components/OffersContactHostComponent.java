package com.expedia.productdetails.presentation.components;

import ah1.ChoreographyConfig;
import android.view.View;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.trips.TripsViewDataHandler;
import com.expedia.bookings.data.BaseHotelFilterOptions;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.platformfeatures.user.UserLoginClosedListener;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.data.UniversalFilterParams;
import com.expedia.data.UniversalSearchParams;
import com.expedia.data.mappers.UniversalParamsMapperKt;
import com.expedia.productdetails.data.UniversalDetailsInputState;
import com.expedia.productdetails.data.UniversalDetailsInputStateKt;
import com.expedia.productdetails.data.UniversalDetailsState;
import com.expedia.productdetails.presentation.DevicePaddingModifiersKt;
import com.expedia.productdetails.presentation.ProductDetailsAction;
import com.expedia.productdetails.presentation.ProductDetailsIdentifiers;
import com.expedia.productdetails.presentation.components.OffersContactHostComponent;
import com.expedia.productdetails.template.ProductDetailsComponent;
import com.expedia.productdetails.template.ProductDetailsComponentId;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.p063eg.shareduicomponents.common.preparecheckout.LodgingNavigateToCheckoutData;
import hz2.C33416e;
import java.util.List;
import kb2.TripsViewData;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.OffersInquiryFormInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.PropertySearchCriteriaInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import qn2.C62678c;
import rz2.C66903q;
import tv2.C74239g0;
import ui2.AbstractC75743k0;
import ui2.C75753n1;
import ui2.C75768s1;
import ui2.EnumC75771t1;
import ui2.OffersInquiryDataProvider;
import vj0.InterfaceC77835d;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.AbstractC84089k2;
import xv3.C84060e1;
import xv3.InterfaceC84103o0;
import zs3.InterfaceC88517g;

/* compiled from: OffersContactHostComponent.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 02\u00020\u0001:\u00010B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJK\u0010\u0019\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00122\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017H\u0003¢\u0006\u0004\b\u0019\u0010\u001aJO\u0010\"\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001d2\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012H\u0017¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010&R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010'R\u0016\u0010(\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u00061"}, m122960d2 = {"Lcom/expedia/productdetails/presentation/components/OffersContactHostComponent;", "Lcom/expedia/productdetails/template/ProductDetailsComponent;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "tripsViewDataHandler", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/bookings/platformfeatures/user/UserLoginClosedListener;", "userLoginStateCloseListener", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/bookings/platformfeatures/user/UserLoginClosedListener;)V", "Lmd0/lw2;", "primarySearchCriteria", "", "petsIncluded", "", "propertyId", "Lkotlin/Function1;", "Lcom/expedia/productdetails/presentation/ProductDetailsAction;", "", "onAction", "showInquiryViewDirectly", "Lah1/d;", "choreographyConfig", "LoadContactHost", "(Lmd0/lw2;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;ZLah1/d;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Lcom/expedia/productdetails/data/UniversalDetailsState;", "detailsState", "Lcom/expedia/productdetails/data/UniversalDetailsInputState;", "detailsParamState", "ComponentView", "(Landroidx/compose/ui/Modifier;Ln0/d3;Ln0/d3;Lah1/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "Lcom/expedia/bookings/platformfeatures/user/UserLoginClosedListener;", "showInquiryViewDirectlyAfterLogin", "Z", "Lcom/expedia/productdetails/template/ProductDetailsComponentId;", "getIdentifier", "()Lcom/expedia/productdetails/template/ProductDetailsComponentId;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "isEnabled", "()Z", "Companion", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class OffersContactHostComponent extends ProductDetailsComponent {
    private boolean showInquiryViewDirectlyAfterLogin;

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

    /* compiled from: OffersContactHostComponent.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/productdetails/presentation/components/OffersContactHostComponent$Companion;", "", "<init>", "()V", "Lui2/k0;", "action", "Lkotlin/Function1;", "Lcom/expedia/productdetails/presentation/ProductDetailsAction;", "", "onAction", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "tripsViewDataHandler", "Landroid/view/View;", "view", "", "propertyId", "handleOffersInquiryAction$product_details_release", "(Lui2/k0;Lkotlin/jvm/functions/Function1;Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;Landroid/view/View;Ljava/lang/String;)V", "handleOffersInquiryAction", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit handleOffersInquiryAction$lambda$0(String str) {
            C33416e.f126056a.m99023f().publish(new C74239g0(new C74239g0.Payload(str, Constants.PDP_SUBSCRIBER_ID)));
            return Unit.f159932a;
        }

        public final void handleOffersInquiryAction$product_details_release(@NotNull AbstractC75743k0 action, @NotNull Function1<? super ProductDetailsAction, Unit> onAction, @NotNull TripsViewDataHandler tripsViewDataHandler, @NotNull View view, @NotNull final String propertyId) {
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(onAction, "onAction");
            Intrinsics.checkNotNullParameter(tripsViewDataHandler, "tripsViewDataHandler");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(propertyId, "propertyId");
            if (action instanceof AbstractC75743k0.DatesChanged) {
                onAction.invoke(new ProductDetailsAction.UpdateDates(((AbstractC75743k0.DatesChanged) action).getInput()));
                return;
            }
            if (action instanceof AbstractC75743k0.TravelersChanged) {
                AbstractC75743k0.TravelersChanged travelersChanged = (AbstractC75743k0.TravelersChanged) action;
                onAction.invoke(new ProductDetailsAction.UpdateTravelers(travelersChanged.getAdults(), travelersChanged.m237327b(), travelersChanged.getTravelingWithPets()));
            } else if (action instanceof AbstractC75743k0.PropertySaved) {
                tripsViewDataHandler.handle(view, null, TripsViewData.m116738b(((AbstractC75743k0.PropertySaved) action).getTripsViewData(), null, null, null, new Function0() { // from class: com.expedia.productdetails.presentation.components.r0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OffersContactHostComponent.Companion.handleOffersInquiryAction$lambda$0(propertyId);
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

    public OffersContactHostComponent(@NotNull TnLEvaluator tnLEvaluator, @NotNull TripsViewDataHandler tripsViewDataHandler, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull UserLoginClosedListener userLoginStateCloseListener) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(tripsViewDataHandler, "tripsViewDataHandler");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(userLoginStateCloseListener, "userLoginStateCloseListener");
        this.tnLEvaluator = tnLEvaluator;
        this.tripsViewDataHandler = tripsViewDataHandler;
        this.userLoginStateChangeListener = userLoginStateChangeListener;
        this.userLoginStateCloseListener = userLoginStateCloseListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComponentView$lambda$4$lambda$3(final OffersContactHostComponent offersContactHostComponent, C75768s1 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (signal.getTopic() == EnumC75771t1.f306873d) {
            final C83961b c83961b = new C83961b();
            InterfaceC83962c interfaceC83962cSubscribe = offersContactHostComponent.userLoginStateChangeListener.getUserLoginStateChanged().subscribe(new InterfaceC88517g() { // from class: com.expedia.productdetails.presentation.components.OffersContactHostComponent$ComponentView$2$1$1
                @Override // zs3.InterfaceC88517g
                public final void accept(Boolean it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    this.this$0.showInquiryViewDirectlyAfterLogin = it.booleanValue();
                    c83961b.dispose();
                }
            });
            Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, c83961b);
            InterfaceC83962c interfaceC83962cSubscribe2 = offersContactHostComponent.userLoginStateCloseListener.getClosed().subscribe(new InterfaceC88517g() { // from class: com.expedia.productdetails.presentation.components.OffersContactHostComponent$ComponentView$2$1$2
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

    private final void LoadContactHost(final PrimaryPropertyCriteriaInput primaryPropertyCriteriaInput, final boolean z14, final String str, final Function1<? super ProductDetailsAction, Unit> function1, final boolean z15, final ChoreographyConfig choreographyConfig, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1196427887);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(primaryPropertyCriteriaInput) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= (262144 & i14) == 0 ? interfaceC3048aMo12172C.mo12268t(choreographyConfig) : interfaceC3048aMo12172C.mo12203Q(choreographyConfig) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        int i16 = i15;
        if ((599187 & i16) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1196427887, i16, -1, "com.expedia.productdetails.presentation.components.OffersContactHostComponent.LoadContactHost (OffersContactHostComponent.kt:123)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(DevicePaddingModifiersKt.m280045pdpContainerComponentTopPadding3ABfNKs(DevicePaddingModifiersKt.m280044pdpContainerComponentHorizontalPadding3ABfNKs$default(companion, 0.0f, 1, null), C42759h.m134762p(4)), ProductDetailsIdentifiers.TEST_TAG_OFFERS_CONTACT_HOST);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.mo12169B()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            final View view = (View) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
            AbstractC46506w0.Companion companion3 = AbstractC46506w0.INSTANCE;
            OffersInquiryFormInput offersInquiryFormInput = new OffersInquiryFormInput(companion3.m146518b(Boolean.valueOf(z14)), companion3.m146518b(primaryPropertyCriteriaInput));
            AbstractC46506w0.Present presentM146518b = companion3.m146518b(new PropertySearchCriteriaInput(primaryPropertyCriteriaInput, null, 2, null));
            OffersInquiryDataProvider offersInquiryDataProvider = new OffersInquiryDataProvider(str, z15, null, 4, null);
            interfaceC3048aMo12172C.mo12271u(910232380);
            boolean zMo12203Q = ((i16 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(this) | interfaceC3048aMo12172C.mo12203Q(view) | ((i16 & 896) == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.productdetails.presentation.components.o0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OffersContactHostComponent.LoadContactHost$lambda$7$lambda$6$lambda$5(function1, this, view, str, (AbstractC75743k0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C75753n1.m237333A(companion, offersInquiryFormInput, presentM146518b, offersInquiryDataProvider, (Function1) objMo12199O, str, choreographyConfig, C76975c.m241308e(-481721765, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.productdetails.presentation.components.OffersContactHostComponent$LoadContactHost$1$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i17) {
                    if ((i17 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-481721765, i17, -1, "com.expedia.productdetails.presentation.components.OffersContactHostComponent.LoadContactHost.<anonymous>.<anonymous> (OffersContactHostComponent.kt:149)");
                    }
                    C62678c.m195039b(null, null, null, null, false, null, null, null, null, C3519q2.m15206a(Modifier.INSTANCE, "TravelerQA"), str, interfaceC3048a2, 805306368, 0, 511);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), true, interfaceC3048aMo12172C, (OffersInquiryDataProvider.f306791d << 9) | 113246214 | ((i16 << 9) & 458752) | (ChoreographyConfig.f4220e << 18) | ((i16 << 3) & 3670016), 0);
            this.showInquiryViewDirectlyAfterLogin = false;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.productdetails.presentation.components.p0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OffersContactHostComponent.LoadContactHost$lambda$8(this.f54315d, primaryPropertyCriteriaInput, z14, str, function1, z15, choreographyConfig, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoadContactHost$lambda$7$lambda$6$lambda$5(Function1 function1, OffersContactHostComponent offersContactHostComponent, View view, String str, AbstractC75743k0 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        INSTANCE.handleOffersInquiryAction$product_details_release(action, function1, offersContactHostComponent.tripsViewDataHandler, view, str);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoadContactHost$lambda$8(OffersContactHostComponent offersContactHostComponent, PrimaryPropertyCriteriaInput primaryPropertyCriteriaInput, boolean z14, String str, Function1 function1, boolean z15, ChoreographyConfig choreographyConfig, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        offersContactHostComponent.LoadContactHost(primaryPropertyCriteriaInput, z14, str, function1, z15, choreographyConfig, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    public void ComponentView(@NotNull Modifier modifier, @NotNull InterfaceC53426d3<UniversalDetailsState> detailsState, @NotNull InterfaceC53426d3<UniversalDetailsInputState> detailsParamState, @NotNull ChoreographyConfig choreographyConfig, @NotNull Function1<? super ProductDetailsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
        List<SelectedValueInput> listM146515a;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(detailsState, "detailsState");
        Intrinsics.checkNotNullParameter(detailsParamState, "detailsParamState");
        Intrinsics.checkNotNullParameter(choreographyConfig, "choreographyConfig");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(208745513);
        if (C3049b.m12463J()) {
            C3049b.m12472S(208745513, i14, -1, "com.expedia.productdetails.presentation.components.OffersContactHostComponent.ComponentView (OffersContactHostComponent.kt:70)");
        }
        UniversalSearchParams searchParams = detailsParamState.getValue().getSearchParams();
        UniversalFilterParams filterParams = detailsParamState.getValue().getFilterParams();
        interfaceC3048a.mo12271u(-709184995);
        boolean zMo12268t = interfaceC3048a.mo12268t(searchParams) | interfaceC3048a.mo12268t(filterParams);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C53513x2.m167685f(UniversalParamsMapperKt.getPropertySearchCriteriaInput(searchParams, filterParams), null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        PropertySearchCriteriaInput propertySearchCriteriaInput = (PropertySearchCriteriaInput) ((AbstractC46506w0) ((InterfaceC53449i1) objMo12199O).getValue()).m146515a();
        interfaceC3048a.mo12271u(-709177771);
        if (propertySearchCriteriaInput != null) {
            interfaceC3048a.mo12271u(-709176882);
            PrimaryPropertyCriteriaInput propertyId = UniversalDetailsInputStateKt.setPropertyId(propertySearchCriteriaInput.getPrimary(), detailsParamState.getValue().getDetailParams().getId());
            ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a = propertySearchCriteriaInput.m161537d().m146515a();
            LoadContactHost(propertyId, (shoppingSearchCriteriaInputM146515a == null || (abstractC46506w0M150482g = shoppingSearchCriteriaInputM146515a.m150482g()) == null || (listM146515a = abstractC46506w0M150482g.m146515a()) == null) ? false : listM146515a.contains(BaseHotelFilterOptions.Selections.HOUSE_RULES_GROUP_PETS_ALLOWED.getItem()), detailsParamState.getValue().getDetailParams().getId(), onAction, this.showInquiryViewDirectlyAfterLogin, choreographyConfig, interfaceC3048a, ((i14 >> 3) & 7168) | (ChoreographyConfig.f4220e << 15) | ((i14 << 6) & 458752) | (3670016 & (i14 << 3)));
            interfaceC3048a.mo12262r();
            Unit unit = Unit.f159932a;
        }
        interfaceC3048a.mo12262r();
        InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048a.mo12231e(C66903q.m209713L());
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O2 == companion.m12453a()) {
            Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
            interfaceC3048a.mo12187I(c53498u);
            objMo12199O2 = c53498u;
        }
        InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O2).getCoroutineScope();
        interfaceC3048a.mo12271u(-709149676);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
            objMo12199O3 = new Function1() { // from class: com.expedia.productdetails.presentation.components.q0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OffersContactHostComponent.ComponentView$lambda$4$lambda$3(this.f54324d, (C75768s1) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        Function1 function1 = (Function1) objMo12199O3;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12197N(-780939221);
        AbstractC84089k2 abstractC84089k2M264496c = C84060e1.m264496c();
        interfaceC3048a.mo12197N(-1623276805);
        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(interfaceC77835d) | interfaceC3048a.mo12203Q(abstractC84089k2M264496c) | interfaceC3048a.mo12268t(null) | interfaceC3048a.mo12268t(function1);
        Object objMo12199O4 = interfaceC3048a.mo12199O();
        if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
            objMo12199O4 = new C17234x17b2c141(interfaceC77835d, abstractC84089k2M264496c, null, function1, null);
            interfaceC3048a.mo12187I(objMo12199O4);
        }
        interfaceC3048a.mo12221Z();
        C90423g0.m167427g(coroutineScope, (Function2) objMo12199O4, interfaceC3048a, 0);
        interfaceC3048a.mo12221Z();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    @NotNull
    public ProductDetailsComponentId getIdentifier() {
        return ProductDetailsComponentId.OFFERS_CONTACT_HOST;
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    /* renamed from: isEnabled */
    public boolean getIsEnabled() {
        return TnLEvaluator.DefaultImpls.isControl$default(this.tnLEvaluator, TnLMVTValue.PDP_ABOUT_THE_HOST_NEW_SECTION, false, 2, null);
    }
}
