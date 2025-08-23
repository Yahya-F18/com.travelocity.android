package kotlin;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C7420w;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidFontLoader.android.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0003\u001a\n \r*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000e\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lc2/c;", "Lc2/k0;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lc2/m;", "font", "Landroid/graphics/Typeface;", "d", "(Lc2/m;)Landroid/graphics/Typeface;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lc2/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlin.jvm.PlatformType", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/content/Context;", "", "b", "Ljava/lang/Object;", "()Ljava/lang/Object;", "cacheKey", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c2.c */
/* loaded from: classes.dex */
public final class C7380c implements InterfaceC7397k0 {

    /* renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    public final Object cacheKey;

    /* compiled from: AndroidFontLoader.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.ui.text.font.AndroidFontLoader", m123675f = "AndroidFontLoader.android.kt", m123676l = {57, 58}, m123677m = "awaitLoad")
    /* renamed from: c2.c$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f38227d;

        /* renamed from: e */
        public Object f38228e;

        /* renamed from: f */
        public /* synthetic */ Object f38229f;

        /* renamed from: h */
        public int f38231h;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f38229f = obj;
            this.f38231h |= Integer.MIN_VALUE;
            return C7380c.this.mo31058c(null, this);
        }
    }

    public C7380c(@NotNull Context context) {
        this.context = context.getApplicationContext();
    }

    @Override // kotlin.InterfaceC7397k0
    /* renamed from: a, reason: from getter */
    public Object getCacheKey() {
        return this.cacheKey;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlin.InterfaceC7397k0
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo31058c(@org.jetbrains.annotations.NotNull kotlin.InterfaceC7400m r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super android.graphics.Typeface> r7) throws android.content.res.Resources.NotFoundException {
        /*
            r5 = this;
            boolean r0 = r7 instanceof kotlin.C7380c.a
            if (r0 == 0) goto L13
            r0 = r7
            c2.c$a r0 = (kotlin.C7380c.a) r0
            int r1 = r0.f38231h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f38231h = r1
            goto L18
        L13:
            c2.c$a r0 = new c2.c$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f38229f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f38231h
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r5 = r0.f38228e
            r6 = r5
            c2.m r6 = (kotlin.InterfaceC7400m) r6
            java.lang.Object r5 = r0.f38227d
            c2.c r5 = (kotlin.C7380c) r5
            kotlin.ResultKt.m122984b(r7)
            goto L5e
        L35:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3d:
            kotlin.ResultKt.m122984b(r7)
            return r7
        L41:
            kotlin.ResultKt.m122984b(r7)
            boolean r7 = r6 instanceof kotlin.AbstractC7378b
            if (r7 != 0) goto L84
            boolean r7 = r6 instanceof kotlin.ResourceFont
            if (r7 == 0) goto L6d
            r7 = r6
            c2.p0 r7 = (kotlin.ResourceFont) r7
            android.content.Context r2 = r5.context
            r0.f38227d = r5
            r0.f38228e = r6
            r0.f38231h = r3
            java.lang.Object r7 = kotlin.C7382d.m31062b(r7, r2, r0)
            if (r7 != r1) goto L5e
            return r1
        L5e:
            android.graphics.Typeface r7 = (android.graphics.Typeface) r7
            c2.p0 r6 = (kotlin.ResourceFont) r6
            c2.c0 r6 = r6.getVariationSettings()
            android.content.Context r5 = r5.context
            android.graphics.Typeface r5 = kotlin.C7405o0.m31133b(r7, r6, r5)
            return r5
        L6d:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r0 = "Unknown font type: "
            r7.append(r0)
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            r5.<init>(r6)
            throw r5
        L84:
            c2.b r6 = (kotlin.AbstractC7378b) r6
            r6.m31051d()
            r0.f38231h = r4
            r5 = 0
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C7380c.mo31058c(c2.m, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // kotlin.InterfaceC7397k0
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Typeface mo31057b(@NotNull InterfaceC7400m font) throws Resources.NotFoundException {
        Object objM122974b;
        Typeface typefaceM31063c;
        if (font instanceof AbstractC7378b) {
            ((AbstractC7378b) font).m31051d();
            throw null;
        }
        if (!(font instanceof ResourceFont)) {
            return null;
        }
        int loadingStrategy = font.getLoadingStrategy();
        C7420w.Companion companion = C7420w.INSTANCE;
        if (C7420w.m31176e(loadingStrategy, companion.m31180b())) {
            typefaceM31063c = C7382d.m31063c((ResourceFont) font, this.context);
        } else {
            if (!C7420w.m31176e(loadingStrategy, companion.m31181c())) {
                if (C7420w.m31176e(loadingStrategy, companion.m31179a())) {
                    throw new UnsupportedOperationException("Unsupported Async font load path");
                }
                throw new IllegalArgumentException("Unknown loading type " + ((Object) C7420w.m31178g(font.getLoadingStrategy())));
            }
            try {
                Result.Companion companion2 = Result.INSTANCE;
                objM122974b = Result.m122974b(C7382d.m31063c((ResourceFont) font, this.context));
            } catch (Throwable th4) {
                Result.Companion companion3 = Result.INSTANCE;
                objM122974b = Result.m122974b(ResultKt.m122983a(th4));
            }
            typefaceM31063c = (Typeface) (Result.m122979g(objM122974b) ? null : objM122974b);
        }
        return C7405o0.m31133b(typefaceM31063c, ((ResourceFont) font).getVariationSettings(), this.context);
    }
}
