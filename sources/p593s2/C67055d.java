package p593s2;

import java.util.ArrayList;

/* compiled from: CLKey.java */
/* renamed from: s2.d */
/* loaded from: classes.dex */
public class C67055d extends C67053b {

    /* renamed from: j */
    public static ArrayList<String> f268443j;

    static {
        ArrayList<String> arrayList = new ArrayList<>();
        f268443j = arrayList;
        arrayList.add("ConstraintSets");
        f268443j.add("Variables");
        f268443j.add("Generate");
        f268443j.add("Transitions");
        f268443j.add("KeyFrames");
        f268443j.add("KeyAttributes");
        f268443j.add("KeyPositions");
        f268443j.add("KeyCycles");
    }

    public C67055d(char[] cArr) {
        super(cArr);
    }

    /* renamed from: P */
    public static C67054c m210241P(char[] cArr) {
        return new C67055d(cArr);
    }

    /* renamed from: Q */
    public C67054c m210242Q() {
        if (this.f268437i.size() > 0) {
            return this.f268437i.get(0);
        }
        return null;
    }

    @Override // p593s2.C67054c
    /* renamed from: t */
    public String mo210212t() {
        if (this.f268437i.size() <= 0) {
            return m210232j() + m210230b() + ": <> ";
        }
        return m210232j() + m210230b() + ": " + this.f268437i.get(0).mo210212t();
    }
}
