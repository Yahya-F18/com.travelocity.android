package tw3;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import sw3.AbstractC70099b;
import sw3.AbstractC70113i;
import sw3.C70101c;

/* compiled from: TreeJsonEncoder.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R$\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0017j\b\u0012\u0004\u0012\u00020\u0005`\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Ltw3/e0;", "Ltw3/e;", "Lsw3/b;", TypeaheadConstants.RESPONSE_FORMAT, "Lkotlin/Function1;", "Lsw3/i;", "", "nodeConsumer", "<init>", "(Lsw3/b;Lkotlin/jvm/functions/Function1;)V", "Lpw3/f;", "descriptor", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "a0", "(Lpw3/f;I)Ljava/lang/String;", Element.JSON_PROPERTY_KEY, ModuleResponse.JSON_PROPERTY_ELEMENT, "v0", "(Ljava/lang/String;Lsw3/i;)V", "r0", "()Lsw3/i;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "g", "Ljava/util/ArrayList;", "array", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tw3.e0 */
/* loaded from: classes11.dex */
public final class C74328e0 extends AbstractC74327e {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<AbstractC70113i> array;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C74328e0(@NotNull AbstractC70099b json, @NotNull Function1<? super AbstractC70113i, Unit> nodeConsumer) {
        super(json, nodeConsumer, null);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(nodeConsumer, "nodeConsumer");
        this.array = new ArrayList<>();
    }

    @Override // tw3.AbstractC74327e, rw3.AbstractC66265p1
    @NotNull
    /* renamed from: a0 */
    public String mo207814a0(@NotNull InterfaceC61517f descriptor, int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return String.valueOf(index);
    }

    @Override // tw3.AbstractC74327e
    @NotNull
    /* renamed from: r0 */
    public AbstractC70113i mo234186r0() {
        return new C70101c(this.array);
    }

    @Override // tw3.AbstractC74327e
    /* renamed from: v0 */
    public void mo234187v0(@NotNull String key, @NotNull AbstractC70113i element) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(element, "element");
        this.array.add(Integer.parseInt(key), element);
    }
}
