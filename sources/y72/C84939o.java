package y72;

import a03.C0083j;
import androidx.compose.runtime.InterfaceC3048a;
import c11.Event;
import c11.FormSubmitted;
import com.expedia.cars.utils.ReqResponseLog;
import com.p063eg.shareduicomponents.identity.common.C9286i1;
import d01.FormFailed;
import f11.FormSucceeded;
import hc1.SignInFailed;
import kc1.SignInSucceeded;
import ke.UiPrimaryButton;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.ContextInput;
import p456nw.IdentityMarkJourneyCompleteMutation;
import pw.IdentityMarkJourneyCompleteResponseFragment;
import re.AccountMergeAction;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import y72.InterfaceC84932h;

/* compiled from: IdentityAccountMergeButton.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ac\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0012\b\u0002\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\rH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001aW\u0010\u0018\u001a\u00020\b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0014\u0010\u0015\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a'\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lre/a;", "action", "Lke/w3;", "primaryButton", "Ltz2/v;", "tracking", "Lkotlin/Function1;", "Ly72/h;", "", "onAction", "Luz2/d;", "Lnw/a$b;", "initialState", "Lma/w0;", "Lmd0/q;", "accountMergeRequestContextInput", "d", "(Lre/a;Lke/w3;Ltz2/v;Lkotlin/jvm/functions/Function1;Luz2/d;Lma/w0;Landroidx/compose/runtime/a;II)V", "Luz2/d$c;", ReqResponseLog.KEY_RESPONSE, "Ln0/i1;", "mutationState", "Ltz2/u;", "telemetry", "h", "(Luz2/d$c;Ltz2/v;Lkotlin/jvm/functions/Function1;Ln0/i1;Ltz2/u;)V", "Lpw/a;", "responseFragment", "i", "(Ltz2/v;Lpw/a;Ltz2/u;)V", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y72.o */
/* loaded from: classes19.dex */
public final class C84939o {
    /* JADX WARN: Removed duplicated region for block: B:121:0x026d  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m267180d(@org.jetbrains.annotations.NotNull final re.AccountMergeAction r27, final ke.UiPrimaryButton r28, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super y72.InterfaceC84932h, kotlin.Unit> r30, uz2.AbstractC76863d<p456nw.IdentityMarkJourneyCompleteMutation.Data> r31, ma.AbstractC46506w0<md0.AccountMergeRequestContextInput> r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 651
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y72.C84939o.m267180d(re.a, ke.w3, tz2.v, kotlin.jvm.functions.Function1, uz2.d, ma.w0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m267181e(InterfaceC74590v interfaceC74590v, AccountMergeAction accountMergeAction, C0083j c0083j, ContextInput contextInput, AbstractC46506w0 abstractC46506w0, final InterfaceC53449i1 interfaceC53449i1) {
        interfaceC74590v.track(new FormSubmitted(new Event(null, null, null, null, 15, null)), accountMergeAction.getInteractionAnalytics());
        if (abstractC46506w0 == null) {
            abstractC46506w0 = AbstractC46506w0.INSTANCE.m146517a();
        }
        C0083j.m233s3(c0083j, new IdentityMarkJourneyCompleteMutation(contextInput, abstractC46506w0), null, new Function1() { // from class: y72.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C84939o.m267182f(interfaceC53449i1, (AbstractC76863d) obj);
            }
        }, 2, null);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m267182f(InterfaceC53449i1 interfaceC53449i1, AbstractC76863d egResult) {
        Intrinsics.checkNotNullParameter(egResult, "egResult");
        interfaceC53449i1.setValue(egResult);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m267183g(AccountMergeAction accountMergeAction, UiPrimaryButton uiPrimaryButton, InterfaceC74590v interfaceC74590v, Function1 function1, AbstractC76863d abstractC76863d, AbstractC46506w0 abstractC46506w0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m267180d(accountMergeAction, uiPrimaryButton, interfaceC74590v, function1, abstractC76863d, abstractC46506w0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m267184h(AbstractC76863d.Success<IdentityMarkJourneyCompleteMutation.Data> success, InterfaceC74590v interfaceC74590v, Function1<? super InterfaceC84932h, Unit> function1, InterfaceC53449i1<AbstractC76863d<IdentityMarkJourneyCompleteMutation.Data>> interfaceC53449i1, InterfaceC74589u interfaceC74589u) {
        IdentityMarkJourneyCompleteResponseFragment identityMarkJourneyCompleteResponseFragment = success.mo240752a().getIdentityMarkJourneyComplete().getIdentityMarkJourneyCompleteResponseFragment();
        m267185i(interfaceC74590v, identityMarkJourneyCompleteResponseFragment, interfaceC74589u);
        function1.invoke(new InterfaceC84932h.HandleRedirection(identityMarkJourneyCompleteResponseFragment.getMigrationStepIdentifier(), identityMarkJourneyCompleteResponseFragment.getMigrationContext(), identityMarkJourneyCompleteResponseFragment.getRedirectionContext(), identityMarkJourneyCompleteResponseFragment.getLoyaltyMembershipInfo(), identityMarkJourneyCompleteResponseFragment.getProfile()));
        interfaceC53449i1.setValue(null);
        String redirectURL = identityMarkJourneyCompleteResponseFragment.getRedirectURL();
        if (redirectURL == null || redirectURL.length() == 0) {
            function1.invoke(InterfaceC84932h.a.f349776a);
        } else {
            function1.invoke(new InterfaceC84932h.HandleInternalLink(identityMarkJourneyCompleteResponseFragment.getRedirectURL()));
        }
    }

    /* renamed from: i */
    public static final void m267185i(InterfaceC74590v interfaceC74590v, IdentityMarkJourneyCompleteResponseFragment identityMarkJourneyCompleteResponseFragment, InterfaceC74589u interfaceC74589u) {
        if (identityMarkJourneyCompleteResponseFragment.getSuccess()) {
            String outcomeAnalytics = identityMarkJourneyCompleteResponseFragment.getOutcomeAnalytics();
            if (outcomeAnalytics == null || !StringsKt.m130301U(outcomeAnalytics, new f11.Event(null, null, null, null, 15, null).getEventName(), false, 2, null)) {
                interfaceC74590v.track(new SignInSucceeded(new kc1.Event(null, null, null, null, 15, null)), identityMarkJourneyCompleteResponseFragment.getOutcomeAnalytics());
            } else {
                interfaceC74590v.track(new FormSucceeded(new f11.Event(null, null, null, null, 15, null)), identityMarkJourneyCompleteResponseFragment.getOutcomeAnalytics());
            }
            C9286i1.m36446f(interfaceC74589u, "LoginTelemetry.AccountMergeMutation");
            return;
        }
        String outcomeAnalytics2 = identityMarkJourneyCompleteResponseFragment.getOutcomeAnalytics();
        if (outcomeAnalytics2 == null || !StringsKt.m130301U(outcomeAnalytics2, new d01.Event(null, null, null, null, 15, null).getEventName(), false, 2, null)) {
            interfaceC74590v.track(new SignInFailed(new hc1.Event(null, null, null, null, 15, null)), identityMarkJourneyCompleteResponseFragment.getOutcomeAnalytics());
        } else {
            interfaceC74590v.track(new FormFailed(new d01.Event(null, null, null, null, 15, null)), identityMarkJourneyCompleteResponseFragment.getOutcomeAnalytics());
        }
        C9286i1.m36445e(interfaceC74589u, "LoginTelemetry.AccountMergeMutation", null, 2, null);
    }
}
