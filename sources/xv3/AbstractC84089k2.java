package xv3;

import cw3.C20890k;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: MainCoroutineDispatcher.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\n\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0005¢\u0006\u0004\b\f\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lxv3/k2;", "Lxv3/k0;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "parallelism", "name", "z0", "(ILjava/lang/String;)Lxv3/k0;", "J0", "E0", "()Lxv3/k2;", "immediate", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xv3.k2 */
/* loaded from: classes11.dex */
public abstract class AbstractC84089k2 extends AbstractC84087k0 {
    @NotNull
    /* renamed from: E0 */
    public abstract AbstractC84089k2 mo264643E0();

    /* renamed from: J0 */
    public final String m264644J0() {
        AbstractC84089k2 abstractC84089k2Mo264643E0;
        AbstractC84089k2 abstractC84089k2M264496c = C84060e1.m264496c();
        if (this == abstractC84089k2M264496c) {
            return "Dispatchers.Main";
        }
        try {
            abstractC84089k2Mo264643E0 = abstractC84089k2M264496c.mo264643E0();
        } catch (UnsupportedOperationException unused) {
            abstractC84089k2Mo264643E0 = null;
        }
        if (this == abstractC84089k2Mo264643E0) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }

    @Override // xv3.AbstractC84087k0
    @NotNull
    public String toString() {
        String strM264644J0 = m264644J0();
        if (strM264644J0 != null) {
            return strM264644J0;
        }
        return C84119s0.m264733a(this) + '@' + C84119s0.m264734b(this);
    }

    @Override // xv3.AbstractC84087k0
    @NotNull
    /* renamed from: z0 */
    public AbstractC84087k0 mo61090z0(int parallelism, String name) {
        C20890k.m61100a(parallelism);
        return C20890k.m61101b(this, name);
    }
}
