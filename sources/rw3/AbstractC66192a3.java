package rw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nw3.InterfaceC56341c;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63333c;
import qw3.InterfaceC63335e;

/* compiled from: Tagged.kt */
@Metadata(m122959d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0001\n\u0002\b.\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b'\u0018\u0000*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u00012\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\u000b\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00072\u0006\u0010\b\u001a\u00028\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u00028\u0000*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000eH$¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020#2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020&2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020)2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b*\u0010+J\u001f\u0010-\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010,\u001a\u00020\rH\u0014¢\u0006\u0004\b-\u0010.J\u001f\u00100\u001a\u00020\u00032\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010/\u001a\u00020\rH\u0014¢\u0006\u0004\b0\u00101J3\u00105\u001a\u00028\u0001\"\n\b\u0001\u00100*\u0004\u0018\u00010\u00012\f\u00103\u001a\b\u0012\u0004\u0012\u00028\u0001022\b\u00104\u001a\u0004\u0018\u00018\u0001H\u0014¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\u00032\u0006\u00107\u001a\u00020\rH\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u0004\u0018\u00010:¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\u0012¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020\u0015¢\u0006\u0004\b?\u0010@J\r\u0010A\u001a\u00020\u0018¢\u0006\u0004\bA\u0010BJ\r\u0010C\u001a\u00020\u000e¢\u0006\u0004\bC\u0010DJ\r\u0010E\u001a\u00020\u001d¢\u0006\u0004\bE\u0010FJ\r\u0010G\u001a\u00020 ¢\u0006\u0004\bG\u0010HJ\r\u0010I\u001a\u00020#¢\u0006\u0004\bI\u0010JJ\r\u0010K\u001a\u00020&¢\u0006\u0004\bK\u0010LJ\r\u0010M\u001a\u00020)¢\u0006\u0004\bM\u0010NJ\u0015\u0010O\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020\r¢\u0006\u0004\bO\u0010PJ\u001d\u0010Q\u001a\u00020\u00122\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bQ\u0010RJ\u001d\u0010S\u001a\u00020\u00152\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bS\u0010TJ\u001d\u0010U\u001a\u00020\u00182\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bU\u0010VJ\u001d\u0010W\u001a\u00020\u000e2\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bW\u0010XJ\u001d\u0010Y\u001a\u00020\u001d2\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bY\u0010ZJ\u001d\u0010[\u001a\u00020 2\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b[\u0010\\J\u001d\u0010]\u001a\u00020#2\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b]\u0010^J\u001d\u0010_\u001a\u00020&2\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b_\u0010`J\u001d\u0010a\u001a\u00020)2\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\ba\u0010bJ\u001d\u0010c\u001a\u00020\u00032\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bc\u0010dJA\u0010e\u001a\u00028\u0001\"\n\b\u0001\u00100*\u0004\u0018\u00010\u00012\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u00103\u001a\b\u0012\u0004\u0012\u00028\u0001022\b\u00104\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\be\u0010fJC\u0010g\u001a\u0004\u0018\u00018\u0001\"\b\b\u0001\u00100*\u00020\u00012\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u0001022\b\u00104\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\bg\u0010fJ\u0017\u0010j\u001a\u00020i2\u0006\u0010h\u001a\u00028\u0000H\u0004¢\u0006\u0004\bj\u0010kJ\u000f\u0010l\u001a\u00028\u0000H\u0004¢\u0006\u0004\bl\u0010mR*\u0010t\u001a\u0012\u0012\u0004\u0012\u00028\u00000nj\b\u0012\u0004\u0012\u00028\u0000`o8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010sR\u0016\u0010v\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010\u0010R\u0016\u0010x\u001a\u0004\u0018\u00018\u00008DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bw\u0010m¨\u0006y"}, m122960d2 = {"Lrw3/a3;", "", "Tag", "Lqw3/e;", "Lqw3/c;", "<init>", "()V", "E", "tag", "Lkotlin/Function0;", "block", "d0", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Lpw3/f;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Z", "(Lpw3/f;I)Ljava/lang/Object;", "", "N", "(Ljava/lang/Object;)Z", "", "O", "(Ljava/lang/Object;)B", "", "W", "(Ljava/lang/Object;)S", "U", "(Ljava/lang/Object;)I", "", "V", "(Ljava/lang/Object;)J", "", "S", "(Ljava/lang/Object;)F", "", "Q", "(Ljava/lang/Object;)D", "", "P", "(Ljava/lang/Object;)C", "", "X", "(Ljava/lang/Object;)Ljava/lang/String;", "enumDescriptor", "R", "(Ljava/lang/Object;Lpw3/f;)I", "inlineDescriptor", "T", "(Ljava/lang/Object;Lpw3/f;)Lqw3/e;", "Lnw3/c;", "deserializer", "previousValue", "M", "(Lnw3/c;Ljava/lang/Object;)Ljava/lang/Object;", "descriptor", "D", "(Lpw3/f;)Lqw3/e;", "", "e", "()Ljava/lang/Void;", "C", "()Z", "H", "()B", "l", "()S", "y", "()I", "h", "()J", "A", "()F", "m", "()D", "n", "()C", "p", "()Ljava/lang/String;", "j", "(Lpw3/f;)I", Defaults.ABLY_VERSION_PARAM, "(Lpw3/f;I)Z", PhoneLaunchActivity.TAG, "(Lpw3/f;I)B", "t", "(Lpw3/f;I)S", "B", "(Lpw3/f;I)I", "k", "(Lpw3/f;I)J", "z", "(Lpw3/f;I)F", "r", "(Lpw3/f;I)D", "G", "(Lpw3/f;I)C", "s", "(Lpw3/f;I)Ljava/lang/String;", "g", "(Lpw3/f;I)Lqw3/e;", "q", "(Lpw3/f;ILnw3/c;Ljava/lang/Object;)Ljava/lang/Object;", "w", "name", "", "c0", "(Ljava/lang/Object;)V", "b0", "()Ljava/lang/Object;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/ArrayList;", "a0", "()Ljava/util/ArrayList;", "tagStack", "b", "flag", "Y", "currentTagOrNull", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rw3.a3 */
/* loaded from: classes11.dex */
public abstract class AbstractC66192a3<Tag> implements InterfaceC63335e, InterfaceC63333c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<Tag> tagStack = new ArrayList<>();

    /* renamed from: b, reason: from kotlin metadata */
    public boolean flag;

    /* renamed from: K */
    public static final Object m207571K(AbstractC66192a3 abstractC66192a3, InterfaceC56341c interfaceC56341c, Object obj) {
        return (interfaceC56341c.getDescriptor().mo192107b() || abstractC66192a3.mo196927F()) ? abstractC66192a3.m207573M(interfaceC56341c, obj) : abstractC66192a3.mo196934e();
    }

    /* renamed from: L */
    public static final Object m207572L(AbstractC66192a3 abstractC66192a3, InterfaceC56341c interfaceC56341c, Object obj) {
        return abstractC66192a3.m207573M(interfaceC56341c, obj);
    }

    @Override // qw3.InterfaceC63335e
    /* renamed from: A */
    public final float mo196923A() {
        return mo207579S(m207588b0());
    }

    @Override // qw3.InterfaceC63333c
    /* renamed from: B */
    public final int mo196924B(@NotNull InterfaceC61517f descriptor, int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo207581U(mo207586Z(descriptor, index));
    }

    @Override // qw3.InterfaceC63335e
    /* renamed from: C */
    public final boolean mo196925C() {
        return mo207574N(m207588b0());
    }

    @Override // qw3.InterfaceC63335e
    @NotNull
    /* renamed from: D */
    public InterfaceC63335e mo196926D(@NotNull InterfaceC61517f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo207580T(m207588b0(), descriptor);
    }

    @Override // qw3.InterfaceC63333c
    /* renamed from: G */
    public final char mo196928G(@NotNull InterfaceC61517f descriptor, int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo207576P(mo207586Z(descriptor, index));
    }

    @Override // qw3.InterfaceC63335e
    /* renamed from: H */
    public final byte mo196929H() {
        return mo207575O(m207588b0());
    }

    /* renamed from: M */
    public <T> T m207573M(@NotNull InterfaceC56341c<? extends T> deserializer, T previousValue) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return (T) mo196944o(deserializer);
    }

    /* renamed from: N */
    public abstract boolean mo207574N(Tag tag);

    /* renamed from: O */
    public abstract byte mo207575O(Tag tag);

    /* renamed from: P */
    public abstract char mo207576P(Tag tag);

    /* renamed from: Q */
    public abstract double mo207577Q(Tag tag);

    /* renamed from: R */
    public abstract int mo207578R(Tag tag, @NotNull InterfaceC61517f enumDescriptor);

    /* renamed from: S */
    public abstract float mo207579S(Tag tag);

    @NotNull
    /* renamed from: T */
    public InterfaceC63335e mo207580T(Tag tag, @NotNull InterfaceC61517f inlineDescriptor) {
        Intrinsics.checkNotNullParameter(inlineDescriptor, "inlineDescriptor");
        m207589c0(tag);
        return this;
    }

    /* renamed from: U */
    public abstract int mo207581U(Tag tag);

    /* renamed from: V */
    public abstract long mo207582V(Tag tag);

    /* renamed from: W */
    public abstract short mo207583W(Tag tag);

    @NotNull
    /* renamed from: X */
    public abstract String mo207584X(Tag tag);

    /* renamed from: Y */
    public final Tag m207585Y() {
        return (Tag) CollectionsKt.m123306I0(this.tagStack);
    }

    /* renamed from: Z */
    public abstract Tag mo207586Z(@NotNull InterfaceC61517f interfaceC61517f, int i14);

    @NotNull
    /* renamed from: a0 */
    public final ArrayList<Tag> m207587a0() {
        return this.tagStack;
    }

    /* renamed from: b0 */
    public final Tag m207588b0() {
        ArrayList<Tag> arrayList = this.tagStack;
        Tag tagRemove = arrayList.remove(C41063f.m123529p(arrayList));
        this.flag = true;
        return tagRemove;
    }

    /* renamed from: c0 */
    public final void m207589c0(Tag name) {
        this.tagStack.add(name);
    }

    /* renamed from: d0 */
    public final <E> E m207590d0(Tag tag, Function0<? extends E> block) {
        m207589c0(tag);
        E eInvoke = block.invoke();
        if (!this.flag) {
            m207588b0();
        }
        this.flag = false;
        return eInvoke;
    }

    @Override // qw3.InterfaceC63335e
    /* renamed from: e */
    public final Void mo196934e() {
        return null;
    }

    @Override // qw3.InterfaceC63333c
    /* renamed from: f */
    public final byte mo196935f(@NotNull InterfaceC61517f descriptor, int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo207575O(mo207586Z(descriptor, index));
    }

    @Override // qw3.InterfaceC63333c
    @NotNull
    /* renamed from: g */
    public final InterfaceC63335e mo196936g(@NotNull InterfaceC61517f descriptor, int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo207580T(mo207586Z(descriptor, index), descriptor.mo192109d(index));
    }

    @Override // qw3.InterfaceC63335e
    /* renamed from: h */
    public final long mo196937h() {
        return mo207582V(m207588b0());
    }

    @Override // qw3.InterfaceC63333c
    /* renamed from: i */
    public boolean mo196938i() {
        return InterfaceC63333c.a.m196991b(this);
    }

    @Override // qw3.InterfaceC63335e
    /* renamed from: j */
    public final int mo196939j(@NotNull InterfaceC61517f enumDescriptor) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        return mo207578R(m207588b0(), enumDescriptor);
    }

    @Override // qw3.InterfaceC63333c
    /* renamed from: k */
    public final long mo196940k(@NotNull InterfaceC61517f descriptor, int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo207582V(mo207586Z(descriptor, index));
    }

    @Override // qw3.InterfaceC63335e
    /* renamed from: l */
    public final short mo196941l() {
        return mo207583W(m207588b0());
    }

    @Override // qw3.InterfaceC63335e
    /* renamed from: m */
    public final double mo196942m() {
        return mo207577Q(m207588b0());
    }

    @Override // qw3.InterfaceC63335e
    /* renamed from: n */
    public final char mo196943n() {
        return mo207576P(m207588b0());
    }

    @Override // qw3.InterfaceC63335e
    /* renamed from: o */
    public abstract <T> T mo196944o(@NotNull InterfaceC56341c<? extends T> interfaceC56341c);

    @Override // qw3.InterfaceC63335e
    @NotNull
    /* renamed from: p */
    public final String mo196945p() {
        return mo207584X(m207588b0());
    }

    @Override // qw3.InterfaceC63333c
    /* renamed from: q */
    public final <T> T mo196946q(@NotNull InterfaceC61517f descriptor, int index, @NotNull final InterfaceC56341c<? extends T> deserializer, final T previousValue) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return (T) m207590d0(mo207586Z(descriptor, index), new Function0() { // from class: rw3.y2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractC66192a3.m207572L(this.f265863d, deserializer, previousValue);
            }
        });
    }

    @Override // qw3.InterfaceC63333c
    /* renamed from: r */
    public final double mo196947r(@NotNull InterfaceC61517f descriptor, int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo207577Q(mo207586Z(descriptor, index));
    }

    @Override // qw3.InterfaceC63333c
    @NotNull
    /* renamed from: s */
    public final String mo196948s(@NotNull InterfaceC61517f descriptor, int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo207584X(mo207586Z(descriptor, index));
    }

    @Override // qw3.InterfaceC63333c
    /* renamed from: t */
    public final short mo196949t(@NotNull InterfaceC61517f descriptor, int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo207583W(mo207586Z(descriptor, index));
    }

    @Override // qw3.InterfaceC63333c
    /* renamed from: u */
    public int mo196950u(@NotNull InterfaceC61517f interfaceC61517f) {
        return InterfaceC63333c.a.m196990a(this, interfaceC61517f);
    }

    @Override // qw3.InterfaceC63333c
    /* renamed from: v */
    public final boolean mo196951v(@NotNull InterfaceC61517f descriptor, int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo207574N(mo207586Z(descriptor, index));
    }

    @Override // qw3.InterfaceC63333c
    /* renamed from: w */
    public final <T> T mo196952w(@NotNull InterfaceC61517f descriptor, int index, @NotNull final InterfaceC56341c<? extends T> deserializer, final T previousValue) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return (T) m207590d0(mo207586Z(descriptor, index), new Function0() { // from class: rw3.z2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractC66192a3.m207571K(this.f265871d, deserializer, previousValue);
            }
        });
    }

    @Override // qw3.InterfaceC63335e
    /* renamed from: y */
    public final int mo196953y() {
        return mo207581U(m207588b0());
    }

    @Override // qw3.InterfaceC63333c
    /* renamed from: z */
    public final float mo196954z(@NotNull InterfaceC61517f descriptor, int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo207579S(mo207586Z(descriptor, index));
    }
}
