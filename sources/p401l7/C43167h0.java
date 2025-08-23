package p401l7;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import iw3.C35705g;
import iw3.InterfaceC35699a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p401l7.AbstractC43153a1;
import p401l7.AbstractC43159d0;
import p401l7.AbstractC43179n0;
import p401l7.AbstractC43192u;
import zv3.C88751j;
import zv3.InterfaceC88748g;

/* compiled from: PageFetcherSnapshotState.kt */
@Metadata(m122959d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001:\u0001(B\u0011\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\r¢\u0006\u0004\b\u0010\u0010\u000fJ-\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00112\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0013\u0010\u0014J3\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0011H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001d\u001a\u00020\u001c2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010!\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u001a2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J%\u0010&\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010%2\b\u0010$\u001a\u0004\u0018\u00010#H\u0000¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R&\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00110*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R,\u00102\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00110.8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b/\u0010,\u001a\u0004\b0\u00101R$\u00108\u001a\u00020\n2\u0006\u00103\u001a\u00020\n8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0016\u00109\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u00105R\u0016\u0010:\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u00105R\u0016\u0010;\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u00105R\u0016\u0010<\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u00105R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\n0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010>R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\n0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010>R&\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001f0A8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bB\u0010DR$\u0010J\u001a\u00020F2\u0006\u00103\u001a\u00020F8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b6\u0010G\u001a\u0004\bH\u0010IR\u0014\u0010L\u001a\u00020\n8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bK\u00107R$\u0010Q\u001a\u00020\n2\u0006\u0010M\u001a\u00020\n8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\bN\u00107\"\u0004\bO\u0010PR$\u0010T\u001a\u00020\n2\u0006\u0010M\u001a\u00020\n8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\bR\u00107\"\u0004\bS\u0010P¨\u0006U"}, m122960d2 = {"Ll7/h0;", "", "Key", "Value", "Ll7/k0;", "config", "<init>", "(Ll7/k0;)V", "Ll7/w;", "loadType", "", "j", "(Ll7/w;)I", "Law3/i;", PhoneLaunchActivity.TAG, "()Law3/i;", "e", "Ll7/n0$b$b;", "Ll7/d0;", "u", "(Ll7/n0$b$b;Ll7/w;)Ll7/d0;", "loadId", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "", "r", "(ILl7/w;Ll7/n0$b$b;)Z", "Ll7/d0$a;", "event", "", "h", "(Ll7/d0$a;)V", "Ll7/a1;", "hint", "i", "(Ll7/w;Ll7/a1;)Ll7/d0$a;", "Ll7/a1$a;", "viewportHint", "Ll7/o0;", "g", "(Ll7/a1$a;)Ll7/o0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ll7/k0;", "", "b", "Ljava/util/List;", "_pages", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "m", "()Ljava/util/List;", "pages", "<set-?>", "d", "I", "l", "()I", "initialPageIndex", "_placeholdersBefore", "_placeholdersAfter", "prependGenerationId", "appendGenerationId", "Lzv3/g;", "Lzv3/g;", "prependGenerationIdCh", "appendGenerationIdCh", "", "k", "Ljava/util/Map;", "()Ljava/util/Map;", "failedHintsByLoadType", "Ll7/b0;", "Ll7/b0;", "p", "()Ll7/b0;", "sourceLoadStates", "q", "storageCount", "value", "o", "t", "(I)V", "placeholdersBefore", "n", "s", "placeholdersAfter", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l7.h0 */
/* loaded from: classes12.dex */
public final class C43167h0<Key, Value> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C43173k0 config;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<AbstractC43179n0.b.C89925b<Key, Value>> _pages;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final List<AbstractC43179n0.b.C89925b<Key, Value>> pages;

    /* renamed from: d, reason: from kotlin metadata */
    public int initialPageIndex;

    /* renamed from: e, reason: from kotlin metadata */
    public int _placeholdersBefore;

    /* renamed from: f, reason: from kotlin metadata */
    public int _placeholdersAfter;

    /* renamed from: g, reason: from kotlin metadata */
    public int prependGenerationId;

    /* renamed from: h, reason: from kotlin metadata */
    public int appendGenerationId;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC88748g<Integer> prependGenerationIdCh;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC88748g<Integer> appendGenerationIdCh;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Map<EnumC43196w, AbstractC43153a1> failedHintsByLoadType;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public C43155b0 sourceLoadStates;

    /* compiled from: PageFetcherSnapshotState.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u0001*\b\b\u0003\u0010\u0003*\u00020\u00012\u00020\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Ll7/h0$a;", "", "Key", "Value", "Ll7/k0;", "config", "<init>", "(Ll7/k0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ll7/k0;", "Liw3/a;", "b", "Liw3/a;", "lock", "Ll7/h0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ll7/h0;", "state", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: l7.h0$a */
    public static final class a<Key, Value> {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C43173k0 config;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC35699a lock;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final C43167h0<Key, Value> state;

        public a(@NotNull C43173k0 config) {
            Intrinsics.checkNotNullParameter(config, "config");
            this.config = config;
            this.lock = C35705g.m106817b(false, 1, null);
            this.state = new C43167h0<>(config, null);
        }
    }

    /* compiled from: PageFetcherSnapshotState.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l7.h0$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f172433a;

        static {
            int[] iArr = new int[EnumC43196w.values().length];
            try {
                iArr[EnumC43196w.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC43196w.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC43196w.APPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f172433a = iArr;
        }
    }

    /* compiled from: PageFetcherSnapshotState.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00040\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"", "Key", "Value", "Law3/j;", "", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.paging.PageFetcherSnapshotState$consumeAppendGenerationIdAsFlow$1", m123675f = "PageFetcherSnapshotState.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: l7.h0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC5606j<? super Integer>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f172434d;

        /* renamed from: e */
        public final /* synthetic */ C43167h0<Key, Value> f172435e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C43167h0<Key, Value> c43167h0, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f172435e = c43167h0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new c(this.f172435e, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC5606j<? super Integer> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f172434d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f172435e.appendGenerationIdCh.mo136338j(Boxing.m123672d(this.f172435e.appendGenerationId));
            return Unit.f159932a;
        }
    }

    /* compiled from: PageFetcherSnapshotState.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00040\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"", "Key", "Value", "Law3/j;", "", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.paging.PageFetcherSnapshotState$consumePrependGenerationIdAsFlow$1", m123675f = "PageFetcherSnapshotState.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: l7.h0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC5606j<? super Integer>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f172436d;

        /* renamed from: e */
        public final /* synthetic */ C43167h0<Key, Value> f172437e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C43167h0<Key, Value> c43167h0, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f172437e = c43167h0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new d(this.f172437e, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC5606j<? super Integer> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f172436d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f172437e.prependGenerationIdCh.mo136338j(Boxing.m123672d(this.f172437e.prependGenerationId));
            return Unit.f159932a;
        }
    }

    public /* synthetic */ C43167h0(C43173k0 c43173k0, DefaultConstructorMarker defaultConstructorMarker) {
        this(c43173k0);
    }

    @NotNull
    /* renamed from: e */
    public final InterfaceC5604i<Integer> m136184e() {
        return C5608k.m25671V(C5608k.m25704q(this.appendGenerationIdCh), new c(this, null));
    }

    @NotNull
    /* renamed from: f */
    public final InterfaceC5604i<Integer> m136185f() {
        return C5608k.m25671V(C5608k.m25704q(this.prependGenerationIdCh), new d(this, null));
    }

    @NotNull
    /* renamed from: g */
    public final PagingState<Key, Value> m136186g(AbstractC43153a1.a viewportHint) {
        Integer numValueOf;
        List listQ1 = CollectionsKt.m123352q1(this.pages);
        if (viewportHint != null) {
            int iM136194o = m136194o();
            int i14 = -this.initialPageIndex;
            int iM123529p = C41063f.m123529p(this.pages) - this.initialPageIndex;
            int pageOffset = viewportHint.getPageOffset();
            int i15 = i14;
            while (i15 < pageOffset) {
                iM136194o += i15 > iM123529p ? this.config.pageSize : this.pages.get(this.initialPageIndex + i15).m136292b().size();
                i15++;
            }
            int indexInPage = iM136194o + viewportHint.getIndexInPage();
            if (viewportHint.getPageOffset() < i14) {
                indexInPage -= this.config.pageSize;
            }
            numValueOf = Integer.valueOf(indexInPage);
        } else {
            numValueOf = null;
        }
        return new PagingState<>(listQ1, numValueOf, this.config, m136194o());
    }

    /* renamed from: h */
    public final void m136187h(@NotNull AbstractC43159d0.a<Value> event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.m136089d() > this.pages.size()) {
            throw new IllegalStateException(("invalid drop count. have " + this.pages.size() + " but wanted to drop " + event.m136089d()).toString());
        }
        this.failedHintsByLoadType.remove(event.getLoadType());
        this.sourceLoadStates.m136079c(event.getLoadType(), AbstractC43192u.NotLoading.INSTANCE.m136337b());
        int i14 = b.f172433a[event.getLoadType().ordinal()];
        if (i14 == 2) {
            int iM136089d = event.m136089d();
            for (int i15 = 0; i15 < iM136089d; i15++) {
                this._pages.remove(0);
            }
            this.initialPageIndex -= event.m136089d();
            m136199t(event.getPlaceholdersRemaining());
            int i16 = this.prependGenerationId + 1;
            this.prependGenerationId = i16;
            this.prependGenerationIdCh.mo136338j(Integer.valueOf(i16));
            return;
        }
        if (i14 != 3) {
            throw new IllegalArgumentException("cannot drop " + event.getLoadType());
        }
        int iM136089d2 = event.m136089d();
        for (int i17 = 0; i17 < iM136089d2; i17++) {
            this._pages.remove(this.pages.size() - 1);
        }
        m136198s(event.getPlaceholdersRemaining());
        int i18 = this.appendGenerationId + 1;
        this.appendGenerationId = i18;
        this.appendGenerationIdCh.mo136338j(Integer.valueOf(i18));
    }

    /* renamed from: i */
    public final AbstractC43159d0.a<Value> m136188i(@NotNull EnumC43196w loadType, @NotNull AbstractC43153a1 hint) {
        int size;
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        Intrinsics.checkNotNullParameter(hint, "hint");
        if (this.config.maxSize == Integer.MAX_VALUE || this.pages.size() <= 2 || m136196q() <= this.config.maxSize) {
            return null;
        }
        if (loadType == EnumC43196w.REFRESH) {
            throw new IllegalArgumentException(("Drop LoadType must be PREPEND or APPEND, but got " + loadType).toString());
        }
        int iM136194o = 0;
        int i14 = 0;
        int i15 = 0;
        while (i14 < this.pages.size() && m136196q() - i15 > this.config.maxSize) {
            int[] iArr = b.f172433a;
            if (iArr[loadType.ordinal()] == 2) {
                size = this.pages.get(i14).m136292b().size();
            } else {
                List<AbstractC43179n0.b.C89925b<Key, Value>> list = this.pages;
                size = list.get(C41063f.m123529p(list) - i14).m136292b().size();
            }
            if (((iArr[loadType.ordinal()] == 2 ? hint.getPresentedItemsBefore() : hint.getPresentedItemsAfter()) - i15) - size < this.config.prefetchDistance) {
                break;
            }
            i15 += size;
            i14++;
        }
        if (i14 == 0) {
            return null;
        }
        int[] iArr2 = b.f172433a;
        int iM123529p = iArr2[loadType.ordinal()] == 2 ? -this.initialPageIndex : (C41063f.m123529p(this.pages) - this.initialPageIndex) - (i14 - 1);
        int iM123529p2 = iArr2[loadType.ordinal()] == 2 ? (i14 - 1) - this.initialPageIndex : C41063f.m123529p(this.pages) - this.initialPageIndex;
        if (this.config.enablePlaceholders) {
            iM136194o = (loadType == EnumC43196w.PREPEND ? m136194o() : m136193n()) + i15;
        }
        return new AbstractC43159d0.a<>(loadType, iM123529p, iM123529p2, iM136194o);
    }

    /* renamed from: j */
    public final int m136189j(@NotNull EnumC43196w loadType) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        int i14 = b.f172433a[loadType.ordinal()];
        if (i14 == 1) {
            throw new IllegalArgumentException("Cannot get loadId for loadType: REFRESH");
        }
        if (i14 == 2) {
            return this.prependGenerationId;
        }
        if (i14 == 3) {
            return this.appendGenerationId;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    /* renamed from: k */
    public final Map<EnumC43196w, AbstractC43153a1> m136190k() {
        return this.failedHintsByLoadType;
    }

    /* renamed from: l, reason: from getter */
    public final int getInitialPageIndex() {
        return this.initialPageIndex;
    }

    @NotNull
    /* renamed from: m */
    public final List<AbstractC43179n0.b.C89925b<Key, Value>> m136192m() {
        return this.pages;
    }

    /* renamed from: n */
    public final int m136193n() {
        if (this.config.enablePlaceholders) {
            return this._placeholdersAfter;
        }
        return 0;
    }

    /* renamed from: o */
    public final int m136194o() {
        if (this.config.enablePlaceholders) {
            return this._placeholdersBefore;
        }
        return 0;
    }

    @NotNull
    /* renamed from: p, reason: from getter */
    public final C43155b0 getSourceLoadStates() {
        return this.sourceLoadStates;
    }

    /* renamed from: q */
    public final int m136196q() {
        Iterator<T> it = this.pages.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((AbstractC43179n0.b.C89925b) it.next()).m136292b().size();
        }
        return size;
    }

    /* renamed from: r */
    public final boolean m136197r(int loadId, @NotNull EnumC43196w loadType, @NotNull AbstractC43179n0.b.C89925b<Key, Value> page) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        Intrinsics.checkNotNullParameter(page, "page");
        int i14 = b.f172433a[loadType.ordinal()];
        if (i14 != 1) {
            if (i14 != 2) {
                if (i14 == 3) {
                    if (this.pages.isEmpty()) {
                        throw new IllegalStateException("should've received an init before append");
                    }
                    if (loadId != this.appendGenerationId) {
                        return false;
                    }
                    this._pages.add(page);
                    m136198s(page.getItemsAfter() == Integer.MIN_VALUE ? C41123b.m123969g(m136193n() - page.m136292b().size(), 0) : page.getItemsAfter());
                    this.failedHintsByLoadType.remove(EnumC43196w.APPEND);
                }
            } else {
                if (this.pages.isEmpty()) {
                    throw new IllegalStateException("should've received an init before prepend");
                }
                if (loadId != this.prependGenerationId) {
                    return false;
                }
                this._pages.add(0, page);
                this.initialPageIndex++;
                m136199t(page.getItemsBefore() == Integer.MIN_VALUE ? C41123b.m123969g(m136194o() - page.m136292b().size(), 0) : page.getItemsBefore());
                this.failedHintsByLoadType.remove(EnumC43196w.PREPEND);
            }
        } else {
            if (!this.pages.isEmpty()) {
                throw new IllegalStateException("cannot receive multiple init calls");
            }
            if (loadId != 0) {
                throw new IllegalStateException("init loadId must be the initial value, 0");
            }
            this._pages.add(page);
            this.initialPageIndex = 0;
            m136198s(page.getItemsAfter());
            m136199t(page.getItemsBefore());
        }
        return true;
    }

    /* renamed from: s */
    public final void m136198s(int i14) {
        if (i14 == Integer.MIN_VALUE) {
            i14 = 0;
        }
        this._placeholdersAfter = i14;
    }

    /* renamed from: t */
    public final void m136199t(int i14) {
        if (i14 == Integer.MIN_VALUE) {
            i14 = 0;
        }
        this._placeholdersBefore = i14;
    }

    @NotNull
    /* renamed from: u */
    public final AbstractC43159d0<Value> m136200u(@NotNull AbstractC43179n0.b.C89925b<Key, Value> c89925b, @NotNull EnumC43196w loadType) {
        Intrinsics.checkNotNullParameter(c89925b, "<this>");
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        int[] iArr = b.f172433a;
        int i14 = iArr[loadType.ordinal()];
        int size = 0;
        if (i14 != 1) {
            if (i14 == 2) {
                size = 0 - this.initialPageIndex;
            } else {
                if (i14 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                size = (this.pages.size() - this.initialPageIndex) - 1;
            }
        }
        List listM123518e = C41062e.m123518e(new TransformablePage(size, c89925b.m136292b()));
        int i15 = iArr[loadType.ordinal()];
        if (i15 == 1) {
            return AbstractC43159d0.b.INSTANCE.m136103c(listM123518e, m136194o(), m136193n(), this.sourceLoadStates.m136080d(), null);
        }
        if (i15 == 2) {
            return AbstractC43159d0.b.INSTANCE.m136102b(listM123518e, m136194o(), this.sourceLoadStates.m136080d(), null);
        }
        if (i15 == 3) {
            return AbstractC43159d0.b.INSTANCE.m136101a(listM123518e, m136193n(), this.sourceLoadStates.m136080d(), null);
        }
        throw new NoWhenBranchMatchedException();
    }

    public C43167h0(C43173k0 c43173k0) {
        this.config = c43173k0;
        ArrayList arrayList = new ArrayList();
        this._pages = arrayList;
        this.pages = arrayList;
        this.prependGenerationIdCh = C88751j.m278926b(-1, null, null, 6, null);
        this.appendGenerationIdCh = C88751j.m278926b(-1, null, null, 6, null);
        this.failedHintsByLoadType = new LinkedHashMap();
        C43155b0 c43155b0 = new C43155b0();
        c43155b0.m136079c(EnumC43196w.REFRESH, AbstractC43192u.Loading.f172642b);
        this.sourceLoadStates = c43155b0;
    }
}
