package qw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.SerializationException;
import nw3.InterfaceC56341c;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63333c;
import qw3.InterfaceC63335e;

/* compiled from: AbstractDecoder.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u001b\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u00152\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00012\u0006\u0010+\u001a\u00020'H\u0016¢\u0006\u0004\b,\u0010-J5\u00102\u001a\u00028\u0000\"\n\b\u0000\u0010.*\u0004\u0018\u00010\u00052\f\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000/2\n\b\u0002\u00101\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u00022\u0006\u0010+\u001a\u00020'H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u0002062\u0006\u0010+\u001a\u00020'H\u0016¢\u0006\u0004\b7\u00108J\u001d\u0010:\u001a\u00020\b2\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\b:\u0010;J\u001d\u0010<\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\b<\u0010=J\u001d\u0010>\u001a\u00020\u00122\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\b>\u0010?J\u001d\u0010@\u001a\u00020\u00152\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\b@\u0010AJ\u001d\u0010B\u001a\u00020\u00182\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\bB\u0010CJ\u001d\u0010D\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\bD\u0010EJ\u001d\u0010F\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\bF\u0010GJ\u001d\u0010H\u001a\u00020!2\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\bH\u0010IJ\u001d\u0010J\u001a\u00020$2\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\bJ\u0010KJ\u001f\u0010L\u001a\u00020\u00012\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015H\u0016¢\u0006\u0004\bL\u0010MJ=\u0010N\u001a\u00028\u0000\"\u0004\b\u0000\u0010.2\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u00152\f\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000/2\b\u00101\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\bN\u0010OJC\u0010P\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010.*\u00020\u00052\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u00152\u000e\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000/2\b\u00101\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\bP\u0010O¨\u0006Q"}, m122960d2 = {"Lqw3/a;", "Lqw3/e;", "Lqw3/c;", "<init>", "()V", "", "J", "()Ljava/lang/Object;", "", "F", "()Z", "", "e", "()Ljava/lang/Void;", "C", "", "H", "()B", "", "l", "()S", "", "y", "()I", "", "h", "()J", "", "A", "()F", "", "m", "()D", "", "n", "()C", "", "p", "()Ljava/lang/String;", "Lpw3/f;", "enumDescriptor", "j", "(Lpw3/f;)I", "descriptor", "D", "(Lpw3/f;)Lqw3/e;", "T", "Lnw3/c;", "deserializer", "previousValue", "I", "(Lnw3/c;Ljava/lang/Object;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lpw3/f;)Lqw3/c;", "", "b", "(Lpw3/f;)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, Defaults.ABLY_VERSION_PARAM, "(Lpw3/f;I)Z", PhoneLaunchActivity.TAG, "(Lpw3/f;I)B", "t", "(Lpw3/f;I)S", "B", "(Lpw3/f;I)I", "k", "(Lpw3/f;I)J", "z", "(Lpw3/f;I)F", "r", "(Lpw3/f;I)D", "G", "(Lpw3/f;I)C", "s", "(Lpw3/f;I)Ljava/lang/String;", "g", "(Lpw3/f;I)Lqw3/e;", "q", "(Lpw3/f;ILnw3/c;Ljava/lang/Object;)Ljava/lang/Object;", "w", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qw3.a */
/* loaded from: classes11.dex */
public abstract class AbstractC63331a implements InterfaceC63335e, InterfaceC63333c {
    @Override // qw3.InterfaceC63335e
    /* renamed from: A */
    public float mo196923A() {
        Object objM196931J = m196931J();
        Intrinsics.m123813h(objM196931J, "null cannot be cast to non-null type kotlin.Float");
        return ((Float) objM196931J).floatValue();
    }

    @Override // qw3.InterfaceC63333c
    /* renamed from: B */
    public final int mo196924B(@NotNull InterfaceC61517f descriptor, int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo196953y();
    }

