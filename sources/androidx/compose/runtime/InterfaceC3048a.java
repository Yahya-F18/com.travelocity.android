package androidx.compose.runtime;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import io.ably.lib.transport.Defaults;
import kotlin.AbstractC53474o;
import kotlin.C53504v1;
import kotlin.C53519z0;
import kotlin.InterfaceC53427e;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.InterfaceC53508w1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p795z0.InterfaceC86423a;

/* compiled from: Composer.kt */
@Metadata(m122959d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 t2\u00020\u0001:\u0001tJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0004H'¢\u0006\u0004\b\n\u0010\bJ!\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H'¢\u0006\u0004\b\u000e\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u0004H'¢\u0006\u0004\b\u000f\u0010\bJ\u000f\u0010\u0010\u001a\u00020\u0004H'¢\u0006\u0004\b\u0010\u0010\bJ\u0017\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H'¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0019\u001a\u00020\u00042\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H'¢\u0006\u0004\b\u001b\u0010\bJ\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001cH'¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0004H'¢\u0006\u0004\b \u0010\bJ\u000f\u0010!\u001a\u00020\u0004H'¢\u0006\u0004\b!\u0010\bJ#\u0010$\u001a\u00020\u0004\"\u0004\b\u0000\u0010\f2\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"H'¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0004H'¢\u0006\u0004\b&\u0010\bJ\u000f\u0010'\u001a\u00020\u0004H'¢\u0006\u0004\b'\u0010\bJ!\u0010(\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b(\u0010\rJ\u000f\u0010)\u001a\u00020\u0004H'¢\u0006\u0004\b)\u0010\bJ\u000f\u0010*\u001a\u00020\u0004H'¢\u0006\u0004\b*\u0010\bJ\u000f\u0010+\u001a\u00020\u0004H'¢\u0006\u0004\b+\u0010\bJ\u0017\u0010-\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u0002H'¢\u0006\u0004\b-\u0010\u0006JB\u00101\u001a\u00020\u0004\"\u0004\b\u0000\u0010$\"\u0004\b\u0001\u0010\f2\u0006\u0010\u0017\u001a\u00028\u00002\u001d\u00100\u001a\u0019\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040.¢\u0006\u0002\b/H'¢\u0006\u0004\b1\u00102J\u0011\u00103\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b3\u00104J\u0019\u00105\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b5\u00106J\u0019\u00107\u001a\u00020\u001c2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u001cH\u0017¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u0002H\u0017¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020=H\u0017¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020@H\u0017¢\u0006\u0004\bA\u0010BJ\u0017\u0010D\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020CH\u0017¢\u0006\u0004\bD\u0010EJ\u0019\u0010F\u001a\u00020\u001c2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0017¢\u0006\u0004\bF\u00108J\u0017\u0010I\u001a\u00020\u00042\u0006\u0010H\u001a\u00020GH'¢\u0006\u0004\bI\u0010JJ\u001d\u0010L\u001a\u00020\u00042\f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00040\"H'¢\u0006\u0004\bL\u0010%J#\u0010N\u001a\u00028\u0000\"\u0004\b\u0000\u0010\f2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000MH'¢\u0006\u0004\bN\u0010OJ#\u0010S\u001a\u00020\u00042\u0012\u0010R\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030Q0PH'¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u0004H'¢\u0006\u0004\bU\u0010\bJ\u001b\u0010V\u001a\u00020\u00042\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030QH'¢\u0006\u0004\bV\u0010WJ\u000f\u0010X\u001a\u00020\u0004H'¢\u0006\u0004\bX\u0010\bJ\u000f\u0010Y\u001a\u00020\u0004H&¢\u0006\u0004\bY\u0010\bJ\u000f\u0010[\u001a\u00020ZH'¢\u0006\u0004\b[\u0010\\R\u001e\u0010a\u001a\u0006\u0012\u0002\b\u00030]8&X§\u0004¢\u0006\f\u0012\u0004\b`\u0010\b\u001a\u0004\b^\u0010_R\u001a\u0010e\u001a\u00020\u001c8&X§\u0004¢\u0006\f\u0012\u0004\bd\u0010\b\u001a\u0004\bb\u0010cR\u001a\u0010h\u001a\u00020\u001c8&X§\u0004¢\u0006\f\u0012\u0004\bg\u0010\b\u001a\u0004\bf\u0010cR\u001a\u0010k\u001a\u00020\u001c8&X§\u0004¢\u0006\f\u0012\u0004\bj\u0010\b\u001a\u0004\bi\u0010cR\u001c\u0010o\u001a\u0004\u0018\u00010G8&X§\u0004¢\u0006\f\u0012\u0004\bn\u0010\b\u001a\u0004\bl\u0010mR\u001a\u0010s\u001a\u00020\u00028&X§\u0004¢\u0006\f\u0012\u0004\br\u0010\b\u001a\u0004\bp\u0010qR\u001a\u0010v\u001a\u00020\u00028&X§\u0004¢\u0006\f\u0012\u0004\bu\u0010\b\u001a\u0004\bt\u0010qR\u0014\u0010z\u001a\u00020w8&X¦\u0004¢\u0006\u0006\u001a\u0004\bx\u0010yR\u0014\u0010~\u001a\u00020{8&X¦\u0004¢\u0006\u0006\u001a\u0004\b|\u0010}R\u001e\u0010\u0083\u0001\u001a\u00020\u007f8gX§\u0004¢\u0006\u000f\u0012\u0005\b\u0082\u0001\u0010\b\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\u0082\u0001\u0002\u0084\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0085\u0001À\u0006\u0001"}, m122960d2 = {"Landroidx/compose/runtime/a;", "", "", Element.JSON_PROPERTY_KEY, "", "N", "(I)V", "Z", "()V", "u", "r", "dataKey", "T", "(ILjava/lang/Object;)V", "Y", "S", "J", "C", "(I)Landroidx/compose/runtime/a;", "Ln0/i2;", "F", "()Ln0/i2;", "Ln0/z0;", "value", "parameter", PhoneLaunchActivity.TAG, "(Ln0/z0;Ljava/lang/Object;)V", "p", "", "changed", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Z)V", "G", "n", "Lkotlin/Function0;", "factory", "V", "(Lkotlin/jvm/functions/Function0;)V", "j", "l", "o", "M", "U", "x", "marker", "h", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "block", "g", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "O", "()Ljava/lang/Object;", "I", "(Ljava/lang/Object;)V", "t", "(Ljava/lang/Object;)Z", Defaults.ABLY_VERSION_PARAM, "(Z)Z", "y", "(I)Z", "", "w", "(F)Z", "", "z", "(J)Z", "", "A", "(D)Z", "Q", "Ln0/w1;", "scope", "b", "(Ln0/w1;)V", "effect", "m", "Ln0/o;", "e", "(Ln0/o;)Ljava/lang/Object;", "", "Ln0/v1;", "values", "D", "([Ln0/v1;)V", "W", "R", "(Ln0/v1;)V", "k", "K", "Landroidx/compose/runtime/c;", "s", "()Landroidx/compose/runtime/c;", "Ln0/e;", "E", "()Ln0/e;", "getApplier$annotations", "applier", "B", "()Z", "getInserting$annotations", "inserting", "d", "getSkipping$annotations", "skipping", "q", "getDefaultsInvalid$annotations", "defaultsInvalid", "L", "()Ln0/w1;", "getRecomposeScope$annotations", "recomposeScope", "X", "()I", "getCompoundKeyHash$annotations", "compoundKeyHash", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "getCurrentMarker$annotations", "currentMarker", "Ln0/r;", "i", "()Ln0/r;", "currentCompositionLocalMap", "Lz0/a;", "P", "()Lz0/a;", "compositionData", "Lkotlin/coroutines/CoroutineContext;", "H", "()Lkotlin/coroutines/CoroutineContext;", "getApplyCoroutineContext$annotations", "applyCoroutineContext", "Landroidx/compose/runtime/ComposerImpl;", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.runtime.a */
/* loaded from: classes.dex */
public interface InterfaceC3048a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f17744a;

    /* compiled from: Composer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m122960d2 = {"Landroidx/compose/runtime/a$a;", "", "<init>", "()V", "b", "Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Object;", "Empty", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.runtime.a$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f17744a = new Companion();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Object Empty = new C89220a();

        /* compiled from: Composer.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"androidx/compose/runtime/a$a$a", "", "", "toString", "()Ljava/lang/String;", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.runtime.a$a$a, reason: collision with other inner class name */
        public static final class C89220a {
            @NotNull
            public String toString() {
                return "Empty";
            }
        }

        @NotNull
        /* renamed from: a */
        public final Object m12453a() {
            return Empty;
        }
    }

    /* renamed from: A */
    default boolean mo12166A(double value) {
        return mo12166A(value);
    }

    /* renamed from: B */
    boolean mo12169B();

    @NotNull
    /* renamed from: C */
    InterfaceC3048a mo12172C(int key);

    /* renamed from: D */
    void mo12175D(@NotNull C53504v1<?>[] values);

    @NotNull
    /* renamed from: E */
    InterfaceC53427e<?> mo12178E();

    /* renamed from: F */
    InterfaceC53450i2 mo12181F();

    /* renamed from: G */
    void mo12183G();

    @NotNull
    /* renamed from: H */
    CoroutineContext mo12185H();

    /* renamed from: I */
    void mo12187I(Object value);

    /* renamed from: J */
    void mo12189J();

    /* renamed from: K */
    void mo12191K();

    /* renamed from: L */
    InterfaceC53508w1 mo12193L();

    /* renamed from: M */
    void mo12195M();

    /* renamed from: N */
    void mo12197N(int key);

    /* renamed from: O */
    Object mo12199O();

    @NotNull
    /* renamed from: P */
    InterfaceC86423a mo12201P();

    /* renamed from: Q */
    default boolean mo12203Q(Object value) {
        return mo12268t(value);
    }

    /* renamed from: R */
    void mo12205R(@NotNull C53504v1<?> value);

    /* renamed from: S */
    void mo12207S();

    /* renamed from: T */
    void mo12209T(int key, Object dataKey);

    /* renamed from: U */
    void mo12211U();

    /* renamed from: V */
    <T> void mo12213V(@NotNull Function0<? extends T> factory);

    /* renamed from: W */
    void mo12215W();

    /* renamed from: X */
    int mo12217X();

    /* renamed from: Y */
    void mo12219Y();

    /* renamed from: Z */
    void mo12221Z();

    /* renamed from: a */
    int mo12223a();

    /* renamed from: b */
    void mo12226b(@NotNull InterfaceC53508w1 scope);

    /* renamed from: c */
    void mo12227c(boolean changed);

    /* renamed from: d */
    boolean mo12229d();

    /* renamed from: e */
    <T> T mo12231e(@NotNull AbstractC53474o<T> key);

    /* renamed from: f */
    void mo12233f(@NotNull C53519z0<?> value, Object parameter);

    /* renamed from: g */
    <V, T> void mo12235g(V value, @NotNull Function2<? super T, ? super V, Unit> block);

    /* renamed from: h */
    void mo12237h(int marker);

    @NotNull
    /* renamed from: i */
    InterfaceC53486r mo12239i();

    /* renamed from: j */
    void mo12241j();

    /* renamed from: k */
    void mo12243k();

    /* renamed from: l */
    void mo12244l();

    /* renamed from: m */
    void mo12247m(@NotNull Function0<Unit> effect);

    /* renamed from: n */
    void mo12250n();

    /* renamed from: o */
    void mo12253o(int key, Object dataKey);

    /* renamed from: p */
    void mo12256p();

    /* renamed from: q */
    boolean mo12259q();

    /* renamed from: r */
    void mo12262r();

    @NotNull
    /* renamed from: s */
    AbstractC3050c mo12265s();

    /* renamed from: t */
    boolean mo12268t(Object value);

    /* renamed from: u */
    void mo12271u(int key);

    /* renamed from: v */
    default boolean mo12274v(boolean value) {
        return mo12274v(value);
    }

    /* renamed from: w */
    default boolean mo12277w(float value) {
        return mo12277w(value);
    }

    /* renamed from: x */
    void mo12280x();

    /* renamed from: y */
    default boolean mo12283y(int value) {
        return mo12283y(value);
    }

    /* renamed from: z */
    default boolean mo12286z(long value) {
        return mo12286z(value);
    }
}
