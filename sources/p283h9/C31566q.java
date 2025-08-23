package p283h9;

import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Size;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.io.IOException;
import java.nio.ByteBuffer;
import ju3.C38171b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.BufferedSource;
import okio.Okio;
import okio.Path;
import org.jetbrains.annotations.NotNull;
import p265g9.InterfaceC29139e;
import p283h9.AbstractC31567r;
import p283h9.InterfaceC31556g;
import p340j9.C36281l;
import p469o9.C57176g;
import p469o9.C57182m;
import p509p9.C59709b;
import p568r9.InterfaceC63879a;
import p615t9.C71909g;
import xv3.InterfaceC84103o0;

/* compiled from: ImageDecoderDecoder.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000bB#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u000b\u001a\u00020\nH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001f"}, m122960d2 = {"Lh9/q;", "Lh9/g;", "Lh9/r;", "source", "Lo9/m;", UrlParamsAndKeys.optionsParam, "", "enforceMinimumFrameDelay", "<init>", "(Lh9/r;Lo9/m;Z)V", "Lh9/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k", "(Lh9/r;)Lh9/r;", "Landroid/graphics/ImageDecoder$Source;", "i", "(Lh9/r;)Landroid/graphics/ImageDecoder$Source;", "Landroid/graphics/ImageDecoder;", "", "h", "(Landroid/graphics/ImageDecoder;)V", "Landroid/graphics/drawable/Drawable;", "baseDrawable", "j", "(Landroid/graphics/drawable/Drawable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lh9/r;", "b", "Lo9/m;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "coil-gif_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: h9.q */
/* loaded from: classes12.dex */
public final class C31566q implements InterfaceC31556g {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC31567r source;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C57182m options;

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean enforceMinimumFrameDelay;

    /* compiled from: ImageDecoderDecoder.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "coil.decode.ImageDecoderDecoder", m123675f = "ImageDecoderDecoder.kt", m123676l = {50, 90}, m123677m = "decode")
    /* renamed from: h9.q$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public Object f118567d;

        /* renamed from: e */
        public Object f118568e;

        /* renamed from: f */
        public /* synthetic */ Object f118569f;

