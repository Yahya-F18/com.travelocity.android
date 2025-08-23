package retrofit2.converter.gson;

import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;
import retrofit2.Converter;
import up3.C76133c;

/* loaded from: classes11.dex */
final class GsonRequestBodyConverter<T> implements Converter<T, RequestBody> {
    private static final MediaType MEDIA_TYPE = MediaType.get("application/json; charset=UTF-8");
    private final AbstractC19444v<T> adapter;
    private final C19427e gson;

    public GsonRequestBodyConverter(C19427e c19427e, AbstractC19444v<T> abstractC19444v) {
        this.gson = c19427e;
        this.adapter = abstractC19444v;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // retrofit2.Converter
    public /* bridge */ /* synthetic */ RequestBody convert(Object obj) throws IOException {
        return convert((GsonRequestBodyConverter<T>) obj);
    }

    @Override // retrofit2.Converter
    public RequestBody convert(T t14) throws IOException {
        Buffer buffer = new Buffer();
        C76133c c76133cM53915v = this.gson.m53915v(new OutputStreamWriter(buffer.outputStream(), StandardCharsets.UTF_8));
        this.adapter.write(c76133cM53915v, t14);
        c76133cM53915v.close();
        return RequestBody.create(MEDIA_TYPE, buffer.readByteString());
    }
}
