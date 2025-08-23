package p265g9;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p283h9.InterfaceC31556g;
import p340j9.C36281l;
import p340j9.InterfaceC36277h;
import p375k9.InterfaceC38884b;
import p403l9.InterfaceC43281b;
import p429m9.InterfaceC46418d;
import p469o9.C57182m;
import p615t9.C71905c;

/* compiled from: ComponentRegistry.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001)B«\u0001\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u00120\u0010\b\u001a,\u0012(\u0012&\u0012\u0014\u0012\u0012\u0012\u0006\b\u0001\u0012\u00020\u0001\u0012\u0006\b\u0001\u0012\u00020\u00010\u0006\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u0002\u0012(\u0010\n\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\t\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u0002\u0012(\u0010\f\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000b\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u0002\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0002¢\u0006\u0004\b\u000f\u0010\u0010B\t\b\u0016¢\u0006\u0004\b\u000f\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0019J?\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001f\u0010 J?\u0010$\u001a\u0010\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00052\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b$\u0010%J\r\u0010'\u001a\u00020&¢\u0006\u0004\b'\u0010(R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,RA\u0010\b\u001a,\u0012(\u0012&\u0012\u0014\u0012\u0012\u0012\u0006\b\u0001\u0012\u00020\u0001\u0012\u0006\b\u0001\u0012\u00020\u00010\u0006\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u00028\u0006¢\u0006\f\n\u0004\b-\u0010*\u001a\u0004\b.\u0010,R9\u0010\n\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\t\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u00028\u0006¢\u0006\f\n\u0004\b+\u0010*\u001a\u0004\b/\u0010,R9\u0010\f\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000b\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u00028\u0006¢\u0006\f\n\u0004\b/\u0010*\u001a\u0004\b-\u0010,R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00028\u0006¢\u0006\f\n\u0004\b.\u0010*\u001a\u0004\b)\u0010,¨\u00060"}, m122960d2 = {"Lg9/b;", "", "", "Lk9/b;", "interceptors", "Lkotlin/Pair;", "Lm9/d;", "Ljava/lang/Class;", "mappers", "Ll9/b;", "keyers", "Lj9/h$a;", "fetcherFactories", "Lh9/g$a;", "decoderFactories", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "()V", "data", "Lo9/m;", UrlParamsAndKeys.optionsParam, "g", "(Ljava/lang/Object;Lo9/m;)Ljava/lang/Object;", "", PhoneLaunchActivity.TAG, "(Ljava/lang/Object;Lo9/m;)Ljava/lang/String;", "Lg9/e;", "imageLoader", "", "startIndex", "Lj9/h;", "j", "(Ljava/lang/Object;Lo9/m;Lg9/e;I)Lkotlin/Pair;", "Lj9/l;", "result", "Lh9/g;", "i", "(Lj9/l;Lo9/m;Lg9/e;I)Lkotlin/Pair;", "Lg9/b$a;", "h", "()Lg9/b$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "b", "e", "d", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: g9.b */
/* loaded from: classes12.dex */
public final class C29136b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC38884b> interceptors;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<Pair<InterfaceC46418d<? extends Object, ? extends Object>, Class<? extends Object>>> mappers;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final List<Pair<InterfaceC43281b<? extends Object>, Class<? extends Object>>> keyers;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<Pair<InterfaceC36277h.a<? extends Object>, Class<? extends Object>>> fetcherFactories;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC31556g.a> decoderFactories;

    public /* synthetic */ C29136b(List list, List list2, List list3, List list4, List list5, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, list3, list4, list5);
    }

    @NotNull
    /* renamed from: a */
    public final List<InterfaceC31556g.a> m86715a() {
        return this.decoderFactories;
    }

    @NotNull
    /* renamed from: b */
    public final List<Pair<InterfaceC36277h.a<? extends Object>, Class<? extends Object>>> m86716b() {
        return this.fetcherFactories;
    }

    @NotNull
    /* renamed from: c */
    public final List<InterfaceC38884b> m86717c() {
        return this.interceptors;
    }

    @NotNull
    /* renamed from: d */
    public final List<Pair<InterfaceC43281b<? extends Object>, Class<? extends Object>>> m86718d() {
        return this.keyers;
    }

    @NotNull
    /* renamed from: e */
    public final List<Pair<InterfaceC46418d<? extends Object, ? extends Object>, Class<? extends Object>>> m86719e() {
        return this.mappers;
    }

    /* renamed from: f */
    public final String m86720f(@NotNull Object data, @NotNull C57182m options) {
        List<Pair<InterfaceC43281b<? extends Object>, Class<? extends Object>>> list = this.keyers;
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            Pair<InterfaceC43281b<? extends Object>, Class<? extends Object>> pair = list.get(i14);
            InterfaceC43281b<? extends Object> interfaceC43281bM122967a = pair.m122967a();
            if (pair.m122968b().isAssignableFrom(data.getClass())) {
                Intrinsics.m123813h(interfaceC43281bM122967a, "null cannot be cast to non-null type coil.key.Keyer<kotlin.Any>");
                String strMo136568a = interfaceC43281bM122967a.mo136568a(data, options);
                if (strMo136568a != null) {
                    return strMo136568a;
                }
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: g */
    public final Object m86721g(@NotNull Object data, @NotNull C57182m options) {
        List<Pair<InterfaceC46418d<? extends Object, ? extends Object>, Class<? extends Object>>> list = this.mappers;
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            Pair<InterfaceC46418d<? extends Object, ? extends Object>, Class<? extends Object>> pair = list.get(i14);
            InterfaceC46418d<? extends Object, ? extends Object> interfaceC46418dM122967a = pair.m122967a();
            if (pair.m122968b().isAssignableFrom(data.getClass())) {
                Intrinsics.m123813h(interfaceC46418dM122967a, "null cannot be cast to non-null type coil.map.Mapper<kotlin.Any, *>");
                Object objMo146226a = interfaceC46418dM122967a.mo146226a(data, options);
                if (objMo146226a != null) {
                    data = objMo146226a;
                }
            }
        }
        return data;
    }

    @NotNull
    /* renamed from: h */
    public final a m86722h() {
        return new a(this);
    }

    @JvmOverloads
    /* renamed from: i */
    public final Pair<InterfaceC31556g, Integer> m86723i(@NotNull C36281l result, @NotNull C57182m options, @NotNull InterfaceC29139e imageLoader, int startIndex) {
        int size = this.decoderFactories.size();
        while (startIndex < size) {
            InterfaceC31556g interfaceC31556gMo93742a = this.decoderFactories.get(startIndex).mo93742a(result, options, imageLoader);
            if (interfaceC31556gMo93742a != null) {
                return TuplesKt.m122991a(interfaceC31556gMo93742a, Integer.valueOf(startIndex));
            }
            startIndex++;
        }
        return null;
    }

    @JvmOverloads
    /* renamed from: j */
    public final Pair<InterfaceC36277h, Integer> m86724j(@NotNull Object data, @NotNull C57182m options, @NotNull InterfaceC29139e imageLoader, int startIndex) {
        int size = this.fetcherFactories.size();
        while (startIndex < size) {
            Pair<InterfaceC36277h.a<? extends Object>, Class<? extends Object>> pair = this.fetcherFactories.get(startIndex);
            InterfaceC36277h.a<? extends Object> aVarM122967a = pair.m122967a();
            if (pair.m122968b().isAssignableFrom(data.getClass())) {
                Intrinsics.m123813h(aVarM122967a, "null cannot be cast to non-null type coil.fetch.Fetcher.Factory<kotlin.Any>");
                InterfaceC36277h interfaceC36277hMo108466a = aVarM122967a.mo108466a(data, options, imageLoader);
                if (interfaceC36277hMo108466a != null) {
                    return TuplesKt.m122991a(interfaceC36277hMo108466a, Integer.valueOf(startIndex));
                }
            }
            startIndex++;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C29136b(List<? extends InterfaceC38884b> list, List<? extends Pair<? extends InterfaceC46418d<? extends Object, ? extends Object>, ? extends Class<? extends Object>>> list2, List<? extends Pair<? extends InterfaceC43281b<? extends Object>, ? extends Class<? extends Object>>> list3, List<? extends Pair<? extends InterfaceC36277h.a<? extends Object>, ? extends Class<? extends Object>>> list4, List<? extends InterfaceC31556g.a> list5) {
        this.interceptors = list;
        this.mappers = list2;
        this.keyers = list3;
        this.fetcherFactories = list4;
        this.decoderFactories = list5;
    }

    /* compiled from: ComponentRegistry.kt */
    @Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ7\u0010\u0010\u001a\u00020\u0000\"\b\b\u0000\u0010\u000b*\u00020\u00012\u0010\u0010\r\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\u0004\b\u0010\u0010\u0011J3\u0010\u0014\u001a\u00020\u0000\"\b\b\u0000\u0010\u000b*\u00020\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00122\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\u0004\b\u0014\u0010\u0015J3\u0010\u0018\u001a\u00020\u0000\"\b\b\u0000\u0010\u000b*\u00020\u00012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u001eR \u0010#\u001a\b\u0012\u0004\u0012\u00020\u00070\u001f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010 \u001a\u0004\b!\u0010\"R@\u0010&\u001a(\u0012$\u0012\"\u0012\u0010\u0012\u000e\u0012\u0006\b\u0001\u0012\u00020\u0001\u0012\u0002\b\u00030\f\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000e0$0\u001f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010 \u001a\u0004\b%\u0010\"R<\u0010(\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0012\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000e0$0\u001f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b'\u0010\"R<\u0010*\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000e0$0\u001f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010 \u001a\u0004\b)\u0010\"R \u0010,\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010 \u001a\u0004\b+\u0010\"¨\u0006-"}, m122960d2 = {"Lg9/b$a;", "", "<init>", "()V", "Lg9/b;", "registry", "(Lg9/b;)V", "Lk9/b;", "interceptor", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lk9/b;)Lg9/b$a;", "T", "Lm9/d;", "mapper", "Ljava/lang/Class;", "type", "e", "(Lm9/d;Ljava/lang/Class;)Lg9/b$a;", "Ll9/b;", "keyer", "d", "(Ll9/b;Ljava/lang/Class;)Lg9/b$a;", "Lj9/h$a;", "factory", "b", "(Lj9/h$a;Ljava/lang/Class;)Lg9/b$a;", "Lh9/g$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lh9/g$a;)Lg9/b$a;", PhoneLaunchActivity.TAG, "()Lg9/b;", "", "Ljava/util/List;", "getInterceptors$coil_base_release", "()Ljava/util/List;", "interceptors", "Lkotlin/Pair;", "getMappers$coil_base_release", "mappers", "getKeyers$coil_base_release", "keyers", "h", "fetcherFactories", "g", "decoderFactories", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: g9.b$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final List<InterfaceC38884b> interceptors;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final List<Pair<InterfaceC46418d<? extends Object, ?>, Class<? extends Object>>> mappers;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final List<Pair<InterfaceC43281b<? extends Object>, Class<? extends Object>>> keyers;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final List<Pair<InterfaceC36277h.a<? extends Object>, Class<? extends Object>>> fetcherFactories;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final List<InterfaceC31556g.a> decoderFactories;

        public a() {
            this.interceptors = new ArrayList();
            this.mappers = new ArrayList();
            this.keyers = new ArrayList();
            this.fetcherFactories = new ArrayList();
            this.decoderFactories = new ArrayList();
        }

        @NotNull
        /* renamed from: a */
        public final a m86725a(@NotNull InterfaceC31556g.a factory) {
            this.decoderFactories.add(factory);
            return this;
        }

        @NotNull
        /* renamed from: b */
        public final <T> a m86726b(@NotNull InterfaceC36277h.a<T> factory, @NotNull Class<T> type) {
            this.fetcherFactories.add(TuplesKt.m122991a(factory, type));
            return this;
        }

        @NotNull
        /* renamed from: c */
        public final a m86727c(@NotNull InterfaceC38884b interceptor) {
            this.interceptors.add(interceptor);
            return this;
        }

        @NotNull
        /* renamed from: d */
        public final <T> a m86728d(@NotNull InterfaceC43281b<T> keyer, @NotNull Class<T> type) {
            this.keyers.add(TuplesKt.m122991a(keyer, type));
            return this;
        }

        @NotNull
        /* renamed from: e */
        public final <T> a m86729e(@NotNull InterfaceC46418d<T, ?> mapper, @NotNull Class<T> type) {
            this.mappers.add(TuplesKt.m122991a(mapper, type));
            return this;
        }

        @NotNull
        /* renamed from: f */
        public final C29136b m86730f() {
            return new C29136b(C71905c.m224432a(this.interceptors), C71905c.m224432a(this.mappers), C71905c.m224432a(this.keyers), C71905c.m224432a(this.fetcherFactories), C71905c.m224432a(this.decoderFactories), null);
        }

        @NotNull
        /* renamed from: g */
        public final List<InterfaceC31556g.a> m86731g() {
            return this.decoderFactories;
        }

        @NotNull
        /* renamed from: h */
        public final List<Pair<InterfaceC36277h.a<? extends Object>, Class<? extends Object>>> m86732h() {
            return this.fetcherFactories;
        }

        public a(@NotNull C29136b c29136b) {
            this.interceptors = CollectionsKt.m123358t1(c29136b.m86717c());
            this.mappers = CollectionsKt.m123358t1(c29136b.m86719e());
            this.keyers = CollectionsKt.m123358t1(c29136b.m86718d());
            this.fetcherFactories = CollectionsKt.m123358t1(c29136b.m86716b());
            this.decoderFactories = CollectionsKt.m123358t1(c29136b.m86715a());
        }
    }

    public C29136b() {
        this(C41063f.m123527n(), C41063f.m123527n(), C41063f.m123527n(), C41063f.m123527n(), C41063f.m123527n());
    }
}
