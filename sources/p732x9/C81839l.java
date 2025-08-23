package p732x9;

import android.annotation.TargetApi;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import p174da.C21397i;

/* compiled from: MergePathsContent.java */
@TargetApi(19)
/* renamed from: x9.l */
/* loaded from: classes12.dex */
public class C81839l implements InterfaceC81840m, InterfaceC81837j {

    /* renamed from: d */
    public final String f338494d;

    /* renamed from: f */
    public final C21397i f338496f;

    /* renamed from: a */
    public final Path f338491a = new Path();

    /* renamed from: b */
    public final Path f338492b = new Path();

    /* renamed from: c */
    public final Path f338493c = new Path();

    /* renamed from: e */
    public final List<InterfaceC81840m> f338495e = new ArrayList();

    /* compiled from: MergePathsContent.java */
    /* renamed from: x9.l$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f338497a;

        static {
            int[] iArr = new int[C21397i.a.values().length];
            f338497a = iArr;
            try {
                iArr[C21397i.a.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f338497a[C21397i.a.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f338497a[C21397i.a.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f338497a[C21397i.a.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f338497a[C21397i.a.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public C81839l(C21397i c21397i) {
        this.f338494d = c21397i.m62815c();
        this.f338496f = c21397i;
    }

    /* renamed from: a */
    public final void m259232a() {
        for (int i14 = 0; i14 < this.f338495e.size(); i14++) {
            this.f338493c.addPath(this.f338495e.get(i14).getPath());
        }
    }

    @Override // p732x9.InterfaceC81837j
    /* renamed from: d */
    public void mo259231d(ListIterator<InterfaceC81830c> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            InterfaceC81830c interfaceC81830cPrevious = listIterator.previous();
            if (interfaceC81830cPrevious instanceof InterfaceC81840m) {
                this.f338495e.add((InterfaceC81840m) interfaceC81830cPrevious);
                listIterator.remove();
            }
        }
    }

    @TargetApi(19)
    /* renamed from: f */
    public final void m259233f(Path.Op op4) {
        this.f338492b.reset();
        this.f338491a.reset();
        for (int size = this.f338495e.size() - 1; size >= 1; size--) {
            InterfaceC81840m interfaceC81840m = this.f338495e.get(size);
            if (interfaceC81840m instanceof C81831d) {
                C81831d c81831d = (C81831d) interfaceC81840m;
                List<InterfaceC81840m> listM259219k = c81831d.m259219k();
                for (int size2 = listM259219k.size() - 1; size2 >= 0; size2--) {
                    Path path = listM259219k.get(size2).getPath();
                    path.transform(c81831d.m259220l());
                    this.f338492b.addPath(path);
                }
            } else {
                this.f338492b.addPath(interfaceC81840m.getPath());
            }
        }
        InterfaceC81840m interfaceC81840m2 = this.f338495e.get(0);
        if (interfaceC81840m2 instanceof C81831d) {
            C81831d c81831d2 = (C81831d) interfaceC81840m2;
            List<InterfaceC81840m> listM259219k2 = c81831d2.m259219k();
            for (int i14 = 0; i14 < listM259219k2.size(); i14++) {
                Path path2 = listM259219k2.get(i14).getPath();
                path2.transform(c81831d2.m259220l());
                this.f338491a.addPath(path2);
            }
        } else {
            this.f338491a.set(interfaceC81840m2.getPath());
        }
        this.f338493c.op(this.f338491a, this.f338492b, op4);
    }

    @Override // p732x9.InterfaceC81830c
    /* renamed from: g */
    public void mo71972g(List<InterfaceC81830c> list, List<InterfaceC81830c> list2) {
        for (int i14 = 0; i14 < this.f338495e.size(); i14++) {
            this.f338495e.get(i14).mo71972g(list, list2);
        }
    }

    @Override // p732x9.InterfaceC81840m
    public Path getPath() {
        this.f338493c.reset();
        if (this.f338496f.m62816d()) {
            return this.f338493c;
        }
        int i14 = a.f338497a[this.f338496f.m62814b().ordinal()];
        if (i14 == 1) {
            m259232a();
        } else if (i14 == 2) {
            m259233f(Path.Op.UNION);
        } else if (i14 == 3) {
            m259233f(Path.Op.REVERSE_DIFFERENCE);
        } else if (i14 == 4) {
            m259233f(Path.Op.INTERSECT);
        } else if (i14 == 5) {
            m259233f(Path.Op.XOR);
        }
        return this.f338493c;
    }
}
