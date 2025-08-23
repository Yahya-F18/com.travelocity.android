package androidx.collection;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import io.ably.lib.transport.Defaults;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.jvm.internal.markers.KMutableSet;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;
import org.jetbrains.annotations.NotNull;
import p626u.C74597d;

/* compiled from: ScatterSet.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u001c\n\u0002\b\u0012\n\u0002\u0010#\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u00011B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00028\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0016\u001a\u00020\u00072\u0006\u0010\r\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u001a\u001a\u00020\u00132\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001c\u001a\u00020\u00132\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001e\u0010\u001e\u001a\u00020\u00072\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0086\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001e\u0010 \u001a\u00020\u00072\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086\u0002¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\u00132\u0006\u0010\r\u001a\u00028\u0000¢\u0006\u0004\b\"\u0010\u0015J\u0018\u0010#\u001a\u00020\u00072\u0006\u0010\r\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b#\u0010\u0017J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u0003H\u0001¢\u0006\u0004\b%\u0010\u0006J\r\u0010&\u001a\u00020\u0007¢\u0006\u0004\b&\u0010\fJ\u000f\u0010'\u001a\u00020\u0007H\u0000¢\u0006\u0004\b'\u0010\fJ\u000f\u0010(\u001a\u00020\u0007H\u0000¢\u0006\u0004\b(\u0010\fJ\u0017\u0010*\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u0003H\u0000¢\u0006\u0004\b*\u0010\u0006J\u0013\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000+¢\u0006\u0004\b,\u0010-R\u0016\u00100\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/¨\u00062"}, m122960d2 = {"Landroidx/collection/o0;", "E", "Landroidx/collection/y0;", "", "initialCapacity", "<init>", "(I)V", "", "s", "capacity", "r", "q", "()V", ModuleResponse.JSON_PROPERTY_ELEMENT, "o", "(Ljava/lang/Object;)I", "hash1", "p", "(I)I", "", "h", "(Ljava/lang/Object;)Z", "w", "(Ljava/lang/Object;)V", "", "elements", "j", "(Ljava/lang/Iterable;)Z", "i", "(Landroidx/collection/y0;)Z", Defaults.ABLY_VERSION_PARAM, "(Ljava/lang/Iterable;)V", "u", "(Landroidx/collection/y0;)V", "x", "t", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "y", "m", "k", "n", "newCapacity", "z", "", "l", "()Ljava/util/Set;", "e", "I", "growthLimit", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "collection"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.collection.o0 */
/* loaded from: classes.dex */
public final class C1770o0<E> extends AbstractC1790y0<E> {

    /* renamed from: e, reason: from kotlin metadata */
    public int growthLimit;

    /* compiled from: ScatterSet.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010)\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\f0\u0001R\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0014\u0010\tJ\u001d\u0010\u0015\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016¢\u0006\u0004\b\u0015\u0010\rJ\u001d\u0010\u0016\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016¢\u0006\u0004\b\u0016\u0010\r¨\u0006\u0017"}, m122960d2 = {"Landroidx/collection/o0$a;", "Landroidx/collection/y0$a;", "Landroidx/collection/y0;", "", "<init>", "(Landroidx/collection/o0;)V", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "add", "(Ljava/lang/Object;)Z", "", "elements", "addAll", "(Ljava/util/Collection;)Z", "", "clear", "()V", "", "iterator", "()Ljava/util/Iterator;", "remove", "retainAll", "removeAll", "collection"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.collection.o0$a */
    public final class a extends AbstractC1790y0<E>.a implements Set<E>, KMutableSet {

