package ij3;

import ak3.AbstractC1272q;
import ak3.EnumC1254a;
import bj3.AbstractC6657h;
import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.IOException;
import java.util.Collection;
import lj3.AbstractC44148u;
import lj3.InterfaceC44145r;
import mj3.C52367s;
import sj3.AbstractC68909e;
import zj3.EnumC87919f;

/* compiled from: JsonDeserializer.java */
/* renamed from: ij3.k */
/* loaded from: classes10.dex */
public abstract class AbstractC34822k<T> implements InterfaceC44145r {

    /* compiled from: JsonDeserializer.java */
    /* renamed from: ij3.k$a */
    public static abstract class a extends AbstractC34822k<Object> {
    }

    public abstract T deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException;

    public T deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, T t14) throws IOException {
        abstractC34818g.m103982a0(this);
        return deserialize(abstractC6657h, abstractC34818g);
    }

    public Object deserializeWithType(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC68909e abstractC68909e) throws IOException {
        return abstractC68909e.mo215294c(abstractC6657h, abstractC34818g);
    }

    public AbstractC44148u findBackReference(String str) {
        throw new IllegalArgumentException("Cannot handle managed/back reference '" + str + "': type: value deserializer of type " + getClass().getName() + " does not support them");
    }

    @Override // lj3.InterfaceC44145r
    public Object getAbsentValue(AbstractC34818g abstractC34818g) throws JsonMappingException {
        return getNullValue(abstractC34818g);
    }

    public AbstractC34822k<?> getDelegatee() {
        return null;
    }

    public EnumC1254a getEmptyAccessPattern() {
        return EnumC1254a.DYNAMIC;
    }

    public Object getEmptyValue(AbstractC34818g abstractC34818g) throws JsonMappingException {
        return getNullValue(abstractC34818g);
    }

    public Collection<Object> getKnownPropertyNames() {
        return null;
    }

    public EnumC1254a getNullAccessPattern() {
        return EnumC1254a.CONSTANT;
    }

    @Override // lj3.InterfaceC44145r
    public T getNullValue(AbstractC34818g abstractC34818g) throws JsonMappingException {
        return getNullValue();
    }

    public C52367s getObjectIdReader() {
        return null;
    }

    public Class<?> handledType() {
        return null;
    }

    public boolean isCachable() {
        return false;
    }

    public EnumC87919f logicalType() {
        return null;
    }

    public AbstractC34822k<?> replaceDelegatee(AbstractC34822k<?> abstractC34822k) {
        throw new UnsupportedOperationException();
    }

    public Boolean supportsUpdate(C34817f c34817f) {
        return null;
    }

    public Object deserializeWithType(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC68909e abstractC68909e, T t14) throws IOException {
        abstractC34818g.m103982a0(this);
        return deserializeWithType(abstractC6657h, abstractC34818g, abstractC68909e);
    }

    @Deprecated
    public Object getEmptyValue() {
        return getNullValue();
    }

    @Deprecated
    public T getNullValue() {
        return null;
    }

    public AbstractC34822k<T> unwrappingDeserializer(AbstractC1272q abstractC1272q) {
        return this;
    }
}
