package p804z9;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.InterfaceC3048a;
import ba.C6260c;
import com.airbnb.lottie.C8618g0;
import com.airbnb.lottie.C8619h;
import com.airbnb.lottie.C8632n0;
import com.airbnb.lottie.C8640s;
import com.airbnb.lottie.InterfaceC8620h0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import du3.C23268a;
import io.ably.lib.util.AgentHeaderCreator;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipInputStream;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p315ia.C33940d;
import p315ia.C33944h;
import p804z9.InterfaceC86942k;
import xv3.C84060e1;
import xv3.C84078i;
import xv3.C84106p;
import xv3.InterfaceC84098n;
import xv3.InterfaceC84103o0;

/* compiled from: rememberLottieComposition.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0090\u0001\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022H\b\u0002\u0010\u0011\u001aB\b\u0001\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001aI\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a9\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a#\u0010\u001f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001e*\b\u0012\u0004\u0012\u00028\u00000\u001bH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 \u001a-\u0010#\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u00172\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0082@ø\u0001\u0000¢\u0006\u0004\b#\u0010$\u001a)\u0010'\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010&\u001a\u00020%2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b'\u0010(\u001a\u0017\u0010)\u001a\u00020\"2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b)\u0010*\u001a5\u0010+\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u00172\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0082@ø\u0001\u0000¢\u0006\u0004\b+\u0010,\u001a1\u0010/\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010.\u001a\u00020-2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b/\u00100\u001a!\u00104\u001a\u0004\u0018\u0001012\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u00020\u0002H\u0002¢\u0006\u0004\b4\u00105\u001a\u0017\u00106\u001a\u0004\u0018\u00010\u0002*\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b6\u00107\u001a\u0013\u00108\u001a\u00020\u0002*\u00020\u0002H\u0002¢\u0006\u0004\b8\u00107\u0082\u0002\u0004\n\u0002\b\u0019¨\u00069"}, m122960d2 = {"Lz9/k;", "spec", "", "imageAssetsFolder", "fontAssetsFolder", "fontFileExtension", "cacheKey", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "failCount", "", "previousException", "Lkotlin/coroutines/Continuation;", "", "", "onRetry", "Lz9/i;", "r", "(Lz9/k;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)Lz9/i;", "Landroid/content/Context;", "context", "Lcom/airbnb/lottie/h;", "m", "(Landroid/content/Context;Lz9/k;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isWarmingCache", "Lcom/airbnb/lottie/n0;", "n", "(Landroid/content/Context;Lz9/k;Ljava/lang/String;Z)Lcom/airbnb/lottie/n0;", "T", "h", "(Lcom/airbnb/lottie/n0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "composition", "", "l", "(Landroid/content/Context;Lcom/airbnb/lottie/h;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/airbnb/lottie/g0;", "asset", "p", "(Landroid/content/Context;Lcom/airbnb/lottie/g0;Ljava/lang/String;)V", "o", "(Lcom/airbnb/lottie/g0;)V", "k", "(Landroid/content/Context;Lcom/airbnb/lottie/h;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lba/c;", "font", "q", "(Landroid/content/Context;Lba/c;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/graphics/Typeface;", "typeface", "style", "t", "(Landroid/graphics/Typeface;Ljava/lang/String;)Landroid/graphics/Typeface;", "j", "(Ljava/lang/String;)Ljava/lang/String;", "i", "lottie-compose_release"}, m122961k = 2, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: z9.o */
/* loaded from: classes12.dex */
public final class C86946o {

    /* compiled from: rememberLottieComposition.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"<anonymous>", "", "T", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "kotlin.jvm.PlatformType", "onResult", "(Ljava/lang/Object;)V"}, m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: z9.o$a */
    public static final class a<T> implements InterfaceC8620h0 {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC84098n<T> f359111d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC84098n<? super T> interfaceC84098n) {
            this.f359111d = interfaceC84098n;
        }

