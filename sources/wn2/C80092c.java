package wn2;

import a03.C0083j;
import a03.InterfaceC0087n;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import du3.C23268a;
import ge.EgdsTextInputFieldFragment;
import j30.AnsweringTravellerQuestionsQuery;
import j30.TravellerSearchQuery;
import ke.ClickStreamEventFragment;
import ke.ClientSideAnalytics;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import l30.TravellerSearchSummary;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.DirectFeedbackValuesInput;
import org.jetbrains.annotations.NotNull;
import qn2.C62684i;
import rn2.C65734a;
import s72.C68042r;
import sn2.AbstractC69419a;
import tn.DirectFeedbackSubmitMutation;
import tn2.C73783a;
import tn2.C73785c;
import tn2.C73786d;
import tn2.C73788f;
import tz2.InterfaceC74590v;
import un2.InputFieldModel;
import un2.TravelerQAFeedbackRequestModel;
import un2.TravelerQAFeedbackRequestOptionModel;
import uz2.AbstractC76863d;
import vn2.AbstractC78111b;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: TravelerQAViewModelImp.kt */
@Metadata(m122959d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001e\u001a\u00020\u00122\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u001dH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0012H\u0000¢\u0006\u0004\b \u0010!J\u0019\u0010\"\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u001dH\u0001¢\u0006\u0004\b\"\u0010\u001fJ\u0017\u0010$\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\nH\u0000¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020&2\u0006\u0010#\u001a\u00020\nH\u0000¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020&2\u0006\u0010#\u001a\u00020\nH\u0000¢\u0006\u0004\b)\u0010(J\u000f\u0010*\u001a\u00020\u0012H\u0002¢\u0006\u0004\b*\u0010!J\u0017\u0010-\u001a\u00020\u00122\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u0019\u00100\u001a\u00020/2\b\u0010#\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u001dH\u0002¢\u0006\u0004\b2\u0010\u001fJ\u0019\u00104\u001a\u00020\u00122\b\u00103\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b4\u00105J\u0019\u00107\u001a\u0004\u0018\u0001062\u0006\u0010#\u001a\u00020\nH\u0002¢\u0006\u0004\b7\u00108J\u0019\u00109\u001a\u0004\u0018\u0001062\u0006\u0010#\u001a\u00020\nH\u0002¢\u0006\u0004\b9\u00108R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR \u0010I\u001a\b\u0012\u0004\u0012\u00020E0D8\u0002X\u0083\u0004¢\u0006\f\n\u0004\bF\u0010G\u0012\u0004\bH\u0010!R\"\u0010M\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190D8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bJ\u0010G\u001a\u0004\bK\u0010LR\"\u0010P\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0D8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bN\u0010G\u001a\u0004\bO\u0010LR\"\u0010U\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010=\u001a\u0004\bR\u0010S\"\u0004\bT\u00105R\u001a\u0010Y\u001a\b\u0012\u0004\u0012\u00020E0V8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bW\u0010X¨\u0006Z"}, m122960d2 = {"Lwn2/c;", "Lwn2/a;", "Landroidx/lifecycle/d1;", "Ltz2/v;", "tracking", "", "propertyId", "Lmd0/u40;", "context", "La03/n;", "Lj30/b$d;", "searchSViewModel", "La03/j;", "feedbackSViewModel", "<init>", "(Ltz2/v;Ljava/lang/String;Lmd0/u40;La03/n;La03/j;)V", "Lsn2/a;", "event", "", "V2", "(Lsn2/a;)V", "Lke/l;", "analytics", "x3", "(Lke/l;)V", "Lj30/a$c;", "formViewData", "t2", "(Lj30/a$c;)V", "Lke/a;", "s3", "(Lke/a;)V", "y3", "()V", "D3", "data", "B3", "(Lj30/b$d;)V", "", "E3", "(Lj30/b$d;)Z", "F3", "r3", "Lun2/c;", "option", "z3", "(Lun2/c;)V", "Lun2/a;", "v3", "(Lj30/a$c;)Lun2/a;", "C3", "newValue", "G3", "(Ljava/lang/String;)V", "Lun2/b;", "w3", "(Lj30/b$d;)Lun2/b;", "u3", "d", "Ltz2/v;", "e", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "Lmd0/u40;", "g", "La03/n;", "h", "La03/j;", "Law3/e0;", "Lvn2/b;", "i", "Law3/e0;", "get_travelerQAState$annotations", "_travelerQAState", "j", "h1", "()Law3/e0;", "formData", "k", "C2", "overlayData", "l", "getPreviousSearchTerm", "()Ljava/lang/String;", "setPreviousSearchTerm", "previousSearchTerm", "Law3/s0;", "i3", "()Law3/s0;", "travelerQAState", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wn2.c */
/* loaded from: classes2.dex */
public final class C80092c extends AbstractC4086d1 implements InterfaceC80090a {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String propertyId;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final ContextInput context;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0087n<TravellerSearchQuery.Data> searchSViewModel;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C0083j feedbackSViewModel;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC78111b> _travelerQAState;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AnsweringTravellerQuestionsQuery.Data> formData;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<TravellerSearchQuery.Data> overlayData;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public String previousSearchTerm;

    /* compiled from: TravelerQAViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.travelerQA.viewmodel.TravelerQAViewModelImp$performSearch$2", m123675f = "TravelerQAViewModelImp.kt", m123676l = {ModuleDescriptor.MODULE_VERSION}, m123677m = "invokeSuspend")
    /* renamed from: wn2.c$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f330894d;

        /* renamed from: e */
        public /* synthetic */ Object f330895e;

        /* compiled from: TravelerQAViewModelImp.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: wn2.c$a$a, reason: collision with other inner class name */
        public static final class C90293a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC84103o0 f330897d;

            /* renamed from: e */
            public final /* synthetic */ C80092c f330898e;

            public C90293a(InterfaceC84103o0 interfaceC84103o0, C80092c c80092c) {
                this.f330897d = interfaceC84103o0;
                this.f330898e = c80092c;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<TravellerSearchQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                if (abstractC76863d instanceof AbstractC76863d.Success) {
                    AbstractC76863d.Success success = (AbstractC76863d.Success) abstractC76863d;
                    if (((TravellerSearchQuery.Data) success.mo240752a()).getTravellerSearch() != null) {
                        this.f330898e.m252960B3((TravellerSearchQuery.Data) success.mo240752a());
                    } else {
                        this.f330898e.m252972y3();
                    }
                } else if (abstractC76863d instanceof AbstractC76863d.Error) {
                    this.f330898e.m252972y3();
                } else {
                    if (!(abstractC76863d instanceof AbstractC76863d.Loading)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.f330898e._travelerQAState.setValue(new AbstractC78111b.c(this.f330898e.mo252953i3().getValue().getInputFieldModel()));
                }
                return Unit.f159932a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = C80092c.this.new a(continuation);
            aVar.f330895e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f330894d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f330895e;
                InterfaceC5625s0 state = C80092c.this.searchSViewModel.getState();
                C90293a c90293a = new C90293a(interfaceC84103o0, C80092c.this);
                this.f330894d = 1;
                if (state.collect(c90293a, this) == objM68194g) {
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
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C80092c(@NotNull InterfaceC74590v tracking, @NotNull String propertyId, @NotNull ContextInput context, @NotNull InterfaceC0087n<TravellerSearchQuery.Data> searchSViewModel, @NotNull C0083j feedbackSViewModel) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(searchSViewModel, "searchSViewModel");
        Intrinsics.checkNotNullParameter(feedbackSViewModel, "feedbackSViewModel");
        this.tracking = tracking;
        this.propertyId = propertyId;
        this.context = context;
        this.searchSViewModel = searchSViewModel;
        this.feedbackSViewModel = feedbackSViewModel;
        this._travelerQAState = C5629u0.m25784a(new AbstractC78111b.a(false, null, false, false, m252969v3(null), null, null, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED, null));
        this.formData = C5629u0.m25784a(null);
        this.overlayData = C5629u0.m25784a(null);
        this.previousSearchTerm = "";
    }

    /* renamed from: A3 */
    public static final Unit m252955A3(AbstractC76863d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: t3 */
    public static /* synthetic */ void m252959t3(C80092c c80092c, ClickStreamEventFragment clickStreamEventFragment, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            clickStreamEventFragment = null;
        }
        c80092c.m252967s3(clickStreamEventFragment);
    }

    /* renamed from: B3 */
    public final void m252960B3(@NotNull TravellerSearchQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        boolean zM252963E3 = m252963E3(data);
        boolean zM252964F3 = m252964F3(data);
        TravelerQAFeedbackRequestModel travelerQAFeedbackRequestModelM252968u3 = m252968u3(data);
        TravelerQAFeedbackRequestModel travelerQAFeedbackRequestModelM252970w3 = m252970w3(data);
        this._travelerQAState.setValue(new AbstractC78111b.a(true, C73783a.m232628c(data), zM252963E3, zM252964F3, mo252953i3().getValue().getInputFieldModel(), travelerQAFeedbackRequestModelM252968u3, travelerQAFeedbackRequestModelM252970w3));
        mo252950C2().setValue(data);
    }

    @Override // wn2.InterfaceC80090a
    @NotNull
    /* renamed from: C2 */
    public InterfaceC5597e0<TravellerSearchQuery.Data> mo252950C2() {
        return this.overlayData;
    }

    /* renamed from: C3 */
    public final void m252961C3(ClickStreamEventFragment analytics) {
        C65734a.m206040b(this.tracking, analytics);
    }

    /* renamed from: D3 */
    public final void m252962D3(ClickStreamEventFragment analytics) {
        String text = mo252953i3().getValue().getInputFieldModel().getText();
        if (text == null || StringsKt.m130339n0(text) || Intrinsics.m123810e(this.previousSearchTerm, text)) {
            return;
        }
        if (text == null) {
            text = "";
        }
        this.previousSearchTerm = text;
        if (analytics != null) {
            m252961C3(analytics);
        }
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(null), 3, null);
        InterfaceC0087n.a.m243a(this.searchSViewModel, new TravellerSearchQuery(this.context, C62684i.f249629a.m195054a(this.propertyId), AbstractC46506w0.INSTANCE.m146518b(mo252953i3().getValue().getInputFieldModel().getText())), null, null, false, 14, null);
    }

    /* renamed from: E3 */
    public final boolean m252963E3(@NotNull TravellerSearchQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        TravellerSearchQuery.TravellerSearch travellerSearch = data.getTravellerSearch();
        return (travellerSearch == null || travellerSearch.getContent() == null || travellerSearch.getReview() == null) ? false : true;
    }

    /* renamed from: F3 */
    public final boolean m252964F3(@NotNull TravellerSearchQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String strM232652f = C73786d.m232652f(data);
        return strM232652f == null || strM232652f.length() == 0 || C73786d.m232651e(data) != null;
    }

    /* renamed from: G3 */
    public final void m252965G3(String newValue) {
        AbstractC78111b value = mo252953i3().getValue();
        Intrinsics.m123813h(value, "null cannot be cast to non-null type com.eg.shareduicomponents.product.travelerQA.states.TravelerQAState.Editing");
        AbstractC78111b.a aVar = (AbstractC78111b.a) value;
        this._travelerQAState.setValue(AbstractC78111b.a.m245402i(aVar, false, null, InputFieldModel.m238224b(aVar.getInputFieldModel(), newValue, null, null, 6, null), false, false, null, null, 123, null));
    }

    @Override // wn2.InterfaceC80090a
    /* renamed from: V2 */
    public void mo252951V2(@NotNull AbstractC69419a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof AbstractC69419a.g) {
            m252965G3(((AbstractC69419a.g) event).getNewValue());
            return;
        }
        if (event instanceof AbstractC69419a.b) {
            m252973z3(((AbstractC69419a.b) event).getEvent());
            return;
        }
        if (event instanceof AbstractC69419a.e) {
            m252966r3();
            return;
        }
        if (event instanceof AbstractC69419a.f) {
            m252962D3(((AbstractC69419a.f) event).getAnalytics());
            return;
        }
        if (event instanceof AbstractC69419a.c) {
            m252967s3(((AbstractC69419a.c) event).getAnalytics());
            return;
        }
        if (event instanceof AbstractC69419a.i) {
            ClickStreamEventFragment analytics = ((AbstractC69419a.i) event).getAnalytics();
            if (analytics != null) {
                m252961C3(analytics);
                return;
            }
            return;
        }
        if (event instanceof AbstractC69419a.d) {
            AbstractC69419a.d dVar = (AbstractC69419a.d) event;
            ClickStreamEventFragment analytics2 = dVar.getAnalytics();
            if (analytics2 != null) {
                C65734a.m206039a(this.tracking, analytics2, dVar.getGuestRatingCount());
                return;
            }
            return;
        }
        if (event instanceof AbstractC69419a.h) {
            ClickStreamEventFragment analytics3 = ((AbstractC69419a.h) event).getAnalytics();
            if (analytics3 != null) {
                m252961C3(analytics3);
                return;
            }
            return;
        }
        if (event instanceof AbstractC69419a.j) {
            C68042r.m213549l(this.tracking, ((AbstractC69419a.j) event).getAnalytics());
        } else {
            if (!(event instanceof AbstractC69419a.a)) {
                throw new NoWhenBranchMatchedException();
            }
            m252971x3(((AbstractC69419a.a) event).getAnalytics());
        }
    }

    @Override // wn2.InterfaceC80090a
    @NotNull
    /* renamed from: h1 */
    public InterfaceC5597e0<AnsweringTravellerQuestionsQuery.Data> mo252952h1() {
        return this.formData;
    }

    @Override // wn2.InterfaceC80090a
    @NotNull
    /* renamed from: i3 */
    public InterfaceC5625s0<AbstractC78111b> mo252953i3() {
        return this._travelerQAState;
    }

    /* renamed from: r3 */
    public final void m252966r3() {
        AbstractC78111b value = mo252953i3().getValue();
        if ((value instanceof AbstractC78111b.a ? (AbstractC78111b.a) value : null) != null) {
            InterfaceC5597e0<AbstractC78111b> interfaceC5597e0 = this._travelerQAState;
            AbstractC78111b value2 = mo252953i3().getValue();
            Intrinsics.m123813h(value2, "null cannot be cast to non-null type com.eg.shareduicomponents.product.travelerQA.states.TravelerQAState.Editing");
            interfaceC5597e0.setValue(AbstractC78111b.a.m245402i((AbstractC78111b.a) value2, false, null, InputFieldModel.m238224b(mo252953i3().getValue().getInputFieldModel(), "", null, null, 6, null), false, false, null, null, 123, null));
        }
    }

    /* renamed from: s3 */
    public final void m252967s3(ClickStreamEventFragment analytics) {
        if (analytics != null) {
            m252961C3(analytics);
        }
        this.previousSearchTerm = "";
        this._travelerQAState.setValue(new AbstractC78111b.a(false, null, false, false, InputFieldModel.m238224b(mo252953i3().getValue().getInputFieldModel(), "", null, null, 6, null), null, null, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED, null));
    }

    @Override // wn2.InterfaceC80090a
    /* renamed from: t2 */
    public void mo252954t2(@NotNull AnsweringTravellerQuestionsQuery.Data formViewData) {
        Intrinsics.checkNotNullParameter(formViewData, "formViewData");
        mo252952h1().setValue(formViewData);
        this._travelerQAState.setValue(new AbstractC78111b.a(false, null, false, false, m252969v3(formViewData), null, null, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED, null));
    }

    /* renamed from: u3 */
    public final TravelerQAFeedbackRequestModel m252968u3(TravellerSearchQuery.Data data) {
        TravellerSearchSummary.TravellerSearchFeedback travellerSearchFeedbackM232626a = C73783a.m232626a(data);
        if (travellerSearchFeedbackM232626a != null) {
            return C73785c.m232646l(travellerSearchFeedbackM232626a);
        }
        return null;
    }

    /* renamed from: v3 */
    public final InputFieldModel m252969v3(AnsweringTravellerQuestionsQuery.Data data) {
        C73788f c73788f = C73788f.f298122a;
        EgdsTextInputFieldFragment egdsTextInputFieldFragmentM232676g = c73788f.m232676g(data);
        String value = egdsTextInputFieldFragmentM232676g != null ? egdsTextInputFieldFragmentM232676g.getValue() : null;
        EgdsTextInputFieldFragment egdsTextInputFieldFragmentM232676g2 = c73788f.m232676g(data);
        String label = egdsTextInputFieldFragmentM232676g2 != null ? egdsTextInputFieldFragmentM232676g2.getLabel() : null;
        EgdsTextInputFieldFragment egdsTextInputFieldFragmentM232676g3 = c73788f.m232676g(data);
        return new InputFieldModel(value, label, egdsTextInputFieldFragmentM232676g3 != null ? egdsTextInputFieldFragmentM232676g3.getPlaceholder() : null);
    }

    /* renamed from: w3 */
    public final TravelerQAFeedbackRequestModel m252970w3(TravellerSearchQuery.Data data) {
        TravellerSearchSummary.TravellerSearchFeedback travellerSearchFeedbackM232645k = C73785c.m232645k(data);
        if (travellerSearchFeedbackM232645k != null) {
            return C73785c.m232646l(travellerSearchFeedbackM232645k);
        }
        return null;
    }

    /* renamed from: x3 */
    public final void m252971x3(@NotNull ClientSideAnalytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        C68042r.m213549l(this.tracking, analytics);
        m252959t3(this, null, 1, null);
    }

    /* renamed from: y3 */
    public final void m252972y3() {
        this._travelerQAState.setValue(new AbstractC78111b.b(mo252953i3().getValue().getInputFieldModel()));
    }

    /* renamed from: z3 */
    public final void m252973z3(TravelerQAFeedbackRequestOptionModel option) {
        ClickStreamEventFragment clickStreamAnalytics = option.getClickStreamAnalytics();
        if (clickStreamAnalytics != null) {
            m252961C3(clickStreamAnalytics);
        }
        DirectFeedbackValuesInput feedback = option.getFeedback();
        if (feedback != null) {
            C0083j.m233s3(this.feedbackSViewModel, new DirectFeedbackSubmitMutation(this.context, option.getPromtId(), feedback), null, new Function1() { // from class: wn2.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C80092c.m252955A3((AbstractC76863d) obj);
                }
            }, 2, null);
        }
    }
}
