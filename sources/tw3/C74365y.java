package tw3;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import sw3.AbstractC70099b;
import sw3.AbstractC70113i;

/* compiled from: TreeJsonEncoder.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Ltw3/y;", "Ltw3/e;", "Lsw3/b;", TypeaheadConstants.RESPONSE_FORMAT, "Lkotlin/Function1;", "Lsw3/i;", "", "nodeConsumer", "<init>", "(Lsw3/b;Lkotlin/jvm/functions/Function1;)V", "", Element.JSON_PROPERTY_KEY, ModuleResponse.JSON_PROPERTY_ELEMENT, "v0", "(Ljava/lang/String;Lsw3/i;)V", "r0", "()Lsw3/i;", "g", "Lsw3/i;", "content", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tw3.y */
/* loaded from: classes11.dex */
public final class C74365y extends AbstractC74327e {

    /* renamed from: g, reason: from kotlin metadata */
    public AbstractC70113i content;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C74365y(@NotNull AbstractC70099b json, @NotNull Function1<? super AbstractC70113i, Unit> nodeConsumer) {
        super(json, nodeConsumer, null);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(nodeConsumer, "nodeConsumer");
        m207643Y("primitive");
    }

    @Override // tw3.AbstractC74327e
    @NotNull
    /* renamed from: r0 */
    public AbstractC70113i mo234186r0() {
        AbstractC70113i abstractC70113i = this.content;
        if (abstractC70113i != null) {
            return abstractC70113i;
        }
        throw new IllegalArgumentException("Primitive element has not been recorded. Is call to .encodeXxx is missing in serializer?");
    }

    @Override // tw3.AbstractC74327e
    /* renamed from: v0 */
    public void mo234187v0(@NotNull String key, @NotNull AbstractC70113i element) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(element, "element");
        if (key != "primitive") {
            throw new IllegalArgumentException("This output can only consume primitives with 'primitive' tag");
        }
        if (this.content != null) {
            throw new IllegalArgumentException("Primitive element was already recorded. Does call to .encodeXxx happen more than once?");
        }
        this.content = element;
        m234204s0().invoke(element);
    }
}
