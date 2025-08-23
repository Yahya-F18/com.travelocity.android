package wk3;

import java.util.Map;
import mk3.EnumC52413f;
import wk3.AbstractC80002f;
import zk3.InterfaceC87970a;

/* compiled from: AutoValue_SchedulerConfig.java */
/* renamed from: wk3.b */
/* loaded from: classes10.dex */
public final class C79998b extends AbstractC80002f {

    /* renamed from: a */
    public final InterfaceC87970a f330109a;

    /* renamed from: b */
    public final Map<EnumC52413f, AbstractC80002f.b> f330110b;

    public C79998b(InterfaceC87970a interfaceC87970a, Map<EnumC52413f, AbstractC80002f.b> map) {
        if (interfaceC87970a == null) {
            throw new NullPointerException("Null clock");
        }
        this.f330109a = interfaceC87970a;
        if (map == null) {
            throw new NullPointerException("Null values");
        }
        this.f330110b = map;
    }

    @Override // wk3.AbstractC80002f
    /* renamed from: e */
    public InterfaceC87970a mo252341e() {
        return this.f330109a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC80002f) {
            AbstractC80002f abstractC80002f = (AbstractC80002f) obj;
            if (this.f330109a.equals(abstractC80002f.mo252341e()) && this.f330110b.equals(abstractC80002f.mo252342h())) {
                return true;
            }
        }
        return false;
    }

    @Override // wk3.AbstractC80002f
    /* renamed from: h */
    public Map<EnumC52413f, AbstractC80002f.b> mo252342h() {
        return this.f330110b;
    }

    public int hashCode() {
        return this.f330110b.hashCode() ^ ((this.f330109a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.f330109a + ", values=" + this.f330110b + "}";
    }
}
