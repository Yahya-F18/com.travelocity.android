package kotlin.collections;

import com.expedia.account.presenter.Presenter;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: SlidingWindow.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001aO\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f0\u0007\"\u0004\b\u0000\u0010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"", "size", "step", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(II)V", "T", "", "iterator", "", "partialWindows", "reuseBuffer", "", "b", "(Ljava/util/Iterator;IIZZ)Ljava/util/Iterator;", "kotlin-stdlib"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class SlidingWindowKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: SlidingWindow.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00040\u0003H\u008a@"}, m122960d2 = {"<anonymous>", "", "T", "Lkotlin/sequences/SequenceScope;", ""}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "kotlin.collections.SlidingWindowKt$windowedIterator$1", m123675f = "SlidingWindow.kt", m123676l = {Presenter.FLAG_SKIP_ANIMATION_TIME, 40, 49, 55, 58}, m123677m = "invokeSuspend")
    /* renamed from: kotlin.collections.SlidingWindowKt$a */
    public static final class C41053a<T> extends RestrictedSuspendLambda implements Function2<SequenceScope<? super List<? extends T>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f160048d;

        /* renamed from: e */
        public Object f160049e;

        /* renamed from: f */
        public int f160050f;

        /* renamed from: g */
        public int f160051g;

        /* renamed from: h */
        public /* synthetic */ Object f160052h;

        /* renamed from: i */
        public final /* synthetic */ int f160053i;

        /* renamed from: j */
        public final /* synthetic */ int f160054j;

        /* renamed from: k */
        public final /* synthetic */ Iterator<T> f160055k;

        /* renamed from: l */
        public final /* synthetic */ boolean f160056l;

        /* renamed from: m */
        public final /* synthetic */ boolean f160057m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C41053a(int i14, int i15, Iterator<? extends T> it, boolean z14, boolean z15, Continuation<? super C41053a> continuation) {
            super(2, continuation);
            this.f160053i = i14;
            this.f160054j = i15;
            this.f160055k = it;
            this.f160056l = z14;
            this.f160057m = z15;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C41053a c41053a = new C41053a(this.f160053i, this.f160054j, this.f160055k, this.f160056l, this.f160057m, continuation);
            c41053a.f160052h = obj;
            return c41053a;
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0080  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00aa  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00ae  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x0130  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x0150  */
        /* JADX WARN: Removed duplicated region for block: B:87:0x00b8 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00a2 -> B:16:0x0055). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x0119 -> B:59:0x011c). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0147 -> B:72:0x014a). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instructions count: 360
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.SlidingWindowKt.C41053a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SequenceScope<? super List<? extends T>> sequenceScope, Continuation<? super Unit> continuation) {
            return ((C41053a) create(sequenceScope, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: a */
    public static final void m123398a(int i14, int i15) {
        String str;
        if (i14 <= 0 || i15 <= 0) {
            if (i14 != i15) {
                str = "Both size " + i14 + " and step " + i15 + " must be greater than zero.";
            } else {
                str = "size " + i14 + " must be greater than zero.";
            }
            throw new IllegalArgumentException(str.toString());
        }
    }

    @NotNull
    /* renamed from: b */
    public static final <T> Iterator<List<T>> m123399b(@NotNull Iterator<? extends T> iterator, int i14, int i15, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(iterator, "iterator");
        return !iterator.hasNext() ? EmptyIterator.f160019d : SequencesKt__SequenceBuilderKt.m130107a(new C41053a(i14, i15, iterator, z15, z14, null));
    }
}
