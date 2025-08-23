package retrofit2.converter.gson;

import com.google.gson.C19427e;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Converter;
import retrofit2.Retrofit;
import tp3.C73923a;

/* loaded from: classes11.dex */
public final class GsonConverterFactory extends Converter.Factory {
    private final C19427e gson;

    private GsonConverterFactory(C19427e c19427e) {
        this.gson = c19427e;
    }

    public static GsonConverterFactory create() {
        return create(new C19427e());
    }

    @Override // retrofit2.Converter.Factory
    public Converter<?, RequestBody> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
        return new GsonRequestBodyConverter(this.gson, this.gson.m53912r(C73923a.get(type)));
    }

    @Override // retrofit2.Converter.Factory
    public Converter<ResponseBody, ?> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        return new GsonResponseBodyConverter(this.gson, this.gson.m53912r(C73923a.get(type)));
    }

    public static GsonConverterFactory create(C19427e c19427e) {
        if (c19427e != null) {
            return new GsonConverterFactory(c19427e);
        }
        throw new NullPointerException("gson == null");
    }
}
