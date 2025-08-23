package rw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.lang.Enum;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.SerializationException;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63335e;
import qw3.InterfaceC63336f;

/* compiled from: Enums.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0001\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tB'\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001dR\u001b\u0010\u000b\u001a\u00020\n8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Lrw3/i0;", "", "T", "Lnw3/d;", "", "serialName", "", "values", "<init>", "(Ljava/lang/String;[Ljava/lang/Enum;)V", "Lpw3/f;", "descriptor", "(Ljava/lang/String;[Ljava/lang/Enum;Lpw3/f;)V", "Lqw3/f;", "encoder", "value", "", "e", "(Lqw3/f;Ljava/lang/Enum;)V", "Lqw3/e;", "decoder", "d", "(Lqw3/e;)Ljava/lang/Enum;", "toString", "()Ljava/lang/String;", "b", "(Ljava/lang/String;)Lpw3/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "[Ljava/lang/Enum;", "Lpw3/f;", "overriddenDescriptor", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/Lazy;", "getDescriptor", "()Lpw3/f;", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@PublishedApi
@SourceDebugExtension
/* renamed from: rw3.i0 */
/* loaded from: classes11.dex */
public final class C66229i0<T extends Enum<T>> implements InterfaceC56343d<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final T[] values;

    /* renamed from: b, reason: from kotlin metadata */
    public InterfaceC61517f overriddenDescriptor;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy descriptor;

    public C66229i0(@NotNull final String serialName, @NotNull T[] values) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(values, "values");
        this.values = values;
        this.descriptor = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: rw3.h0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C66229i0.m207714c(this.f265736d, serialName);
            }
        });
    }

    /* renamed from: c */
    public static final InterfaceC61517f m207714c(C66229i0 c66229i0, String str) {
        InterfaceC61517f interfaceC61517f = c66229i0.overriddenDescriptor;
        return interfaceC61517f == null ? c66229i0.m207715b(str) : interfaceC61517f;
    }

    /* renamed from: b */
    public final InterfaceC61517f m207715b(String serialName) {
        C66219g0 c66219g0 = new C66219g0(serialName, this.values.length);
        for (T t14 : this.values) {
            C66231i2.m207723q(c66219g0, t14.name(), false, 2, null);
        }
        return c66219g0;
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public T deserialize(@NotNull InterfaceC63335e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        int iMo196939j = decoder.mo196939j(getDescriptor());
        if (iMo196939j >= 0) {
            T[] tArr = this.values;
            if (iMo196939j < tArr.length) {
                return tArr[iMo196939j];
            }
        }
        throw new SerializationException(iMo196939j + " is not among valid " + getDescriptor().getSerialName() + " enum values, values size is " + this.values.length);
    }

    @Override // nw3.InterfaceC56356q
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void serialize(@NotNull InterfaceC63336f encoder, @NotNull T value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        int iM123265k0 = ArraysKt___ArraysKt.m123265k0(this.values, value);
        if (iM123265k0 != -1) {
            encoder.mo196973l(getDescriptor(), iM123265k0);
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append(value);
        sb4.append(" is not a valid enum ");
        sb4.append(getDescriptor().getSerialName());
        sb4.append(", must be one of ");
        String string = Arrays.toString(this.values);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb4.append(string);
        throw new SerializationException(sb4.toString());
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public InterfaceC61517f getDescriptor() {
        return (InterfaceC61517f) this.descriptor.getValue();
    }

    @NotNull
    public String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + getDescriptor().getSerialName() + '>';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C66229i0(@NotNull String serialName, @NotNull T[] values, @NotNull InterfaceC61517f descriptor) {
        this(serialName, values);
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.overriddenDescriptor = descriptor;
    }
}
