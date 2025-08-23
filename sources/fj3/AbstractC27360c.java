package fj3;

import bj3.AbstractC6655f;
import bj3.AbstractC6660k;
import bj3.EnumC6664o;
import bj3.InterfaceC6662m;
import cj3.AbstractC8291a;
import ej3.C24961b;
import ej3.C24964e;
import hj3.C32261e;
import hj3.C32265i;
import java.io.IOException;

/* compiled from: JsonGeneratorImpl.java */
/* renamed from: fj3.c */
/* loaded from: classes9.dex */
public abstract class AbstractC27360c extends AbstractC8291a {

    /* renamed from: s */
    public static final int[] f100615s = C24961b.m74135e();

    /* renamed from: t */
    public static final C32265i<EnumC6664o> f100616t = AbstractC6655f.f34924f;

    /* renamed from: n */
    public final C24964e f100617n;

    /* renamed from: o */
    public int[] f100618o;

    /* renamed from: p */
    public int f100619p;

    /* renamed from: q */
    public InterfaceC6662m f100620q;

    /* renamed from: r */
    public boolean f100621r;

    public AbstractC27360c(C24964e c24964e, int i14, AbstractC6660k abstractC6660k) {
        super(i14, abstractC6660k);
        this.f100618o = f100615s;
        this.f100620q = C32261e.f121269k;
        this.f100617n = c24964e;
        if (AbstractC6655f.b.ESCAPE_NON_ASCII.m28909i(i14)) {
            this.f100619p = 127;
        }
        this.f100621r = !AbstractC6655f.b.QUOTE_FIELD_NAMES.m28909i(i14);
    }

    /* renamed from: C1 */
    public void m81330C1(String str) throws IOException {
        m28888a(String.format("Can not %s, expecting field name (context: %s)", str, this.f42527k.m28956j()));
    }

    /* renamed from: D1 */
    public void m81331D1(String str, int i14) throws IOException {
        if (i14 == 0) {
            if (this.f42527k.m28953f()) {
                this.f34926d.mo28966b(this);
                return;
            } else {
                if (this.f42527k.m28954g()) {
                    this.f34926d.mo28972i(this);
                    return;
                }
                return;
            }
        }
        if (i14 == 1) {
            this.f34926d.mo28969e(this);
            return;
        }
        if (i14 == 2) {
            this.f34926d.mo28968d(this);
            return;
        }
        if (i14 == 3) {
            this.f34926d.mo28971g(this);
        } else if (i14 != 5) {
            m28889b();
        } else {
            m81330C1(str);
        }
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: I */
    public AbstractC6655f mo28882I(int i14) {
        if (i14 < 0) {
            i14 = 0;
        }
        this.f100619p = i14;
        return this;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: O */
    public AbstractC6655f mo28884O(InterfaceC6662m interfaceC6662m) {
        this.f100620q = interfaceC6662m;
        return this;
    }

    @Override // cj3.AbstractC8291a, bj3.AbstractC6655f
    /* renamed from: l */
    public AbstractC6655f mo4082l(AbstractC6655f.b bVar) {
        super.mo4082l(bVar);
        if (bVar == AbstractC6655f.b.QUOTE_FIELD_NAMES) {
            this.f100621r = true;
        }
        return this;
    }

    @Override // cj3.AbstractC8291a
    /* renamed from: z1 */
    public void mo33994z1(int i14, int i15) {
        super.mo33994z1(i14, i15);
        this.f100621r = !AbstractC6655f.b.QUOTE_FIELD_NAMES.m28909i(i14);
    }
}
