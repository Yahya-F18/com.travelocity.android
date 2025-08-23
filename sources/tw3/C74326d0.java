package tw3;

import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import sw3.AbstractC70099b;
import sw3.AbstractC70113i;
import sw3.C70101c;

/* compiled from: TreeJsonDecoder.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001a¨\u0006\u001e"}, m122960d2 = {"Ltw3/d0;", "Ltw3/c;", "Lsw3/b;", TypeaheadConstants.RESPONSE_FORMAT, "Lsw3/c;", "value", "<init>", "(Lsw3/b;Lsw3/c;)V", "Lpw3/f;", "descriptor", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "f0", "(Lpw3/f;I)Ljava/lang/String;", "tag", "Lsw3/i;", "l0", "(Ljava/lang/String;)Lsw3/i;", "E", "(Lpw3/f;)I", "g", "Lsw3/c;", "C0", "()Lsw3/c;", "h", "I", "size", "i", "currentIndex", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tw3.d0 */
/* loaded from: classes11.dex */
public final class C74326d0 extends AbstractC74323c {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C70101c value;

    /* renamed from: h, reason: from kotlin metadata */
    public final int size;

    /* renamed from: i, reason: from kotlin metadata */
    public int currentIndex;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C74326d0(@NotNull AbstractC70099b json, @NotNull C70101c value) {
        super(json, value, null, 4, null);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(value, "value");
        this.value = value;
        this.size = mo234168z0().size();
        this.currentIndex = -1;
    }

    @Override // tw3.AbstractC74323c
    @NotNull
    /* renamed from: C0, reason: from getter and merged with bridge method [inline-methods] */
    public C70101c mo234168z0() {
        return this.value;
    }

    @Override // qw3.InterfaceC63333c
    /* renamed from: E */
    public int mo196988E(@NotNull InterfaceC61517f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        int i14 = this.currentIndex;
        if (i14 >= this.size - 1) {
            return -1;
        }
        int i15 = i14 + 1;
        this.currentIndex = i15;
        return i15;
    }

    @Override // rw3.AbstractC66260o1
    @NotNull
    /* renamed from: f0 */
    public String mo207796f0(@NotNull InterfaceC61517f descriptor, int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return String.valueOf(index);
    }

    @Override // tw3.AbstractC74323c
    @NotNull
    /* renamed from: l0 */
    public AbstractC70113i mo234167l0(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return mo234168z0().get(Integer.parseInt(tag));
    }
}
