package ck3;

import ak3.C1263h;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import com.fasterxml.jackson.databind.JsonMappingException;
import ej3.C24967h;
import ij3.AbstractC34818g;
import java.io.IOException;
import java.time.DateTimeException;
import java.util.Arrays;
import kj3.EnumC40596b;
import nj3.AbstractC55323f0;
import sj3.AbstractC68909e;
import zj3.EnumC87919f;

/* compiled from: JSR310DeserializerBase.java */
/* renamed from: ck3.r */
/* loaded from: classes10.dex */
public abstract class AbstractC8342r<T> extends AbstractC55323f0<T> {
    private static final long serialVersionUID = 1;

    /* renamed from: h */
    public final boolean f42678h;

    /* compiled from: JSR310DeserializerBase.java */
    /* renamed from: ck3.r$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f42679a;

        static {
            int[] iArr = new int[EnumC40596b.values().length];
            f42679a = iArr;
            try {
                iArr[EnumC40596b.AsEmpty.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f42679a[EnumC40596b.TryConvert.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f42679a[EnumC40596b.AsNull.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public AbstractC8342r(Class<T> cls) {
        super((Class<?>) cls);
        this.f42678h = true;
    }

    /* renamed from: A0 */
    public boolean m34168A0() {
        return this.f42678h;
    }

    @Override // nj3.AbstractC55323f0, nj3.AbstractC55315b0, ij3.AbstractC34822k
    public Object deserializeWithType(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC68909e abstractC68909e) throws IOException {
        return abstractC68909e.mo215294c(abstractC6657h, abstractC34818g);
    }

    @Override // nj3.AbstractC55323f0, ij3.AbstractC34822k
    public EnumC87919f logicalType() {
        return EnumC87919f.DateTime;
    }

    /* renamed from: t0 */
    public T m34169t0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, EnumC6659j enumC6659j) throws IOException {
        return (T) abstractC34818g.m103991j0(handledType(), enumC6659j, abstractC6657h, "Cannot deserialize instance of %s out of %s token: not allowed because 'strict' mode set for property or type (enable 'lenient' handling to allow)", C1263h.m3877X(handledType()), abstractC6657h.mo28929g());
    }

    /* renamed from: u0 */
    public T m34170u0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, String str) throws IOException {
        if (a.f42679a[m172157h(abstractC34818g, str).ordinal()] == 1) {
            return (T) getEmptyValue(abstractC34818g);
        }
        if (this.f42678h) {
            return null;
        }
        return m34169t0(abstractC6657h, abstractC34818g, EnumC6659j.VALUE_STRING);
    }

    /* renamed from: v0 */
    public <R> R m34171v0(AbstractC34818g abstractC34818g, DateTimeException dateTimeException, String str) throws JsonMappingException {
        try {
            return (R) abstractC34818g.m103997p0(handledType(), str, "Failed to deserialize %s: (%s) %s", handledType().getName(), dateTimeException.getClass().getName(), dateTimeException.getMessage());
        } catch (JsonMappingException e14) {
            e14.initCause(dateTimeException);
            throw e14;
        } catch (IOException e15) {
            if (e15.getCause() == null) {
                e15.initCause(dateTimeException);
            }
            throw JsonMappingException.m49478n(e15);
        }
    }

    /* renamed from: w0 */
    public <R> R m34172w0(AbstractC34818g abstractC34818g, AbstractC6657h abstractC6657h, String str, Object... objArr) throws JsonMappingException {
        try {
            return (R) abstractC34818g.m103991j0(handledType(), abstractC6657h.mo28946z(), abstractC6657h, str, objArr);
        } catch (JsonMappingException e14) {
            throw e14;
        } catch (IOException e15) {
            throw JsonMappingException.m49478n(e15);
        }
    }

    /* renamed from: x0 */
    public <R> R m34173x0(AbstractC34818g abstractC34818g, AbstractC6657h abstractC6657h, EnumC6659j... enumC6659jArr) throws JsonMappingException {
        return (R) m34172w0(abstractC34818g, abstractC6657h, "Unexpected token (%s), expected one of %s for %s value", abstractC6657h.mo28929g(), Arrays.asList(enumC6659jArr), handledType().getName());
    }

    /* renamed from: y0 */
    public boolean m34174y0(String str) {
        if (m172121A(str)) {
            if (C24967h.m74196a(str, str.charAt(0) == '-')) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: z0 */
    public <BOGUS> BOGUS m34175z0(AbstractC34818g abstractC34818g, EnumC6659j enumC6659j, String str) throws IOException {
        abstractC34818g.m103961N0(this, enumC6659j, "Expected %s for '%s' of %s value", enumC6659j.name(), str, handledType().getName());
        return null;
    }

    public AbstractC8342r(Class<T> cls, Boolean bool) {
        super((Class<?>) cls);
        this.f42678h = !Boolean.FALSE.equals(bool);
    }

    public AbstractC8342r(AbstractC8342r<T> abstractC8342r) {
        super(abstractC8342r);
        this.f42678h = abstractC8342r.f42678h;
    }

    public AbstractC8342r(AbstractC8342r<T> abstractC8342r, Boolean bool) {
        super(abstractC8342r);
        this.f42678h = !Boolean.FALSE.equals(bool);
    }
}
