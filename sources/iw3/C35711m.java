package iw3;

import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import cw3.AbstractC20909z;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Semaphore.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00178\u0006¨\u0006\u0019"}, m122960d2 = {"Liw3/m;", "Lcw3/z;", "", "id", "prev", "", "pointers", "<init>", "(JLiw3/m;I)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "cause", "Lkotlin/coroutines/CoroutineContext;", "context", "", "s", "(ILjava/lang/Throwable;Lkotlin/coroutines/CoroutineContext;)V", "", "toString", "()Ljava/lang/String;", "r", "()I", "numberOfSlots", "", "acquirers", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: iw3.m */
/* loaded from: classes11.dex */
public final class C35711m extends AbstractC20909z<C35711m> {

    /* renamed from: h */
    public final /* synthetic */ AtomicReferenceArray f136707h;

    public C35711m(long j14, C35711m c35711m, int i14) {
        super(j14, c35711m, i14);
        this.f136707h = new AtomicReferenceArray(C35710l.f136706f);
    }

    @Override // cw3.AbstractC20909z
    /* renamed from: r */
    public int mo61179r() {
        return C35710l.f136706f;
    }

    @Override // cw3.AbstractC20909z
    /* renamed from: s */
    public void mo61180s(int index, Throwable cause, @NotNull CoroutineContext context) {
        getF136707h().set(index, C35710l.f136705e);
        m61181t();
    }

    @NotNull
    public String toString() {
        return "SemaphoreSegment[id=" + this.id + ", hashCode=" + hashCode() + ']';
    }

    /* renamed from: v, reason: from getter */
    public final /* synthetic */ AtomicReferenceArray getF136707h() {
        return this.f136707h;
    }
}
