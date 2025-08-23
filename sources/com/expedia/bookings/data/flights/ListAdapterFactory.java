package com.expedia.bookings.data.flights;

import com.expedia.bookings.platformfeatures.Money;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import com.google.gson.InterfaceC19445w;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import tp3.C73923a;

/* loaded from: classes4.dex */
public class ListAdapterFactory implements InterfaceC19445w {
    @Override // com.google.gson.InterfaceC19445w
    public <T> AbstractC19444v<T> create(C19427e c19427e, C73923a<T> c73923a) {
        try {
            if (c73923a.getRawType() == List.class) {
                Type type = ((ParameterizedType) c73923a.getType()).getActualTypeArguments()[0];
                if (!type.equals(Boolean.class)) {
                    if (type.equals(Money.class)) {
                    }
                }
                return new ListAdapter((Class) type);
            }
            return null;
        } catch (Exception e14) {
            e14.printStackTrace();
            return null;
        }
    }
}