    @Override // qw3.InterfaceC63335e
    /* renamed from: C */
    public boolean mo196925C() {
        Object objM196931J = m196931J();
        Intrinsics.m123813h(objM196931J, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) objM196931J).booleanValue();
    }

    @Override // qw3.InterfaceC63335e
    @NotNull
    /* renamed from: D */
    public InterfaceC63335e mo196926D(@NotNull InterfaceC61517f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this;
    }

    @Override // qw3.InterfaceC63335e
    /* renamed from: F */
    public boolean mo196927F() {
        return true;
    }

    @Override // qw3.InterfaceC63333c
    /* renamed from: G */
    public final char mo196928G(@NotNull InterfaceC61517f descriptor, int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo196943n();
    }

    @Override // qw3.InterfaceC63335e
    /* renamed from: H */
    public abstract byte mo196929H();

    /* renamed from: I */
    public <T> T m196930I(@NotNull InterfaceC56341c<? extends T> deserializer, T previousValue) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return (T) mo196944o(deserializer);
    }

    @NotNull
    /* renamed from: J */
    public Object m196931J() {
        throw new SerializationException(Reflection.m123839c(getClass()) + " can't retrieve untyped values");
    }

    @Override // qw3.InterfaceC63333c
    /* renamed from: b */
    public void mo196932b(@NotNull InterfaceC61517f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }

    @Override // qw3.InterfaceC63335e
    @NotNull
    /* renamed from: c */
    public InterfaceC63333c mo196933c(@NotNull InterfaceC61517f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this;
    }

    @Override // qw3.InterfaceC63335e
    /* renamed from: e */
    public Void mo196934e() {
        return null;
    }

    @Override // qw3.InterfaceC63333c
    /* renamed from: f */
    public final byte mo196935f(@NotNull InterfaceC61517f descriptor, int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo196929H();
    }

    @Override // qw3.InterfaceC63333c
    @NotNull
    /* renamed from: g */
    public InterfaceC63335e mo196936g(@NotNull InterfaceC61517f descriptor, int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo196926D(descriptor.mo192109d(index));
    }

    @Override // qw3.InterfaceC63335e
    /* renamed from: h */
    public abstract long mo196937h();

    @Override // qw3.InterfaceC63333c
    /* renamed from: i */
    public boolean mo196938i() {
        return InterfaceC63333c.a.m196991b(this);
    }

    @Override // qw3.InterfaceC63335e
    /* renamed from: j */
    public int mo196939j(@NotNull InterfaceC61517f enumDescriptor) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        Object objM196931J = m196931J();
        Intrinsics.m123813h(objM196931J, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objM196931J).intValue();
    }

    @Override // qw3.InterfaceC63333c
    /* renamed from: k */
    public final long mo196940k(@NotNull InterfaceC61517f descriptor, int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo196937h();
    }

    @Override // qw3.InterfaceC63335e
    /* renamed from: l */
    public abstract short mo196941l();

    @Override // qw3.InterfaceC63335e
    /* renamed from: m */
    public double mo196942m() {
        Object objM196931J = m196931J();
        Intrinsics.m123813h(objM196931J, "null cannot be cast to non-null type kotlin.Double");
        return ((Double) objM196931J).doubleValue();
    }

    @Override // qw3.InterfaceC63335e
    /* renamed from: n */
    public char mo196943n() {
        Object objM196931J = m196931J();
        Intrinsics.m123813h(objM196931J, "null cannot be cast to non-null type kotlin.Char");
        return ((Character) objM196931J).charValue();
    }

    @Override // qw3.InterfaceC63335e
    /* renamed from: o */
    public <T> T mo196944o(@NotNull InterfaceC56341c<? extends T> interfaceC56341c) {
        return (T) InterfaceC63335e.a.m196994a(this, interfaceC56341c);
    }

    @Override // qw3.InterfaceC63335e
    @NotNull
    /* renamed from: p */
    public String mo196945p() {
        Object objM196931J = m196931J();
        Intrinsics.m123813h(objM196931J, "null cannot be cast to non-null type kotlin.String");
        return (String) objM196931J;
    }

    @Override // qw3.InterfaceC63333c
    /* renamed from: q */
    public <T> T mo196946q(@NotNull InterfaceC61517f descriptor, int index, @NotNull InterfaceC56341c<? extends T> deserializer, T previousValue) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return (T) m196930I(deserializer, previousValue);
    }

    @Override // qw3.InterfaceC63333c
    /* renamed from: r */
    public final double mo196947r(@NotNull InterfaceC61517f descriptor, int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo196942m();
    }

    @Override // qw3.InterfaceC63333c
    @NotNull
    /* renamed from: s */
    public final String mo196948s(@NotNull InterfaceC61517f descriptor, int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo196945p();
    }

    @Override // qw3.InterfaceC63333c
    /* renamed from: t */
    public final short mo196949t(@NotNull InterfaceC61517f descriptor, int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo196941l();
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
        return mo196925C();
    }

    @Override // qw3.InterfaceC63333c
    /* renamed from: w */
    public final <T> T mo196952w(@NotNull InterfaceC61517f descriptor, int index, @NotNull InterfaceC56341c<? extends T> deserializer, T previousValue) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return (deserializer.getDescriptor().mo192107b() || mo196927F()) ? (T) m196930I(deserializer, previousValue) : (T) mo196934e();
    }

    @Override // qw3.InterfaceC63335e
    /* renamed from: y */
    public abstract int mo196953y();

    @Override // qw3.InterfaceC63333c
    /* renamed from: z */
    public final float mo196954z(@NotNull InterfaceC61517f descriptor, int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo196923A();
    }
}
