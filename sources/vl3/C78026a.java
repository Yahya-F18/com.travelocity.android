package vl3;

import android.graphics.Typeface;

/* compiled from: CancelableFontCallback.java */
/* renamed from: vl3.a */
/* loaded from: classes10.dex */
public final class C78026a extends AbstractC78031f {

    /* renamed from: a */
    public final Typeface f319646a;

    /* renamed from: b */
    public final a f319647b;

    /* renamed from: c */
    public boolean f319648c;

    /* compiled from: CancelableFontCallback.java */
    /* renamed from: vl3.a$a */
    public interface a {
        /* renamed from: a */
        void mo51063a(Typeface typeface);
    }

    public C78026a(a aVar, Typeface typeface) {
        this.f319646a = typeface;
        this.f319647b = aVar;
    }

    @Override // vl3.AbstractC78031f
    /* renamed from: a */
    public void mo50457a(int i14) {
        m245183d(this.f319646a);
    }

    @Override // vl3.AbstractC78031f
    /* renamed from: b */
    public void mo50458b(Typeface typeface, boolean z14) {
        m245183d(typeface);
    }

    /* renamed from: c */
    public void m245182c() {
        this.f319648c = true;
    }

    /* renamed from: d */
    public final void m245183d(Typeface typeface) {
        if (this.f319648c) {
            return;
        }
        this.f319647b.mo51063a(typeface);
    }
}
