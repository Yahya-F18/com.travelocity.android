package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.C53423d0;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p723x0.C81232j;
import p723x0.C81234l;
import p723x0.InterfaceC81227e;
import p723x0.InterfaceC81230h;
import p723x0.InterfaceC81233k;
import p723x0.InterfaceC81235m;

/* compiled from: LazySaveableStateHolder.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010#\n\u0002\b\u0003\b\u0002\u0018\u0000 \u001f2\u00020\u00012\u00020\u0002:\u0001\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005B1\b\u0016\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001\u0012\u001c\u0010\u000b\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\fJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0011\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0013J(\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\b2\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0014H\u0096\u0001¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t0\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\n2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0014H\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010!R/\u0010(\u001a\u0004\u0018\u00010\u00022\b\u0010\"\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\n0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010*¨\u0006,"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/k0;", "Lx0/h;", "Lx0/e;", "wrappedRegistry", "<init>", "(Lx0/h;)V", "parentRegistry", "", "", "", "", "restoredValues", "(Lx0/h;Ljava/util/Map;)V", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Z", Element.JSON_PROPERTY_KEY, PhoneLaunchActivity.TAG, "(Ljava/lang/String;)Ljava/lang/Object;", "Lkotlin/Function0;", "valueProvider", "Lx0/h$a;", "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Lx0/h$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/Map;", "", "content", "e", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "d", "(Ljava/lang/Object;)V", "Lx0/h;", "<set-?>", "Ln0/i1;", "h", "()Lx0/e;", "i", "(Lx0/e;)V", "wrappedHolder", "", "Ljava/util/Set;", "previouslyComposedKeys", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.layout.k0 */
/* loaded from: classes.dex */
public final class C2170k0 implements InterfaceC81230h, InterfaceC81227e {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC81230h wrappedRegistry;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 wrappedHolder;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Set<Object> previouslyComposedKeys;

