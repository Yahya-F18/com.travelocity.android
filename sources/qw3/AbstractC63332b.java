package qw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.SerializationException;
import nw3.InterfaceC56356q;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import qw3.InterfaceC63336f;
import rw3.C66270q1;

/* compiled from: AbstractEncoder.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\u001f\u00100\u001a\u00020\t2\u0006\u0010/\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b2\u00103J%\u00104\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b4\u00105J%\u00106\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0018¢\u0006\u0004\b6\u00107J%\u00108\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u001b¢\u0006\u0004\b8\u00109J%\u0010:\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b:\u0010;J%\u0010<\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020 ¢\u0006\u0004\b<\u0010=J%\u0010>\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020#¢\u0006\u0004\b>\u0010?J%\u0010@\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020&¢\u0006\u0004\b@\u0010AJ%\u0010B\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020)¢\u0006\u0004\bB\u0010CJ%\u0010D\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020,¢\u0006\u0004\bD\u0010EJ\u001d\u0010F\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\bF\u0010GJA\u0010K\u001a\u00020\t\"\n\b\u0000\u0010H*\u0004\u0018\u00010\u00112\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\f\u0010J\u001a\b\u0012\u0004\u0012\u00028\u00000I2\u0006\u0010\u0012\u001a\u00028\u0000H\u0016¢\u0006\u0004\bK\u0010LJA\u0010M\u001a\u00020\t\"\b\b\u0000\u0010H*\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\f\u0010J\u001a\b\u0012\u0004\u0012\u00028\u00000I2\b\u0010\u0012\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\bM\u0010L¨\u0006N"}, m122960d2 = {"Lqw3/b;", "Lqw3/f;", "Lqw3/d;", "<init>", "()V", "Lpw3/f;", "descriptor", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lpw3/f;)Lqw3/d;", "", "b", "(Lpw3/f;)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "G", "(Lpw3/f;I)Z", "", "value", "I", "(Ljava/lang/Object;)V", "A", "h", "(Z)V", "", "e", "(B)V", "", "g", "(S)V", "p", "(I)V", "", "y", "(J)V", "", "m", "(F)V", "", "u", "(D)V", "", "B", "(C)V", "", "s", "(Ljava/lang/String;)V", "enumDescriptor", "l", "(Lpw3/f;I)V", "n", "(Lpw3/f;)Lqw3/f;", "i", "(Lpw3/f;IZ)V", "k", "(Lpw3/f;IB)V", "t", "(Lpw3/f;IS)V", "j", "(Lpw3/f;II)V", "q", "(Lpw3/f;IJ)V", "C", "(Lpw3/f;IF)V", "E", "(Lpw3/f;ID)V", "x", "(Lpw3/f;IC)V", "w", "(Lpw3/f;ILjava/lang/String;)V", "r", "(Lpw3/f;I)Lqw3/f;", "T", "Lnw3/q;", "serializer", "o", "(Lpw3/f;ILnw3/q;Ljava/lang/Object;)V", "z", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qw3.b */
/* loaded from: classes11.dex */
public abstract class AbstractC63332b implements InterfaceC63336f, InterfaceC63334d {
    @Override // qw3.InterfaceC63336f
    /* renamed from: A */
    public void mo196955A() {
        throw new SerializationException("'null' is not supported by default");
    }

    @Override // qw3.InterfaceC63336f
    /* renamed from: B */
    public void mo196956B(char value) {
        mo196963I(Character.valueOf(value));
    }

    @Override // qw3.InterfaceC63334d
    /* renamed from: C */
    public final void mo196957C(@NotNull InterfaceC61517f descriptor, int index, float value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (mo196961G(descriptor, index)) {
            mo196974m(value);
        }
    }

    @Override // qw3.InterfaceC63336f
    /* renamed from: D */
    public void mo196958D() {
        InterfaceC63336f.a.m196997b(this);
    }

    @Override // qw3.InterfaceC63334d
    /* renamed from: E */
    public final void mo196959E(@NotNull InterfaceC61517f descriptor, int index, double value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (mo196961G(descriptor, index)) {
            mo196982u(value);
        }
    }

    @Override // qw3.InterfaceC63334d
    /* renamed from: F */
    public boolean mo196960F(@NotNull InterfaceC61517f interfaceC61517f, int i14) {
        return InterfaceC63334d.a.m196993a(this, interfaceC61517f, i14);
    }

    /* renamed from: G */
    public boolean mo196961G(@NotNull InterfaceC61517f descriptor, int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return true;
    }

    /* renamed from: H */
    public <T> void m196962H(@NotNull InterfaceC56356q<? super T> interfaceC56356q, T t14) {
        InterfaceC63336f.a.m196998c(this, interfaceC56356q, t14);
    }

    /* renamed from: I */
    public void mo196963I(@NotNull Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        throw new SerializationException("Non-serializable " + Reflection.m123839c(value.getClass()) + " is not supported by " + Reflection.m123839c(getClass()) + " encoder");
    }

