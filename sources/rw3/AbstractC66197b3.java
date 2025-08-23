package rw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.SerializationException;
import nw3.InterfaceC56356q;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import qw3.InterfaceC63336f;

/* compiled from: Tagged.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b7\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u0000*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u00012\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\u00028\u0000*\u00020\u00072\u0006\u0010\n\u001a\u00020\tH$¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u001eH\u0014¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020!H\u0014¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u000bH\u0014¢\u0006\u0004\b$\u0010%J\u001f\u0010'\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020&H\u0014¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020)H\u0014¢\u0006\u0004\b*\u0010+J'\u0010.\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010,\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\tH\u0014¢\u0006\u0004\b.\u0010/J\u001f\u00101\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u00100\u001a\u00020\u0007H\u0014¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u00032\u0006\u00103\u001a\u00020\u0007H\u0016¢\u0006\u0004\b4\u00105J\u0015\u00106\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b6\u00107J\u0015\u00108\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0015¢\u0006\u0004\b8\u00109J\u0015\u0010:\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0018¢\u0006\u0004\b:\u0010;J\u0015\u0010<\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b<\u0010=J\u0015\u0010>\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u001b¢\u0006\u0004\b>\u0010?J\u0015\u0010@\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u001e¢\u0006\u0004\b@\u0010AJ\u0015\u0010B\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020!¢\u0006\u0004\bB\u0010CJ\u0015\u0010D\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020&¢\u0006\u0004\bD\u0010EJ\u0015\u0010F\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020)¢\u0006\u0004\bF\u0010GJ\u001d\u0010H\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\bH\u0010IJ\u0015\u0010J\u001a\u00020\u00122\u0006\u00103\u001a\u00020\u0007¢\u0006\u0004\bJ\u0010KJ\u0017\u0010L\u001a\u00020\u00122\u0006\u00103\u001a\u00020\u0007H\u0014¢\u0006\u0004\bL\u0010KJ%\u0010M\u001a\u00020\u00122\u0006\u00103\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\bM\u0010NJ%\u0010O\u001a\u00020\u00122\u0006\u00103\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0015¢\u0006\u0004\bO\u0010PJ%\u0010Q\u001a\u00020\u00122\u0006\u00103\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0018¢\u0006\u0004\bQ\u0010RJ%\u0010S\u001a\u00020\u00122\u0006\u00103\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\bS\u0010TJ%\u0010U\u001a\u00020\u00122\u0006\u00103\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u001b¢\u0006\u0004\bU\u0010VJ%\u0010W\u001a\u00020\u00122\u0006\u00103\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u001e¢\u0006\u0004\bW\u0010XJ%\u0010Y\u001a\u00020\u00122\u0006\u00103\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020!¢\u0006\u0004\bY\u0010ZJ%\u0010[\u001a\u00020\u00122\u0006\u00103\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020&¢\u0006\u0004\b[\u0010\\J%\u0010]\u001a\u00020\u00122\u0006\u00103\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020)¢\u0006\u0004\b]\u0010^J\u001d\u0010_\u001a\u00020\u00032\u0006\u00103\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b_\u0010`JA\u0010c\u001a\u00020\u0012\"\n\b\u0001\u0010L*\u0004\u0018\u00010\u00012\u0006\u00103\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\f\u0010b\u001a\b\u0012\u0004\u0012\u00028\u00010a2\u0006\u0010\u0011\u001a\u00028\u0001H\u0016¢\u0006\u0004\bc\u0010dJA\u0010e\u001a\u00020\u0012\"\b\b\u0001\u0010L*\u00020\u00012\u0006\u00103\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\f\u0010b\u001a\b\u0012\u0004\u0012\u00028\u00010a2\b\u0010\u0011\u001a\u0004\u0018\u00018\u0001H\u0016¢\u0006\u0004\be\u0010dJ\u0017\u0010g\u001a\u00020\u00122\u0006\u0010f\u001a\u00028\u0000H\u0004¢\u0006\u0004\bg\u0010hJ\u000f\u0010i\u001a\u00028\u0000H\u0004¢\u0006\u0004\bi\u0010jR$\u0010o\u001a\u0012\u0012\u0004\u0012\u00028\u00000kj\b\u0012\u0004\u0012\u00028\u0000`l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u0014\u0010q\u001a\u00028\u00008DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bp\u0010jR\u0016\u0010s\u001a\u0004\u0018\u00018\u00008DX\u0084\u0004¢\u0006\u0006\u001a\u0004\br\u0010j¨\u0006t"}, m122960d2 = {"Lrw3/b3;", "", "Tag", "Lqw3/f;", "Lqw3/d;", "<init>", "()V", "Lpw3/f;", "desc", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "G", "(Lpw3/f;I)Z", "W", "(Lpw3/f;I)Ljava/lang/Object;", "tag", "value", "", "P", "(Ljava/lang/Object;I)V", "", "J", "(Ljava/lang/Object;B)V", "", "R", "(Ljava/lang/Object;S)V", "", "Q", "(Ljava/lang/Object;J)V", "", "N", "(Ljava/lang/Object;F)V", "", "L", "(Ljava/lang/Object;D)V", "I", "(Ljava/lang/Object;Z)V", "", "K", "(Ljava/lang/Object;C)V", "", "S", "(Ljava/lang/Object;Ljava/lang/String;)V", "enumDescriptor", "ordinal", "M", "(Ljava/lang/Object;Lpw3/f;I)V", "inlineDescriptor", "O", "(Ljava/lang/Object;Lpw3/f;)Lqw3/f;", "descriptor", "n", "(Lpw3/f;)Lqw3/f;", "h", "(Z)V", "e", "(B)V", "g", "(S)V", "p", "(I)V", "y", "(J)V", "m", "(F)V", "u", "(D)V", "B", "(C)V", "s", "(Ljava/lang/String;)V", "l", "(Lpw3/f;I)V", "b", "(Lpw3/f;)V", "T", "i", "(Lpw3/f;IZ)V", "k", "(Lpw3/f;IB)V", "t", "(Lpw3/f;IS)V", "j", "(Lpw3/f;II)V", "q", "(Lpw3/f;IJ)V", "C", "(Lpw3/f;IF)V", "E", "(Lpw3/f;ID)V", "x", "(Lpw3/f;IC)V", "w", "(Lpw3/f;ILjava/lang/String;)V", "r", "(Lpw3/f;I)Lqw3/f;", "Lnw3/q;", "serializer", "o", "(Lpw3/f;ILnw3/q;Ljava/lang/Object;)V", "z", "name", "Y", "(Ljava/lang/Object;)V", "X", "()Ljava/lang/Object;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/ArrayList;", "tagStack", "U", "currentTag", "V", "currentTagOrNull", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rw3.b3 */
/* loaded from: classes11.dex */
public abstract class AbstractC66197b3<Tag> implements InterfaceC63336f, InterfaceC63334d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<Tag> tagStack = new ArrayList<>();

    /* renamed from: G */
    private final boolean m207625G(InterfaceC61517f desc, int index) {
        m207643Y(mo207641W(desc, index));
        return true;
    }

    @Override // qw3.InterfaceC63336f
    /* renamed from: B */
    public final void mo196956B(char value) {
        mo207629K(m207642X(), value);
    }

    @Override // qw3.InterfaceC63334d
    /* renamed from: C */
    public final void mo196957C(@NotNull InterfaceC61517f descriptor, int index, float value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        mo207632N(mo207641W(descriptor, index), value);
    }

    @Override // qw3.InterfaceC63334d
    /* renamed from: E */
    public final void mo196959E(@NotNull InterfaceC61517f descriptor, int index, double value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        mo207630L(mo207641W(descriptor, index), value);
    }

    /* renamed from: H */
    public <T> void m207626H(@NotNull InterfaceC56356q<? super T> interfaceC56356q, T t14) {
        InterfaceC63336f.a.m196998c(this, interfaceC56356q, t14);
    }

    /* renamed from: I */
    public abstract void mo207627I(Tag tag, boolean value);

    /* renamed from: J */
    public abstract void mo207628J(Tag tag, byte value);

    /* renamed from: K */
    public abstract void mo207629K(Tag tag, char value);

    /* renamed from: L */
    public abstract void mo207630L(Tag tag, double value);

    /* renamed from: M */
    public abstract void mo207631M(Tag tag, @NotNull InterfaceC61517f enumDescriptor, int ordinal);

    /* renamed from: N */
    public abstract void mo207632N(Tag tag, float value);

    @NotNull
    /* renamed from: O */
    public InterfaceC63336f mo207633O(Tag tag, @NotNull InterfaceC61517f inlineDescriptor) {
        Intrinsics.checkNotNullParameter(inlineDescriptor, "inlineDescriptor");
        m207643Y(tag);
        return this;
    }

    /* renamed from: P */
    public abstract void mo207634P(Tag tag, int value);

    /* renamed from: Q */
    public abstract void mo207635Q(Tag tag, long value);

    /* renamed from: R */
    public abstract void mo207636R(Tag tag, short value);

    /* renamed from: S */
    public abstract void mo207637S(Tag tag, @NotNull String value);

    /* renamed from: T */
    public abstract void mo207638T(@NotNull InterfaceC61517f descriptor);

    /* renamed from: U */
    public final Tag m207639U() {
        return (Tag) CollectionsKt.m123304G0(this.tagStack);
    }

    /* renamed from: V */
    public final Tag m207640V() {
        return (Tag) CollectionsKt.m123306I0(this.tagStack);
    }

    /* renamed from: W */
    public abstract Tag mo207641W(@NotNull InterfaceC61517f interfaceC61517f, int i14);

    /* renamed from: X */
    public final Tag m207642X() {
        if (this.tagStack.isEmpty()) {
            throw new SerializationException("No tag in stack for requested element");
        }
        ArrayList<Tag> arrayList = this.tagStack;
        return arrayList.remove(C41063f.m123529p(arrayList));
    }

    /* renamed from: Y */
    public final void m207643Y(Tag name) {
        this.tagStack.add(name);
    }

    @Override // qw3.InterfaceC63334d
    /* renamed from: b */
    public final void mo196964b(@NotNull InterfaceC61517f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (!this.tagStack.isEmpty()) {
            m207642X();
        }
        mo207638T(descriptor);
    }

    @Override // qw3.InterfaceC63336f
    /* renamed from: e */
    public final void mo196966e(byte value) {
        mo207628J(m207642X(), value);
    }

    @Override // qw3.InterfaceC63336f
    /* renamed from: f */
    public abstract <T> void mo196967f(@NotNull InterfaceC56356q<? super T> interfaceC56356q, T t14);

    @Override // qw3.InterfaceC63336f
    /* renamed from: g */
    public final void mo196968g(short value) {
        mo207636R(m207642X(), value);
    }

    @Override // qw3.InterfaceC63336f
    /* renamed from: h */
    public final void mo196969h(boolean value) {
        mo207627I(m207642X(), value);
    }

    @Override // qw3.InterfaceC63334d
    /* renamed from: i */
    public final void mo196970i(@NotNull InterfaceC61517f descriptor, int index, boolean value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        mo207627I(mo207641W(descriptor, index), value);
    }

    @Override // qw3.InterfaceC63334d
    /* renamed from: j */
    public final void mo196971j(@NotNull InterfaceC61517f descriptor, int index, int value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        mo207634P(mo207641W(descriptor, index), value);
    }

    @Override // qw3.InterfaceC63334d
    /* renamed from: k */
    public final void mo196972k(@NotNull InterfaceC61517f descriptor, int index, byte value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        mo207628J(mo207641W(descriptor, index), value);
    }

    @Override // qw3.InterfaceC63336f
    /* renamed from: l */
    public final void mo196973l(@NotNull InterfaceC61517f enumDescriptor, int index) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        mo207631M(m207642X(), enumDescriptor, index);
    }

    @Override // qw3.InterfaceC63336f
    /* renamed from: m */
    public final void mo196974m(float value) {
        mo207632N(m207642X(), value);
    }

    @Override // qw3.InterfaceC63336f
    @NotNull
    /* renamed from: n */
    public InterfaceC63336f mo196975n(@NotNull InterfaceC61517f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo207633O(m207642X(), descriptor);
    }

    @Override // qw3.InterfaceC63334d
    /* renamed from: o */
    public <T> void mo196976o(@NotNull InterfaceC61517f descriptor, int index, @NotNull InterfaceC56356q<? super T> serializer, T value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (m207625G(descriptor, index)) {
            mo196967f(serializer, value);
        }
    }

    @Override // qw3.InterfaceC63336f
    /* renamed from: p */
    public final void mo196977p(int value) {
        mo207634P(m207642X(), value);
    }

    @Override // qw3.InterfaceC63334d
    /* renamed from: q */
    public final void mo196978q(@NotNull InterfaceC61517f descriptor, int index, long value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        mo207635Q(mo207641W(descriptor, index), value);
    }

    @Override // qw3.InterfaceC63334d
    @NotNull
    /* renamed from: r */
    public final InterfaceC63336f mo196979r(@NotNull InterfaceC61517f descriptor, int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo207633O(mo207641W(descriptor, index), descriptor.mo192109d(index));
    }

    @Override // qw3.InterfaceC63336f
    /* renamed from: s */
    public final void mo196980s(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        mo207637S(m207642X(), value);
    }

    @Override // qw3.InterfaceC63334d
    /* renamed from: t */
    public final void mo196981t(@NotNull InterfaceC61517f descriptor, int index, short value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        mo207636R(mo207641W(descriptor, index), value);
    }

    @Override // qw3.InterfaceC63336f
    /* renamed from: u */
    public final void mo196982u(double value) {
        mo207630L(m207642X(), value);
    }

    @Override // qw3.InterfaceC63336f
    @NotNull
    /* renamed from: v */
    public InterfaceC63334d mo196983v(@NotNull InterfaceC61517f interfaceC61517f, int i14) {
        return InterfaceC63336f.a.m196996a(this, interfaceC61517f, i14);
    }

    @Override // qw3.InterfaceC63334d
    /* renamed from: w */
    public final void mo196984w(@NotNull InterfaceC61517f descriptor, int index, @NotNull String value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(value, "value");
        mo207637S(mo207641W(descriptor, index), value);
    }

    @Override // qw3.InterfaceC63334d
    /* renamed from: x */
    public final void mo196985x(@NotNull InterfaceC61517f descriptor, int index, char value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        mo207629K(mo207641W(descriptor, index), value);
    }

    @Override // qw3.InterfaceC63336f
    /* renamed from: y */
    public final void mo196986y(long value) {
        mo207635Q(m207642X(), value);
    }

    @Override // qw3.InterfaceC63334d
    /* renamed from: z */
    public <T> void mo196987z(@NotNull InterfaceC61517f descriptor, int index, @NotNull InterfaceC56356q<? super T> serializer, T value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (m207625G(descriptor, index)) {
            m207626H(serializer, value);
        }
    }
}
