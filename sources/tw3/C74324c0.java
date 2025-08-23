package tw3;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56356q;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import sw3.AbstractC70099b;
import sw3.AbstractC70113i;
import sw3.C70104d0;

/* compiled from: TreeJsonEncoder.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0006\b\u0012\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJA\u0010\u0018\u001a\u00020\u0006\"\b\b\u0000\u0010\u0010*\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00152\b\u0010\u0017\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR&\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u001c8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m122960d2 = {"Ltw3/c0;", "Ltw3/e;", "Lsw3/b;", TypeaheadConstants.RESPONSE_FORMAT, "Lkotlin/Function1;", "Lsw3/i;", "", "nodeConsumer", "<init>", "(Lsw3/b;Lkotlin/jvm/functions/Function1;)V", "", Element.JSON_PROPERTY_KEY, ModuleResponse.JSON_PROPERTY_ELEMENT, "v0", "(Ljava/lang/String;Lsw3/i;)V", "", "T", "Lpw3/f;", "descriptor", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lnw3/q;", "serializer", "value", "z", "(Lpw3/f;ILnw3/q;Ljava/lang/Object;)V", "r0", "()Lsw3/i;", "", "g", "Ljava/util/Map;", "w0", "()Ljava/util/Map;", "content", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tw3.c0 */
/* loaded from: classes11.dex */
public class C74324c0 extends AbstractC74327e {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Map<String, AbstractC70113i> content;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C74324c0(@NotNull AbstractC70099b json, @NotNull Function1<? super AbstractC70113i, Unit> nodeConsumer) {
        super(json, nodeConsumer, null);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(nodeConsumer, "nodeConsumer");
        this.content = new LinkedHashMap();
    }

    @Override // tw3.AbstractC74327e
    @NotNull
    /* renamed from: r0 */
    public AbstractC70113i mo234186r0() {
        return new C70104d0(this.content);
    }

    @Override // tw3.AbstractC74327e
    /* renamed from: v0 */
    public void mo234187v0(@NotNull String key, @NotNull AbstractC70113i element) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(element, "element");
        this.content.put(key, element);
    }

    @NotNull
    /* renamed from: w0 */
    public final Map<String, AbstractC70113i> m234188w0() {
        return this.content;
    }

    @Override // rw3.AbstractC66197b3, qw3.InterfaceC63334d
    /* renamed from: z */
    public <T> void mo196987z(@NotNull InterfaceC61517f descriptor, int index, @NotNull InterfaceC56356q<? super T> serializer, T value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (value != null || this.configuration.getExplicitNulls()) {
            super.mo196987z(descriptor, index, serializer, value);
        }
    }
}
