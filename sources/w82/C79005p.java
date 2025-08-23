package w82;

import a03.C0083j;
import android.content.Context;
import androidx.view.AbstractC4086d1;
import aw3.InterfaceC5625s0;
import b82.AbstractC6229y0;
import b82.ButtonState;
import b82.C6203l0;
import b82.C6205m0;
import b82.CheckboxState;
import b82.InputState;
import b82.InterfaceC6183b0;
import b82.InterfaceC6190f;
import b82.InterfaceC6199j0;
import b82.InterfaceC6214r;
import b82.InterfaceC6230z;
import b82.PartialError;
import bw.IdentityUserDetailsFormMutation;
import bw.IdentityUserDetailsFormQuery;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.cars.utils.ReqResponseLog;
import com.p063eg.shareduicomponents.identity.common.C9286i1;
import com.p063eg.shareduicomponents.identity.common.C9318y0;
import h82.MigrationIdentifiers;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.UserDetailsAndConsentRequestInput;
import org.jetbrains.annotations.NotNull;
import p191dw.UserDetailsAndConsentSubmitFailureResponse;
import p191dw.UserDetailsAndConsentSubmitSuccessResponse;
import p251fw.IdentityAccountTakeOverWidgetAction;
import p251fw.IdentityAnalyticsOutcomeEvent;
import p251fw.IdentityErrorSummaryBannerFragment;
import p689w1.EnumC78664a;
import t72.AbstractC71858c;
import t72.C71856a;
import t72.C71864i;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import w82.InterfaceC78995f;
import x82.RedirectionContext;
import yz2.EnumC86408b;
import yz2.SystemEvent;

