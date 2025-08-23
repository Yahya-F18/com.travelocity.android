package lj3;

import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34818g;

/* compiled from: NullValueProvider.java */
/* renamed from: lj3.r */
/* loaded from: classes10.dex */
public interface InterfaceC44145r {
    default Object getAbsentValue(AbstractC34818g abstractC34818g) throws JsonMappingException {
        return getNullValue(abstractC34818g);
    }

    Object getNullValue(AbstractC34818g abstractC34818g) throws JsonMappingException;
}
