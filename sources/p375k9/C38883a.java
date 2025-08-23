package p375k9;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import coil.memory.C8523c;
import coil.memory.MemoryCache;
import coil.request.SuccessResult;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p265g9.C29136b;
import p265g9.InterfaceC29137c;
import p265g9.InterfaceC29139e;
import p283h9.EnumC31553d;
import p340j9.AbstractC36276g;
import p340j9.C36281l;
import p375k9.InterfaceC38884b;
import p469o9.C57178i;
import p469o9.C57182m;
import p469o9.C57185p;
import p568r9.InterfaceC63881c;
import p615t9.C71903a;
import p615t9.C71915m;
import p615t9.C71917o;
import p615t9.InterfaceC71921s;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: EngineInterceptor.kt */
@Metadata(m122959d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 62\u00020\u0001:\u0002\r0B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0096@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0081@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J3\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ;\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0082@ø\u0001\u0000¢\u0006\u0004\b!\u0010\"JC\u0010%\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0082@ø\u0001\u0000¢\u0006\u0004\b%\u0010&J-\u0010-\u001a\u00020,2\u0006\u0010(\u001a\u00020'2\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)H\u0002¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104\u0082\u0002\u0004\n\u0002\b\u0019¨\u00067"}, m122960d2 = {"Lk9/a;", "Lk9/b;", "Lg9/e;", "imageLoader", "Lo9/p;", "requestService", "Lt9/s;", "logger", "<init>", "(Lg9/e;Lo9/p;Lt9/s;)V", "Lk9/b$a;", Constants.HOTEL_FILTER_CHAIN, "Lo9/j;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lk9/b$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lk9/a$b;", "result", "Lo9/i;", ReqResponseLog.KEY_REQUEST, "Lo9/m;", UrlParamsAndKeys.optionsParam, "Lg9/c;", "eventListener", "k", "(Lk9/a$b;Lo9/i;Lo9/m;Lg9/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "mappedData", "_options", "i", "(Lo9/i;Ljava/lang/Object;Lo9/m;Lg9/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lg9/b;", "components", "Lj9/g;", "j", "(Lg9/b;Lo9/i;Ljava/lang/Object;Lo9/m;Lg9/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lj9/l;", "fetchResult", "h", "(Lj9/l;Lg9/b;Lo9/i;Ljava/lang/Object;Lo9/m;Lg9/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/graphics/drawable/Drawable;", CarConstants.KEY_DRAWABLE, "", "Lr9/c;", "transformations", "Landroid/graphics/Bitmap;", "g", "(Landroid/graphics/drawable/Drawable;Lo9/m;Ljava/util/List;)Landroid/graphics/Bitmap;", "Lg9/e;", "b", "Lo9/p;", "Lcoil/memory/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lcoil/memory/c;", "memoryCacheService", "d", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: k9.a */
/* loaded from: classes12.dex */
public final class C38883a implements InterfaceC38884b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC29139e imageLoader;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C57185p requestService;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C8523c memoryCacheService;

    /* compiled from: EngineInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lk9/a$b;", "", "Landroid/graphics/drawable/Drawable;", CarConstants.KEY_DRAWABLE, "", "isSampled", "Lh9/d;", "dataSource", "", "diskCacheKey", "<init>", "(Landroid/graphics/drawable/Drawable;ZLh9/d;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/graphics/drawable/Drawable;ZLh9/d;Ljava/lang/String;)Lk9/a$b;", "Landroid/graphics/drawable/Drawable;", "e", "()Landroid/graphics/drawable/Drawable;", "b", "Z", PhoneLaunchActivity.TAG, "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lh9/d;", "()Lh9/d;", "d", "Ljava/lang/String;", "()Ljava/lang/String;", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: k9.a$b */
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Drawable drawable;

        /* renamed from: b, reason: from kotlin metadata */
        public final boolean isSampled;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final EnumC31553d dataSource;

        /* renamed from: d, reason: from kotlin metadata */
        public final String diskCacheKey;

        public b(@NotNull Drawable drawable, boolean z14, @NotNull EnumC31553d enumC31553d, String str) {
            this.drawable = drawable;
            this.isSampled = z14;
            this.dataSource = enumC31553d;
            this.diskCacheKey = str;
        }

        /* renamed from: b */
        public static /* synthetic */ b m116152b(b bVar, Drawable drawable, boolean z14, EnumC31553d enumC31553d, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                drawable = bVar.drawable;
            }
            if ((i14 & 2) != 0) {
                z14 = bVar.isSampled;
            }
            if ((i14 & 4) != 0) {
                enumC31553d = bVar.dataSource;
            }
            if ((i14 & 8) != 0) {
                str = bVar.diskCacheKey;
            }
            return bVar.m116153a(drawable, z14, enumC31553d, str);
        }

        @NotNull
        /* renamed from: a */
        public final b m116153a(@NotNull Drawable drawable, boolean isSampled, @NotNull EnumC31553d dataSource, String diskCacheKey) {
            return new b(drawable, isSampled, dataSource, diskCacheKey);
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final EnumC31553d getDataSource() {
            return this.dataSource;
        }

        /* renamed from: d, reason: from getter */
        public final String getDiskCacheKey() {
            return this.diskCacheKey;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final Drawable getDrawable() {
            return this.drawable;
        }

        /* renamed from: f, reason: from getter */
        public final boolean getIsSampled() {
            return this.isSampled;
        }
    }

    /* compiled from: EngineInterceptor.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "coil.intercept.EngineInterceptor", m123675f = "EngineInterceptor.kt", m123676l = {199}, m123677m = "decode")
    /* renamed from: k9.a$c */
    public static final class c extends ContinuationImpl {

        /* renamed from: d */
        public Object f150617d;

        /* renamed from: e */
        public Object f150618e;

        /* renamed from: f */
        public Object f150619f;

        /* renamed from: g */
        public Object f150620g;

        /* renamed from: h */
        public Object f150621h;

        /* renamed from: i */
        public Object f150622i;

        /* renamed from: j */
        public Object f150623j;

        /* renamed from: k */
        public Object f150624k;

        /* renamed from: l */
        public int f150625l;

        /* renamed from: m */
        public /* synthetic */ Object f150626m;

        /* renamed from: o */
        public int f150628o;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f150626m = obj;
            this.f150628o |= Integer.MIN_VALUE;
            return C38883a.this.m116148h(null, null, null, null, null, null, this);
        }
    }

    /* compiled from: EngineInterceptor.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "coil.intercept.EngineInterceptor", m123675f = "EngineInterceptor.kt", m123676l = {122, WebSocketProtocol.PAYLOAD_SHORT, 144}, m123677m = "execute")
    /* renamed from: k9.a$d */
    public static final class d extends ContinuationImpl {

        /* renamed from: d */
        public Object f150629d;

        /* renamed from: e */
        public Object f150630e;

        /* renamed from: f */
        public Object f150631f;

        /* renamed from: g */
        public Object f150632g;

        /* renamed from: h */
        public Object f150633h;

        /* renamed from: i */
        public Object f150634i;

        /* renamed from: j */
        public Object f150635j;

        /* renamed from: k */
        public Object f150636k;

        /* renamed from: l */
        public /* synthetic */ Object f150637l;

        /* renamed from: n */
        public int f150639n;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f150637l = obj;
            this.f150639n |= Integer.MIN_VALUE;
            return C38883a.this.m116149i(null, null, null, null, this);
        }
    }

    /* compiled from: EngineInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lk9/a$b;", "<anonymous>", "(Lxv3/o0;)Lk9/a$b;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "coil.intercept.EngineInterceptor$execute$executeResult$1", m123675f = "EngineInterceptor.kt", m123676l = {127}, m123677m = "invokeSuspend")
    /* renamed from: k9.a$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super b>, Object> {

        /* renamed from: d */
        public int f150640d;

        /* renamed from: f */
        public final /* synthetic */ Ref.ObjectRef<AbstractC36276g> f150642f;

        /* renamed from: g */
        public final /* synthetic */ Ref.ObjectRef<C29136b> f150643g;

        /* renamed from: h */
        public final /* synthetic */ C57178i f150644h;

        /* renamed from: i */
        public final /* synthetic */ Object f150645i;

        /* renamed from: j */
        public final /* synthetic */ Ref.ObjectRef<C57182m> f150646j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC29137c f150647k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Ref.ObjectRef<AbstractC36276g> objectRef, Ref.ObjectRef<C29136b> objectRef2, C57178i c57178i, Object obj, Ref.ObjectRef<C57182m> objectRef3, InterfaceC29137c interfaceC29137c, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f150642f = objectRef;
            this.f150643g = objectRef2;
            this.f150644h = c57178i;
            this.f150645i = obj;
            this.f150646j = objectRef3;
            this.f150647k = interfaceC29137c;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C38883a.this.new e(this.f150642f, this.f150643g, this.f150644h, this.f150645i, this.f150646j, this.f150647k, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f150640d;
            if (i14 != 0) {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return obj;
            }
            ResultKt.m122984b(obj);
            C38883a c38883a = C38883a.this;
            C36281l c36281l = (C36281l) this.f150642f.f160328d;
            C29136b c29136b = this.f150643g.f160328d;
            C57178i c57178i = this.f150644h;
            Object obj2 = this.f150645i;
            C57182m c57182m = this.f150646j.f160328d;
            InterfaceC29137c interfaceC29137c = this.f150647k;
            this.f150640d = 1;
            Object objM116148h = c38883a.m116148h(c36281l, c29136b, c57178i, obj2, c57182m, interfaceC29137c, this);
            return objM116148h == objM68194g ? objM68194g : objM116148h;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super b> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EngineInterceptor.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "coil.intercept.EngineInterceptor", m123675f = "EngineInterceptor.kt", m123676l = {165}, m123677m = "fetch")
    /* renamed from: k9.a$f */
    public static final class f extends ContinuationImpl {

        /* renamed from: d */
        public Object f150648d;

        /* renamed from: e */
        public Object f150649e;

        /* renamed from: f */
        public Object f150650f;

        /* renamed from: g */
        public Object f150651g;

        /* renamed from: h */
        public Object f150652h;

        /* renamed from: i */
        public Object f150653i;

        /* renamed from: j */
        public Object f150654j;

        /* renamed from: k */
        public int f150655k;

        /* renamed from: l */
        public /* synthetic */ Object f150656l;

        /* renamed from: n */
        public int f150658n;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f150656l = obj;
            this.f150658n |= Integer.MIN_VALUE;
            return C38883a.this.m116150j(null, null, null, null, null, this);
        }
    }

    /* compiled from: EngineInterceptor.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "coil.intercept.EngineInterceptor", m123675f = "EngineInterceptor.kt", m123676l = {73}, m123677m = "intercept")
    /* renamed from: k9.a$g */
    public static final class g extends ContinuationImpl {

        /* renamed from: d */
        public Object f150659d;

        /* renamed from: e */
        public Object f150660e;

        /* renamed from: f */
        public /* synthetic */ Object f150661f;

        /* renamed from: h */
        public int f150663h;

        public g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f150661f = obj;
            this.f150663h |= Integer.MIN_VALUE;
            return C38883a.this.mo31523a(null, this);
        }
    }

    /* compiled from: EngineInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lcoil/request/SuccessResult;", "<anonymous>", "(Lxv3/o0;)Lcoil/request/SuccessResult;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "coil.intercept.EngineInterceptor$intercept$2", m123675f = "EngineInterceptor.kt", m123676l = {75}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: k9.a$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super SuccessResult>, Object> {

        /* renamed from: d */
        public int f150664d;

        /* renamed from: f */
        public final /* synthetic */ C57178i f150666f;

        /* renamed from: g */
        public final /* synthetic */ Object f150667g;

        /* renamed from: h */
        public final /* synthetic */ C57182m f150668h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC29137c f150669i;

        /* renamed from: j */
        public final /* synthetic */ MemoryCache.Key f150670j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC38884b.a f150671k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C57178i c57178i, Object obj, C57182m c57182m, InterfaceC29137c interfaceC29137c, MemoryCache.Key key, InterfaceC38884b.a aVar, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f150666f = c57178i;
            this.f150667g = obj;
            this.f150668h = c57182m;
            this.f150669i = interfaceC29137c;
            this.f150670j = key;
            this.f150671k = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C38883a.this.new h(this.f150666f, this.f150667g, this.f150668h, this.f150669i, this.f150670j, this.f150671k, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            h hVar;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f150664d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C38883a c38883a = C38883a.this;
                C57178i c57178i = this.f150666f;
                Object obj2 = this.f150667g;
                C57182m c57182m = this.f150668h;
                InterfaceC29137c interfaceC29137c = this.f150669i;
                this.f150664d = 1;
                hVar = this;
                obj = c38883a.m116149i(c57178i, obj2, c57182m, interfaceC29137c, hVar);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                hVar = this;
            }
            b bVar = (b) obj;
            boolean zM34631h = C38883a.this.memoryCacheService.m34631h(hVar.f150670j, hVar.f150666f, bVar);
            Drawable drawable = bVar.getDrawable();
            C57178i c57178i2 = hVar.f150666f;
            EnumC31553d dataSource = bVar.getDataSource();
            MemoryCache.Key key = hVar.f150670j;
            if (!zM34631h) {
                key = null;
            }
            return new SuccessResult(drawable, c57178i2, dataSource, key, bVar.getDiskCacheKey(), bVar.getIsSampled(), C71915m.m224478t(hVar.f150671k));
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super SuccessResult> continuation) {
            return ((h) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EngineInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lk9/a$b;", "<anonymous>", "(Lxv3/o0;)Lk9/a$b;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "coil.intercept.EngineInterceptor$transform$3", m123675f = "EngineInterceptor.kt", m123676l = {242}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: k9.a$i */
    public static final class i extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super b>, Object> {

        /* renamed from: d */
        public Object f150672d;

        /* renamed from: e */
        public Object f150673e;

        /* renamed from: f */
        public int f150674f;

        /* renamed from: g */
        public int f150675g;

        /* renamed from: h */
        public int f150676h;

        /* renamed from: i */
        public /* synthetic */ Object f150677i;

        /* renamed from: k */
        public final /* synthetic */ b f150679k;

        /* renamed from: l */
        public final /* synthetic */ C57182m f150680l;

        /* renamed from: m */
        public final /* synthetic */ List<InterfaceC63881c> f150681m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC29137c f150682n;

        /* renamed from: o */
        public final /* synthetic */ C57178i f150683o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(b bVar, C57182m c57182m, List<? extends InterfaceC63881c> list, InterfaceC29137c interfaceC29137c, C57178i c57178i, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f150679k = bVar;
            this.f150680l = c57182m;
            this.f150681m = list;
            this.f150682n = interfaceC29137c;
            this.f150683o = c57178i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            i iVar = C38883a.this.new i(this.f150679k, this.f150680l, this.f150681m, this.f150682n, this.f150683o, continuation);
            iVar.f150677i = obj;
            return iVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0056  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x007a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0070 -> B:13:0x0073). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r10.f150676h
                r2 = 1
                if (r1 == 0) goto L27
                if (r1 != r2) goto L1f
                int r1 = r10.f150675g
                int r3 = r10.f150674f
                java.lang.Object r4 = r10.f150673e
                o9.m r4 = (p469o9.C57182m) r4
                java.lang.Object r5 = r10.f150672d
                java.util.List r5 = (java.util.List) r5
                java.lang.Object r6 = r10.f150677i
                xv3.o0 r6 = (xv3.InterfaceC84103o0) r6
                kotlin.ResultKt.m122984b(r11)
                goto L73
            L1f:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L27:
                kotlin.ResultKt.m122984b(r11)
                java.lang.Object r11 = r10.f150677i
                xv3.o0 r11 = (xv3.InterfaceC84103o0) r11
                k9.a r1 = p375k9.C38883a.this
                k9.a$b r3 = r10.f150679k
                android.graphics.drawable.Drawable r3 = r3.getDrawable()
                o9.m r4 = r10.f150680l
                java.util.List<r9.c> r5 = r10.f150681m
                android.graphics.Bitmap r1 = p375k9.C38883a.m116142b(r1, r3, r4, r5)
                g9.c r3 = r10.f150682n
                o9.i r4 = r10.f150683o
                r3.m86741i(r4, r1)
                java.util.List<r9.c> r3 = r10.f150681m
                o9.m r4 = r10.f150680l
                int r5 = r3.size()
                r6 = 0
                r9 = r6
                r6 = r11
                r11 = r1
                r1 = r5
                r5 = r3
                r3 = r9
            L54:
                if (r3 >= r1) goto L7a
                java.lang.Object r7 = r5.get(r3)
                r9.c r7 = (p568r9.InterfaceC63881c) r7
                p9.i r8 = r4.getSize()
                r10.f150677i = r6
                r10.f150672d = r5
                r10.f150673e = r4
                r10.f150674f = r3
                r10.f150675g = r1
                r10.f150676h = r2
                java.lang.Object r11 = r7.m198697b(r11, r8, r10)
                if (r11 != r0) goto L73
                return r0
            L73:
                android.graphics.Bitmap r11 = (android.graphics.Bitmap) r11
                xv3.C84107p0.m264719f(r6)
                int r3 = r3 + r2
                goto L54
            L7a:
                g9.c r0 = r10.f150682n
                o9.i r1 = r10.f150683o
                r0.m86749q(r1, r11)
                k9.a$b r2 = r10.f150679k
                o9.i r10 = r10.f150683o
                android.content.Context r10 = r10.getContext()
                android.content.res.Resources r10 = r10.getResources()
                android.graphics.drawable.BitmapDrawable r3 = new android.graphics.drawable.BitmapDrawable
                r3.<init>(r10, r11)
                r7 = 14
                r8 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                k9.a$b r10 = p375k9.C38883a.b.m116152b(r2, r3, r4, r5, r6, r7, r8)
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: p375k9.C38883a.i.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super b> continuation) {
            return ((i) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C38883a(@NotNull InterfaceC29139e interfaceC29139e, @NotNull C57185p c57185p, InterfaceC71921s interfaceC71921s) {
        this.imageLoader = interfaceC29139e;
        this.requestService = c57185p;
        this.memoryCacheService = new C8523c(interfaceC29139e, c57185p, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // p375k9.InterfaceC38884b
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo31523a(@org.jetbrains.annotations.NotNull p375k9.InterfaceC38884b.a r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super p469o9.AbstractC57179j> r15) throws java.lang.Throwable {
        /*
            r13 = this;
            boolean r0 = r15 instanceof p375k9.C38883a.g
            if (r0 == 0) goto L13
            r0 = r15
            k9.a$g r0 = (p375k9.C38883a.g) r0
            int r1 = r0.f150663h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f150663h = r1
            goto L18
        L13:
            k9.a$g r0 = new k9.a$g
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.f150661f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f150663h
            r3 = 1
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            java.lang.Object r13 = r0.f150660e
            r14 = r13
            k9.b$a r14 = (p375k9.InterfaceC38884b.a) r14
            java.lang.Object r13 = r0.f150659d
            k9.a r13 = (p375k9.C38883a) r13
            kotlin.ResultKt.m122984b(r15)     // Catch: java.lang.Throwable -> L32
            return r15
        L32:
            r0 = move-exception
        L33:
            r15 = r0
            goto La7
        L36:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L3e:
            kotlin.ResultKt.m122984b(r15)
            o9.i r6 = r14.getRequest()     // Catch: java.lang.Throwable -> La3
            java.lang.Object r15 = r6.getData()     // Catch: java.lang.Throwable -> La3
            p9.i r2 = r14.getSize()     // Catch: java.lang.Throwable -> La3
            g9.c r9 = p615t9.C71915m.m224465g(r14)     // Catch: java.lang.Throwable -> La3
            o9.p r4 = r13.requestService     // Catch: java.lang.Throwable -> La3
            o9.m r8 = r4.m178307f(r6, r2)     // Catch: java.lang.Throwable -> La3
            p9.h r4 = r8.getScale()     // Catch: java.lang.Throwable -> La3
            r9.m86738f(r6, r15)     // Catch: java.lang.Throwable -> La3
            g9.e r5 = r13.imageLoader     // Catch: java.lang.Throwable -> La3
            g9.b r5 = r5.getComponents()     // Catch: java.lang.Throwable -> La3
            java.lang.Object r7 = r5.m86721g(r15, r8)     // Catch: java.lang.Throwable -> La3
            r9.m86746n(r6, r7)     // Catch: java.lang.Throwable -> La3
            coil.memory.c r15 = r13.memoryCacheService     // Catch: java.lang.Throwable -> La3
            coil.memory.MemoryCache$Key r10 = r15.m34629f(r6, r7, r8, r9)     // Catch: java.lang.Throwable -> La3
            if (r10 == 0) goto L7a
            coil.memory.c r15 = r13.memoryCacheService     // Catch: java.lang.Throwable -> L32
            coil.memory.MemoryCache$b r15 = r15.m34624a(r6, r10, r2, r4)     // Catch: java.lang.Throwable -> L32
            goto L7b
        L7a:
            r15 = 0
        L7b:
            if (r15 == 0) goto L84
            coil.memory.c r0 = r13.memoryCacheService     // Catch: java.lang.Throwable -> L32
            coil.request.SuccessResult r13 = r0.m34630g(r14, r6, r10, r15)     // Catch: java.lang.Throwable -> L32
            return r13
        L84:
            xv3.k0 r15 = r6.getFetcherDispatcher()     // Catch: java.lang.Throwable -> La3
            k9.a$h r4 = new k9.a$h     // Catch: java.lang.Throwable -> La3
            r12 = 0
            r5 = r13
            r11 = r14
            r4.<init>(r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L9e
            r0.f150659d = r5     // Catch: java.lang.Throwable -> L9e
            r0.f150660e = r11     // Catch: java.lang.Throwable -> L9e
            r0.f150663h = r3     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r13 = xv3.C84078i.m264606g(r15, r4, r0)     // Catch: java.lang.Throwable -> L9e
            if (r13 != r1) goto L9d
            return r1
        L9d:
            return r13
        L9e:
            r0 = move-exception
            r15 = r0
            r13 = r5
            r14 = r11
            goto La7
        La3:
            r0 = move-exception
            r5 = r13
            r11 = r14
            goto L33
        La7:
            boolean r0 = r15 instanceof java.util.concurrent.CancellationException
            if (r0 != 0) goto Lb6
            o9.p r13 = r13.requestService
            o9.i r14 = r14.getRequest()
            o9.f r13 = r13.m178303b(r14, r15)
            return r13
        Lb6:
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: p375k9.C38883a.mo31523a(k9.b$a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: g */
    public final Bitmap m116147g(Drawable drawable, C57182m options, List<? extends InterfaceC63881c> transformations) {
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            if (ArraysKt___ArraysKt.m123221O(C71915m.m224473o(), C71903a.m224428c(bitmap))) {
                return bitmap;
            }
        }
        return C71917o.f288327a.m224486a(drawable, options.getConfig(), options.getSize(), options.getScale(), options.getAllowInexactSize());
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0096 -> B:21:0x009d). Please report as a decompilation issue!!! */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m116148h(p340j9.C36281l r7, p265g9.C29136b r8, p469o9.C57178i r9, java.lang.Object r10, p469o9.C57182m r11, p265g9.InterfaceC29137c r12, kotlin.coroutines.Continuation<? super p375k9.C38883a.b> r13) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p375k9.C38883a.m116148h(j9.l, g9.b, o9.i, java.lang.Object, o9.m, g9.c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x01fc, code lost:
    
        if (r1 == r7) goto L74;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Type inference failed for: r1v13, types: [T, g9.b] */
    /* JADX WARN: Type inference failed for: r1v19, types: [T, o9.m] */
    /* JADX WARN: Type inference failed for: r1v6, types: [T, g9.b] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m116149i(p469o9.C57178i r33, java.lang.Object r34, p469o9.C57182m r35, p265g9.InterfaceC29137c r36, kotlin.coroutines.Continuation<? super p375k9.C38883a.b> r37) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 563
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p375k9.C38883a.m116149i(o9.i, java.lang.Object, o9.m, g9.c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0090 -> B:21:0x0097). Please report as a decompilation issue!!! */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m116150j(p265g9.C29136b r7, p469o9.C57178i r8, java.lang.Object r9, p469o9.C57182m r10, p265g9.InterfaceC29137c r11, kotlin.coroutines.Continuation<? super p340j9.AbstractC36276g> r12) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p375k9.C38883a.m116150j(g9.b, o9.i, java.lang.Object, o9.m, g9.c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: k */
    public final Object m116151k(@NotNull b bVar, @NotNull C57178i c57178i, @NotNull C57182m c57182m, @NotNull InterfaceC29137c interfaceC29137c, @NotNull Continuation<? super b> continuation) {
        List<InterfaceC63881c> listM178227O = c57178i.m178227O();
        return listM178227O.isEmpty() ? bVar : ((bVar.getDrawable() instanceof BitmapDrawable) || c57178i.getAllowConversionToBitmap()) ? C84078i.m264606g(c57178i.getTransformationDispatcher(), new i(bVar, c57182m, listM178227O, interfaceC29137c, c57178i, null), continuation) : bVar;
    }
}
