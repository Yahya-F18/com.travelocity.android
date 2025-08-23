package ur3;

import androidx.view.C4135s0;
import p692w4.AbstractC78835a;

/* compiled from: SavedStateHandleHolder.java */
/* renamed from: ur3.h */
/* loaded from: classes11.dex */
public final class C76321h {

    /* renamed from: a */
    public AbstractC78835a f309552a;

    /* renamed from: b */
    public C4135s0 f309553b;

    /* renamed from: c */
    public final boolean f309554c;

    public C76321h(AbstractC78835a abstractC78835a) {
        this.f309554c = abstractC78835a == null;
        this.f309552a = abstractC78835a;
    }

    /* renamed from: a */
    public void m239071a() {
        this.f309552a = null;
    }

    /* renamed from: b */
    public boolean m239072b() {
        return this.f309553b == null && this.f309552a == null;
    }

    /* renamed from: c */
    public void m239073c(AbstractC78835a abstractC78835a) {
        if (this.f309553b != null) {
            return;
        }
        this.f309552a = abstractC78835a;
    }
}