    @Override // qw3.InterfaceC63334d
    /* renamed from: b */
    public void mo196964b(@NotNull InterfaceC61517f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }

    @Override // qw3.InterfaceC63336f
    @NotNull
    /* renamed from: c */
    public InterfaceC63334d mo196965c(@NotNull InterfaceC61517f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this;
    }

    @Override // qw3.InterfaceC63336f
    /* renamed from: e */
    public void mo196966e(byte value) {
        mo196963I(Byte.valueOf(value));
    }

    @Override // qw3.InterfaceC63336f
    /* renamed from: f */
    public <T> void mo196967f(@NotNull InterfaceC56356q<? super T> interfaceC56356q, T t14) {
        InterfaceC63336f.a.m196999d(this, interfaceC56356q, t14);
    }

    @Override // qw3.InterfaceC63336f
    /* renamed from: g */
    public void mo196968g(short value) {
        mo196963I(Short.valueOf(value));
    }

    @Override // qw3.InterfaceC63336f
    /* renamed from: h */
    public void mo196969h(boolean value) {
        mo196963I(Boolean.valueOf(value));
    }

    @Override // qw3.InterfaceC63334d
    /* renamed from: i */
    public final void mo196970i(@NotNull InterfaceC61517f descriptor, int index, boolean value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (mo196961G(descriptor, index)) {
            mo196969h(value);
        }
    }

    @Override // qw3.InterfaceC63334d
    /* renamed from: j */
    public final void mo196971j(@NotNull InterfaceC61517f descriptor, int index, int value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (mo196961G(descriptor, index)) {
            mo196977p(value);
        }
    }

    @Override // qw3.InterfaceC63334d
    /* renamed from: k */
    public final void mo196972k(@NotNull InterfaceC61517f descriptor, int index, byte value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (mo196961G(descriptor, index)) {
            mo196966e(value);
        }
    }

    @Override // qw3.InterfaceC63336f
    /* renamed from: l */
    public void mo196973l(@NotNull InterfaceC61517f enumDescriptor, int index) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        mo196963I(Integer.valueOf(index));
    }

    @Override // qw3.InterfaceC63336f
    /* renamed from: m */
    public void mo196974m(float value) {
        mo196963I(Float.valueOf(value));
    }

    @Override // qw3.InterfaceC63336f
    @NotNull
    /* renamed from: n */
    public InterfaceC63336f mo196975n(@NotNull InterfaceC61517f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this;
    }

    @Override // qw3.InterfaceC63334d
    /* renamed from: o */
    public <T> void mo196976o(@NotNull InterfaceC61517f descriptor, int index, @NotNull InterfaceC56356q<? super T> serializer, T value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (mo196961G(descriptor, index)) {
            mo196967f(serializer, value);
        }
    }

    @Override // qw3.InterfaceC63336f
    /* renamed from: p */
    public void mo196977p(int value) {
        mo196963I(Integer.valueOf(value));
    }

    @Override // qw3.InterfaceC63334d
    /* renamed from: q */
    public final void mo196978q(@NotNull InterfaceC61517f descriptor, int index, long value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (mo196961G(descriptor, index)) {
            mo196986y(value);
        }
    }

    @Override // qw3.InterfaceC63334d
    @NotNull
    /* renamed from: r */
    public final InterfaceC63336f mo196979r(@NotNull InterfaceC61517f descriptor, int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo196961G(descriptor, index) ? mo196975n(descriptor.mo192109d(index)) : C66270q1.f265807a;
    }

    @Override // qw3.InterfaceC63336f
    /* renamed from: s */
    public void mo196980s(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        mo196963I(value);
    }

    @Override // qw3.InterfaceC63334d
    /* renamed from: t */
    public final void mo196981t(@NotNull InterfaceC61517f descriptor, int index, short value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (mo196961G(descriptor, index)) {
            mo196968g(value);
        }
    }

    @Override // qw3.InterfaceC63336f
    /* renamed from: u */
    public void mo196982u(double value) {
        mo196963I(Double.valueOf(value));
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
        if (mo196961G(descriptor, index)) {
            mo196980s(value);
        }
    }

    @Override // qw3.InterfaceC63334d
    /* renamed from: x */
    public final void mo196985x(@NotNull InterfaceC61517f descriptor, int index, char value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (mo196961G(descriptor, index)) {
            mo196956B(value);
        }
    }

    @Override // qw3.InterfaceC63336f
    /* renamed from: y */
    public void mo196986y(long value) {
        mo196963I(Long.valueOf(value));
    }

    @Override // qw3.InterfaceC63334d
    /* renamed from: z */
    public <T> void mo196987z(@NotNull InterfaceC61517f descriptor, int index, @NotNull InterfaceC56356q<? super T> serializer, T value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (mo196961G(descriptor, index)) {
            m196962H(serializer, value);
        }
    }
}
