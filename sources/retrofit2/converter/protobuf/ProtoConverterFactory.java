package retrofit2.converter.protobuf;

import com.google.protobuf.C19500o;
import com.google.protobuf.InterfaceC19463b1;
import com.google.protobuf.InterfaceC19513s0;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Converter;
import retrofit2.Retrofit;

/* loaded from: classes11.dex */
public final class ProtoConverterFactory extends Converter.Factory {
    private final C19500o registry;

    private ProtoConverterFactory(C19500o c19500o) {
        this.registry = c19500o;
    }

    public static ProtoConverterFactory create() {
        return new ProtoConverterFactory(null);
    }

    public static ProtoConverterFactory createWithRegistry(C19500o c19500o) {
        return new ProtoConverterFactory(c19500o);
    }

    @Override // retrofit2.Converter.Factory
    public Converter<?, RequestBody> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
        if ((type instanceof Class) && InterfaceC19513s0.class.isAssignableFrom((Class) type)) {
            return new ProtoRequestBodyConverter();
        }
        return null;
    }

    @Override // retrofit2.Converter.Factory
    public Converter<ResponseBody, ?> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        InterfaceC19463b1 interfaceC19463b1;
        if (!(type instanceof Class)) {
            return null;
        }
        Class cls = (Class) type;
        if (!InterfaceC19513s0.class.isAssignableFrom(cls)) {
            return null;
        }
        try {
            try {
                interfaceC19463b1 = (InterfaceC19463b1) cls.getDeclaredMethod("parser", null).invoke(null, null);
            } catch (IllegalAccessException | NoSuchFieldException e14) {
                throw new IllegalArgumentException("Found a protobuf message but " + cls.getName() + " had no parser() method or PARSER field.", e14);
            }
        } catch (IllegalAccessException | NoSuchMethodException unused) {
            interfaceC19463b1 = (InterfaceC19463b1) cls.getDeclaredField("PARSER").get(null);
        } catch (InvocationTargetException e15) {
            throw new RuntimeException(e15.getCause());
        }
        return new ProtoResponseBodyConverter(interfaceC19463b1, this.registry);
    }
}
