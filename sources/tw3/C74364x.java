package tw3;

import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import sw3.AbstractC70099b;
import sw3.AbstractC70113i;

/* compiled from: TreeJsonDecoder.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltw3/x;", "Ltw3/c;", "Lsw3/b;", TypeaheadConstants.RESPONSE_FORMAT, "Lsw3/i;", "value", "", "polymorphicDiscriminator", "<init>", "(Lsw3/b;Lsw3/i;Ljava/lang/String;)V", "Lpw3/f;", "descriptor", "", "E", "(Lpw3/f;)I", "tag", "l0", "(Ljava/lang/String;)Lsw3/i;", "g", "Lsw3/i;", "z0", "()Lsw3/i;", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tw3.x */
/* loaded from: classes11.dex */
public final class C74364x extends AbstractC74323c {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final AbstractC70113i value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C74364x(@NotNull AbstractC70099b json, @NotNull AbstractC70113i value, String str) {
        super(json, value, str, null);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(value, "value");
        this.value = value;
        m207589c0("primitive");
    }

    @Override // qw3.InterfaceC63333c
    /* renamed from: E */
    public int mo196988E(@NotNull InterfaceC61517f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return 0;
    }

    @Override // tw3.AbstractC74323c
    @NotNull
    /* renamed from: l0 */
    public AbstractC70113i mo234167l0(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (tag == "primitive") {
            return getValue();
        }
        throw new IllegalArgumentException("This input can only handle primitives with 'primitive' tag");
    }

    @Override // tw3.AbstractC74323c
    @NotNull
    /* renamed from: z0, reason: from getter */
    public AbstractC70113i getValue() {
        return this.value;
    }
}
