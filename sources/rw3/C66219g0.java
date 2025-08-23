package rw3;

import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import pw3.AbstractC61524m;
import pw3.AbstractC61525n;
import pw3.C61521j;
import pw3.C61523l;
import pw3.InterfaceC61517f;

/* compiled from: Enums.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u001a\u001a\u00020\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R!\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, m122960d2 = {"Lrw3/g0;", "Lrw3/i2;", "", "name", "", "elementsCount", "<init>", "(Ljava/lang/String;I)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lpw3/f;", "d", "(I)Lpw3/f;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "toString", "()Ljava/lang/String;", "hashCode", "()I", "Lpw3/m;", "m", "Lpw3/m;", "h", "()Lpw3/m;", "kind", "", "n", "Lkotlin/Lazy;", "C", "()[Lpw3/f;", "elementDescriptors", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@PublishedApi
@SourceDebugExtension
/* renamed from: rw3.g0 */
/* loaded from: classes11.dex */
public final class C66219g0 extends C66231i2 {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final AbstractC61524m kind;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy elementDescriptors;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C66219g0(@NotNull final String name, final int i14) {
        super(name, null, i14, 2, null);
        Intrinsics.checkNotNullParameter(name, "name");
        this.kind = AbstractC61524m.b.f244614a;
        this.elementDescriptors = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: rw3.f0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C66219g0.m207690B(i14, name, this);
            }
        });
    }

    /* renamed from: B */
    public static final InterfaceC61517f[] m207690B(int i14, String str, C66219g0 c66219g0) {
        InterfaceC61517f[] interfaceC61517fArr = new InterfaceC61517f[i14];
        for (int i15 = 0; i15 < i14; i15++) {
            interfaceC61517fArr[i15] = C61523l.m192133e(str + '.' + c66219g0.mo192111f(i15), AbstractC61525n.d.f244618a, new InterfaceC61517f[0], null, 8, null);
        }
        return interfaceC61517fArr;
    }

    /* renamed from: C */
    public final InterfaceC61517f[] m207691C() {
        return (InterfaceC61517f[]) this.elementDescriptors.getValue();
    }

    @Override // rw3.C66231i2, pw3.InterfaceC61517f
    @NotNull
    /* renamed from: d */
    public InterfaceC61517f mo192109d(int index) {
        return m207691C()[index];
    }

    @Override // rw3.C66231i2
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof InterfaceC61517f)) {
            return false;
        }
        InterfaceC61517f interfaceC61517f = (InterfaceC61517f) other;
        return interfaceC61517f.getKind() == AbstractC61524m.b.f244614a && Intrinsics.m123810e(getSerialName(), interfaceC61517f.getSerialName()) && Intrinsics.m123810e(C66201c2.m207648a(this), C66201c2.m207648a(interfaceC61517f));
    }

    @Override // rw3.C66231i2, pw3.InterfaceC61517f
    @NotNull
    /* renamed from: h, reason: from getter */
    public AbstractC61524m getKind() {
        return this.kind;
    }

    @Override // rw3.C66231i2
    public int hashCode() {
        int iHashCode = getSerialName().hashCode();
        Iterator<String> it = C61521j.m192126b(this).iterator();
        int iHashCode2 = 1;
        while (it.hasNext()) {
            int i14 = iHashCode2 * 31;
            String next = it.next();
            iHashCode2 = i14 + (next != null ? next.hashCode() : 0);
        }
        return (iHashCode * 31) + iHashCode2;
    }

    @Override // rw3.C66231i2
    @NotNull
    public String toString() {
        return CollectionsKt.m123302E0(C61521j.m192126b(this), ", ", getSerialName() + '(', ")", 0, null, null, 56, null);
    }
}
