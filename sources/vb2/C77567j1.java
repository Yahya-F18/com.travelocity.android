package vb2;

import a03.C0083j;
import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.lodging.C9324R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.PropertySearchCriteriaInput;
import md0.n22;
import md0.p32;
import md0.r22;
import org.jetbrains.annotations.NotNull;
import p363jy.CreatePriceTrackingMutation;
import p363jy.DisableSubscriptionMutation;
import p363jy.UpdateSubscriptionMutation;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import xb2.StringResInt;
import yb2.LodgingPriceAlertsUpdateBellSignal;

/* compiled from: LodgingPriceAlertsMutationsViewModel.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001;B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJK\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0011¢\u0006\u0004\b\u0016\u0010\u0017J1\u0010\u0018\u001a\u00020\u00142\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0011¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010%\u001a\u00020#\"\u0004\b\u0000\u0010 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!2\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b%\u0010&J-\u0010(\u001a\u0004\u0018\u00010\u0013\"\u0004\b\u0000\u0010 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!2\u0006\u0010'\u001a\u00020#H\u0002¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001c\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u000101008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001f\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u000101058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109¨\u0006<"}, m122960d2 = {"Lvb2/j1;", "Landroidx/lifecycle/d1;", "La03/j;", "mutationsViewModel", "Lmd0/u40;", "contextInput", "Lvj0/d;", "signalProvider", "<init>", "(La03/j;Lmd0/u40;Lvj0/d;)V", "", "propertyId", "anchorPrice", "Lmd0/w23;", "searchCriteriaInput", "Lvb2/k1;", "currentState", "Lkotlin/Function2;", "Lmd0/r22;", "Lmd0/n22;", "", "completion", "s3", "(Ljava/lang/String;Ljava/lang/String;Lmd0/w23;Lvb2/k1;Lkotlin/jvm/functions/Function2;)V", "u3", "(Lvb2/k1;Lkotlin/jvm/functions/Function2;)V", "subscriptionId", "currentPrice", "z3", "(Ljava/lang/String;Ljava/lang/String;Lmd0/w23;)V", "r3", "()V", "T", "Luz2/d;", "result", "", "isSuccessful", "y3", "(Luz2/d;Ljava/lang/Boolean;)Z", "successfulMutation", "x3", "(Luz2/d;Z)Lmd0/n22;", "d", "La03/j;", "e", "Lmd0/u40;", PhoneLaunchActivity.TAG, "Lvj0/d;", "Law3/e0;", "Lxb2/b;", "g", "Law3/e0;", "_toastMessage", "Law3/s0;", "h", "Law3/s0;", "w3", "()Law3/s0;", "toastMessage", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vb2.j1 */
/* loaded from: classes19.dex */
public final class C77567j1 extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C0083j mutationsViewModel;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ContextInput contextInput;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC77835d signalProvider;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<StringResInt> _toastMessage;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<StringResInt> toastMessage;

    /* compiled from: LodgingPriceAlertsMutationsViewModel.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000e\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lvb2/j1$a;", "Landroidx/lifecycle/g1$c;", "La03/j;", "mutationsViewModel", "Lmd0/u40;", "contextInput", "Lvj0/d;", "signalProvider", "<init>", "(La03/j;Lmd0/u40;Lvj0/d;)V", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "b", "La03/j;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/u40;", "d", "Lvj0/d;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vb2.j1$a */
    public static final class a implements C4095g1.c {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final C0083j mutationsViewModel;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final ContextInput contextInput;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC77835d signalProvider;

        public a(@NotNull C0083j mutationsViewModel, @NotNull ContextInput contextInput, @NotNull InterfaceC77835d signalProvider) {
            Intrinsics.checkNotNullParameter(mutationsViewModel, "mutationsViewModel");
            Intrinsics.checkNotNullParameter(contextInput, "contextInput");
            Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
            this.mutationsViewModel = mutationsViewModel;
            this.contextInput = contextInput;
            this.signalProvider = signalProvider;
        }

        @Override // androidx.view.C4095g1.c
        @NotNull
        public <T extends AbstractC4086d1> T create(@NotNull Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return new C77567j1(this.mutationsViewModel, this.contextInput, this.signalProvider);
        }
    }

    public C77567j1(@NotNull C0083j mutationsViewModel, @NotNull ContextInput contextInput, @NotNull InterfaceC77835d signalProvider) {
        Intrinsics.checkNotNullParameter(mutationsViewModel, "mutationsViewModel");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        this.mutationsViewModel = mutationsViewModel;
        this.contextInput = contextInput;
        this.signalProvider = signalProvider;
        InterfaceC5597e0<StringResInt> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this._toastMessage = interfaceC5597e0M25784a;
        this.toastMessage = interfaceC5597e0M25784a;
    }

    /* renamed from: A3 */
    public static final Unit m243364A3(AbstractC76863d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: t3 */
    public static final Unit m243368t3(C77567j1 c77567j1, LodgingPriceAlertsState lodgingPriceAlertsState, Function2 function2, AbstractC76863d result) {
        CreatePriceTrackingMutation.CreatePriceTrackingMutation createPriceTrackingMutation;
        LodgingPriceAlertsState lodgingPriceAlertsStateM243390c;
        CreatePriceTrackingMutation.CreatePriceTrackingMutation createPriceTrackingMutation2;
        Intrinsics.checkNotNullParameter(result, "result");
        boolean z14 = (result instanceof AbstractC76863d.Success) && Intrinsics.m123810e(((CreatePriceTrackingMutation.Data) ((AbstractC76863d.Success) result).mo240752a()).getCreatePriceTrackingMutation().getSuccessful(), Boolean.TRUE);
        n22 n22VarM243374x3 = c77567j1.m243374x3(result, z14);
        Boolean successful = null;
        if (z14) {
            InterfaceC77835d interfaceC77835d = c77567j1.signalProvider;
            if (lodgingPriceAlertsState != null) {
                CreatePriceTrackingMutation.Data data = (CreatePriceTrackingMutation.Data) ((AbstractC76863d.Success) result).mo240752a();
                lodgingPriceAlertsStateM243390c = LodgingPriceAlertsState.m243390c(lodgingPriceAlertsState, false, (data == null || (createPriceTrackingMutation2 = data.getCreatePriceTrackingMutation()) == null) ? null : createPriceTrackingMutation2.getSubscriptionId(), p32.f197466g, null, 9, null);
            } else {
                lodgingPriceAlertsStateM243390c = null;
            }
            interfaceC77835d.publish(new LodgingPriceAlertsUpdateBellSignal(null, lodgingPriceAlertsStateM243390c, 1, null));
            c77567j1._toastMessage.setValue(new StringResInt(C9324R.string.price_alerts_subscribe_toast_message));
        }
        CreatePriceTrackingMutation.Data data2 = (CreatePriceTrackingMutation.Data) result.mo240752a();
        if (data2 != null && (createPriceTrackingMutation = data2.getCreatePriceTrackingMutation()) != null) {
            successful = createPriceTrackingMutation.getSuccessful();
        }
        if (c77567j1.m243375y3(result, successful)) {
            c77567j1._toastMessage.setValue(new StringResInt(C9324R.string.price_alerts_error_toast_message));
        }
        if (n22VarM243374x3 != null) {
            function2.invoke(r22.f198895g, n22VarM243374x3);
        }
        return Unit.f159932a;
    }

    /* renamed from: v3 */
    public static final Unit m243369v3(C77567j1 c77567j1, LodgingPriceAlertsState lodgingPriceAlertsState, Function2 function2, AbstractC76863d result) {
        DisableSubscriptionMutation.DisablePriceTrackingMutation disablePriceTrackingMutation;
        Intrinsics.checkNotNullParameter(result, "result");
        boolean z14 = (result instanceof AbstractC76863d.Success) && Intrinsics.m123810e(((DisableSubscriptionMutation.Data) ((AbstractC76863d.Success) result).mo240752a()).getDisablePriceTrackingMutation().getSuccessful(), Boolean.TRUE);
        n22 n22VarM243374x3 = c77567j1.m243374x3(result, z14);
        Boolean successful = null;
        if (z14) {
            c77567j1.signalProvider.publish(new LodgingPriceAlertsUpdateBellSignal(null, lodgingPriceAlertsState != null ? LodgingPriceAlertsState.m243390c(lodgingPriceAlertsState, false, null, p32.f197468i, null, 9, null) : null, 1, null));
            c77567j1._toastMessage.setValue(new StringResInt(C9324R.string.price_alerts_unsubscribe_toast_message));
        }
        DisableSubscriptionMutation.Data data = (DisableSubscriptionMutation.Data) result.mo240752a();
        if (data != null && (disablePriceTrackingMutation = data.getDisablePriceTrackingMutation()) != null) {
            successful = disablePriceTrackingMutation.getSuccessful();
        }
        if (c77567j1.m243375y3(result, successful)) {
            c77567j1._toastMessage.setValue(new StringResInt(C9324R.string.price_alerts_error_toast_message));
        }
        if (n22VarM243374x3 != null) {
            function2.invoke(r22.f198896h, n22VarM243374x3);
        }
        return Unit.f159932a;
    }

    /* renamed from: r3 */
    public final void m243370r3() {
        this._toastMessage.setValue(null);
    }

    /* renamed from: s3 */
    public final void m243371s3(@NotNull String propertyId, @NotNull String anchorPrice, PropertySearchCriteriaInput searchCriteriaInput, final LodgingPriceAlertsState currentState, @NotNull final Function2<? super r22, ? super n22, Unit> completion) {
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(anchorPrice, "anchorPrice");
        Intrinsics.checkNotNullParameter(completion, "completion");
        C0083j c0083j = this.mutationsViewModel;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        C0083j.m232r3(c0083j, new CreatePriceTrackingMutation(companion.m146518b(anchorPrice), this.contextInput, propertyId, companion.m146519c(searchCriteriaInput)), null, null, new Function1() { // from class: vb2.i1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C77567j1.m243368t3(this.f316274d, currentState, completion, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: u3 */
    public final void m243372u3(final LodgingPriceAlertsState currentState, @NotNull final Function2<? super r22, ? super n22, Unit> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        C0083j.m232r3(this.mutationsViewModel, new DisableSubscriptionMutation(this.contextInput, AbstractC46506w0.INSTANCE.m146519c(currentState != null ? currentState.getSubscriptionId() : null)), null, null, new Function1() { // from class: vb2.h1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C77567j1.m243369v3(this.f316256d, currentState, completion, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    @NotNull
    /* renamed from: w3 */
    public final InterfaceC5625s0<StringResInt> m243373w3() {
        return this.toastMessage;
    }

    /* renamed from: x3 */
    public final <T> n22 m243374x3(AbstractC76863d<? extends T> result, boolean successfulMutation) {
        if (successfulMutation) {
            return n22.f196137h;
        }
        if (result instanceof AbstractC76863d.Loading) {
            return null;
        }
        return n22.f196136g;
    }

    /* renamed from: y3 */
    public final <T> boolean m243375y3(AbstractC76863d<? extends T> result, Boolean isSuccessful) {
        return ((result instanceof AbstractC76863d.Success) && Intrinsics.m123810e(isSuccessful, Boolean.FALSE)) || (result instanceof AbstractC76863d.Error);
    }

    /* renamed from: z3 */
    public final void m243376z3(@NotNull String subscriptionId, @NotNull String currentPrice, PropertySearchCriteriaInput searchCriteriaInput) {
        Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
        Intrinsics.checkNotNullParameter(currentPrice, "currentPrice");
        C0083j c0083j = this.mutationsViewModel;
        ContextInput contextInput = this.contextInput;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        C0083j.m232r3(c0083j, new UpdateSubscriptionMutation(contextInput, companion.m146518b(currentPrice), companion.m146518b(searchCriteriaInput), companion.m146519c(subscriptionId)), null, null, new Function1() { // from class: vb2.g1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C77567j1.m243364A3((AbstractC76863d) obj);
            }
        }, 2, null);
    }
}