        /* compiled from: ScatterSet.kt */
        @Metadata(m122959d1 = {"\u0000)\n\u0000\n\u0002\u0010)\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010(\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"androidx/collection/o0$a$a", "", "", "hasNext", "()Z", "next", "()Ljava/lang/Object;", "", "remove", "()V", "", "d", "I", "getCurrent", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)V", "current", "", "e", "Ljava/util/Iterator;", "getIterator", "()Ljava/util/Iterator;", "iterator", "collection"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.collection.o0$a$a, reason: collision with other inner class name */
        public static final class C89064a implements Iterator<E>, KMutableIterator {

            /* renamed from: d, reason: from kotlin metadata */
            public int current = -1;

            /* renamed from: e, reason: from kotlin metadata */
            @NotNull
            public final Iterator<E> iterator;

            /* renamed from: f */
            public final /* synthetic */ C1770o0<E> f8558f;

            /* compiled from: ScatterSet.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@"}, m122960d2 = {"<anonymous>", "", "E", "Lkotlin/sequences/SequenceScope;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "androidx.collection.MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1", m123675f = "ScatterSet.kt", m123676l = {1057}, m123677m = "invokeSuspend")
            @SourceDebugExtension
            /* renamed from: androidx.collection.o0$a$a$a, reason: collision with other inner class name */
            public static final class C89065a extends RestrictedSuspendLambda implements Function2<SequenceScope<? super E>, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public Object f8559d;

                /* renamed from: e */
                public Object f8560e;

                /* renamed from: f */
                public Object f8561f;

                /* renamed from: g */
                public int f8562g;

                /* renamed from: h */
                public int f8563h;

                /* renamed from: i */
                public int f8564i;

                /* renamed from: j */
                public int f8565j;

                /* renamed from: k */
                public long f8566k;

                /* renamed from: l */
                public int f8567l;

                /* renamed from: m */
                public /* synthetic */ Object f8568m;

                /* renamed from: n */
                public final /* synthetic */ C1770o0<E> f8569n;

                /* renamed from: o */
                public final /* synthetic */ C89064a f8570o;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89065a(C1770o0 c1770o0, C89064a c89064a, Continuation continuation) {
                    super(2, continuation);
                    this.f8569n = c1770o0;
                    this.f8570o = c89064a;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    C89065a c89065a = new C89065a(this.f8569n, this.f8570o, continuation);
                    c89065a.f8568m = obj;
                    return c89065a;
                }

                /* JADX WARN: Removed duplicated region for block: B:13:0x0059  */
                /* JADX WARN: Removed duplicated region for block: B:15:0x006f  */
                /* JADX WARN: Removed duplicated region for block: B:21:0x00a0  */
                /* JADX WARN: Removed duplicated region for block: B:24:0x00ab  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0057 -> B:23:0x00a9). Please report as a decompilation issue!!! */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0059 -> B:14:0x006d). Please report as a decompilation issue!!! */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0076 -> B:20:0x009d). Please report as a decompilation issue!!! */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x009a -> B:20:0x009d). Please report as a decompilation issue!!! */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r22) {
                    /*
                        r21 = this;
                        r0 = r21
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.f8567l
                        r4 = 8
                        r5 = 1
                        if (r2 == 0) goto L36
                        if (r2 != r5) goto L2e
                        int r2 = r0.f8565j
                        int r6 = r0.f8564i
                        long r7 = r0.f8566k
                        int r9 = r0.f8563h
                        int r10 = r0.f8562g
                        java.lang.Object r11 = r0.f8561f
                        long[] r11 = (long[]) r11
                        java.lang.Object r12 = r0.f8560e
                        androidx.collection.o0 r12 = (androidx.collection.C1770o0) r12
                        java.lang.Object r13 = r0.f8559d
                        androidx.collection.o0$a$a r13 = (androidx.collection.C1770o0.a.C89064a) r13
                        java.lang.Object r14 = r0.f8568m
                        kotlin.sequences.SequenceScope r14 = (kotlin.sequences.SequenceScope) r14
                        kotlin.ResultKt.m122984b(r22)
                        goto L9d
                    L2e:
                        java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                        java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                        r0.<init>(r1)
                        throw r0
                    L36:
                        kotlin.ResultKt.m122984b(r22)
                        java.lang.Object r2 = r0.f8568m
                        kotlin.sequences.SequenceScope r2 = (kotlin.sequences.SequenceScope) r2
                        androidx.collection.o0<E> r6 = r0.f8569n
                        androidx.collection.o0$a$a r7 = r0.f8570o
                        long[] r8 = r6.metadata
                        int r9 = r8.length
                        int r9 = r9 + (-2)
                        if (r9 < 0) goto Lae
                        r10 = 0
                    L49:
                        r11 = r8[r10]
                        long r13 = ~r11
                        r15 = 7
                        long r13 = r13 << r15
                        long r13 = r13 & r11
                        r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                        long r13 = r13 & r15
                        int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
                        if (r13 == 0) goto La9
                        int r13 = r10 - r9
                        int r13 = ~r13
                        int r13 = r13 >>> 31
                        int r13 = 8 - r13
                        r14 = r10
                        r10 = r9
                        r9 = r14
                        r14 = r2
                        r2 = 0
                        r19 = r11
                        r12 = r6
                        r11 = r8
                        r6 = r13
                        r13 = r7
                        r7 = r19
                    L6d:
                        if (r2 >= r6) goto La0
                        r15 = 255(0xff, double:1.26E-321)
                        long r15 = r15 & r7
                        r17 = 128(0x80, double:6.32E-322)
                        int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
                        if (r15 >= 0) goto L9d
                        int r15 = r9 << 3
                        int r15 = r15 + r2
                        r13.m6204a(r15)
                        java.lang.Object[] r3 = r12.elements
                        r3 = r3[r15]
                        r0.f8568m = r14
                        r0.f8559d = r13
                        r0.f8560e = r12
                        r0.f8561f = r11
                        r0.f8562g = r10
                        r0.f8563h = r9
                        r0.f8566k = r7
                        r0.f8564i = r6
                        r0.f8565j = r2
                        r0.f8567l = r5
                        java.lang.Object r3 = r14.mo130104d(r3, r0)
                        if (r3 != r1) goto L9d
                        return r1
                    L9d:
                        long r7 = r7 >> r4
                        int r2 = r2 + r5
                        goto L6d
                    La0:
                        if (r6 != r4) goto Lae
                        r2 = r10
                        r10 = r9
                        r9 = r2
                        r8 = r11
                        r6 = r12
                        r7 = r13
                        r2 = r14
                    La9:
                        if (r10 == r9) goto Lae
                        int r10 = r10 + 1
                        goto L49
                    Lae:
                        kotlin.Unit r0 = kotlin.Unit.f159932a
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.collection.C1770o0.a.C89064a.C89065a.invokeSuspend(java.lang.Object):java.lang.Object");
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(@NotNull SequenceScope<? super E> sequenceScope, Continuation<? super Unit> continuation) {
                    return ((C89065a) create(sequenceScope, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            public C89064a(C1770o0<E> c1770o0) {
                this.f8558f = c1770o0;
                this.iterator = SequencesKt__SequenceBuilderKt.m130107a(new C89065a(c1770o0, this, null));
            }

            /* renamed from: a */
            public final void m6204a(int i14) {
                this.current = i14;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.iterator.hasNext();
            }

            @Override // java.util.Iterator
            public E next() {
                return this.iterator.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                int i14 = this.current;
                if (i14 != -1) {
                    this.f8558f.m6202y(i14);
                    this.current = -1;
                }
            }
        }

