package kb2;

import a03.C0083j;
import aw2.InterfaceC5496e;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import du3.C23268a;
import e80.SharedUIAndroid_UpdateTripItemVoteMutation;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import tv2.C74233d0;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import za2.ClientSideAnalytics;

/* compiled from: TripsItemVotesVM.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001#B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0016\u0010\u0014J\u0015\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u0004\u0018\u00010\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\"\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010(R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001d\u00103\u001a\b\u0012\u0004\u0012\u00020\u00020/8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b-\u00102R\u001f\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n048\u0006¢\u0006\f\n\u0004\b\u001c\u00105\u001a\u0004\b0\u00106R\u0011\u0010:\u001a\u0002088F¢\u0006\u0006\u001a\u0004\b)\u00109R\u0011\u0010;\u001a\u0002088F¢\u0006\u0006\u001a\u0004\b+\u00109¨\u0006<"}, m122960d2 = {"Lkb2/h1;", "", "Law2/e$b;", "inputVotes", "Ltz2/v;", "tracking", "Lxv3/o0;", "scope", "Lmd0/u40;", "contextInput", "Lkb2/h1$a;", "localErrorToast", "Lvj0/d;", "signalProvider", "La03/j;", "mutationsViewModel", "<init>", "(Law2/e$b;Ltz2/v;Lxv3/o0;Lmd0/u40;Lkb2/h1$a;Lvj0/d;La03/j;)V", "", "j", "()V", "m", "d", "Lkb2/h1$a$a;", "analytics", "k", "(Lkb2/h1$a$a;)V", "toast", "i", "(Lkb2/h1$a;)V", "Le80/r$c;", "data", "b", "(Le80/r$c;)Lkb2/h1$a;", "l", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Law2/e$b;", "Ltz2/v;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lxv3/o0;", "Lmd0/u40;", "e", "Lkb2/h1$a;", PhoneLaunchActivity.TAG, "Lvj0/d;", "g", "La03/j;", "Ln0/i1;", "h", "Ln0/i1;", "()Ln0/i1;", "votes", "Law3/d0;", "Law3/d0;", "()Law3/d0;", "votesToast", "", "()Ljava/lang/String;", "itemId", "tripId", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kb2.h1 */
/* loaded from: classes19.dex */
public final class C39072h1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5496e.Votes inputVotes;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 scope;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ContextInput contextInput;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final VotesToast localErrorToast;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC77835d signalProvider;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C0083j mutationsViewModel;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<InterfaceC5496e.Votes> votes;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<VotesToast> votesToast;

    /* compiled from: TripsItemVotesVM.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.legacy.trips.model.TripsItemVotesVM$revertVote$1", m123675f = "TripsItemVotesVM.kt", m123676l = {RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH}, m123677m = "invokeSuspend")
    /* renamed from: kb2.h1$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f151512d;

        /* renamed from: f */
        public final /* synthetic */ VotesToast f151514f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(VotesToast votesToast, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f151514f = votesToast;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C39072h1.this.new b(this.f151514f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f151512d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0<VotesToast> interfaceC5595d0M116674h = C39072h1.this.m116674h();
                VotesToast votesToast = this.f151514f;
                this.f151512d = 1;
                if (interfaceC5595d0M116674h.emit(votesToast, this) == objM68194g) {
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
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C39072h1(@NotNull InterfaceC5496e.Votes inputVotes, @NotNull InterfaceC74590v tracking, @NotNull InterfaceC84103o0 scope, @NotNull ContextInput contextInput, @NotNull VotesToast localErrorToast, @NotNull InterfaceC77835d signalProvider, @NotNull C0083j mutationsViewModel) {
        Intrinsics.checkNotNullParameter(inputVotes, "inputVotes");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(localErrorToast, "localErrorToast");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        Intrinsics.checkNotNullParameter(mutationsViewModel, "mutationsViewModel");
        this.inputVotes = inputVotes;
        this.tracking = tracking;
        this.scope = scope;
        this.contextInput = contextInput;
        this.localErrorToast = localErrorToast;
        this.signalProvider = signalProvider;
        this.mutationsViewModel = mutationsViewModel;
        this.votes = C53513x2.m167685f(inputVotes, null, 2, null);
        this.votesToast = C5609k0.m25715b(0, 0, null, 7, null);
    }

    /* renamed from: c */
    public static final Unit m116668c(C39072h1 c39072h1, AbstractC76863d result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (!(result instanceof AbstractC76863d.Loading)) {
            if (result instanceof AbstractC76863d.Error) {
                c39072h1.m116675i(c39072h1.localErrorToast);
            } else {
                if (!(result instanceof AbstractC76863d.Success)) {
                    throw new NoWhenBranchMatchedException();
                }
                VotesToast votesToastM116669b = c39072h1.m116669b((SharedUIAndroid_UpdateTripItemVoteMutation.Data) ((AbstractC76863d.Success) result).mo240752a());
                if (votesToastM116669b != null) {
                    c39072h1.m116675i(votesToastM116669b);
                } else {
                    c39072h1.signalProvider.publish(new C74233d0());
                }
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: b */
    public final VotesToast m116669b(SharedUIAndroid_UpdateTripItemVoteMutation.Data data) {
        SharedUIAndroid_UpdateTripItemVoteMutation.OnTripsUIUpdateTripItemVoteFailureResponse onTripsUIUpdateTripItemVoteFailureResponse;
        SharedUIAndroid_UpdateTripItemVoteMutation.Toast toast;
        SharedUIAndroid_UpdateTripItemVoteMutation.UpdateTripItemVote updateTripItemVote = data.getUpdateTripItemVote();
        if (updateTripItemVote == null || (onTripsUIUpdateTripItemVoteFailureResponse = updateTripItemVote.getOnTripsUIUpdateTripItemVoteFailureResponse()) == null || (toast = onTripsUIUpdateTripItemVoteFailureResponse.getToast()) == null) {
            return null;
        }
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics = toast.getAnalytics().getClientSideImpressionEventAnalytics();
        return new VotesToast(toast.getText(), new VotesToast.Analytics(clientSideImpressionEventAnalytics.getEvent(), clientSideImpressionEventAnalytics.getReferrerId(), clientSideImpressionEventAnalytics.getLinkName()));
    }

    /* renamed from: d */
    public final void m116670d() {
        C0083j.m233s3(this.mutationsViewModel, new SharedUIAndroid_UpdateTripItemVoteMutation(this.contextInput, m116671e(), m116672f()), null, new Function1() { // from class: kb2.g1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C39072h1.m116668c(this.f151488d, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    @NotNull
    /* renamed from: e */
    public final String m116671e() {
        return this.inputVotes.getAction().getItemId();
    }

    @NotNull
    /* renamed from: f */
    public final String m116672f() {
        return this.inputVotes.getAction().getTripId();
    }

    @NotNull
    /* renamed from: g */
    public final InterfaceC53449i1<InterfaceC5496e.Votes> m116673g() {
        return this.votes;
    }

    @NotNull
    /* renamed from: h */
    public final InterfaceC5595d0<VotesToast> m116674h() {
        return this.votesToast;
    }

    /* renamed from: i */
    public final void m116675i(VotesToast toast) {
        m116679m();
        C84086k.m264625d(this.scope, null, null, new b(toast, null), 3, null);
    }

    /* renamed from: j */
    public final void m116676j() {
        m116679m();
        m116678l();
        m116670d();
    }

    /* renamed from: k */
    public final void m116677k(@NotNull VotesToast.Analytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        InterfaceC74590v.a.m234672f(this.tracking, analytics.getReferrerId(), analytics.getLinkName(), analytics.getEvent(), null, 8, null);
    }

    /* renamed from: l */
    public final void m116678l() {
        ClientSideAnalytics clientSideAnalyticsM25269d = this.votes.getValue().m25269d();
        InterfaceC74590v.a.m234672f(this.tracking, clientSideAnalyticsM25269d.getReferrerID(), clientSideAnalyticsM25269d.getLinkName(), vr0.f205000g.getRawValue(), null, 8, null);
    }

    /* renamed from: m */
    public final void m116679m() {
        this.votes.setValue(InterfaceC5496e.Votes.m25266b(this.votes.getValue(), !r1.getIsChecked(), null, null, null, 14, null));
    }

    /* compiled from: TripsItemVotesVM.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkb2/h1$a;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lkb2/h1$a$a;", "analytics", "<init>", "(Ljava/lang/String;Lkb2/h1$a$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkb2/h1$a$a;", "()Lkb2/h1$a$a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kb2.h1$a, reason: from toString */
    public static final /* data */ class VotesToast {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Analytics analytics;

        /* compiled from: TripsItemVotesVM.kt */
        @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0013\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lkb2/h1$a$a;", "", "", "event", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: kb2.h1$a$a, reason: collision with other inner class name and from toString */
        public static final /* data */ class Analytics {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String event;

            /* renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final String referrerId;

            /* renamed from: c, reason: from kotlin metadata and from toString */
            public final String linkName;

            public Analytics(@NotNull String event, @NotNull String referrerId, String str) {
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(referrerId, "referrerId");
                this.event = event;
                this.referrerId = referrerId;
                this.linkName = str;
            }

            @NotNull
            /* renamed from: a, reason: from getter */
            public final String getEvent() {
                return this.event;
            }

            /* renamed from: b, reason: from getter */
            public final String getLinkName() {
                return this.linkName;
            }

            @NotNull
            /* renamed from: c, reason: from getter */
            public final String getReferrerId() {
                return this.referrerId;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Analytics)) {
                    return false;
                }
                Analytics analytics = (Analytics) other;
                return Intrinsics.m123810e(this.event, analytics.event) && Intrinsics.m123810e(this.referrerId, analytics.referrerId) && Intrinsics.m123810e(this.linkName, analytics.linkName);
            }

            public int hashCode() {
                int iHashCode = ((this.event.hashCode() * 31) + this.referrerId.hashCode()) * 31;
                String str = this.linkName;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            @NotNull
            public String toString() {
                return "Analytics(event=" + this.event + ", referrerId=" + this.referrerId + ", linkName=" + this.linkName + ")";
            }
        }

        public VotesToast(@NotNull String text, Analytics analytics) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.analytics = analytics;
        }

        /* renamed from: a, reason: from getter */
        public final Analytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VotesToast)) {
                return false;
            }
            VotesToast votesToast = (VotesToast) other;
            return Intrinsics.m123810e(this.text, votesToast.text) && Intrinsics.m123810e(this.analytics, votesToast.analytics);
        }

        public int hashCode() {
            int iHashCode = this.text.hashCode() * 31;
            Analytics analytics = this.analytics;
            return iHashCode + (analytics == null ? 0 : analytics.hashCode());
        }

        @NotNull
        public String toString() {
            return "VotesToast(text=" + this.text + ", analytics=" + this.analytics + ")";
        }

        public /* synthetic */ VotesToast(String str, Analytics analytics, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i14 & 2) != 0 ? null : analytics);
        }
    }
}
