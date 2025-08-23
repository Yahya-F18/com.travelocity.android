package vs1;

import a03.InterfaceC0087n;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import bk0.ViewMetadata;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg1.Banner;
import lg1.EmptyState;
import org.jetbrains.annotations.NotNull;
import p699wb.CommunicationCenterMessagesQuery;
import qs1.ConversationModel;
import qs1.EmptyStateModel;
import qs1.ErrorModel;
import us1.InterfaceC76427g;
import uz2.AbstractC76863d;
import vr1.C78270g;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ConversationsViewModel.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 )2\u00020\u0001:\u0001*B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000f*\b\u0012\u0004\u0012\u00020\u00030\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u000f*\b\u0012\u0004\u0012\u00020\u00030\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000f0#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006+"}, m122960d2 = {"Lvs1/a;", "Landroidx/lifecycle/d1;", "La03/n;", "Lwb/j$f;", "sharedUIViewModel", "<init>", "(La03/n;)V", "Lwb/j;", "query", "Lbk0/d;", "viewMetadata", "", "r3", "(Lwb/j;Lbk0/d;)V", "Luz2/d;", "Lus1/g;", "u3", "(Luz2/d;)Lus1/g;", "Luz2/d$c;", "t3", "(Luz2/d$c;)Lus1/g;", "Lus1/g$a;", "s3", "()Lus1/g$a;", "d", "La03/n;", "", "Lqs1/d;", "e", "Ljava/util/List;", "cachedConversations", "Law3/e0;", PhoneLaunchActivity.TAG, "Law3/e0;", "_uiState", "Law3/s0;", "g", "Law3/s0;", "getUiState", "()Law3/s0;", "uiState", "h", "b", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vs1.a */
/* loaded from: classes18.dex */
public final class C78297a extends AbstractC4086d1 {

    /* renamed from: i */
    public static final int f320728i = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0087n<CommunicationCenterMessagesQuery.Data> sharedUIViewModel;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public List<ConversationModel> cachedConversations;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<InterfaceC76427g> _uiState;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<InterfaceC76427g> uiState;

    /* compiled from: ConversationsViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.vm.ConversationsViewModel$1", m123675f = "ConversationsViewModel.kt", m123676l = {PendingPointsDialogFragment.HOTEL_DAYS}, m123677m = "invokeSuspend")
    /* renamed from: vs1.a$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f320733d;

        /* compiled from: ConversationsViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vs1.a$a$a, reason: collision with other inner class name */
        public static final class C90259a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C78297a f320735d;

            public C90259a(C78297a c78297a) {
                this.f320735d = c78297a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<CommunicationCenterMessagesQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                Object value;
                InterfaceC5597e0 interfaceC5597e0 = this.f320735d._uiState;
                C78297a c78297a = this.f320735d;
                do {
                    value = interfaceC5597e0.getValue();
                } while (!interfaceC5597e0.compareAndSet(value, c78297a.m245964u3(abstractC76863d)));
                return Unit.f159932a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C78297a.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f320733d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0 state = C78297a.this.sharedUIViewModel.getState();
                C90259a c90259a = new C90259a(C78297a.this);
                this.f320733d = 1;
                if (state.collect(c90259a, this) == objM68194g) {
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

    public C78297a(@NotNull InterfaceC0087n<CommunicationCenterMessagesQuery.Data> sharedUIViewModel) {
        Intrinsics.checkNotNullParameter(sharedUIViewModel, "sharedUIViewModel");
        this.sharedUIViewModel = sharedUIViewModel;
        this.cachedConversations = C41063f.m123527n();
        InterfaceC5597e0<InterfaceC76427g> interfaceC5597e0M25784a = C5629u0.m25784a(new InterfaceC76427g.Loading(null, false, 3, null));
        this._uiState = interfaceC5597e0M25784a;
        this.uiState = interfaceC5597e0M25784a;
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(null), 3, null);
    }

    @NotNull
    public final InterfaceC5625s0<InterfaceC76427g> getUiState() {
        return this.uiState;
    }

    /* renamed from: r3 */
    public final void m245961r3(@NotNull CommunicationCenterMessagesQuery query, ViewMetadata viewMetadata) {
        Intrinsics.checkNotNullParameter(query, "query");
        InterfaceC0087n.a.m244b(this.sharedUIViewModel, query, null, null, false, viewMetadata, 14, null);
    }

    /* renamed from: s3 */
    public final InterfaceC76427g.Error m245962s3() {
        return new InterfaceC76427g.Error(null);
    }

    /* renamed from: t3 */
    public final InterfaceC76427g m245963t3(AbstractC76863d.Success<CommunicationCenterMessagesQuery.Data> success) {
        CommunicationCenterMessagesQuery.CommunicationCenterMessagePreviews communicationCenterMessagePreviewsM245871E = C78270g.m245871E(success);
        List<CommunicationCenterMessagesQuery.Card> listM248639b = communicationCenterMessagePreviewsM245871E != null ? communicationCenterMessagePreviewsM245871E.m248639b() : null;
        EmptyState emptyStateM245904q = C78270g.m245904q(success);
        if (listM248639b == null) {
            return m245962s3();
        }
        if (listM248639b.isEmpty()) {
            return emptyStateM245904q != null ? new InterfaceC76427g.NoItems(new EmptyStateModel(emptyStateM245904q), null) : m245962s3();
        }
        List<CommunicationCenterMessagesQuery.Card> list = listM248639b;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new ConversationModel((CommunicationCenterMessagesQuery.Card) it.next()));
        }
        this.cachedConversations = arrayList;
        return new InterfaceC76427g.Populated(arrayList, null);
    }

    /* renamed from: u3 */
    public final InterfaceC76427g m245964u3(AbstractC76863d<CommunicationCenterMessagesQuery.Data> abstractC76863d) {
        if (abstractC76863d instanceof AbstractC76863d.Error) {
            Banner bannerM245895h = C78270g.m245895h(abstractC76863d);
            return new InterfaceC76427g.Error(bannerM245895h != null ? new ErrorModel(bannerM245895h) : null);
        }
        if (abstractC76863d instanceof AbstractC76863d.Loading) {
            return new InterfaceC76427g.Loading(this.cachedConversations, false, 2, null);
        }
        if (abstractC76863d instanceof AbstractC76863d.Success) {
            return m245963t3((AbstractC76863d.Success) abstractC76863d);
        }
        throw new NoWhenBranchMatchedException();
    }
}
