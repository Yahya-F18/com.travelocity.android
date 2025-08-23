package com.fasterxml.jackson.databind.exc;

import bj3.AbstractC6657h;
import bj3.C6656g;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes10.dex */
public abstract class PropertyBindingException extends MismatchedInputException {

    /* renamed from: h */
    public final Class<?> f61072h;

    /* renamed from: i */
    public final String f61073i;

    /* renamed from: j */
    public final Collection<Object> f61074j;

    /* renamed from: k */
    public transient String f61075k;

    public PropertyBindingException(AbstractC6657h abstractC6657h, String str, C6656g c6656g, Class<?> cls, String str2, Collection<Object> collection) {
        super(abstractC6657h, str, c6656g);
        this.f61072h = cls;
        this.f61073i = str2;
        this.f61074j = collection;
    }

    @Override // com.fasterxml.jackson.core.JsonProcessingException
    /* renamed from: d */
    public String mo49467d() {
        String str = this.f61075k;
        if (str != null || this.f61074j == null) {
            return str;
        }
        StringBuilder sb4 = new StringBuilder(100);
        int size = this.f61074j.size();
        if (size != 1) {
            sb4.append(" (");
            sb4.append(size);
            sb4.append(" known properties: ");
            Iterator<Object> it = this.f61074j.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                sb4.append('\"');
                sb4.append(String.valueOf(it.next()));
                sb4.append('\"');
                if (sb4.length() > 1000) {
                    sb4.append(" [truncated]");
                    break;
                }
                if (it.hasNext()) {
                    sb4.append(", ");
                }
            }
        } else {
            sb4.append(" (one known property: \"");
            sb4.append(String.valueOf(this.f61074j.iterator().next()));
            sb4.append('\"');
        }
        sb4.append("])");
        String string = sb4.toString();
        this.f61075k = string;
        return string;
    }
}
