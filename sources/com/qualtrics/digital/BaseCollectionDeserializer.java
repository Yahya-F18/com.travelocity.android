package com.qualtrics.digital;

import com.google.gson.C19428f;
import com.google.gson.C19435m;
import java.util.ArrayList;

/* compiled from: Deserializers.java */
/* loaded from: classes11.dex */
abstract class BaseCollectionDeserializer {
    public void createCollection(C19435m c19435m, ArrayList arrayList, C19428f c19428f, Class cls) {
        int i14 = 0;
        while (true) {
            if (!c19435m.m53969H("" + i14)) {
                return;
            }
            arrayList.add(c19428f.m53935c().m53901g(c19435m.m53967F("" + i14), cls));
            i14++;
        }
    }
}
