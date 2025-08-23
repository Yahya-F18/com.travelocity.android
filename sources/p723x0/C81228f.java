package p723x0;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.C53423d0;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SaveableStateHolder.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0002\u001a\u0010B1\u0012(\b\u0002\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00060\u00040\u0002¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000e\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00032\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0012\u001a$\u0012\u0004\u0012\u00020\u0003\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00060\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R4\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00060\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R$\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u00060\u0016R\u00020\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R$\u0010 \u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006!"}, m122960d2 = {"Lx0/f;", "Lx0/e;", "", "", "", "", "", "savedStates", "<init>", "(Ljava/util/Map;)V", Element.JSON_PROPERTY_KEY, "Lkotlin/Function0;", "", "content", "e", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "d", "(Ljava/lang/Object;)V", "h", "()Ljava/util/Map;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/Map;", "Lx0/f$d;", "b", "registryHolders", "Lx0/h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lx0/h;", "g", "()Lx0/h;", "i", "(Lx0/h;)V", "parentSaveableStateRegistry", "runtime-saveable_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: x0.f */
/* loaded from: classes.dex */
public final class C81228f implements InterfaceC81227e {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    @NotNull
    public static final InterfaceC81233k<C81228f, ?> f335393e = C81234l.m256829a(a.f335397d, b.f335398d);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<Object, Map<String, List<Object>>> savedStates;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Map<Object, d> registryHolders;

    /* renamed from: c, reason: from kotlin metadata */
    public InterfaceC81230h parentSaveableStateRegistry;

    /* compiled from: SaveableStateHolder.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0002\u0010\b\u001a$\u0012\u0004\u0012\u00020\u0004\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00070\u0005\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\b\u0010\t"}, m122960d2 = {"Lx0/m;", "Lx0/f;", "it", "", "", "", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Lx0/f;)Ljava/util/Map;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x0.f$a */
    public static final class a extends Lambda implements Function2<InterfaceC81235m, C81228f, Map<Object, Map<String, ? extends List<? extends Object>>>> {

        /* renamed from: d */
        public static final a f335397d = new a();

        public a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map<Object, Map<String, List<Object>>> invoke(@NotNull InterfaceC81235m interfaceC81235m, @NotNull C81228f c81228f) {
            return c81228f.m256811h();
        }
    }

    /* compiled from: SaveableStateHolder.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062&\u0010\u0005\u001a\"\u0012\u0004\u0012\u00020\u0001\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00040\u00020\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"", "", "", "", "", "it", "Lx0/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map;)Lx0/f;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x0.f$b */
    public static final class b extends Lambda implements Function1<Map<Object, Map<String, ? extends List<? extends Object>>>, C81228f> {

        /* renamed from: d */
        public static final b f335398d = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C81228f invoke(@NotNull Map<Object, Map<String, List<Object>>> map) {
            return new C81228f(map);
        }
    }

    /* compiled from: SaveableStateHolder.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lx0/f$c;", "", "<init>", "()V", "Lx0/k;", "Lx0/f;", "Saver", "Lx0/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lx0/k;", "runtime-saveable_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: x0.f$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC81233k<C81228f, ?> m256815a() {
            return C81228f.f335393e;
        }

        public Companion() {
        }
    }

    /* compiled from: SaveableStateHolder.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J5\u0010\u000b\u001a\u00020\n2&\u0010\t\u001a\"\u0012\u0004\u0012\u00020\u0001\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b0\u00060\u0005¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0017\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001b\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\r\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lx0/f$d;", "", Element.JSON_PROPERTY_KEY, "<init>", "(Lx0/f;Ljava/lang/Object;)V", "", "", "", "", "map", "", "b", "(Ljava/util/Map;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", "", "Z", "getShouldSave", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Z)V", "shouldSave", "Lx0/h;", "Lx0/h;", "()Lx0/h;", "registry", "runtime-saveable_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: x0.f$d */
    public final class d {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Object key;

        /* renamed from: b, reason: from kotlin metadata */
        public boolean shouldSave = true;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC81230h registry;

        /* compiled from: SaveableStateHolder.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"<anonymous>", "", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: x0.f$d$a */
        public static final class a extends Lambda implements Function1<Object, Boolean> {

            /* renamed from: d */
            public final /* synthetic */ C81228f f335403d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C81228f c81228f) {
                super(1);
                this.f335403d = c81228f;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull Object obj) {
                InterfaceC81230h parentSaveableStateRegistry = this.f335403d.getParentSaveableStateRegistry();
                return Boolean.valueOf(parentSaveableStateRegistry != null ? parentSaveableStateRegistry.mo8094a(obj) : true);
            }
        }

        public d(@NotNull Object obj) {
            this.key = obj;
            this.registry = C81232j.m256824a((Map) C81228f.this.savedStates.get(obj), new a(C81228f.this));
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InterfaceC81230h getRegistry() {
            return this.registry;
        }

        /* renamed from: b */
        public final void m256817b(@NotNull Map<Object, Map<String, List<Object>>> map) {
            if (this.shouldSave) {
                Map<String, List<Object>> mapMo8096c = this.registry.mo8096c();
                if (mapMo8096c.isEmpty()) {
                    map.remove(this.key);
                } else {
                    map.put(this.key, mapMo8096c);
                }
            }
        }

        /* renamed from: c */
        public final void m256818c(boolean z14) {
            this.shouldSave = z14;
        }
    }

    /* compiled from: SaveableStateHolder.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: x0.f$e */
    public static final class e extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: e */
        public final /* synthetic */ Object f335405e;

        /* renamed from: f */
        public final /* synthetic */ d f335406f;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"x0/f$e$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: x0.f$e$a */
        public static final class a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ d f335407a;

            /* renamed from: b */
            public final /* synthetic */ C81228f f335408b;

            /* renamed from: c */
            public final /* synthetic */ Object f335409c;

            public a(d dVar, C81228f c81228f, Object obj) {
                this.f335407a = dVar;
                this.f335408b = c81228f;
                this.f335409c = obj;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f335407a.m256817b(this.f335408b.savedStates);
                this.f335408b.registryHolders.remove(this.f335409c);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Object obj, d dVar) {
            super(1);
            this.f335405e = obj;
            this.f335406f = dVar;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 c53423d0) {
            boolean zContainsKey = C81228f.this.registryHolders.containsKey(this.f335405e);
            Object obj = this.f335405e;
            if (!zContainsKey) {
                C81228f.this.savedStates.remove(this.f335405e);
                C81228f.this.registryHolders.put(this.f335405e, this.f335406f);
                return new a(this.f335406f, C81228f.this, this.f335405e);
            }
            throw new IllegalArgumentException(("Key " + obj + " was used multiple times ").toString());
        }
    }

    /* compiled from: SaveableStateHolder.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: x0.f$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ Object f335411e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f335412f;

        /* renamed from: g */
        public final /* synthetic */ int f335413g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(Object obj, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14) {
            super(2);
            this.f335411e = obj;
            this.f335412f = function2;
            this.f335413g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C81228f.this.mo8098e(this.f335411e, this.f335412f, interfaceC3048a, C53512x1.m167679a(this.f335413g | 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C81228f() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // p723x0.InterfaceC81227e
    /* renamed from: d */
    public void mo8097d(@NotNull Object key) {
        d dVar = this.registryHolders.get(key);
        if (dVar != null) {
            dVar.m256818c(false);
        } else {
            this.savedStates.remove(key);
        }
    }

    @Override // p723x0.InterfaceC81227e
    /* renamed from: e */
    public void mo8098e(@NotNull Object obj, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1198538093);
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
                C3049b.m12472S(-1198538093, i15, -1, "androidx.compose.runtime.saveable.SaveableStateHolderImpl.SaveableStateProvider (SaveableStateHolder.kt:75)");
            }
            interfaceC3048aMo12172C.mo12253o(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SYNC_FAILED, obj);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                InterfaceC81230h interfaceC81230h = this.parentSaveableStateRegistry;
                if (!(interfaceC81230h != null ? interfaceC81230h.mo8094a(obj) : true)) {
                    throw new IllegalArgumentException(("Type of the key " + obj + " is not supported. On Android you can only use types which can be stored inside the Bundle.").toString());
                }
                objMo12199O = new d(obj);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            d dVar = (d) objMo12199O;
            C53482q.m167585a(C81232j.m256827d().m167645d(dVar.getRegistry()), function2, interfaceC3048aMo12172C, (i15 & 112) | C53504v1.f214261i);
            Unit unit = Unit.f159932a;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this) | interfaceC3048aMo12172C.mo12203Q(obj) | interfaceC3048aMo12172C.mo12203Q(dVar);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new e(obj, dVar);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            C90423g0.m167423c(unit, (Function1) objMo12199O2, interfaceC3048aMo12172C, 6);
            interfaceC3048aMo12172C.mo12195M();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new f(obj, function2, i14));
        }
    }

    /* renamed from: g, reason: from getter */
    public final InterfaceC81230h getParentSaveableStateRegistry() {
        return this.parentSaveableStateRegistry;
    }

    /* renamed from: h */
    public final Map<Object, Map<String, List<Object>>> m256811h() {
        Map<Object, Map<String, List<Object>>> mapM123589B = C41077t.m123589B(this.savedStates);
        Iterator<T> it = this.registryHolders.values().iterator();
        while (it.hasNext()) {
            ((d) it.next()).m256817b(mapM123589B);
        }
        if (mapM123589B.isEmpty()) {
            return null;
        }
        return mapM123589B;
    }

    /* renamed from: i */
    public final void m256812i(InterfaceC81230h interfaceC81230h) {
        this.parentSaveableStateRegistry = interfaceC81230h;
    }

    public C81228f(@NotNull Map<Object, Map<String, List<Object>>> map) {
        this.savedStates = map;
        this.registryHolders = new LinkedHashMap();
    }

    public /* synthetic */ C81228f(Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new LinkedHashMap() : map);
    }
}
