package com.expedia.bookings.utils;

import com.expedia.bookings.platformfeatures.Money;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import com.google.gson.C19428f;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import up3.C76131a;
import up3.C76133c;
import up3.EnumC76132b;

/* loaded from: classes5.dex */
public class GsonUtil {

    public static class MoneyTypeAdapter extends AbstractC19444v<Money> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.AbstractC19444v
        public Money read(C76131a c76131a) throws IOException {
            String strNextString;
            String strNextString2;
            if (c76131a.mo189855I().equals(EnumC76132b.BEGIN_OBJECT)) {
                c76131a.mo189857b();
                strNextString = null;
                strNextString2 = null;
                while (!c76131a.mo189855I().equals(EnumC76132b.END_OBJECT)) {
                    String strNextName = c76131a.nextName();
                    strNextName.getClass();
                    if (strNextName.equals("amount")) {
                        strNextString = c76131a.nextString();
                    } else if (strNextName.equals("currency")) {
                        strNextString2 = c76131a.nextString();
                    } else {
                        c76131a.skipValue();
                    }
                }
                c76131a.mo189859g();
            } else {
                strNextString = null;
                strNextString2 = null;
            }
            if (Strings.isNotEmpty(strNextString) && Strings.isNotEmpty(strNextString2)) {
                return new Money(strNextString, strNextString2);
            }
            return null;
        }

        @Override // com.google.gson.AbstractC19444v
        public void write(C76133c c76133c, Money money) throws IOException {
            if (money == null) {
                c76133c.mo189884x();
                return;
            }
            c76133c.mo189872d();
            c76133c.mo189881s("amount");
            c76133c.mo189878m0(money.amount.toString());
            c76133c.mo189881s("currency");
            c76133c.mo189878m0(money.currencyCode);
            c76133c.mo189874g();
        }
    }

    public static <T> T getForJsonable(JSONObject jSONObject, String str, Class<T> cls) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
            if (jSONObjectOptJSONObject == null) {
                return null;
            }
            return (T) getGson().m53906l(jSONObjectOptJSONObject.toString(), cls);
        } catch (Exception e14) {
            throw new RuntimeException("GsonUtil.getForJsonable failure", e14);
        }
    }

    private static C19427e getGson() {
        return new C19428f().m53937e(Money.class, new MoneyTypeAdapter()).m53935c();
    }

    public static <T> List<T> getListForJsonable(JSONObject jSONObject, String str, Type type) {
        try {
            C19427e gson = getGson();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
            if (jSONArrayOptJSONArray == null) {
                return null;
            }
            return (List) gson.m53907m(jSONArrayOptJSONArray.toString(), type);
        } catch (Exception e14) {
            throw new RuntimeException("GsonUtil.getListForJsonable failure", e14);
        }
    }

    public static void putForJsonable(JSONObject jSONObject, String str, Object obj) throws JSONException {
        if (obj == null) {
            return;
        }
        try {
            jSONObject.put(str, new JSONObject(getGson().m53917x(obj)));
        } catch (JSONException e14) {
            throw new RuntimeException("GsonUtil.putForJsonable fail", e14);
        }
    }

    public static void putListForJsonable(JSONObject jSONObject, String str, Object obj) throws JSONException {
        if (obj == null) {
            return;
        }
        try {
            jSONObject.put(str, new JSONArray(getGson().m53917x(obj)));
        } catch (JSONException e14) {
            throw new RuntimeException("GsonUtil.putForJsonable fail", e14);
        }
    }
}