        public a() {
            super();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(E element) {
            return C1770o0.this.m6185h(element);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(@NotNull Collection<? extends E> elements) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            return C1770o0.this.m6187j(elements);
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            C1770o0.this.m6190m();
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        @NotNull
        public Iterator<E> iterator() {
            return new C89064a(C1770o0.this);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object element) {
            return C1770o0.this.m6201x(element);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(@NotNull Collection<? extends Object> elements) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            int iM6296c = C1770o0.this.get_size();
            Iterator<? extends Object> it = elements.iterator();
            while (it.hasNext()) {
                C1770o0.this.m6197t(it.next());
            }
            return iM6296c != C1770o0.this.get_size();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(@NotNull Collection<? extends Object> elements) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            C1770o0<E> c1770o0 = C1770o0.this;
            long[] jArr = c1770o0.metadata;
            int length = jArr.length - 2;
            if (length < 0) {
                return false;
            }
            int i14 = 0;
            boolean z14 = false;
            while (true) {
                long j14 = jArr[i14];
                if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i15 = 8 - ((~(i14 - length)) >>> 31);
                    for (int i16 = 0; i16 < i15; i16++) {
                        if ((255 & j14) < 128) {
                            int i17 = (i14 << 3) + i16;
                            if (!elements.contains(c1770o0.elements[i17])) {
                                c1770o0.m6202y(i17);
                                z14 = true;
                            }
                        }
                        j14 >>= 8;
                    }
                    if (i15 != 8) {
                        return z14;
                    }
                }
                if (i14 == length) {
                    return z14;
                }
                i14++;
            }
        }
    }

