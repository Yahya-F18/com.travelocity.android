package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p033b2.C5869b;
import p033b2.C5870c;
import p227f2.C26282t;
import p227f2.C26283u;

/* compiled from: FontListFontFamilyTypefaceAdapter.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0016\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ%\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000f\u0010\u0010JJ\u0010\u0014\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u001e\u0010\u0013\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0018\u001a\u00020\u000e8\u0002X\u0082\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000e0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR \u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000e0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010#\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006%"}, m122960d2 = {"Lc2/j;", "", "<init>", "()V", "Lc2/m;", "font", "Lc2/k0;", "platformFontLoader", "result", "", "forever", "", "e", "(Lc2/m;Lc2/k0;Ljava/lang/Object;Z)V", "Lc2/j$a;", "d", "(Lc2/m;Lc2/k0;)Lc2/j$a;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "block", "g", "(Lc2/m;Lc2/k0;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", "PermanentFailure", "Lb2/b;", "Lc2/j$b;", "b", "Lb2/b;", "resultCache", "Lb2/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lb2/c;", "permanentCache", "Lf2/u;", "Lf2/u;", "cacheLock", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c2.j */
/* loaded from: classes.dex */
public final class C7394j {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Object PermanentFailure = a.m31107b(null);

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C5869b<Key, a> resultCache = new C5869b<>(16);

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C5870c<Key, a> permanentCache = new C5870c<>(0, 1, null);

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C26283u cacheLock = C26282t.m78022a();

