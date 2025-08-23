package io.ably.lib.util;

import com.google.gson.AbstractC19433k;
import com.google.gson.C19435m;

/* loaded from: classes11.dex */
public class JsonUtils {

    public static class JsonUtilsObject {
        private final C19435m json = new C19435m();

        public JsonUtilsObject add(String str, Object obj) {
            if (obj == null) {
                this.json.m53972u(str, null);
                return this;
            }
            if (obj instanceof AbstractC19433k) {
                this.json.m53972u(str, (AbstractC19433k) obj);
                return this;
            }
            if (obj instanceof String) {
                this.json.m53962A(str, (String) obj);
                return this;
            }
            if (obj instanceof Boolean) {
                this.json.m53973v(str, (Boolean) obj);
                return this;
            }
            if (obj instanceof Character) {
                this.json.m53974w(str, (Character) obj);
                return this;
            }
            if (obj instanceof Number) {
                this.json.m53975y(str, (Number) obj);
                return this;
            }
            if (obj instanceof JsonUtilsObject) {
                this.json.m53972u(str, ((JsonUtilsObject) obj).toJson());
            }
            return this;
        }

        public C19435m toJson() {
            return this.json;
        }
    }

    public static JsonUtilsObject object() {
        return new JsonUtilsObject();
    }
}