    public C1770o0() {
        this(0, 1, null);
    }

    /* renamed from: h */
    public final boolean m6185h(E element) {
        int iM6296c = get_size();
        this.elements[m6192o(element)] = element;
        return get_size() != iM6296c;
    }

    /* renamed from: i */
    public final boolean m6186i(@NotNull AbstractC1790y0<E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        int iM6296c = get_size();
        m6198u(elements);
        return iM6296c != get_size();
    }

    /* renamed from: j */
    public final boolean m6187j(@NotNull Iterable<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        int iM6296c = get_size();
        m6199v(elements);
        return iM6296c != get_size();
    }

    /* renamed from: k */
    public final void m6188k() {
        if (this._capacity <= 8 || Long.compareUnsigned(ULong.m123039b(ULong.m123039b(this._size) * 32), ULong.m123039b(ULong.m123039b(this._capacity) * 25)) > 0) {
            m6203z(C1788x0.m6278e(this._capacity));
        } else {
            m6191n();
        }
    }

    @NotNull
    /* renamed from: l */
    public final Set<E> m6189l() {
        return new a();
    }

    /* renamed from: m */
    public final void m6190m() {
        this._size = 0;
        long[] jArr = this.metadata;
        if (jArr != C1788x0.f8623a) {
            ArraysKt___ArraysJvmKt.m123167y(jArr, -9187201950435737472L, 0, 0, 6, null);
            long[] jArr2 = this.metadata;
            int i14 = this._capacity;
            int i15 = i14 >> 3;
            long j14 = 255 << ((i14 & 7) << 3);
            jArr2[i15] = (jArr2[i15] & (~j14)) | j14;
        }
        ArraysKt___ArraysJvmKt.m123164v(this.elements, null, 0, this._capacity);
        m6194q();
    }

    /* renamed from: n */
    public final void m6191n() {
        long[] jArr = this.metadata;
        int i14 = this._capacity;
        Object[] objArr = this.elements;
        C1788x0.m6274a(jArr, i14);
        int iM6275b = -1;
        int i15 = 0;
        while (i15 != i14) {
            int i16 = i15 >> 3;
            int i17 = (i15 & 7) << 3;
            long j14 = (jArr[i16] >> i17) & 255;
            if (j14 == 128) {
                iM6275b = i15;
                i15++;
            } else {
                if (j14 == 254) {
                    Object obj = objArr[i15];
                    int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                    int i18 = (iHashCode ^ (iHashCode << 16)) >>> 7;
                    int iM6193p = m6193p(i18);
                    int i19 = i18 & i14;
                    if (((iM6193p - i19) & i14) / 8 == ((i15 - i19) & i14) / 8) {
                        jArr[i16] = ((r9 & 127) << i17) | ((~(255 << i17)) & jArr[i16]);
                        jArr[ArraysKt___ArraysKt.m123249c0(jArr)] = (jArr[0] & 72057594037927935L) | Long.MIN_VALUE;
                    } else {
                        int i24 = iM6193p >> 3;
                        long j15 = jArr[i24];
                        int i25 = (iM6193p & 7) << 3;
                        if (((j15 >> i25) & 255) == 128) {
                            jArr[i24] = ((r9 & 127) << i25) | (j15 & (~(255 << i25)));
                            jArr[i16] = (jArr[i16] & (~(255 << i17))) | (128 << i17);
                            objArr[iM6193p] = objArr[i15];
                            objArr[i15] = null;
                            iM6275b = i15;
                        } else {
                            jArr[i24] = ((r9 & 127) << i25) | (j15 & (~(255 << i25)));
                            if (iM6275b == -1) {
                                iM6275b = C1788x0.m6275b(jArr, i15 + 1, i14);
                            }
                            objArr[iM6275b] = objArr[iM6193p];
                            objArr[iM6193p] = objArr[i15];
                            objArr[i15] = objArr[iM6275b];
                            i15--;
                        }
                        jArr[ArraysKt___ArraysKt.m123249c0(jArr)] = (jArr[0] & 72057594037927935L) | Long.MIN_VALUE;
                    }
                }
                i15++;
            }
        }
        m6194q();
    }