    /* compiled from: FontListFontFamilyTypefaceAdapter.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lc2/j$b;", "", "Lc2/m;", "font", "loaderKey", "<init>", "(Lc2/m;Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lc2/m;", "getFont", "()Lc2/m;", "b", "Ljava/lang/Object;", "getLoaderKey", "()Ljava/lang/Object;", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: c2.j$b, reason: from toString */
    public static final /* data */ class Key {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC7400m font;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Object loaderKey;

        public Key(@NotNull InterfaceC7400m interfaceC7400m, Object obj) {
            this.font = interfaceC7400m;
            this.loaderKey = obj;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Key)) {
                return false;
            }
            Key key = (Key) other;
            return Intrinsics.m123810e(this.font, key.font) && Intrinsics.m123810e(this.loaderKey, key.loaderKey);
        }

        public int hashCode() {
            int iHashCode = this.font.hashCode() * 31;
            Object obj = this.loaderKey;
            return iHashCode + (obj == null ? 0 : obj.hashCode());
        }

        @NotNull
        public String toString() {
            return "Key(font=" + this.font + ", loaderKey=" + this.loaderKey + ')';
        }
    }

    /* compiled from: FontListFontFamilyTypefaceAdapter.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.ui.text.font.AsyncTypefaceCache", m123675f = "FontListFontFamilyTypefaceAdapter.kt", m123676l = {398}, m123677m = "runCached")
    /* renamed from: c2.j$c */
    public static final class c extends ContinuationImpl {

        /* renamed from: d */
        public Object f38297d;

        /* renamed from: e */
        public Object f38298e;

        /* renamed from: f */
        public boolean f38299f;

        /* renamed from: g */
        public /* synthetic */ Object f38300g;

        /* renamed from: i */
        public int f38302i;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f38300g = obj;
            this.f38302i |= Integer.MIN_VALUE;
            return C7394j.this.m31105g(null, null, false, null, this);
        }
    }

    /* renamed from: f */
    public static /* synthetic */ void m31102f(C7394j c7394j, InterfaceC7400m interfaceC7400m, InterfaceC7397k0 interfaceC7397k0, Object obj, boolean z14, int i14, Object obj2) {
        if ((i14 & 8) != 0) {
            z14 = false;
        }
        c7394j.m31104e(interfaceC7400m, interfaceC7397k0, obj, z14);
    }

    /* renamed from: d */
    public final a m31103d(@NotNull InterfaceC7400m font, @NotNull InterfaceC7397k0 platformFontLoader) {
        a aVarM26505d;
        Key key = new Key(font, platformFontLoader.mo31056a());
        synchronized (this.cacheLock) {
            aVarM26505d = this.resultCache.m26505d(key);
            if (aVarM26505d == null) {
                aVarM26505d = this.permanentCache.m26513b(key);
            }
        }
        return aVarM26505d;
    }

    /* renamed from: e */
    public final void m31104e(@NotNull InterfaceC7400m font, @NotNull InterfaceC7397k0 platformFontLoader, Object result, boolean forever) {
        Key key = new Key(font, platformFontLoader.mo31056a());
        synchronized (this.cacheLock) {
            try {
                if (result == null) {
                    this.permanentCache.m26519h(key, a.m31106a(this.PermanentFailure));
                } else if (forever) {
                    this.permanentCache.m26519h(key, a.m31106a(a.m31107b(result)));
                } else {
                    this.resultCache.m26506e(key, a.m31106a(a.m31107b(result)));
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m31105g(@org.jetbrains.annotations.NotNull kotlin.InterfaceC7400m r6, @org.jetbrains.annotations.NotNull kotlin.InterfaceC7397k0 r7, boolean r8, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<java.lang.Object>, ? extends java.lang.Object> r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<java.lang.Object> r10) {
        /*
            r5 = this;
            boolean r0 = r10 instanceof kotlin.C7394j.c
            if (r0 == 0) goto L13
            r0 = r10
            c2.j$c r0 = (kotlin.C7394j.c) r0
            int r1 = r0.f38302i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f38302i = r1
            goto L18
        L13:
            c2.j$c r0 = new c2.j$c
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f38300g
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f38302i
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            boolean r8 = r0.f38299f
            java.lang.Object r5 = r0.f38298e
            c2.j$b r5 = (kotlin.C7394j.Key) r5
            java.lang.Object r6 = r0.f38297d
            c2.j r6 = (kotlin.C7394j) r6
            kotlin.ResultKt.m122984b(r10)
            r4 = r10
            r10 = r5
            r5 = r6
            r6 = r4
            goto L7d
        L37:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3f:
            kotlin.ResultKt.m122984b(r10)
            c2.j$b r10 = new c2.j$b
            java.lang.Object r7 = r7.mo31056a()
            r10.<init>(r6, r7)
            f2.u r6 = r5.cacheLock
            monitor-enter(r6)
            b2.b<c2.j$b, c2.j$a> r7 = r5.resultCache     // Catch: java.lang.Throwable -> L61
            java.lang.Object r7 = r7.m26505d(r10)     // Catch: java.lang.Throwable -> L61
            c2.j$a r7 = (kotlin.C7394j.a) r7     // Catch: java.lang.Throwable -> L61
            if (r7 != 0) goto L63
            b2.c<c2.j$b, c2.j$a> r7 = r5.permanentCache     // Catch: java.lang.Throwable -> L61
            java.lang.Object r7 = r7.m26513b(r10)     // Catch: java.lang.Throwable -> L61
            c2.j$a r7 = (kotlin.C7394j.a) r7     // Catch: java.lang.Throwable -> L61
            goto L63
        L61:
            r5 = move-exception
            goto Lb3
        L63:
            if (r7 == 0) goto L6b
            java.lang.Object r5 = r7.getResult()     // Catch: java.lang.Throwable -> L61
            monitor-exit(r6)
            return r5
        L6b:
            kotlin.Unit r7 = kotlin.Unit.f159932a     // Catch: java.lang.Throwable -> L61
            monitor-exit(r6)
            r0.f38297d = r5
            r0.f38298e = r10
            r0.f38299f = r8
            r0.f38302i = r3
            java.lang.Object r6 = r9.invoke(r0)
            if (r6 != r1) goto L7d
            return r1
        L7d:
            f2.u r7 = r5.cacheLock
            monitor-enter(r7)
            if (r6 != 0) goto L90
            b2.c<c2.j$b, c2.j$a> r8 = r5.permanentCache     // Catch: java.lang.Throwable -> L8e
            java.lang.Object r5 = r5.PermanentFailure     // Catch: java.lang.Throwable -> L8e
            c2.j$a r5 = kotlin.C7394j.a.m31106a(r5)     // Catch: java.lang.Throwable -> L8e
            r8.m26519h(r10, r5)     // Catch: java.lang.Throwable -> L8e
            goto Lad
        L8e:
            r5 = move-exception
            goto Lb1
        L90:
            if (r8 == 0) goto La0
            b2.c<c2.j$b, c2.j$a> r5 = r5.permanentCache     // Catch: java.lang.Throwable -> L8e
            java.lang.Object r8 = kotlin.C7394j.a.m31107b(r6)     // Catch: java.lang.Throwable -> L8e
            c2.j$a r8 = kotlin.C7394j.a.m31106a(r8)     // Catch: java.lang.Throwable -> L8e
            r5.m26519h(r10, r8)     // Catch: java.lang.Throwable -> L8e
            goto Lad
        La0:
            b2.b<c2.j$b, c2.j$a> r5 = r5.resultCache     // Catch: java.lang.Throwable -> L8e
            java.lang.Object r8 = kotlin.C7394j.a.m31107b(r6)     // Catch: java.lang.Throwable -> L8e
            c2.j$a r8 = kotlin.C7394j.a.m31106a(r8)     // Catch: java.lang.Throwable -> L8e
            r5.m26506e(r10, r8)     // Catch: java.lang.Throwable -> L8e
        Lad:
            kotlin.Unit r5 = kotlin.Unit.f159932a     // Catch: java.lang.Throwable -> L8e
            monitor-exit(r7)
            return r6
        Lb1:
            monitor-exit(r7)
            throw r5
        Lb3:
            monitor-exit(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C7394j.m31105g(c2.m, c2.k0, boolean, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* compiled from: FontListFontFamilyTypefaceAdapter.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0081@\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0015\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\u0088\u0001\u0002\u0092\u0001\u0004\u0018\u00010\u0001¨\u0006\u0016"}, m122960d2 = {"Lc2/j$a;", "", "result", "b", "(Ljava/lang/Object;)Ljava/lang/Object;", "", PhoneLaunchActivity.TAG, "(Ljava/lang/Object;)Ljava/lang/String;", "", "d", "(Ljava/lang/Object;)I", "other", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/Object;Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", "getResult", "()Ljava/lang/Object;", "e", "(Ljava/lang/Object;)Z", "isPermanentFailure", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @JvmInline
    /* renamed from: c2.j$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        public final Object result;

        public /* synthetic */ a(Object obj) {
            this.result = obj;
        }

        /* renamed from: a */
        public static final /* synthetic */ a m31106a(Object obj) {
            return new a(obj);
        }

        /* renamed from: c */
        public static boolean m31108c(Object obj, Object obj2) {
            return (obj2 instanceof a) && Intrinsics.m123810e(obj, ((a) obj2).getResult());
        }

        /* renamed from: d */
        public static int m31109d(Object obj) {
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        /* renamed from: e */
        public static final boolean m31110e(Object obj) {
            return obj == null;
        }

        /* renamed from: f */
        public static String m31111f(Object obj) {
            return "AsyncTypefaceResult(result=" + obj + ')';
        }

        public boolean equals(Object obj) {
            return m31108c(this.result, obj);
        }

        /* renamed from: g, reason: from getter */
        public final /* synthetic */ Object getResult() {
            return this.result;
        }

        public int hashCode() {
            return m31109d(this.result);
        }

        public String toString() {
            return m31111f(this.result);
        }

        @NotNull
        /* renamed from: b */
        public static Object m31107b(Object obj) {
            return obj;
        }
    }
}
