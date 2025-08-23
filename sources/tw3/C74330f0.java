package tw3;

import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import sw3.AbstractC70099b;
import sw3.AbstractC70113i;
import sw3.C70104d0;
import sw3.C70116k;

/* compiled from: TreeJsonDecoder.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010!¨\u0006%"}, m122960d2 = {"Ltw3/f0;", "Ltw3/b0;", "Lsw3/b;", TypeaheadConstants.RESPONSE_FORMAT, "Lsw3/d0;", "value", "<init>", "(Lsw3/b;Lsw3/d0;)V", "Lpw3/f;", "descriptor", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "f0", "(Lpw3/f;I)Ljava/lang/String;", "E", "(Lpw3/f;)I", "tag", "Lsw3/i;", "l0", "(Ljava/lang/String;)Lsw3/i;", "", "b", "(Lpw3/f;)V", "k", "Lsw3/d0;", "E0", "()Lsw3/d0;", "", "l", "Ljava/util/List;", C20312i.a.f69511n, "m", "I", "size", "n", "position", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tw3.f0 */
/* loaded from: classes11.dex */
public final class C74330f0 extends C74322b0 {

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final C70104d0 value;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final List<String> keys;

    /* renamed from: m, reason: from kotlin metadata */
    public final int size;

    /* renamed from: n, reason: from kotlin metadata */
    public int position;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C74330f0(@NotNull AbstractC70099b json, @NotNull C70104d0 value) {
        super(json, value, null, null, 12, null);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(value, "value");
        this.value = value;
        List<String> listQ1 = CollectionsKt.m123352q1(mo234168z0().keySet());
        this.keys = listQ1;
        this.size = listQ1.size() * 2;
        this.position = -1;
    }

    @Override // tw3.C74322b0, qw3.InterfaceC63333c
    /* renamed from: E */
    public int mo196988E(@NotNull InterfaceC61517f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        int i14 = this.position;
        if (i14 >= this.size - 1) {
            return -1;
        }
        int i15 = i14 + 1;
        this.position = i15;
        return i15;
    }

    @Override // tw3.C74322b0, tw3.AbstractC74323c
    @NotNull
    /* renamed from: E0, reason: from getter and merged with bridge method [inline-methods] */
    public C70104d0 getValue() {
        return this.value;
    }

    @Override // tw3.C74322b0, tw3.AbstractC74323c, qw3.InterfaceC63333c
    /* renamed from: b */
    public void mo196932b(@NotNull InterfaceC61517f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }

    @Override // tw3.C74322b0, rw3.AbstractC66260o1
    @NotNull
    /* renamed from: f0 */
    public String mo207796f0(@NotNull InterfaceC61517f descriptor, int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this.keys.get(index / 2);
    }

    @Override // tw3.C74322b0, tw3.AbstractC74323c
    @NotNull
    /* renamed from: l0 */
    public AbstractC70113i mo234167l0(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return this.position % 2 == 0 ? C70116k.m218799c(tag) : (AbstractC70113i) C41077t.m123591k(mo234168z0(), tag);
    }
}