/* compiled from: UserDetailsViewModel.kt */
@Metadata(m122959d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002Bb\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u000b\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020\u00102\u0006\u0010(\u001a\u00020'2\u0006\u0010\u0019\u001a\u00020$H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\u00102\u0006\u0010,\u001a\u00020+H\u0007¢\u0006\u0004\b-\u0010.J\u001f\u00100\u001a\u00020\u00102\u0006\u0010(\u001a\u00020'2\u0006\u0010\u001d\u001a\u00020/H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00102\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020\u00102\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b6\u00107J\u0017\u0010:\u001a\u00020\u00102\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020\u00102\u0006\u00109\u001a\u00020<H\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020+H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020\u00102\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bC\u0010DR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR/\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR$\u0010Z\u001a\u0004\u0018\u00010S8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010Y¨\u0006["}, m122960d2 = {"Lw82/p;", "Lb82/b0;", "Landroidx/lifecycle/d1;", "Lmd0/u40;", "userContext", "La03/j;", "mutationViewModel", "Ltz2/u;", "telemetryProvider", "Lt72/i;", "atoViewModel", "Lkotlin/Function1;", "Lw82/f;", "Lkotlin/ParameterName;", "name", "action", "", "onUserDetailsAction", "Lh82/a;", "migrationIdentifiers", "Ltz2/w;", "trackingProvider", "<init>", "(Lmd0/u40;La03/j;Ltz2/u;Lt72/i;Lkotlin/jvm/functions/Function1;Lh82/a;Ltz2/w;)V", "Lb82/y0$c;", "ulIntents", "t3", "(Lb82/y0$c;)V", "Lb82/y;", "inputState", "w3", "(Lb82/y;)V", "Lbw/n$b;", "data", "x3", "(Lbw/n$b;)V", "Lb82/y0;", "K2", "(Lb82/y0;)V", "Landroid/content/Context;", "context", "r1", "(Landroid/content/Context;Lb82/y0;)V", "", "enabled", "A3", "(Z)V", "Lb82/y0$b;", "s3", "(Landroid/content/Context;Lb82/y0$b;)V", "u3", "(Landroid/content/Context;)V", "Lb82/y0$a;", "atoULIntent", "r3", "(Lb82/y0$a;)V", "Lt72/c;", "atoSuccessResult", "v3", "(Lt72/c;)V", "Lt72/c$b;", "p3", "(Lt72/c$b;)V", "B3", "()Z", "Lbw/m;", ReqResponseLog.KEY_REQUEST, "y3", "(Lbw/m;)V", "d", "Lmd0/u40;", "e", "La03/j;", PhoneLaunchActivity.TAG, "Ltz2/u;", "g", "Lt72/i;", "h", "Lkotlin/jvm/functions/Function1;", "i", "Lh82/a;", "j", "Ltz2/w;", "Lw82/q;", "k", "Lw82/q;", "q3", "()Lw82/q;", "setUserDetailsWidgetsSource", "(Lw82/q;)V", "userDetailsWidgetsSource", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w82.p */
/* loaded from: classes19.dex */
public final class C79005p extends AbstractC4086d1 implements InterfaceC6183b0 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ContextInput userContext;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C0083j mutationViewModel;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74589u telemetryProvider;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C71864i atoViewModel;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Function1<InterfaceC78995f, Unit> onUserDetailsAction;

    /* renamed from: i, reason: from kotlin metadata */
    public final MigrationIdentifiers migrationIdentifiers;

    /* renamed from: j, reason: from kotlin metadata */
    public final InterfaceC74591w trackingProvider;

    /* renamed from: k, reason: from kotlin metadata */
    public C79006q userDetailsWidgetsSource;

    /* JADX WARN: Multi-variable type inference failed */
    public C79005p(@NotNull ContextInput userContext, @NotNull C0083j mutationViewModel, @NotNull InterfaceC74589u telemetryProvider, @NotNull C71864i atoViewModel, @NotNull Function1<? super InterfaceC78995f, Unit> onUserDetailsAction, MigrationIdentifiers migrationIdentifiers, InterfaceC74591w interfaceC74591w) {
        Intrinsics.checkNotNullParameter(userContext, "userContext");
        Intrinsics.checkNotNullParameter(mutationViewModel, "mutationViewModel");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(atoViewModel, "atoViewModel");
        Intrinsics.checkNotNullParameter(onUserDetailsAction, "onUserDetailsAction");
        this.userContext = userContext;
        this.mutationViewModel = mutationViewModel;
        this.telemetryProvider = telemetryProvider;
        this.atoViewModel = atoViewModel;
        this.onUserDetailsAction = onUserDetailsAction;
        this.migrationIdentifiers = migrationIdentifiers;
        this.trackingProvider = interfaceC74591w;
        this.userDetailsWidgetsSource = new C79006q();
    }

    /* renamed from: t3 */
    private final void m247976t3(AbstractC6229y0.CheckboxStateIntent ulIntents) {
        C79006q c79006q;
        InterfaceC6190f userCommunicationConsentSectionProvider;
        if (!Intrinsics.m123810e(ulIntents.getNewState().getIdentifier(), "UserCommunicationConsent") || (c79006q = this.userDetailsWidgetsSource) == null || (userCommunicationConsentSectionProvider = c79006q.getUserCommunicationConsentSectionProvider()) == null) {
            return;
        }
        userCommunicationConsentSectionProvider.mo27364c(ulIntents.getNewState());
    }

    /* renamed from: w3 */
    private final void m247977w3(InputState inputState) {
        C79006q c79006q;
        InterfaceC6230z lastNameProvider;
        InterfaceC6230z firstNameProvider;
        String identifier = inputState.getIdentifier();
        if (Intrinsics.m123810e(identifier, "FirstName")) {
            C79006q c79006q2 = this.userDetailsWidgetsSource;
            if (c79006q2 == null || (firstNameProvider = c79006q2.getFirstNameProvider()) == null) {
                return;
            }
            firstNameProvider.mo27336d(inputState);
            return;
        }
        if (!Intrinsics.m123810e(identifier, "LastName") || (c79006q = this.userDetailsWidgetsSource) == null || (lastNameProvider = c79006q.getLastNameProvider()) == null) {
            return;
        }
        lastNameProvider.mo27336d(inputState);
    }

    /* renamed from: z3 */
    public static final Unit m247978z3(C79005p c79005p, AbstractC76863d result) {
        InterfaceC6214r genericErrorProvider;
        InterfaceC74590v tracking;
        UserDetailsAndConsentSubmitSuccessResponse userDetailsAndConsentSubmitSuccessResponse;
        List<UserDetailsAndConsentSubmitSuccessResponse.OutcomeAnalytic> listM69144i;
        UserDetailsAndConsentSubmitSuccessResponse.OutcomeAnalytic outcomeAnalytic;
        IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEvent;
        InterfaceC6199j0 partialErrorProvider;
        UserDetailsAndConsentSubmitFailureResponse.Banner banner;
        IdentityErrorSummaryBannerFragment identityErrorSummaryBannerFragment;
        IdentityErrorSummaryBannerFragment.Summary summary;
        InterfaceC74590v tracking2;
        UserDetailsAndConsentSubmitSuccessResponse userDetailsAndConsentSubmitSuccessResponse2;
        List<UserDetailsAndConsentSubmitSuccessResponse.OutcomeAnalytic> listM69144i2;
        UserDetailsAndConsentSubmitSuccessResponse.OutcomeAnalytic outcomeAnalytic2;
        IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEvent2;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof AbstractC76863d.Success) {
            AbstractC76863d.Success success = (AbstractC76863d.Success) result;
            if (((IdentityUserDetailsFormMutation.Data) success.mo240752a()).getUserDetailsAndConsentSubmit().getUserDetailsAndConsentSubmitSuccessResponse() != null) {
                UserDetailsAndConsentSubmitSuccessResponse userDetailsAndConsentSubmitSuccessResponse3 = ((IdentityUserDetailsFormMutation.Data) success.mo240752a()).getUserDetailsAndConsentSubmit().getUserDetailsAndConsentSubmitSuccessResponse();
                c79005p.onUserDetailsAction.invoke(new InterfaceC78995f.Redirection(userDetailsAndConsentSubmitSuccessResponse3 != null ? userDetailsAndConsentSubmitSuccessResponse3.getMigrationContext() : null, userDetailsAndConsentSubmitSuccessResponse3 != null ? userDetailsAndConsentSubmitSuccessResponse3.getMigrationStepIdentifier() : null, userDetailsAndConsentSubmitSuccessResponse3 != null ? userDetailsAndConsentSubmitSuccessResponse3.getLoyaltyMembershipInfo() : null, userDetailsAndConsentSubmitSuccessResponse3 != null ? userDetailsAndConsentSubmitSuccessResponse3.getProfile() : null, new RedirectionContext(userDetailsAndConsentSubmitSuccessResponse3 != null ? userDetailsAndConsentSubmitSuccessResponse3.getAuthStepIdentifier() : null, userDetailsAndConsentSubmitSuccessResponse3 != null ? userDetailsAndConsentSubmitSuccessResponse3.getCmsToken() : null, userDetailsAndConsentSubmitSuccessResponse3 != null ? userDetailsAndConsentSubmitSuccessResponse3.getScenario() : null)));
                InterfaceC74591w interfaceC74591w = c79005p.trackingProvider;
                if (interfaceC74591w != null && (tracking2 = interfaceC74591w.getTracking()) != null && (userDetailsAndConsentSubmitSuccessResponse2 = ((IdentityUserDetailsFormMutation.Data) success.mo240752a()).getUserDetailsAndConsentSubmit().getUserDetailsAndConsentSubmitSuccessResponse()) != null && (listM69144i2 = userDetailsAndConsentSubmitSuccessResponse2.m69144i()) != null && (outcomeAnalytic2 = (UserDetailsAndConsentSubmitSuccessResponse.OutcomeAnalytic) CollectionsKt.firstOrNull(listM69144i2)) != null && (identityAnalyticsOutcomeEvent2 = outcomeAnalytic2.getIdentityAnalyticsOutcomeEvent()) != null) {
                    C9318y0.m36582b(identityAnalyticsOutcomeEvent2, tracking2);
                }
                C9286i1.m36446f(c79005p.telemetryProvider, "LoginTelemetry.UserDetailMutation");
            } else {
                C79006q c79006q = c79005p.userDetailsWidgetsSource;
                if (c79006q != null && (partialErrorProvider = c79006q.getPartialErrorProvider()) != null) {
                    UserDetailsAndConsentSubmitFailureResponse userDetailsAndConsentSubmitFailureResponse = ((IdentityUserDetailsFormMutation.Data) success.mo240752a()).getUserDetailsAndConsentSubmit().getUserDetailsAndConsentSubmitFailureResponse();
                    partialErrorProvider.mo27384b(new PartialError((userDetailsAndConsentSubmitFailureResponse == null || (banner = userDetailsAndConsentSubmitFailureResponse.getBanner()) == null || (identityErrorSummaryBannerFragment = banner.getIdentityErrorSummaryBannerFragment()) == null || (summary = identityErrorSummaryBannerFragment.getSummary()) == null) ? null : summary.getUiBanner(), false, 2, null));
                }
                c79005p.m247979A3(true);
                InterfaceC74591w interfaceC74591w2 = c79005p.trackingProvider;
                if (interfaceC74591w2 != null && (tracking = interfaceC74591w2.getTracking()) != null && (userDetailsAndConsentSubmitSuccessResponse = ((IdentityUserDetailsFormMutation.Data) success.mo240752a()).getUserDetailsAndConsentSubmit().getUserDetailsAndConsentSubmitSuccessResponse()) != null && (listM69144i = userDetailsAndConsentSubmitSuccessResponse.m69144i()) != null && (outcomeAnalytic = (UserDetailsAndConsentSubmitSuccessResponse.OutcomeAnalytic) CollectionsKt.firstOrNull(listM69144i)) != null && (identityAnalyticsOutcomeEvent = outcomeAnalytic.getIdentityAnalyticsOutcomeEvent()) != null) {
                    C9318y0.m36582b(identityAnalyticsOutcomeEvent, tracking);
                }
                C9286i1.m36445e(c79005p.telemetryProvider, "LoginTelemetry.UserDetailMutation", null, 2, null);
            }
        } else if (result instanceof AbstractC76863d.Error) {
            C79006q c79006q2 = c79005p.userDetailsWidgetsSource;
            if (c79006q2 != null && (genericErrorProvider = c79006q2.getGenericErrorProvider()) != null) {
                genericErrorProvider.mo27428b(true);
            }
            c79005p.m247979A3(true);
            C9286i1.m36444d(c79005p.telemetryProvider, "LoginTelemetry.UserDetailMutation", (AbstractC76863d.Error) result);
        } else if (!(result instanceof AbstractC76863d.Loading)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.f159932a;
    }

    /* renamed from: A3 */
    public final void m247979A3(boolean enabled) {
        C6203l0 continueButtonProvider;
        C79006q c79006q;
        C6203l0 continueButtonProvider2;
        InterfaceC5625s0<ButtonState> interfaceC5625s0Mo27350g;
        ButtonState value;
        ButtonState buttonStateM27355b;
        InterfaceC6190f userCommunicationConsentSectionProvider;
        InterfaceC6230z lastNameProvider;
        InterfaceC6230z firstNameProvider;
        C79006q c79006q2 = this.userDetailsWidgetsSource;
        if (c79006q2 != null && (firstNameProvider = c79006q2.getFirstNameProvider()) != null) {
            firstNameProvider.mo27338f(enabled);
        }
        C79006q c79006q3 = this.userDetailsWidgetsSource;
        if (c79006q3 != null && (lastNameProvider = c79006q3.getLastNameProvider()) != null) {
            lastNameProvider.mo27338f(enabled);
        }
        C79006q c79006q4 = this.userDetailsWidgetsSource;
        if (c79006q4 != null && (userCommunicationConsentSectionProvider = c79006q4.getUserCommunicationConsentSectionProvider()) != null) {
            userCommunicationConsentSectionProvider.setEnabled(enabled);
        }
        C79006q c79006q5 = this.userDetailsWidgetsSource;
        if (c79006q5 == null || (continueButtonProvider = c79006q5.getContinueButtonProvider()) == null || (c79006q = this.userDetailsWidgetsSource) == null || (continueButtonProvider2 = c79006q.getContinueButtonProvider()) == null || (interfaceC5625s0Mo27350g = continueButtonProvider2.mo27350g()) == null || (value = interfaceC5625s0Mo27350g.getValue()) == null || (buttonStateM27355b = ButtonState.m27355b(value, null, !enabled, false, 5, null)) == null) {
            return;
        }
        continueButtonProvider.mo27347d(buttonStateM27355b);
    }

    /* renamed from: B3 */
    public final boolean m247980B3() {
        InterfaceC6230z lastNameProvider;
        InterfaceC6230z firstNameProvider;
        C79006q c79006q = this.userDetailsWidgetsSource;
        boolean zValidate = (c79006q == null || (firstNameProvider = c79006q.getFirstNameProvider()) == null) ? true : firstNameProvider.validate();
        C79006q c79006q2 = this.userDetailsWidgetsSource;
        return zValidate && ((c79006q2 == null || (lastNameProvider = c79006q2.getLastNameProvider()) == null) ? true : lastNameProvider.validate());
    }

    @Override // b82.InterfaceC6183b0
    /* renamed from: K2 */
    public void mo27343K2(@NotNull AbstractC6229y0 ulIntents) {
        C79006q c79006q;
        InterfaceC6214r genericErrorProvider;
        Intrinsics.checkNotNullParameter(ulIntents, "ulIntents");
        if (ulIntents instanceof AbstractC6229y0.InputStateIntent) {
            m247977w3(((AbstractC6229y0.InputStateIntent) ulIntents).getNewState());
            return;
        }
        if (ulIntents instanceof AbstractC6229y0.OnDismissIntent) {
            return;
        }
        if (ulIntents instanceof AbstractC6229y0.CheckboxStateIntent) {
            m247976t3((AbstractC6229y0.CheckboxStateIntent) ulIntents);
            return;
        }
        if (ulIntents instanceof AbstractC6229y0.OnBackIntent) {
            this.onUserDetailsAction.invoke(InterfaceC78995f.a.f324185a);
        } else {
            if (!(ulIntents instanceof AbstractC6229y0.OnRetryIntent) || (c79006q = this.userDetailsWidgetsSource) == null || (genericErrorProvider = c79006q.getGenericErrorProvider()) == null) {
                return;
            }
            InterfaceC6214r.a.m27429a(genericErrorProvider, false, 1, null);
        }
    }

    /* renamed from: p3 */
    public final void m247981p3(AbstractC71858c.ATOSuccessResult atoSuccessResult) {
        InterfaceC6190f userCommunicationConsentSectionProvider;
        InterfaceC5625s0<CheckboxState> interfaceC5625s0Mo27365e;
        CheckboxState value;
        InterfaceC6230z lastNameProvider;
        InterfaceC5625s0<InputState> interfaceC5625s0Mo27333a;
        InputState value2;
        InterfaceC6230z firstNameProvider;
        InterfaceC5625s0<InputState> interfaceC5625s0Mo27333a2;
        InputState value3;
        m247979A3(false);
        ContextInput contextInput = this.userContext;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        C79006q c79006q = this.userDetailsWidgetsSource;
        AbstractC46506w0.Present presentM146518b = companion.m146518b((c79006q == null || (firstNameProvider = c79006q.getFirstNameProvider()) == null || (interfaceC5625s0Mo27333a2 = firstNameProvider.mo27333a()) == null || (value3 = interfaceC5625s0Mo27333a2.getValue()) == null) ? null : value3.getTextValue());
        C79006q c79006q2 = this.userDetailsWidgetsSource;
        AbstractC46506w0.Present presentM146518b2 = companion.m146518b((c79006q2 == null || (lastNameProvider = c79006q2.getLastNameProvider()) == null || (interfaceC5625s0Mo27333a = lastNameProvider.mo27333a()) == null || (value2 = interfaceC5625s0Mo27333a.getValue()) == null) ? null : value2.getTextValue());
        C79006q c79006q3 = this.userDetailsWidgetsSource;
        AbstractC46506w0.Present presentM146518b3 = companion.m146518b(Boolean.valueOf(((c79006q3 == null || (userCommunicationConsentSectionProvider = c79006q3.getUserCommunicationConsentSectionProvider()) == null || (interfaceC5625s0Mo27365e = userCommunicationConsentSectionProvider.mo27365e()) == null || (value = interfaceC5625s0Mo27365e.getValue()) == null) ? null : value.getToggleableState()) == EnumC78664a.On));
        MigrationIdentifiers migrationIdentifiers = this.migrationIdentifiers;
        AbstractC46506w0.Present presentM146518b4 = companion.m146518b(migrationIdentifiers != null ? migrationIdentifiers.getAuthStepVariant() : null);
        MigrationIdentifiers migrationIdentifiers2 = this.migrationIdentifiers;
        AbstractC46506w0.Present presentM146518b5 = companion.m146518b(migrationIdentifiers2 != null ? migrationIdentifiers2.getScenario() : null);
        MigrationIdentifiers migrationIdentifiers3 = this.migrationIdentifiers;
        m247988y3(new IdentityUserDetailsFormMutation(contextInput, new UserDetailsAndConsentRequestInput(companion.m146518b(atoSuccessResult.m224256a()), companion.m146518b(migrationIdentifiers3 != null ? migrationIdentifiers3.getCmsToken() : null), presentM146518b3, presentM146518b, presentM146518b4, presentM146518b2, null, presentM146518b5, 64, null)));
    }

    /* renamed from: q3, reason: from getter */
    public final C79006q getUserDetailsWidgetsSource() {
        return this.userDetailsWidgetsSource;
    }

    @Override // b82.InterfaceC6183b0
    /* renamed from: r1 */
    public void mo27344r1(@NotNull Context context, @NotNull AbstractC6229y0 ulIntents) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ulIntents, "ulIntents");
        if (ulIntents instanceof AbstractC6229y0.ActionIntent) {
            m247984s3(context, (AbstractC6229y0.ActionIntent) ulIntents);
        } else if (ulIntents instanceof AbstractC6229y0.ATOIntent) {
            m247983r3((AbstractC6229y0.ATOIntent) ulIntents);
        }
    }

    /* renamed from: r3 */
    public final void m247983r3(AbstractC6229y0.ATOIntent atoULIntent) {
        if (Intrinsics.m123810e(atoULIntent.getIdentifier(), "continueButtonATO")) {
            m247986v3(atoULIntent.getResult());
        }
    }

    /* renamed from: s3 */
    public final void m247984s3(Context context, AbstractC6229y0.ActionIntent inputState) {
        if (Intrinsics.m123810e(inputState.getIdentifier(), CarsTestingTags.CONTINUE_BUTTON)) {
            m247985u3(context);
        }
    }

    /* renamed from: u3 */
    public final void m247985u3(Context context) {
        C6203l0 continueButtonProvider;
        List<IdentityAccountTakeOverWidgetAction> listMo27351h;
        if (m247980B3()) {
            C79006q c79006q = this.userDetailsWidgetsSource;
            List<? extends Object> listM27396a = (c79006q == null || (continueButtonProvider = c79006q.getContinueButtonProvider()) == null || (listMo27351h = continueButtonProvider.mo27351h()) == null) ? null : C6205m0.m27396a(listMo27351h);
            if (listM27396a == null) {
                listM27396a = C41063f.m123527n();
            }
            this.atoViewModel.m224263p3("continueButtonATO", listM27396a, context, this);
        }
    }

    /* renamed from: v3 */
    public final void m247986v3(AbstractC71858c atoSuccessResult) {
        if (atoSuccessResult instanceof AbstractC71858c.ATOSuccessResult) {
            m247981p3((AbstractC71858c.ATOSuccessResult) atoSuccessResult);
        } else {
            if (!(atoSuccessResult instanceof AbstractC71858c.ATOErrorResult)) {
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC74589u.a.m234666c(this.telemetryProvider, new SystemEvent("ATOError", EnumC86408b.f356602g), C41077t.m123595o(TuplesKt.m122991a(C71856a.f288047a.m224252a("UserDetails"), ((AbstractC71858c.ATOErrorResult) atoSuccessResult).m224255a().toString())), null, null, 12, null);
            m247979A3(true);
        }
    }

    /* renamed from: x3 */
    public final void m247987x3(@NotNull IdentityUserDetailsFormQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C79006q c79006q = this.userDetailsWidgetsSource;
        if (c79006q != null) {
            c79006q.m248001m(data);
        }
    }

    /* renamed from: y3 */
    public final void m247988y3(IdentityUserDetailsFormMutation request) {
        C0083j.m233s3(this.mutationViewModel, request, null, new Function1() { // from class: w82.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C79005p.m247978z3(this.f324232d, (AbstractC76863d) obj);
            }
        }, 2, null);
    }
}
