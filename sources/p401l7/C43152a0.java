package p401l7;

import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p401l7.AbstractC43192u;

/* compiled from: MutableCombinedLoadStateCollection.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ%\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J4\u0010\u0018\u001a\u00020\u00072#\u0010\u0017\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001d\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001b\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ1\u0010\"\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\"\u0010#R&\u0010'\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00070\u00120$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001c\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010)R\u001f\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130+8\u0006¢\u0006\f\n\u0004\b\u001d\u0010,\u001a\u0004\b-\u0010.¨\u00060"}, m122960d2 = {"Ll7/a0;", "", "<init>", "()V", "Ll7/v;", "sourceLoadStates", "remoteLoadStates", "", PhoneLaunchActivity.TAG, "(Ll7/v;Ll7/v;)V", "Ll7/w;", "type", "", "remote", "Ll7/u;", "state", "g", "(Ll7/w;ZLl7/u;)V", "Lkotlin/Function1;", "Ll7/g;", "Lkotlin/ParameterName;", "name", "currState", "computeNewState", "d", "(Lkotlin/jvm/functions/Function1;)V", "previousState", "newSource", "newRemote", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ll7/g;Ll7/v;Ll7/v;)Ll7/g;", "sourceRefreshState", "sourceState", "remoteState", "b", "(Ll7/u;Ll7/u;Ll7/u;Ll7/u;)Ll7/u;", "Ljava/util/concurrent/CopyOnWriteArrayList;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/concurrent/CopyOnWriteArrayList;", "listeners", "Law3/e0;", "Law3/e0;", "_stateFlow", "Law3/s0;", "Law3/s0;", "e", "()Law3/s0;", "stateFlow", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l7.a0 */
/* loaded from: classes12.dex */
public final class C43152a0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CopyOnWriteArrayList<Function1<CombinedLoadStates, Unit>> listeners = new CopyOnWriteArrayList<>();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<CombinedLoadStates> _stateFlow;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<CombinedLoadStates> stateFlow;

    /* compiled from: MutableCombinedLoadStateCollection.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ll7/g;", "currState", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll7/g;)Ll7/g;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: l7.a0$a */
    public static final class a extends Lambda implements Function1<CombinedLoadStates, CombinedLoadStates> {

        /* renamed from: e */
        public final /* synthetic */ LoadStates f172131e;

        /* renamed from: f */
        public final /* synthetic */ LoadStates f172132f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(LoadStates loadStates, LoadStates loadStates2) {
            super(1);
            this.f172131e = loadStates;
            this.f172132f = loadStates2;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CombinedLoadStates invoke(CombinedLoadStates combinedLoadStates) {
            return C43152a0.this.m136053c(combinedLoadStates, this.f172131e, this.f172132f);
        }
    }

    /* compiled from: MutableCombinedLoadStateCollection.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ll7/g;", "currState", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll7/g;)Ll7/g;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: l7.a0$b */
    public static final class b extends Lambda implements Function1<CombinedLoadStates, CombinedLoadStates> {

        /* renamed from: d */
        public final /* synthetic */ boolean f172133d;

        /* renamed from: e */
        public final /* synthetic */ EnumC43196w f172134e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC43192u f172135f;

        /* renamed from: g */
        public final /* synthetic */ C43152a0 f172136g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z14, EnumC43196w enumC43196w, AbstractC43192u abstractC43192u, C43152a0 c43152a0) {
            super(1);
            this.f172133d = z14;
            this.f172134e = enumC43196w;
            this.f172135f = abstractC43192u;
            this.f172136g = c43152a0;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CombinedLoadStates invoke(CombinedLoadStates combinedLoadStates) {
            LoadStates loadStatesM136348a;
            LoadStates loadStatesM136348a2;
            if (combinedLoadStates == null || (loadStatesM136348a = combinedLoadStates.getSource()) == null) {
                loadStatesM136348a = LoadStates.INSTANCE.m136348a();
            }
            if (combinedLoadStates == null || (loadStatesM136348a2 = combinedLoadStates.getMediator()) == null) {
                loadStatesM136348a2 = LoadStates.INSTANCE.m136348a();
            }
            if (this.f172133d) {
                loadStatesM136348a2 = loadStatesM136348a2.m136347g(this.f172134e, this.f172135f);
            } else {
                loadStatesM136348a = loadStatesM136348a.m136347g(this.f172134e, this.f172135f);
            }
            return this.f172136g.m136053c(combinedLoadStates, loadStatesM136348a, loadStatesM136348a2);
        }
    }

    public C43152a0() {
        InterfaceC5597e0<CombinedLoadStates> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this._stateFlow = interfaceC5597e0M25784a;
        this.stateFlow = C5608k.m25678b(interfaceC5597e0M25784a);
    }

    /* renamed from: b */
    public final AbstractC43192u m136052b(AbstractC43192u previousState, AbstractC43192u sourceRefreshState, AbstractC43192u sourceState, AbstractC43192u remoteState) {
        return remoteState == null ? sourceState : previousState instanceof AbstractC43192u.Loading ? (((sourceRefreshState instanceof AbstractC43192u.NotLoading) && (remoteState instanceof AbstractC43192u.NotLoading)) || (remoteState instanceof AbstractC43192u.Error)) ? remoteState : previousState : remoteState;
    }

    /* renamed from: c */
    public final CombinedLoadStates m136053c(CombinedLoadStates previousState, LoadStates newSource, LoadStates newRemote) {
        AbstractC43192u abstractC43192uM136337b;
        AbstractC43192u abstractC43192uM136337b2;
        AbstractC43192u abstractC43192uM136337b3;
        if (previousState == null || (abstractC43192uM136337b = previousState.getRefresh()) == null) {
            abstractC43192uM136337b = AbstractC43192u.NotLoading.INSTANCE.m136337b();
        }
        AbstractC43192u abstractC43192uM136052b = m136052b(abstractC43192uM136337b, newSource.getRefresh(), newSource.getRefresh(), newRemote != null ? newRemote.getRefresh() : null);
        if (previousState == null || (abstractC43192uM136337b2 = previousState.getPrepend()) == null) {
            abstractC43192uM136337b2 = AbstractC43192u.NotLoading.INSTANCE.m136337b();
        }
        AbstractC43192u abstractC43192uM136052b2 = m136052b(abstractC43192uM136337b2, newSource.getRefresh(), newSource.getPrepend(), newRemote != null ? newRemote.getPrepend() : null);
        if (previousState == null || (abstractC43192uM136337b3 = previousState.getAppend()) == null) {
            abstractC43192uM136337b3 = AbstractC43192u.NotLoading.INSTANCE.m136337b();
        }
        return new CombinedLoadStates(abstractC43192uM136052b, abstractC43192uM136052b2, m136052b(abstractC43192uM136337b3, newSource.getRefresh(), newSource.getAppend(), newRemote != null ? newRemote.getAppend() : null), newSource, newRemote);
    }

    /* renamed from: d */
    public final void m136054d(Function1<? super CombinedLoadStates, CombinedLoadStates> computeNewState) {
        CombinedLoadStates value;
        CombinedLoadStates combinedLoadStatesInvoke;
        InterfaceC5597e0<CombinedLoadStates> interfaceC5597e0 = this._stateFlow;
        do {
            value = interfaceC5597e0.getValue();
            CombinedLoadStates combinedLoadStates = value;
            combinedLoadStatesInvoke = computeNewState.invoke(combinedLoadStates);
            if (Intrinsics.m123810e(combinedLoadStates, combinedLoadStatesInvoke)) {
                return;
            }
        } while (!interfaceC5597e0.compareAndSet(value, combinedLoadStatesInvoke));
        if (combinedLoadStatesInvoke != null) {
            Iterator<T> it = this.listeners.iterator();
            while (it.hasNext()) {
                ((Function1) it.next()).invoke(combinedLoadStatesInvoke);
            }
        }
    }

    @NotNull
    /* renamed from: e */
    public final InterfaceC5625s0<CombinedLoadStates> m136055e() {
        return this.stateFlow;
    }

    /* renamed from: f */
    public final void m136056f(@NotNull LoadStates sourceLoadStates, LoadStates remoteLoadStates) {
        Intrinsics.checkNotNullParameter(sourceLoadStates, "sourceLoadStates");
        m136054d(new a(sourceLoadStates, remoteLoadStates));
    }

    /* renamed from: g */
    public final void m136057g(@NotNull EnumC43196w type, boolean remote, @NotNull AbstractC43192u state) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(state, "state");
        m136054d(new b(remote, type, state, this));
    }
}
