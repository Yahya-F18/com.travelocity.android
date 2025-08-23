package io.ably.lib.types;

import com.google.gson.AbstractC19433k;
import com.google.gson.C19427e;
import com.google.gson.C19430h;
import com.google.gson.C19435m;
import com.google.gson.C19436n;
import com.google.gson.JsonParseException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes11.dex */
public class Capability {
    private static final C19427e gson = new C19427e();
    private static final C19436n gsonParser = new C19436n();
    private boolean dirty;
    private C19435m json;

    public Capability() {
        this.json = new C19435m();
    }

    public static String c14n(String str) throws AblyException {
        if (str == null || str.isEmpty()) {
            return null;
        }
        try {
            return new Capability((C19435m) gsonParser.m53979a(str)).toString();
        } catch (JsonParseException | ClassCastException e14) {
            throw AblyException.fromThrowable(e14);
        }
    }

    public void addOperation(String str, String str2) {
        C19430h c19430h = (C19430h) this.json.m53965D(str);
        if (c19430h == null) {
            c19430h = new C19430h();
            this.json.m53972u(str, c19430h);
        }
        int size = c19430h.size();
        for (int i14 = 0; i14 < size; i14++) {
            if (c19430h.m53953y(i14).mo53949o().equals(str2)) {
                return;
            }
        }
        c19430h.m53952w(str2);
        this.dirty = true;
    }

    public void addResource(String str, String... strArr) {
        this.json.m53972u(str, (C19430h) gson.m53897D(strArr));
        this.dirty = true;
    }

    public void removeOperation(String str, String str2) {
        C19430h c19430h = (C19430h) this.json.m53965D(str);
        if (c19430h == null) {
            return;
        }
        int size = c19430h.size();
        for (int i14 = 0; i14 < size; i14++) {
            if (c19430h.m53953y(i14).mo53949o().equals(str2)) {
                if (size == 1) {
                    this.json.m53971K(str);
                    return;
                } else {
                    c19430h.m53944B(i14);
                    return;
                }
            }
        }
    }

    public void removeResource(String str) {
        this.json.m53971K(str);
    }

    public String toString() {
        if (this.dirty) {
            Set<Map.Entry<String, AbstractC19433k>> setM53964C = this.json.m53964C();
            if (setM53964C.isEmpty()) {
                return "";
            }
            int size = setM53964C.size();
            String[] strArr = new String[size];
            Iterator<Map.Entry<String, AbstractC19433k>> it = setM53964C.iterator();
            int i14 = 0;
            while (it.hasNext()) {
                strArr[i14] = it.next().getKey();
                i14++;
            }
            Arrays.sort(strArr);
            C19435m c19435m = new C19435m();
            for (int i15 = 0; i15 < size; i15++) {
                String str = strArr[i15];
                C19430h c19430hM53955j = this.json.m53965D(str).m53955j();
                int size2 = c19430hM53955j.size();
                String[] strArr2 = new String[size2];
                for (int i16 = 0; i16 < size2; i16++) {
                    strArr2[i16] = c19430hM53955j.m53953y(i16).mo53949o();
                }
                Arrays.sort(strArr2);
                c19435m.m53972u(str, gson.m53897D(strArr2));
            }
            this.json = c19435m;
            this.dirty = false;
        }
        return gson.m53916w(this.json);
    }

    private Capability(C19435m c19435m) {
        this.json = c19435m;
        this.dirty = true;
    }
}