        @Override // com.airbnb.lottie.InterfaceC8620h0
        public final void onResult(T t14) {
            if (this.f359111d.mo106814r()) {
                return;
            }
            this.f359111d.resumeWith(Result.m122974b(t14));
        }
    }

    /* compiled from: rememberLottieComposition.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "", "kotlin.jvm.PlatformType", "e", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: z9.o$b */
    public static final class b<T> implements InterfaceC8620h0 {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC84098n<T> f359112d;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC84098n<? super T> interfaceC84098n) {
            this.f359112d = interfaceC84098n;
        }

        @Override // com.airbnb.lottie.InterfaceC8620h0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onResult(Throwable e14) {
            if (this.f359112d.mo106814r()) {
                return;
            }
            InterfaceC84098n<T> interfaceC84098n = this.f359112d;
            Result.Companion companion = Result.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(e14, "e");
            interfaceC84098n.resumeWith(Result.m122974b(ResultKt.m122983a(e14)));
        }
    }

    /* compiled from: rememberLottieComposition.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 6, 0})
    @DebugMetadata(m123674c = "com.airbnb.lottie.compose.RememberLottieCompositionKt$loadFontsFromAssets$2", m123675f = "rememberLottieComposition.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: z9.o$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f359113d;

        /* renamed from: e */
        public final /* synthetic */ C8619h f359114e;

        /* renamed from: f */
        public final /* synthetic */ Context f359115f;

        /* renamed from: g */
        public final /* synthetic */ String f359116g;

        /* renamed from: h */
        public final /* synthetic */ String f359117h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C8619h c8619h, Context context, String str, String str2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f359114e = c8619h;
            this.f359115f = context;
            this.f359116g = str;
            this.f359117h = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new c(this.f359114e, this.f359115f, this.f359116g, this.f359117h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f359113d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            for (C6260c font : this.f359114e.m34853g().values()) {
                Context context = this.f359115f;
                Intrinsics.checkNotNullExpressionValue(font, "font");
                C86946o.m272910q(context, font, this.f359116g, this.f359117h);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: rememberLottieComposition.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 6, 0})
    @DebugMetadata(m123674c = "com.airbnb.lottie.compose.RememberLottieCompositionKt$loadImagesFromAssets$2", m123675f = "rememberLottieComposition.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: z9.o$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f359118d;

        /* renamed from: e */
        public final /* synthetic */ C8619h f359119e;

        /* renamed from: f */
        public final /* synthetic */ Context f359120f;

        /* renamed from: g */
        public final /* synthetic */ String f359121g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C8619h c8619h, Context context, String str, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f359119e = c8619h;
            this.f359120f = context;
            this.f359121g = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new d(this.f359119e, this.f359120f, this.f359121g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) throws IOException {
            C23268a.m68194g();
            if (this.f359118d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            for (C8618g0 asset : this.f359119e.m34856j().values()) {
                Intrinsics.checkNotNullExpressionValue(asset, "asset");
                C86946o.m272908o(asset);
                C86946o.m272909p(this.f359120f, asset, this.f359121g);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: rememberLottieComposition.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.airbnb.lottie.compose.RememberLottieCompositionKt", m123675f = "rememberLottieComposition.kt", m123676l = {TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION, WebSocketProtocol.PAYLOAD_SHORT, 127}, m123677m = "lottieComposition")
    /* renamed from: z9.o$e */
    public static final class e extends ContinuationImpl {

        /* renamed from: d */
        public Object f359122d;

        /* renamed from: e */
        public Object f359123e;

        /* renamed from: f */
        public Object f359124f;

        /* renamed from: g */
        public Object f359125g;

        /* renamed from: h */
        public /* synthetic */ Object f359126h;

        /* renamed from: i */
        public int f359127i;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f359126h = obj;
            this.f359127i |= Integer.MIN_VALUE;
            return C86946o.m272906m(null, null, null, null, null, null, this);
        }
    }

    /* compiled from: rememberLottieComposition.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.airbnb.lottie.compose.RememberLottieCompositionKt$rememberLottieComposition$1", m123675f = "rememberLottieComposition.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: z9.o$f */
    public static final class f extends SuspendLambda implements Function3<Integer, Throwable, Continuation<? super Boolean>, Object> {

        /* renamed from: d */
        public int f359128d;

        public f(Continuation<? super f> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Integer num, Throwable th4, Continuation<? super Boolean> continuation) {
            return m272915m(num.intValue(), th4, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f359128d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return Boxing.m123669a(false);
        }

        /* renamed from: m */
        public final Object m272915m(int i14, @NotNull Throwable th4, Continuation<? super Boolean> continuation) {
            return new f(continuation).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: rememberLottieComposition.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.airbnb.lottie.compose.RememberLottieCompositionKt$rememberLottieComposition$3", m123675f = "rememberLottieComposition.kt", m123676l = {90, 92}, m123677m = "invokeSuspend")
    /* renamed from: z9.o$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f359129d;

        /* renamed from: e */
        public int f359130e;

        /* renamed from: f */
        public int f359131f;

        /* renamed from: g */
        public final /* synthetic */ Function3<Integer, Throwable, Continuation<? super Boolean>, Object> f359132g;

        /* renamed from: h */
        public final /* synthetic */ Context f359133h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC86942k f359134i;

        /* renamed from: j */
        public final /* synthetic */ String f359135j;

        /* renamed from: k */
        public final /* synthetic */ String f359136k;

        /* renamed from: l */
        public final /* synthetic */ String f359137l;

        /* renamed from: m */
        public final /* synthetic */ String f359138m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC53449i1<C86941j> f359139n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(Function3<? super Integer, ? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> function3, Context context, InterfaceC86942k interfaceC86942k, String str, String str2, String str3, String str4, InterfaceC53449i1<C86941j> interfaceC53449i1, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f359132g = function3;
            this.f359133h = context;
            this.f359134i = interfaceC86942k;
            this.f359135j = str;
            this.f359136k = str2;
            this.f359137l = str3;
            this.f359138m = str4;
            this.f359139n = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new g(this.f359132g, this.f359133h, this.f359134i, this.f359135j, this.f359136k, this.f359137l, this.f359138m, this.f359139n, continuation);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(13:6|(3:49|7|8)|45|31|32|33|16|(2:(1:19)(5:24|47|26|27|28)|30)|25|39|(1:42)|43|44) */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
        
            if (r14 == r1) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0063, code lost:
        
            if (((java.lang.Boolean) r14).booleanValue() != false) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x008e, code lost:
        
            if (r14 == r1) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00a1, code lost:
        
            r0 = th;
         */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00b7 A[ADDED_TO_REGION] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x008e -> B:45:0x0091). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00a8 -> B:33:0x009f). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r0 = r13.f359131f
                r2 = 2
                r3 = 1
                if (r0 == 0) goto L33
                if (r0 == r3) goto L29
                if (r0 != r2) goto L21
                int r4 = r13.f359130e
                java.lang.Object r0 = r13.f359129d
                java.lang.Throwable r0 = (java.lang.Throwable) r0
                kotlin.ResultKt.m122984b(r14)     // Catch: java.lang.Throwable -> L1a
                r11 = r13
                goto L91
            L1a:
                r0 = move-exception
                r14 = r0
                r11 = r13
            L1d:
                r13 = r4
                r4 = r14
                goto La8
            L21:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L29:
                int r0 = r13.f359130e
                java.lang.Object r4 = r13.f359129d
                java.lang.Throwable r4 = (java.lang.Throwable) r4
                kotlin.ResultKt.m122984b(r14)
                goto L5d
            L33:
                kotlin.ResultKt.m122984b(r14)
                r14 = 0
                r0 = 0
                r4 = r14
            L39:
                n0.i1<z9.j> r14 = r13.f359139n
                z9.j r14 = p804z9.C86946o.m272900g(r14)
                boolean r14 = r14.m272846A()
                if (r14 != 0) goto L69
                if (r0 == 0) goto L65
                kotlin.jvm.functions.Function3<java.lang.Integer, java.lang.Throwable, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> r14 = r13.f359132g
                java.lang.Integer r5 = kotlin.coroutines.jvm.internal.Boxing.m123672d(r0)
                kotlin.jvm.internal.Intrinsics.m123812g(r4)
                r13.f359129d = r4
                r13.f359130e = r0
                r13.f359131f = r3
                java.lang.Object r14 = r14.invoke(r5, r4, r13)
                if (r14 != r1) goto L5d
                goto L90
            L5d:
                java.lang.Boolean r14 = (java.lang.Boolean) r14
                boolean r14 = r14.booleanValue()
                if (r14 == 0) goto L69
            L65:
                r12 = r4
                r4 = r0
                r0 = r12
                goto L6b
            L69:
                r11 = r13
                goto Lab
            L6b:
                android.content.Context r5 = r13.f359133h     // Catch: java.lang.Throwable -> La5
                z9.k r6 = r13.f359134i     // Catch: java.lang.Throwable -> La5
                java.lang.String r14 = r13.f359135j     // Catch: java.lang.Throwable -> La5
                java.lang.String r7 = p804z9.C86946o.m272895b(r14)     // Catch: java.lang.Throwable -> La5
                java.lang.String r14 = r13.f359136k     // Catch: java.lang.Throwable -> La5
                java.lang.String r8 = p804z9.C86946o.m272895b(r14)     // Catch: java.lang.Throwable -> La5
                java.lang.String r14 = r13.f359137l     // Catch: java.lang.Throwable -> La5
                java.lang.String r9 = p804z9.C86946o.m272894a(r14)     // Catch: java.lang.Throwable -> La5
                java.lang.String r10 = r13.f359138m     // Catch: java.lang.Throwable -> La5
                r13.f359129d = r0     // Catch: java.lang.Throwable -> La5
                r13.f359130e = r4     // Catch: java.lang.Throwable -> La5
                r13.f359131f = r2     // Catch: java.lang.Throwable -> La5
                r11 = r13
                java.lang.Object r14 = p804z9.C86946o.m272896c(r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> La1
                if (r14 != r1) goto L91
            L90:
                return r1
            L91:
                com.airbnb.lottie.h r14 = (com.airbnb.lottie.C8619h) r14     // Catch: java.lang.Throwable -> La1
                n0.i1<z9.j> r13 = r11.f359139n     // Catch: java.lang.Throwable -> La1
                z9.j r13 = p804z9.C86946o.m272900g(r13)     // Catch: java.lang.Throwable -> La1
                r13.m272849l(r14)     // Catch: java.lang.Throwable -> La1
                r13 = r4
                r4 = r0
                r0 = r13
            L9f:
                r13 = r11
                goto L39
            La1:
                r0 = move-exception
            La2:
                r14 = r0
                goto L1d
            La5:
                r0 = move-exception
                r11 = r13
                goto La2
            La8:
                int r0 = r13 + 1
                goto L9f
            Lab:
                n0.i1<z9.j> r13 = r11.f359139n
                z9.j r13 = p804z9.C86946o.m272900g(r13)
                boolean r13 = r13.m272853y()
                if (r13 != 0) goto Lc2
                if (r4 == 0) goto Lc2
                n0.i1<z9.j> r13 = r11.f359139n
                z9.j r13 = p804z9.C86946o.m272900g(r13)
                r13.m272850m(r4)
            Lc2:
                kotlin.Unit r13 = kotlin.Unit.f159932a
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: p804z9.C86946o.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: h */
    public static final <T> Object m272901h(C8632n0<T> c8632n0, Continuation<? super T> continuation) {
        C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
        c84106p.m264689B();
        c8632n0.m34878d(new a(c84106p)).m34877c(new b(c84106p));
        Object objM264711u = c84106p.m264711u();
        if (objM264711u == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM264711u;
    }

    /* renamed from: i */
    public static final String m272902i(String str) {
        return (StringsKt.m130339n0(str) || C41405k.m130413P(str, TypeaheadConstants.DOT_VALUE, false, 2, null)) ? str : Intrinsics.m123821p(TypeaheadConstants.DOT_VALUE, str);
    }

    /* renamed from: j */
    public static final String m272903j(String str) {
        if (str == null || StringsKt.m130339n0(str)) {
            return null;
        }
        return StringsKt.m130311Z(str, '/', false, 2, null) ? str : Intrinsics.m123821p(str, AgentHeaderCreator.AGENT_DIVIDER);
    }

    /* renamed from: k */
    public static final Object m272904k(Context context, C8619h c8619h, String str, String str2, Continuation<? super Unit> continuation) {
        if (c8619h.m34853g().isEmpty()) {
            return Unit.f159932a;
        }
        Object objM264606g = C84078i.m264606g(C84060e1.m264495b(), new c(c8619h, context, str, str2, null), continuation);
        return objM264606g == C23268a.m68194g() ? objM264606g : Unit.f159932a;
    }

    /* renamed from: l */
    public static final Object m272905l(Context context, C8619h c8619h, String str, Continuation<? super Unit> continuation) {
        if (!c8619h.m34864r()) {
            return Unit.f159932a;
        }
        Object objM264606g = C84078i.m264606g(C84060e1.m264495b(), new d(c8619h, context, str, null), continuation);
        return objM264606g == C23268a.m68194g() ? objM264606g : Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m272906m(android.content.Context r6, p804z9.InterfaceC86942k r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, kotlin.coroutines.Continuation<? super com.airbnb.lottie.C8619h> r12) throws java.io.FileNotFoundException {
        /*
            Method dump skipped, instructions count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p804z9.C86946o.m272906m(android.content.Context, z9.k, java.lang.String, java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: n */
    public static final C8632n0<C8619h> m272907n(Context context, InterfaceC86942k interfaceC86942k, String str, boolean z14) throws FileNotFoundException {
        if (interfaceC86942k instanceof InterfaceC86942k.e) {
            return Intrinsics.m123810e(str, "__LottieInternalDefaultCacheKey__") ? C8640s.m34924w(context, ((InterfaceC86942k.e) interfaceC86942k).getResId()) : C8640s.m34925x(context, ((InterfaceC86942k.e) interfaceC86942k).getResId(), str);
        }
        if (interfaceC86942k instanceof InterfaceC86942k.f) {
            return Intrinsics.m123810e(str, "__LottieInternalDefaultCacheKey__") ? C8640s.m34892A(context, ((InterfaceC86942k.f) interfaceC86942k).getUrl()) : C8640s.m34893B(context, ((InterfaceC86942k.f) interfaceC86942k).getUrl(), str);
        }
        if (interfaceC86942k instanceof InterfaceC86942k.c) {
            if (z14) {
                return null;
            }
            InterfaceC86942k.c cVar = (InterfaceC86942k.c) interfaceC86942k;
            FileInputStream fileInputStream = new FileInputStream(cVar.getFileName());
            if (!C41405k.m130421z(cVar.getFileName(), "zip", false, 2, null)) {
                if (Intrinsics.m123810e(str, "__LottieInternalDefaultCacheKey__")) {
                    str = cVar.getFileName();
                }
                return C8640s.m34917p(fileInputStream, str);
            }
            ZipInputStream zipInputStream = new ZipInputStream(fileInputStream);
            if (Intrinsics.m123810e(str, "__LottieInternalDefaultCacheKey__")) {
                str = cVar.getFileName();
            }
            return C8640s.m34895D(zipInputStream, str);
        }
        if (interfaceC86942k instanceof InterfaceC86942k.a) {
            return Intrinsics.m123810e(str, "__LottieInternalDefaultCacheKey__") ? C8640s.m34913l(context, ((InterfaceC86942k.a) interfaceC86942k).getAssetName()) : C8640s.m34914m(context, ((InterfaceC86942k.a) interfaceC86942k).getAssetName(), str);
        }
        if (interfaceC86942k instanceof InterfaceC86942k.d) {
            if (Intrinsics.m123810e(str, "__LottieInternalDefaultCacheKey__")) {
                str = String.valueOf(((InterfaceC86942k.d) interfaceC86942k).getJsonString().hashCode());
            }
            return C8640s.m34922u(((InterfaceC86942k.d) interfaceC86942k).getJsonString(), str);
        }
        if (!(interfaceC86942k instanceof InterfaceC86942k.b)) {
            throw new NoWhenBranchMatchedException();
        }
        InterfaceC86942k.b bVar = (InterfaceC86942k.b) interfaceC86942k;
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(bVar.getUri());
        if (Intrinsics.m123810e(str, "__LottieInternalDefaultCacheKey__")) {
            str = bVar.getUri().toString();
        }
        return C8640s.m34917p(inputStreamOpenInputStream, str);
    }

    /* renamed from: o */
    public static final void m272908o(C8618g0 c8618g0) {
        if (c8618g0.m34841a() != null) {
            return;
        }
        String filename = c8618g0.m34842b();
        Intrinsics.checkNotNullExpressionValue(filename, "filename");
        if (!C41405k.m130413P(filename, "data:", false, 2, null) || StringsKt.m130335l0(filename, "base64,", 0, false, 6, null) <= 0) {
            return;
        }
        try {
            String strSubstring = filename.substring(StringsKt.m130333k0(filename, ',', 0, false, 6, null) + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
            byte[] bArrDecode = Base64.decode(strSubstring, 0);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inScaled = true;
            options.inDensity = 160;
            c8618g0.m34846f(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
        } catch (IllegalArgumentException e14) {
            C33940d.m100967d("data URL did not have correct base64 format.", e14);
        }
    }

    /* renamed from: p */
    public static final void m272909p(Context context, C8618g0 c8618g0, String str) throws IOException {
        if (c8618g0.m34841a() != null || str == null) {
            return;
        }
        try {
            InputStream inputStreamOpen = context.getAssets().open(Intrinsics.m123821p(str, c8618g0.m34842b()));
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "try {\n        context.as…, e)\n        return\n    }");
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = true;
                options.inDensity = 160;
                c8618g0.m34846f(C33944h.m101015l(BitmapFactory.decodeStream(inputStreamOpen, null, options), c8618g0.m34845e(), c8618g0.m34843c()));
            } catch (IllegalArgumentException e14) {
                C33940d.m100967d("Unable to decode image.", e14);
            }
        } catch (IOException e15) {
            C33940d.m100967d("Unable to open asset.", e15);
        }
    }

    /* renamed from: q */
    public static final void m272910q(Context context, C6260c c6260c, String str, String str2) {
        String str3 = ((Object) str) + ((Object) c6260c.m27517a()) + str2;
        try {
            Typeface typefaceWithDefaultStyle = Typeface.createFromAsset(context.getAssets(), str3);
            try {
                Intrinsics.checkNotNullExpressionValue(typefaceWithDefaultStyle, "typefaceWithDefaultStyle");
                String strM27519c = c6260c.m27519c();
                Intrinsics.checkNotNullExpressionValue(strM27519c, "font.style");
                c6260c.m27521e(m272913t(typefaceWithDefaultStyle, strM27519c));
            } catch (Exception e14) {
                C33940d.m100965b("Failed to create " + ((Object) c6260c.m27517a()) + " typeface with style=" + ((Object) c6260c.m27519c()) + '!', e14);
            }
        } catch (Exception e15) {
            C33940d.m100965b("Failed to find typeface in assets with path " + str3 + '.', e15);
        }
    }

    @NotNull
    /* renamed from: r */
    public static final InterfaceC86940i m272911r(@NotNull InterfaceC86942k spec, String str, String str2, String str3, String str4, Function3<? super Integer, ? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> function3, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        interfaceC3048a.mo12197N(1388713460);
        String str5 = (i15 & 2) != 0 ? null : str;
        if ((i15 & 4) != 0) {
            str2 = "fonts/";
        }
        String str6 = str2;
        String str7 = (i15 & 8) != 0 ? ".ttf" : str3;
        String str8 = (i15 & 16) != 0 ? "__LottieInternalDefaultCacheKey__" : str4;
        Function3<? super Integer, ? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> fVar = (i15 & 32) != 0 ? new f(null) : function3;
        Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        int i16 = i14 & 14;
        interfaceC3048a.mo12197N(-3686930);
        boolean zMo12268t = interfaceC3048a.mo12268t(spec);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C53513x2.m167685f(new C86941j(), null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12221Z();
        InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        int i17 = i16 | ((i14 >> 9) & 112);
        interfaceC3048a.mo12197N(-3686552);
        boolean zMo12268t2 = interfaceC3048a.mo12268t(spec) | interfaceC3048a.mo12268t(str8);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            interfaceC3048a.mo12187I(m272907n(context, spec, str8, true));
        }
        interfaceC3048a.mo12221Z();
        C90423g0.m167426f(spec, str8, new g(fVar, context, spec, str5, str6, str7, str8, interfaceC53449i1, null), interfaceC3048a, i17);
        C86941j c86941jM272912s = m272912s(interfaceC53449i1);
        interfaceC3048a.mo12221Z();
        return c86941jM272912s;
    }

    /* renamed from: s */
    public static final C86941j m272912s(InterfaceC53449i1<C86941j> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: t */
    public static final Typeface m272913t(Typeface typeface, String str) {
        int i14 = 0;
        boolean zU = StringsKt.m130301U(str, "Italic", false, 2, null);
        boolean zU2 = StringsKt.m130301U(str, "Bold", false, 2, null);
        if (zU && zU2) {
            i14 = 3;
        } else if (zU) {
            i14 = 2;
        } else if (zU2) {
            i14 = 1;
        }
        return typeface.getStyle() == i14 ? typeface : Typeface.create(typeface, i14);
    }
}
