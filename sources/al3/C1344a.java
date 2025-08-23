package al3;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import java.util.HashMap;
import mk3.EnumC52413f;

/* compiled from: PriorityMapping.java */
/* renamed from: al3.a */
/* loaded from: classes10.dex */
public final class C1344a {

    /* renamed from: a */
    public static SparseArray<EnumC52413f> f6754a = new SparseArray<>();

    /* renamed from: b */
    public static HashMap<EnumC52413f, Integer> f6755b;

    static {
        HashMap<EnumC52413f, Integer> map = new HashMap<>();
        f6755b = map;
        map.put(EnumC52413f.DEFAULT, 0);
        f6755b.put(EnumC52413f.VERY_LOW, 1);
        f6755b.put(EnumC52413f.HIGHEST, 2);
        for (EnumC52413f enumC52413f : f6755b.keySet()) {
            f6754a.append(f6755b.get(enumC52413f).intValue(), enumC52413f);
        }
    }

    /* renamed from: a */
    public static int m4316a(@NonNull EnumC52413f enumC52413f) {
        Integer num = f6755b.get(enumC52413f);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + enumC52413f);
    }

    @NonNull
    /* renamed from: b */
    public static EnumC52413f m4317b(int i14) {
        EnumC52413f enumC52413f = f6754a.get(i14);
        if (enumC52413f != null) {
            return enumC52413f;
        }
        throw new IllegalArgumentException("Unknown Priority for value " + i14);
    }
}
