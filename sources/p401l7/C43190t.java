package p401l7;

import com.expedia.cars.utils.Navigation;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p401l7.AbstractC43168i;
import p401l7.AbstractC43179n0;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: LegacyPagingSource.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 \b*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004:\u0001\u0016J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ-\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0096@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0011\u001a\u0004\u0018\u00018\u00002\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019R&\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001a8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0016\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 \u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\""}, m122960d2 = {"Ll7/t;", "", "Key", "Value", "Ll7/n0;", "", "pageSize", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)V", "Ll7/n0$a;", Navigation.CAR_SEARCH_PARAMS, "Ll7/n0$b;", "load", "(Ll7/n0$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll7/o0;", "state", "getRefreshKey", "(Ll7/o0;)Ljava/lang/Object;", "b", "(Ll7/n0$a;)I", "Lkotlin/coroutines/CoroutineContext;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/coroutines/CoroutineContext;", "fetchContext", "I", "Ll7/i;", "dataSource", "Ll7/i;", "()Ll7/i;", "", "getJumpingSupported", "()Z", "jumpingSupported", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l7.t */
/* loaded from: classes12.dex */
public final class C43190t<Key, Value> extends AbstractC43179n0<Key, Value> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CoroutineContext fetchContext;

    /* renamed from: b, reason: from kotlin metadata */
    public int pageSize;

    /* compiled from: LegacyPagingSource.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"", "Key", "Value", "Lxv3/o0;", "Ll7/n0$b$b;", "<anonymous>", "(Lxv3/o0;)Ll7/n0$b$b;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.paging.LegacyPagingSource$load$2", m123675f = "LegacyPagingSource.kt", m123676l = {110}, m123677m = "invokeSuspend")
    /* renamed from: l7.t$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super AbstractC43179n0.b.C89925b<Key, Value>>, Object> {

        /* renamed from: d */
        public int f172636d;

        /* renamed from: e */
        public final /* synthetic */ C43190t<Key, Value> f172637e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC43168i.b<Key> f172638f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC43179n0.a<Key> f172639g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C43190t<Key, Value> c43190t, AbstractC43168i.b<Key> bVar, AbstractC43179n0.a<Key> aVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f172637e = c43190t;
            this.f172638f = bVar;
            this.f172639g = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new b(this.f172637e, this.f172638f, this.f172639g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            int i14 = this.f172636d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f172637e.m136329a();
                this.f172636d = 1;
                throw null;
            }
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            AbstractC43179n0.a<Key> aVar = this.f172639g;
            AbstractC43168i.a aVar2 = (AbstractC43168i.a) obj;
            List<Value> list = aVar2.data;
            return new AbstractC43179n0.b.C89925b(list, (list.isEmpty() && (aVar instanceof AbstractC43179n0.a.c)) ? null : aVar2.getPrevKey(), (aVar2.data.isEmpty() && (aVar instanceof AbstractC43179n0.a.C89923a)) ? null : aVar2.getNextKey(), aVar2.getItemsBefore(), aVar2.getItemsAfter());
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super AbstractC43179n0.b.C89925b<Key, Value>> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC43168i<Key, Value> m136329a() {
        return null;
    }

    /* renamed from: b */
    public final int m136330b(AbstractC43179n0.a<Key> params) {
        return ((params instanceof AbstractC43179n0.a.d) && params.getLoadSize() % 3 == 0) ? params.getLoadSize() / 3 : params.getLoadSize();
    }

    /* renamed from: c */
    public final void m136331c(int pageSize) {
        int i14 = this.pageSize;
        if (i14 == Integer.MIN_VALUE || pageSize == i14) {
            this.pageSize = pageSize;
            return;
        }
        throw new IllegalStateException(("Page size is already set to " + this.pageSize + '.').toString());
    }

    @Override // p401l7.AbstractC43179n0
    public boolean getJumpingSupported() {
        throw null;
    }

    @Override // p401l7.AbstractC43179n0
    public Key getRefreshKey(@NotNull PagingState<Key, Value> state) {
        Intrinsics.checkNotNullParameter(state, "state");
        throw null;
    }

    @Override // p401l7.AbstractC43179n0
    public Object load(@NotNull AbstractC43179n0.a<Key> aVar, @NotNull Continuation<? super AbstractC43179n0.b<Key, Value>> continuation) {
        EnumC43196w enumC43196w;
        if (aVar instanceof AbstractC43179n0.a.d) {
            enumC43196w = EnumC43196w.REFRESH;
        } else if (aVar instanceof AbstractC43179n0.a.C89923a) {
            enumC43196w = EnumC43196w.APPEND;
        } else {
            if (!(aVar instanceof AbstractC43179n0.a.c)) {
                throw new NoWhenBranchMatchedException();
            }
            enumC43196w = EnumC43196w.PREPEND;
        }
        EnumC43196w enumC43196w2 = enumC43196w;
        if (this.pageSize == Integer.MIN_VALUE) {
            System.out.println((Object) "WARNING: pageSize on the LegacyPagingSource is not set.\nWhen using legacy DataSource / DataSourceFactory with Paging3, page size\nshould've been set by the paging library but it is not set yet.\n\nIf you are seeing this message in tests where you are testing DataSource\nin isolation (without a Pager), it is expected and page size will be estimated\nbased on parameters.\n\nIf you are seeing this message despite using a Pager, please file a bug:\nhttps://issuetracker.google.com/issues/new?component=413106");
            this.pageSize = m136330b(aVar);
        }
        return C84078i.m264606g(this.fetchContext, new b(this, new AbstractC43168i.b(enumC43196w2, aVar.mo136287a(), aVar.getLoadSize(), aVar.getPlaceholdersEnabled(), this.pageSize), aVar, null), continuation);
    }
}
