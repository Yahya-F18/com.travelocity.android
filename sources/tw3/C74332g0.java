package tw3;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sw3.AbstractC70099b;
import sw3.AbstractC70110g0;
import sw3.AbstractC70113i;
import sw3.C70101c;
import sw3.C70103d;
import sw3.C70104d0;
import sw3.C70108f0;

/* compiled from: TreeJsonEncoder.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Ltw3/g0;", "Ltw3/c0;", "Lsw3/b;", TypeaheadConstants.RESPONSE_FORMAT, "Lkotlin/Function1;", "Lsw3/i;", "", "nodeConsumer", "<init>", "(Lsw3/b;Lkotlin/jvm/functions/Function1;)V", "", Element.JSON_PROPERTY_KEY, ModuleResponse.JSON_PROPERTY_ELEMENT, "v0", "(Ljava/lang/String;Lsw3/i;)V", "r0", "()Lsw3/i;", "h", "Ljava/lang/String;", "tag", "", "i", "Z", "isKey", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tw3.g0 */
/* loaded from: classes11.dex */
public final class C74332g0 extends C74324c0 {

    /* renamed from: h, reason: from kotlin metadata */
    public String tag;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean isKey;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C74332g0(@NotNull AbstractC70099b json, @NotNull Function1<? super AbstractC70113i, Unit> nodeConsumer) {
        super(json, nodeConsumer);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(nodeConsumer, "nodeConsumer");
        this.isKey = true;
    }

    @Override // tw3.C74324c0, tw3.AbstractC74327e
    @NotNull
    /* renamed from: r0 */
    public AbstractC70113i mo234186r0() {
        return new C70104d0(m234188w0());
    }

    @Override // tw3.C74324c0, tw3.AbstractC74327e
    /* renamed from: v0 */
    public void mo234187v0(@NotNull String key, @NotNull AbstractC70113i element) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(element, "element");
        if (!this.isKey) {
            Map<String, AbstractC70113i> mapM234188w0 = m234188w0();
            String str = this.tag;
            if (str == null) {
                Intrinsics.m123828w("tag");
                str = null;
            }
            mapM234188w0.put(str, element);
            this.isKey = true;
            return;
        }
        if (element instanceof AbstractC70110g0) {
            this.tag = ((AbstractC70110g0) element).getContent();
            this.isKey = false;
        } else {
            if (element instanceof C70104d0) {
                throw C74357t.m234292d(C70108f0.f280696a.getDescriptor());
            }
            if (!(element instanceof C70101c)) {
                throw new NoWhenBranchMatchedException();
            }
            throw C74357t.m234292d(C70103d.f280672a.getDescriptor());
        }
    }
}
