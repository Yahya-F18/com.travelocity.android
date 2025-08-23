package p593s2;

import androidx.constraintlayout.core.parser.CLParsingException;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: CLContainer.java */
/* renamed from: s2.b */
/* loaded from: classes.dex */
public class C67053b extends C67054c {

    /* renamed from: i */
    public ArrayList<C67054c> f268437i;

    public C67053b(char[] cArr) {
        super(cArr);
        this.f268437i = new ArrayList<>();
    }

    /* renamed from: A */
    public C67052a m210213A(String str) {
        C67054c c67054cM210219G = m210219G(str);
        if (c67054cM210219G instanceof C67052a) {
            return (C67052a) c67054cM210219G;
        }
        return null;
    }

    /* renamed from: B */
    public float m210214B(int i14) throws CLParsingException {
        C67054c c67054cM210227v = m210227v(i14);
        if (c67054cM210227v != null) {
            return c67054cM210227v.mo210233k();
        }
        throw new CLParsingException("no float at index " + i14, this);
    }

    /* renamed from: C */
    public float m210215C(String str) throws CLParsingException {
        C67054c c67054cM210228w = m210228w(str);
        if (c67054cM210228w != null) {
            return c67054cM210228w.mo210233k();
        }
        throw new CLParsingException("no float found for key <" + str + ">, found [" + c67054cM210228w.m210235m() + "] : " + c67054cM210228w, this);
    }

    /* renamed from: D */
    public float m210216D(String str) {
        C67054c c67054cM210219G = m210219G(str);
        if (c67054cM210219G instanceof C67056e) {
            return c67054cM210219G.mo210233k();
        }
        return Float.NaN;
    }

    /* renamed from: E */
    public C67057f m210217E(String str) {
        C67054c c67054cM210219G = m210219G(str);
        if (c67054cM210219G instanceof C67057f) {
            return (C67057f) c67054cM210219G;
        }
        return null;
    }

    /* renamed from: F */
    public C67054c m210218F(int i14) {
        if (i14 < 0 || i14 >= this.f268437i.size()) {
            return null;
        }
        return this.f268437i.get(i14);
    }

    /* renamed from: G */
    public C67054c m210219G(String str) {
        Iterator<C67054c> it = this.f268437i.iterator();
        while (it.hasNext()) {
            C67055d c67055d = (C67055d) it.next();
            if (c67055d.m210230b().equals(str)) {
                return c67055d.m210242Q();
            }
        }
        return null;
    }

    /* renamed from: H */
    public String m210220H(int i14) throws CLParsingException {
        C67054c c67054cM210227v = m210227v(i14);
        if (c67054cM210227v instanceof C67059h) {
            return c67054cM210227v.m210230b();
        }
        throw new CLParsingException("no string at index " + i14, this);
    }

    /* renamed from: J */
    public String m210221J(String str) throws CLParsingException {
        C67054c c67054cM210228w = m210228w(str);
        if (c67054cM210228w instanceof C67059h) {
            return c67054cM210228w.m210230b();
        }
        throw new CLParsingException("no string found for key <" + str + ">, found [" + (c67054cM210228w != null ? c67054cM210228w.m210235m() : null) + "] : " + c67054cM210228w, this);
    }

    /* renamed from: K */
    public String m210222K(int i14) {
        C67054c c67054cM210218F = m210218F(i14);
        if (c67054cM210218F instanceof C67059h) {
            return c67054cM210218F.m210230b();
        }
        return null;
    }

    /* renamed from: L */
    public String m210223L(String str) {
        C67054c c67054cM210219G = m210219G(str);
        if (c67054cM210219G instanceof C67059h) {
            return c67054cM210219G.m210230b();
        }
        return null;
    }

    /* renamed from: M */
    public boolean m210224M(String str) {
        Iterator<C67054c> it = this.f268437i.iterator();
        while (it.hasNext()) {
            C67054c next = it.next();
            if ((next instanceof C67055d) && ((C67055d) next).m210230b().equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: N */
    public ArrayList<String> m210225N() {
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<C67054c> it = this.f268437i.iterator();
        while (it.hasNext()) {
            C67054c next = it.next();
            if (next instanceof C67055d) {
                arrayList.add(((C67055d) next).m210230b());
            }
        }
        return arrayList;
    }

    public int size() {
        return this.f268437i.size();
    }

    @Override // p593s2.C67054c
    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        Iterator<C67054c> it = this.f268437i.iterator();
        while (it.hasNext()) {
            C67054c next = it.next();
            if (sb4.length() > 0) {
                sb4.append("; ");
            }
            sb4.append(next);
        }
        return super.toString() + " = <" + ((Object) sb4) + " >";
    }

    /* renamed from: u */
    public void m210226u(C67054c c67054c) {
        this.f268437i.add(c67054c);
        if (C67058g.f268448d) {
            System.out.println("added element " + c67054c + " to " + this);
        }
    }

    /* renamed from: v */
    public C67054c m210227v(int i14) throws CLParsingException {
        if (i14 >= 0 && i14 < this.f268437i.size()) {
            return this.f268437i.get(i14);
        }
        throw new CLParsingException("no element at index " + i14, this);
    }

    /* renamed from: w */
    public C67054c m210228w(String str) throws CLParsingException {
        Iterator<C67054c> it = this.f268437i.iterator();
        while (it.hasNext()) {
            C67055d c67055d = (C67055d) it.next();
            if (c67055d.m210230b().equals(str)) {
                return c67055d.m210242Q();
            }
        }
        throw new CLParsingException("no element for key <" + str + ">", this);
    }

    /* renamed from: y */
    public C67052a m210229y(String str) throws CLParsingException {
        C67054c c67054cM210228w = m210228w(str);
        if (c67054cM210228w instanceof C67052a) {
            return (C67052a) c67054cM210228w;
        }
        throw new CLParsingException("no array found for key <" + str + ">, found [" + c67054cM210228w.m210235m() + "] : " + c67054cM210228w, this);
    }
}