    /* renamed from: o */
    public final int m6192o(E element) {
        int iHashCode = (element != null ? element.hashCode() : 0) * (-862048943);
        int i14 = iHashCode ^ (iHashCode << 16);
        int i15 = i14 >>> 7;
        int i16 = i14 & 127;
        int i17 = this._capacity;
        int i18 = i15 & i17;
        int i19 = 0;
        while (true) {
            long[] jArr = this.metadata;
            int i24 = i18 >> 3;
            int i25 = (i18 & 7) << 3;
            long j14 = ((jArr[i24 + 1] << (64 - i25)) & ((-i25) >> 63)) | (jArr[i24] >>> i25);
            long j15 = i16;
            int i26 = i16;
            long j16 = j14 ^ (j15 * 72340172838076673L);
            for (long j17 = (~j16) & (j16 - 72340172838076673L) & (-9187201950435737472L); j17 != 0; j17 &= j17 - 1) {
                int iNumberOfTrailingZeros = (i18 + (Long.numberOfTrailingZeros(j17) >> 3)) & i17;
                if (Intrinsics.m123810e(this.elements[iNumberOfTrailingZeros], element)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j14) << 6) & j14 & (-9187201950435737472L)) != 0) {
                int iM6193p = m6193p(i15);
                if (this.growthLimit == 0 && ((this.metadata[iM6193p >> 3] >> ((iM6193p & 7) << 3)) & 255) != 254) {
                    m6188k();
                    iM6193p = m6193p(i15);
                }
                this._size++;
                int i27 = this.growthLimit;
                long[] jArr2 = this.metadata;
                int i28 = iM6193p >> 3;
                long j18 = jArr2[i28];
                int i29 = (iM6193p & 7) << 3;
                this.growthLimit = i27 - (((j18 >> i29) & 255) == 128 ? 1 : 0);
                int i34 = this._capacity;
                long j19 = ((~(255 << i29)) & j18) | (j15 << i29);
                jArr2[i28] = j19;
                jArr2[(((iM6193p - 7) & i34) + (i34 & 7)) >> 3] = j19;
                return iM6193p;
            }
            i19 += 8;
            i18 = (i18 + i19) & i17;
            i16 = i26;
        }
    }

    /* renamed from: p */
    public final int m6193p(int hash1) {
        int i14 = this._capacity;
        int i15 = hash1 & i14;
        int i16 = 0;
        while (true) {
            long[] jArr = this.metadata;
            int i17 = i15 >> 3;
            int i18 = (i15 & 7) << 3;
            long j14 = ((jArr[i17 + 1] << (64 - i18)) & ((-i18) >> 63)) | (jArr[i17] >>> i18);
            long j15 = j14 & ((~j14) << 7) & (-9187201950435737472L);
            if (j15 != 0) {
                return (i15 + (Long.numberOfTrailingZeros(j15) >> 3)) & i14;
            }
            i16 += 8;
            i15 = (i15 + i16) & i14;
        }
    }

    /* renamed from: q */
    public final void m6194q() {
        this.growthLimit = C1788x0.m6276c(get_capacity()) - this._size;
    }

    /* renamed from: r */
    public final void m6195r(int capacity) {
        long[] jArr;
        if (capacity == 0) {
            jArr = C1788x0.f8623a;
        } else {
            long[] jArr2 = new long[((capacity + 15) & (-8)) >> 3];
            ArraysKt___ArraysJvmKt.m123167y(jArr2, -9187201950435737472L, 0, 0, 6, null);
            jArr = jArr2;
        }
        this.metadata = jArr;
        int i14 = capacity >> 3;
        long j14 = 255 << ((capacity & 7) << 3);
        jArr[i14] = (jArr[i14] & (~j14)) | j14;
        m6194q();
    }

    /* renamed from: s */
    public final void m6196s(int initialCapacity) {
        int iMax = initialCapacity > 0 ? Math.max(7, C1788x0.m6279f(initialCapacity)) : 0;
        this._capacity = iMax;
        m6195r(iMax);
        this.elements = new Object[iMax];
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0068, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x006a, code lost:
    
        r10 = -1;
     */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m6197t(E r14) {
        /*
            r13 = this;
            r0 = 0
            if (r14 == 0) goto L8
            int r1 = r14.hashCode()
            goto L9
        L8:
            r1 = r0
        L9:
            r2 = -862048943(0xffffffffcc9e2d51, float:-8.2930312E7)
            int r1 = r1 * r2
            int r2 = r1 << 16
            r1 = r1 ^ r2
            r2 = r1 & 127(0x7f, float:1.78E-43)
            int r3 = r13._capacity
            int r1 = r1 >>> 7
        L16:
            r1 = r1 & r3
            long[] r4 = r13.metadata
            int r5 = r1 >> 3
            r6 = r1 & 7
            int r6 = r6 << 3
            r7 = r4[r5]
            long r7 = r7 >>> r6
            int r5 = r5 + 1
            r4 = r4[r5]
            int r9 = 64 - r6
            long r4 = r4 << r9
            long r9 = (long) r6
            long r9 = -r9
            r6 = 63
            long r9 = r9 >> r6
            long r4 = r4 & r9
            long r4 = r4 | r7
            long r6 = (long) r2
            r8 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r6 = r6 * r8
            long r6 = r6 ^ r4
            long r8 = r6 - r8
            long r6 = ~r6
            long r6 = r6 & r8
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
        L42:
            r10 = 0
            int r12 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r12 == 0) goto L61
            int r10 = java.lang.Long.numberOfTrailingZeros(r6)
            int r10 = r10 >> 3
            int r10 = r10 + r1
            r10 = r10 & r3
            java.lang.Object[] r11 = r13.elements
            r11 = r11[r10]
            boolean r11 = kotlin.jvm.internal.Intrinsics.m123810e(r11, r14)
            if (r11 == 0) goto L5b
            goto L6b
        L5b:
            r10 = 1
            long r10 = r6 - r10
            long r6 = r6 & r10
            goto L42
        L61:
            long r6 = ~r4
            r12 = 6
            long r6 = r6 << r12
            long r4 = r4 & r6
            long r4 = r4 & r8
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 == 0) goto L71
            r10 = -1
        L6b:
            if (r10 < 0) goto L70
            r13.m6202y(r10)
        L70:
            return
        L71:
            int r0 = r0 + 8
            int r1 = r1 + r0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.C1770o0.m6197t(java.lang.Object):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: u */
    public final void m6198u(@NotNull AbstractC1790y0<E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Object[] objArr = elements.elements;
        long[] jArr = elements.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i14 = 0;
        while (true) {
            long j14 = jArr[i14];
            if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i15 = 8 - ((~(i14 - length)) >>> 31);
                for (int i16 = 0; i16 < i15; i16++) {
                    if ((255 & j14) < 128) {
                        m6200w(objArr[(i14 << 3) + i16]);
                    }
                    j14 >>= 8;
                }
                if (i15 != 8) {
                    return;
                }
            }
            if (i14 == length) {
                return;
            } else {
                i14++;
            }
        }
    }

    /* renamed from: v */
    public final void m6199v(@NotNull Iterable<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Iterator<? extends E> it = elements.iterator();
        while (it.hasNext()) {
            m6200w(it.next());
        }
    }

    /* renamed from: w */
    public final void m6200w(E element) {
        this.elements[m6192o(element)] = element;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x006d, code lost:
    
        if (((r7 & ((~r7) << 6)) & (-9187201950435737472L)) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x006f, code lost:
    
        r11 = -1;
     */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m6201x(E r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = 0
            if (r1 == 0) goto Lc
            int r3 = r1.hashCode()
            goto Ld
        Lc:
            r3 = r2
        Ld:
            r4 = -862048943(0xffffffffcc9e2d51, float:-8.2930312E7)
            int r3 = r3 * r4
            int r4 = r3 << 16
            r3 = r3 ^ r4
            r4 = r3 & 127(0x7f, float:1.78E-43)
            int r5 = r0._capacity
            int r3 = r3 >>> 7
            r3 = r3 & r5
            r6 = r2
        L1c:
            long[] r7 = r0.metadata
            int r8 = r3 >> 3
            r9 = r3 & 7
            int r9 = r9 << 3
            r10 = r7[r8]
            long r10 = r10 >>> r9
            r12 = 1
            int r8 = r8 + r12
            r7 = r7[r8]
            int r13 = 64 - r9
            long r7 = r7 << r13
            long r13 = (long) r9
            long r13 = -r13
            r9 = 63
            long r13 = r13 >> r9
            long r7 = r7 & r13
            long r7 = r7 | r10
            long r9 = (long) r4
            r13 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r9 = r9 * r13
            long r9 = r9 ^ r7
            long r13 = r9 - r13
            long r9 = ~r9
            long r9 = r9 & r13
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r13
        L47:
            r15 = 0
            int r11 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r11 == 0) goto L66
            int r11 = java.lang.Long.numberOfTrailingZeros(r9)
            int r11 = r11 >> 3
            int r11 = r11 + r3
            r11 = r11 & r5
            java.lang.Object[] r15 = r0.elements
            r15 = r15[r11]
            boolean r15 = kotlin.jvm.internal.Intrinsics.m123810e(r15, r1)
            if (r15 == 0) goto L60
            goto L70
        L60:
            r15 = 1
            long r15 = r9 - r15
            long r9 = r9 & r15
            goto L47
        L66:
            long r9 = ~r7
            r11 = 6
            long r9 = r9 << r11
            long r7 = r7 & r9
            long r7 = r7 & r13
            int r7 = (r7 > r15 ? 1 : (r7 == r15 ? 0 : -1))
            if (r7 == 0) goto L79
            r11 = -1
        L70:
            if (r11 < 0) goto L73
            r2 = r12
        L73:
            if (r2 == 0) goto L78
            r0.m6202y(r11)
        L78:
            return r2
        L79:
            int r6 = r6 + 8
            int r3 = r3 + r6
            r3 = r3 & r5
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.C1770o0.m6201x(java.lang.Object):boolean");
    }

    @PublishedApi
    /* renamed from: y */
    public final void m6202y(int index) {
        this._size--;
        long[] jArr = this.metadata;
        int i14 = this._capacity;
        int i15 = index >> 3;
        int i16 = (index & 7) << 3;
        long j14 = (jArr[i15] & (~(255 << i16))) | (254 << i16);
        jArr[i15] = j14;
        jArr[(((index - 7) & i14) + (i14 & 7)) >> 3] = j14;
        this.elements[index] = null;
    }

    /* renamed from: z */
    public final void m6203z(int newCapacity) {
        long[] jArr = this.metadata;
        Object[] objArr = this.elements;
        int i14 = this._capacity;
        m6196s(newCapacity);
        long[] jArr2 = this.metadata;
        Object[] objArr2 = this.elements;
        int i15 = this._capacity;
        for (int i16 = 0; i16 < i14; i16++) {
            if (((jArr[i16 >> 3] >> ((i16 & 7) << 3)) & 255) < 128) {
                Object obj = objArr[i16];
                int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                int i17 = iHashCode ^ (iHashCode << 16);
                int iM6193p = m6193p(i17 >>> 7);
                long j14 = i17 & 127;
                int i18 = iM6193p >> 3;
                int i19 = (iM6193p & 7) << 3;
                long j15 = (jArr2[i18] & (~(255 << i19))) | (j14 << i19);
                jArr2[i18] = j15;
                jArr2[(((iM6193p - 7) & i15) + (i15 & 7)) >> 3] = j15;
                objArr2[iM6193p] = obj;
            }
        }
    }

    public C1770o0(int i14) {
        super(null);
        if (!(i14 >= 0)) {
            C74597d.m234685a("Capacity must be a positive value.");
        }
        m6196s(C1788x0.m6280g(i14));
    }

    public /* synthetic */ C1770o0(int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 6 : i14);
    }
}