    /* compiled from: LazySaveableStateHolder.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"<anonymous>", "", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.layout.k0$a */
    public static final class a extends Lambda implements Function1<Object, Boolean> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC81230h f10851d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC81230h interfaceC81230h) {
            super(1);
            this.f10851d = interfaceC81230h;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function1
        @NotNull
        public final Boolean invoke(@NotNull Object obj) {
            InterfaceC81230h interfaceC81230h = this.f10851d;
            return Boolean.valueOf(interfaceC81230h != null ? interfaceC81230h.mo8094a(obj) : true);
        }
    }

    /* compiled from: LazySaveableStateHolder.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n0\b0\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/k0$b;", "", "<init>", "()V", "Lx0/h;", "parentRegistry", "Lx0/k;", "Landroidx/compose/foundation/lazy/layout/k0;", "", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/h;)Lx0/k;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.layout.k0$b, reason: from kotlin metadata */
    public static final class Companion {

        /* compiled from: LazySaveableStateHolder.kt */
        @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"Lx0/m;", "Landroidx/compose/foundation/lazy/layout/k0;", "it", "", "", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Landroidx/compose/foundation/lazy/layout/k0;)Ljava/util/Map;"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.foundation.lazy.layout.k0$b$a */
        public static final class a extends Lambda implements Function2<InterfaceC81235m, C2170k0, Map<String, ? extends List<? extends Object>>> {

            /* renamed from: d */
            public static final a f10852d = new a();

            public a() {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Map<String, List<Object>> invoke(@NotNull InterfaceC81235m interfaceC81235m, @NotNull C2170k0 c2170k0) {
                Map<String, List<Object>> mapMo8096c = c2170k0.mo8096c();
                if (mapMo8096c.isEmpty()) {
                    return null;
                }
                return mapMo8096c;
            }
        }

        /* compiled from: LazySaveableStateHolder.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u001a\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"", "", "", "", "restored", "Landroidx/compose/foundation/lazy/layout/k0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map;)Landroidx/compose/foundation/lazy/layout/k0;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.lazy.layout.k0$b$b, reason: collision with other inner class name */
        public static final class C89095b extends Lambda implements Function1<Map<String, ? extends List<? extends Object>>, C2170k0> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC81230h f10853d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89095b(InterfaceC81230h interfaceC81230h) {
                super(1);
                this.f10853d = interfaceC81230h;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C2170k0 invoke(@NotNull Map<String, ? extends List<? extends Object>> map) {
                return new C2170k0(this.f10853d, map);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC81233k<C2170k0, Map<String, List<Object>>> m8102a(InterfaceC81230h parentRegistry) {
            return C81234l.m256829a(a.f10852d, new C89095b(parentRegistry));
        }

        public Companion() {
        }
    }

    /* compiled from: LazySaveableStateHolder.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.lazy.layout.k0$c */
    public static final class c extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: e */
        public final /* synthetic */ Object f10855e;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"androidx/compose/foundation/lazy/layout/k0$c$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: androidx.compose.foundation.lazy.layout.k0$c$a */
        public static final class a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ C2170k0 f10856a;

            /* renamed from: b */
            public final /* synthetic */ Object f10857b;

            public a(C2170k0 c2170k0, Object obj) {
                this.f10856a = c2170k0;
                this.f10857b = obj;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f10856a.previouslyComposedKeys.add(this.f10857b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Object obj) {
            super(1);
            this.f10855e = obj;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 c53423d0) {
            C2170k0.this.previouslyComposedKeys.remove(this.f10855e);
            return new a(C2170k0.this, this.f10855e);
        }
    }

    /* compiled from: LazySaveableStateHolder.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.layout.k0$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ Object f10859e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f10860f;

        /* renamed from: g */
        public final /* synthetic */ int f10861g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Object obj, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14) {
            super(2);
            this.f10859e = obj;
            this.f10860f = function2;
            this.f10861g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2170k0.this.mo8098e(this.f10859e, this.f10860f, interfaceC3048a, C53512x1.m167679a(this.f10861g | 1));
        }
    }

    public C2170k0(@NotNull InterfaceC81230h interfaceC81230h) {
        this.wrappedRegistry = interfaceC81230h;
        this.wrappedHolder = C53513x2.m167685f(null, null, 2, null);
        this.previouslyComposedKeys = new LinkedHashSet();
    }

    @Override // p723x0.InterfaceC81230h
    /* renamed from: a */
    public boolean mo8094a(@NotNull Object value) {
        return this.wrappedRegistry.mo8094a(value);
    }

    @Override // p723x0.InterfaceC81230h
    @NotNull
    /* renamed from: b */
    public InterfaceC81230h.a mo8095b(@NotNull String key, @NotNull Function0<? extends Object> valueProvider) {
        return this.wrappedRegistry.mo8095b(key, valueProvider);
    }

    @Override // p723x0.InterfaceC81230h
    @NotNull
    /* renamed from: c */
    public Map<String, List<Object>> mo8096c() {
        InterfaceC81227e interfaceC81227eM8100h = m8100h();
        if (interfaceC81227eM8100h != null) {
            Iterator<T> it = this.previouslyComposedKeys.iterator();
            while (it.hasNext()) {
                interfaceC81227eM8100h.mo8097d(it.next());
            }
        }
        return this.wrappedRegistry.mo8096c();
    }

    @Override // p723x0.InterfaceC81227e
    /* renamed from: d */
    public void mo8097d(@NotNull Object key) {
        InterfaceC81227e interfaceC81227eM8100h = m8100h();
        if (interfaceC81227eM8100h == null) {
            throw new IllegalArgumentException("null wrappedHolder");
        }
        interfaceC81227eM8100h.mo8097d(key);
    }

    @Override // p723x0.InterfaceC81227e
    /* renamed from: e */
    public void mo8098e(@NotNull Object obj, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-697180401);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(obj) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-697180401, i15, -1, "androidx.compose.foundation.lazy.layout.LazySaveableStateHolder.SaveableStateProvider (LazySaveableStateHolder.kt:82)");
            }
            InterfaceC81227e interfaceC81227eM8100h = m8100h();
            if (interfaceC81227eM8100h == null) {
                throw new IllegalArgumentException("null wrappedHolder");
            }
            int i16 = i15 & 14;
            interfaceC81227eM8100h.mo8098e(obj, function2, interfaceC3048aMo12172C, i15 & WebSocketProtocol.PAYLOAD_SHORT);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this) | interfaceC3048aMo12172C.mo12203Q(obj);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new c(obj);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C90423g0.m167423c(obj, (Function1) objMo12199O, interfaceC3048aMo12172C, i16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(obj, function2, i14));
        }
    }

    @Override // p723x0.InterfaceC81230h
    /* renamed from: f */
    public Object mo8099f(@NotNull String key) {
        return this.wrappedRegistry.mo8099f(key);
    }

    /* renamed from: h */
    public final InterfaceC81227e m8100h() {
        return (InterfaceC81227e) this.wrappedHolder.getValue();
    }

    /* renamed from: i */
    public final void m8101i(InterfaceC81227e interfaceC81227e) {
        this.wrappedHolder.setValue(interfaceC81227e);
    }

    public C2170k0(InterfaceC81230h interfaceC81230h, Map<String, ? extends List<? extends Object>> map) {
        this(C81232j.m256824a(map, new a(interfaceC81230h)));
    }
}
