package p265g9;

import android.content.Context;
import au3.C5429d;
import coil.memory.MemoryCache;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import p265g9.InterfaceC29137c;
import p314i9.InterfaceC33914a;
import p469o9.AbstractC57179j;
import p469o9.C57172c;
import p469o9.C57178i;
import p469o9.InterfaceC57174e;
import p615t9.C71913k;
import p615t9.C71919q;
import p615t9.C71922t;

/* compiled from: ImageLoader.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\bJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017ø\u0001\u0001\u0082\u0002\n\n\u0002\b\u0019\n\u0004\b!0\u0001¨\u0006\u0019À\u0006\u0001"}, m122960d2 = {"Lg9/e;", "", "Lo9/i;", ReqResponseLog.KEY_REQUEST, "Lo9/e;", "b", "(Lo9/i;)Lo9/e;", "Lo9/j;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lo9/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lg9/e$a;", "d", "()Lg9/e$a;", "Lo9/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lo9/c;", "defaults", "Lg9/b;", "getComponents", "()Lg9/b;", "components", "Lcoil/memory/MemoryCache;", "e", "()Lcoil/memory/MemoryCache;", "memoryCache", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: g9.e */
/* loaded from: classes12.dex */
public interface InterfaceC29139e {
    /* renamed from: a */
    Object mo86754a(@NotNull C57178i c57178i, @NotNull Continuation<? super AbstractC57179j> continuation);

    @NotNull
    /* renamed from: b */
    InterfaceC57174e mo86755b(@NotNull C57178i request);

    @NotNull
    /* renamed from: c */
    C57172c getDefaults();

    @NotNull
    /* renamed from: d */
    a mo86757d();

    /* renamed from: e */
    MemoryCache mo86758e();

    @NotNull
    C29136b getComponents();

    /* compiled from: ImageLoader.kt */
    @Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001cR \u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010 R \u0010#\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\"\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010 R\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010 R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, m122960d2 = {"Lg9/e$a;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lg9/h;", "imageLoader", "(Lg9/h;)V", "Lokhttp3/OkHttpClient;", "okHttpClient", "e", "(Lokhttp3/OkHttpClient;)Lg9/e$a;", "Lokhttp3/Call$Factory;", "callFactory", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lokhttp3/Call$Factory;)Lg9/e$a;", "Lg9/b;", "components", "d", "(Lg9/b;)Lg9/e$a;", "Lg9/e;", "b", "()Lg9/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/content/Context;", "applicationContext", "Lo9/c;", "Lo9/c;", "defaults", "Lkotlin/Lazy;", "Lcoil/memory/MemoryCache;", "Lkotlin/Lazy;", "memoryCache", "Li9/a;", "diskCache", "Lg9/c$c;", PhoneLaunchActivity.TAG, "Lg9/c$c;", "eventListenerFactory", "g", "Lg9/b;", "componentRegistry", "Lt9/q;", "h", "Lt9/q;", UrlParamsAndKeys.optionsParam, "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: g9.e$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Context applicationContext;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public C57172c defaults;

        /* renamed from: c, reason: from kotlin metadata */
        public Lazy<? extends MemoryCache> memoryCache;

        /* renamed from: d, reason: from kotlin metadata */
        public Lazy<? extends InterfaceC33914a> diskCache;

        /* renamed from: e, reason: from kotlin metadata */
        public Lazy<? extends Call.Factory> callFactory;

        /* renamed from: f, reason: from kotlin metadata */
        public InterfaceC29137c.c eventListenerFactory;

        /* renamed from: g, reason: from kotlin metadata */
        public C29136b componentRegistry;

        /* renamed from: h, reason: from kotlin metadata */
        @NotNull
        public C71919q options;

        /* compiled from: ImageLoader.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lcoil/memory/MemoryCache;", "g", "()Lcoil/memory/MemoryCache;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: g9.e$a$a, reason: collision with other inner class name */
        public static final class C89718a extends Lambda implements Function0<MemoryCache> {
            public C89718a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final MemoryCache invoke() {
                return new MemoryCache.C8519a(a.this.applicationContext).m34615a();
            }
        }

        /* compiled from: ImageLoader.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Li9/a;", "g", "()Li9/a;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: g9.e$a$b */
        public static final class b extends Lambda implements Function0<InterfaceC33914a> {
            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final InterfaceC33914a invoke() {
                return C71922t.f288334a.m224497a(a.this.applicationContext);
            }
        }

        /* compiled from: ImageLoader.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lokhttp3/OkHttpClient;", "g", "()Lokhttp3/OkHttpClient;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: g9.e$a$c */
        public static final class c extends Lambda implements Function0<OkHttpClient> {

            /* renamed from: d */
            public static final c f108175d = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final OkHttpClient invoke() {
                return new OkHttpClient();
            }
        }

        public a(@NotNull Context context) {
            this.applicationContext = context.getApplicationContext();
            this.defaults = C71913k.m224453b();
            this.memoryCache = null;
            this.diskCache = null;
            this.callFactory = null;
            this.eventListenerFactory = null;
            this.componentRegistry = null;
            this.options = new C71919q(false, false, false, 0, null, 31, null);
        }

        @NotNull
        /* renamed from: b */
        public final InterfaceC29139e m86760b() {
            Context context = this.applicationContext;
            C57172c c57172c = this.defaults;
            Lazy<? extends MemoryCache> lazyM122956b = this.memoryCache;
            if (lazyM122956b == null) {
                lazyM122956b = LazyKt__LazyJVMKt.m122956b(new C89718a());
            }
            Lazy<? extends InterfaceC33914a> lazyM122956b2 = this.diskCache;
            if (lazyM122956b2 == null) {
                lazyM122956b2 = LazyKt__LazyJVMKt.m122956b(new b());
            }
            Lazy<? extends Call.Factory> lazyM122956b3 = this.callFactory;
            if (lazyM122956b3 == null) {
                lazyM122956b3 = LazyKt__LazyJVMKt.m122956b(c.f108175d);
            }
            InterfaceC29137c.c cVar = this.eventListenerFactory;
            if (cVar == null) {
                cVar = InterfaceC29137c.c.f108163b;
            }
            C29136b c29136b = this.componentRegistry;
            if (c29136b == null) {
                c29136b = new C29136b();
            }
            return new C29142h(context, c57172c, lazyM122956b, lazyM122956b2, lazyM122956b3, cVar, c29136b, this.options, null);
        }

        @NotNull
        /* renamed from: c */
        public final a m86761c(@NotNull Call.Factory callFactory) {
            this.callFactory = C5429d.m25160c(callFactory);
            return this;
        }

        @NotNull
        /* renamed from: d */
        public final a m86762d(@NotNull C29136b components) {
            this.componentRegistry = components;
            return this;
        }

        @NotNull
        /* renamed from: e */
        public final a m86763e(@NotNull OkHttpClient okHttpClient) {
            return m86761c(okHttpClient);
        }

        public a(@NotNull C29142h c29142h) {
            this.applicationContext = c29142h.getContext().getApplicationContext();
            this.defaults = c29142h.getDefaults();
            this.memoryCache = c29142h.m86778o();
            this.diskCache = c29142h.m86775l();
            this.callFactory = c29142h.m86772i();
            this.eventListenerFactory = c29142h.getEventListenerFactory();
            this.componentRegistry = c29142h.getComponentRegistry();
            this.options = c29142h.getOptions();
            c29142h.m86777n();
        }
    }
}