        /* renamed from: h */
        public int f118571h;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f118569f = obj;
            this.f118571h |= Integer.MIN_VALUE;
            return C31566q.this.mo93737a(this);
        }
    }

    /* compiled from: ImageDecoderDecoder.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroid/graphics/drawable/Drawable;", "g", "()Landroid/graphics/drawable/Drawable;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: h9.q$c */
    public static final class c extends Lambda implements Function0<Drawable> {

        /* renamed from: e */
        public final /* synthetic */ Ref.BooleanRef f118573e;

        /* compiled from: ImageDecoder.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"Landroid/graphics/ImageDecoder;", "decoder", "Landroid/graphics/ImageDecoder$ImageInfo;", "info", "Landroid/graphics/ImageDecoder$Source;", "source", "", "onHeaderDecoded", "(Landroid/graphics/ImageDecoder;Landroid/graphics/ImageDecoder$ImageInfo;Landroid/graphics/ImageDecoder$Source;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: h9.q$c$a */
        public static final class a implements ImageDecoder.OnHeaderDecodedListener {

            /* renamed from: a */
            public final /* synthetic */ Ref.ObjectRef f118574a;

            /* renamed from: b */
            public final /* synthetic */ C31566q f118575b;

            /* renamed from: c */
            public final /* synthetic */ Ref.BooleanRef f118576c;

            public a(Ref.ObjectRef objectRef, C31566q c31566q, Ref.BooleanRef booleanRef) {
                this.f118574a = objectRef;
                this.f118575b = c31566q;
                this.f118576c = booleanRef;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
            public final void onHeaderDecoded(@NotNull ImageDecoder decoder, @NotNull ImageDecoder.ImageInfo info, @NotNull ImageDecoder.Source source) {
                Intrinsics.checkNotNullParameter(decoder, "decoder");
                Intrinsics.checkNotNullParameter(info, "info");
                Intrinsics.checkNotNullParameter(source, "source");
                this.f118574a.f160328d = decoder;
                Size size = info.getSize();
                int width = size.getWidth();
                int height = size.getHeight();
                p509p9.Size size2 = this.f118575b.options.getSize();
                int iM224447g = C59709b.m186674b(size2) ? width : C71909g.m224447g(size2.m186681d(), this.f118575b.options.getScale());
                p509p9.Size size3 = this.f118575b.options.getSize();
                int iM224447g2 = C59709b.m186674b(size3) ? height : C71909g.m224447g(size3.m186680c(), this.f118575b.options.getScale());
                if (width > 0 && height > 0 && (width != iM224447g || height != iM224447g2)) {
                    double dM93750c = C31555f.m93750c(width, height, iM224447g, iM224447g2, this.f118575b.options.getScale());
                    Ref.BooleanRef booleanRef = this.f118576c;
                    boolean z14 = dM93750c < 1.0d;
                    booleanRef.f160321d = z14;
                    if (z14 || !this.f118575b.options.getAllowInexactSize()) {
                        decoder.setTargetSize(C38171b.m114354c(width * dM93750c), C38171b.m114354c(dM93750c * height));
                    }
                }
                this.f118575b.m93781h(decoder);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Ref.BooleanRef booleanRef) {
            super(0);
            this.f118573e = booleanRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Drawable invoke() throws IOException {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            C31566q c31566q = C31566q.this;
            AbstractC31567r abstractC31567rM93784k = c31566q.m93784k(c31566q.source);
            try {
                Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(C31566q.this.m93782i(abstractC31567rM93784k), new a(objectRef, C31566q.this, this.f118573e));
                Intrinsics.checkNotNullExpressionValue(drawableDecodeDrawable, "crossinline action: Imag…ction(info, source)\n    }");
                return drawableDecodeDrawable;
            } finally {
                ImageDecoder imageDecoder = (ImageDecoder) objectRef.f160328d;
                if (imageDecoder != null) {
                    imageDecoder.close();
                }
                abstractC31567rM93784k.close();
            }
        }
    }

    /* compiled from: ImageDecoderDecoder.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "coil.decode.ImageDecoderDecoder", m123675f = "ImageDecoderDecoder.kt", m123676l = {158}, m123677m = "wrapDrawable")
    /* renamed from: h9.q$d */
    public static final class d extends ContinuationImpl {

        /* renamed from: d */
        public Object f118577d;

        /* renamed from: e */
        public Object f118578e;

        /* renamed from: f */
        public /* synthetic */ Object f118579f;

        /* renamed from: h */
        public int f118581h;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f118579f = obj;
            this.f118581h |= Integer.MIN_VALUE;
            return C31566q.this.m93783j(null, this);
        }
    }

    /* compiled from: ImageDecoderDecoder.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "coil.decode.ImageDecoderDecoder$wrapDrawable$2", m123675f = "ImageDecoderDecoder.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: h9.q$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f118582d;

        /* renamed from: e */
        public final /* synthetic */ Drawable f118583e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f118584f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f118585g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Drawable drawable, Function0<Unit> function0, Function0<Unit> function02, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f118583e = drawable;
            this.f118584f = function0;
            this.f118585g = function02;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new e(this.f118583e, this.f118584f, this.f118585g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f118582d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ((AnimatedImageDrawable) this.f118583e).registerAnimationCallback(C71909g.m224442b(this.f118584f, this.f118585g));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    @JvmOverloads
    public C31566q(@NotNull AbstractC31567r abstractC31567r, @NotNull C57182m c57182m, boolean z14) {
        this.source = abstractC31567r;
        this.options = c57182m;
        this.enforceMinimumFrameDelay = z14;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // p283h9.InterfaceC31556g
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo93737a(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super p283h9.C31554e> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof p283h9.C31566q.b
            if (r0 == 0) goto L13
            r0 = r8
            h9.q$b r0 = (p283h9.C31566q.b) r0
            int r1 = r0.f118571h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f118571h = r1
            goto L18
        L13:
            h9.q$b r0 = new h9.q$b
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f118569f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f118571h
            r3 = 2
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L49
            if (r2 == r5) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r7 = r0.f118567d
            kotlin.jvm.internal.Ref$BooleanRef r7 = (kotlin.jvm.internal.Ref.BooleanRef) r7
            kotlin.ResultKt.m122984b(r8)
            goto L75
        L31:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L39:
            java.lang.Object r7 = r0.f118568e
            kotlin.jvm.internal.Ref$BooleanRef r7 = (kotlin.jvm.internal.Ref.BooleanRef) r7
            java.lang.Object r2 = r0.f118567d
            h9.q r2 = (p283h9.C31566q) r2
            kotlin.ResultKt.m122984b(r8)
            r6 = r8
            r8 = r7
            r7 = r2
            r2 = r6
            goto L63
        L49:
            kotlin.ResultKt.m122984b(r8)
            kotlin.jvm.internal.Ref$BooleanRef r8 = new kotlin.jvm.internal.Ref$BooleanRef
            r8.<init>()
            h9.q$c r2 = new h9.q$c
            r2.<init>(r8)
            r0.f118567d = r7
            r0.f118568e = r8
            r0.f118571h = r5
            java.lang.Object r2 = xv3.C84144y1.m264766c(r4, r2, r0, r5, r4)
            if (r2 != r1) goto L63
            goto L71
        L63:
            android.graphics.drawable.Drawable r2 = (android.graphics.drawable.Drawable) r2
            r0.f118567d = r8
            r0.f118568e = r4
            r0.f118571h = r3
            java.lang.Object r7 = r7.m93783j(r2, r0)
            if (r7 != r1) goto L72
        L71:
            return r1
        L72:
            r6 = r8
            r8 = r7
            r7 = r6
        L75:
            android.graphics.drawable.Drawable r8 = (android.graphics.drawable.Drawable) r8
            boolean r7 = r7.f160321d
            h9.e r0 = new h9.e
            r0.<init>(r8, r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p283h9.C31566q.mo93737a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: h */
    public final void m93781h(ImageDecoder imageDecoder) {
        imageDecoder.setAllocator(C71909g.m224446f(this.options.getConfig()) ? 3 : 1);
        imageDecoder.setMemorySizePolicy(!this.options.getAllowRgb565() ? 1 : 0);
        if (this.options.getColorSpace() != null) {
            imageDecoder.setTargetColorSpace(this.options.getColorSpace());
        }
        imageDecoder.setUnpremultipliedRequired(!this.options.getPremultipliedAlpha());
        InterfaceC63879a interfaceC63879aM178201a = C57176g.m178201a(this.options.getParameters());
        imageDecoder.setPostProcessor(interfaceC63879aM178201a != null ? C71909g.m224443c(interfaceC63879aM178201a) : null);
    }

    /* renamed from: i */
    public final ImageDecoder.Source m93782i(AbstractC31567r abstractC31567r) {
        Path pathMo93762b = abstractC31567r.mo93762b();
        if (pathMo93762b != null) {
            return ImageDecoder.createSource(pathMo93762b.toFile());
        }
        AbstractC31567r.a aVar = abstractC31567r.getCom.eg.clickstream.serde.Key.METADATA java.lang.String();
        if (aVar instanceof C31550a) {
            return ImageDecoder.createSource(this.options.getContext().getAssets(), ((C31550a) aVar).getFilePath());
        }
        if (aVar instanceof C31552c) {
            return ImageDecoder.createSource(this.options.getContext().getContentResolver(), ((C31552c) aVar).getUri());
        }
        if (aVar instanceof C31569t) {
            C31569t c31569t = (C31569t) aVar;
            if (Intrinsics.m123810e(c31569t.getPackageName(), this.options.getContext().getPackageName())) {
                return ImageDecoder.createSource(this.options.getContext().getResources(), c31569t.getResId());
            }
        }
        int i14 = Build.VERSION.SDK_INT;
        return i14 >= 31 ? ImageDecoder.createSource(abstractC31567r.mo93764d().readByteArray()) : i14 == 30 ? ImageDecoder.createSource(ByteBuffer.wrap(abstractC31567r.mo93764d().readByteArray())) : ImageDecoder.createSource(abstractC31567r.mo93761a().toFile());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m93783j(android.graphics.drawable.Drawable r8, kotlin.coroutines.Continuation<? super android.graphics.drawable.Drawable> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof p283h9.C31566q.d
            if (r0 == 0) goto L13
            r0 = r9
            h9.q$d r0 = (p283h9.C31566q.d) r0
            int r1 = r0.f118581h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f118581h = r1
            goto L18
        L13:
            h9.q$d r0 = new h9.q$d
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f118579f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f118581h
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r7 = r0.f118578e
            r8 = r7
            android.graphics.drawable.Drawable r8 = (android.graphics.drawable.Drawable) r8
            java.lang.Object r7 = r0.f118577d
            h9.q r7 = (p283h9.C31566q) r7
            kotlin.ResultKt.m122984b(r9)
            goto L8d
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            kotlin.ResultKt.m122984b(r9)
            boolean r9 = r8 instanceof android.graphics.drawable.AnimatedImageDrawable
            if (r9 != 0) goto L42
            return r8
        L42:
            r9 = r8
            android.graphics.drawable.AnimatedImageDrawable r9 = (android.graphics.drawable.AnimatedImageDrawable) r9
            o9.m r2 = r7.options
            o9.n r2 = r2.getParameters()
            java.lang.Integer r2 = p469o9.C57176g.m178204d(r2)
            if (r2 == 0) goto L56
            int r2 = r2.intValue()
            goto L57
        L56:
            r2 = -1
        L57:
            r9.setRepeatCount(r2)
            o9.m r9 = r7.options
            o9.n r9 = r9.getParameters()
            kotlin.jvm.functions.Function0 r9 = p469o9.C57176g.m178203c(r9)
            o9.m r2 = r7.options
            o9.n r2 = r2.getParameters()
            kotlin.jvm.functions.Function0 r2 = p469o9.C57176g.m178202b(r2)
            if (r9 != 0) goto L72
            if (r2 == 0) goto L8d
        L72:
            xv3.k2 r4 = xv3.C84060e1.m264496c()
            xv3.k2 r4 = r4.mo270681K0()
            h9.q$e r5 = new h9.q$e
            r6 = 0
            r5.<init>(r8, r9, r2, r6)
            r0.f118577d = r7
            r0.f118578e = r8
            r0.f118581h = r3
            java.lang.Object r9 = xv3.C84078i.m264606g(r4, r5, r0)
            if (r9 != r1) goto L8d
            return r1
        L8d:
            coil.drawable.ScaleDrawable r9 = new coil.drawable.ScaleDrawable
            o9.m r7 = r7.options
            p9.h r7 = r7.getScale()
            r9.<init>(r8, r7)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p283h9.C31566q.m93783j(android.graphics.drawable.Drawable, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: k */
    public final AbstractC31567r m93784k(AbstractC31567r source) {
        return (this.enforceMinimumFrameDelay && C31564o.m93771c(C31555f.f118528a, source.mo93764d())) ? C31568s.m93787a(Okio.buffer(new C31563n(source.mo93764d())), this.options.getContext()) : source;
    }

    /* compiled from: ImageDecoderDecoder.kt */
    @Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lh9/q$a;", "Lh9/g$a;", "", "enforceMinimumFrameDelay", "<init>", "(Z)V", "Lj9/l;", "result", "Lo9/m;", UrlParamsAndKeys.optionsParam, "Lg9/e;", "imageLoader", "Lh9/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lj9/l;Lo9/m;Lg9/e;)Lh9/g;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lokio/BufferedSource;", "source", "b", "(Lokio/BufferedSource;)Z", "Z", "coil-gif_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: h9.q$a */
    public static final class a implements InterfaceC31556g.a {

        /* renamed from: a, reason: from kotlin metadata */
        public final boolean enforceMinimumFrameDelay;

        @JvmOverloads
        public a(boolean z14) {
            this.enforceMinimumFrameDelay = z14;
        }

        @Override // p283h9.InterfaceC31556g.a
        /* renamed from: a */
        public InterfaceC31556g mo93742a(@NotNull C36281l result, @NotNull C57182m options, @NotNull InterfaceC29139e imageLoader) {
            if (m93785b(result.getSource().mo93764d())) {
                return new C31566q(result.getSource(), options, this.enforceMinimumFrameDelay);
            }
            return null;
        }

        /* renamed from: b */
        public final boolean m93785b(BufferedSource source) {
            C31555f c31555f = C31555f.f118528a;
            if (C31564o.m93771c(c31555f, source) || C31564o.m93770b(c31555f, source)) {
                return true;
            }
            return Build.VERSION.SDK_INT >= 30 && C31564o.m93769a(c31555f, source);
        }

        public boolean equals(Object other) {
            return other instanceof a;
        }

        public int hashCode() {
            return a.class.hashCode();
        }

        public /* synthetic */ a(boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? true : z14);
        }
    }
}
