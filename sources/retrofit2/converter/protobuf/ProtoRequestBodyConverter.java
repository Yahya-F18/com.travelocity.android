package retrofit2.converter.protobuf;

import com.google.protobuf.InterfaceC19513s0;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import retrofit2.Converter;

/* loaded from: classes11.dex */
final class ProtoRequestBodyConverter<T extends InterfaceC19513s0> implements Converter<T, RequestBody> {
    private static final MediaType MEDIA_TYPE = MediaType.get("application/x-protobuf");

    @Override // retrofit2.Converter
    public RequestBody convert(T t14) throws IOException {
        return RequestBody.create(MEDIA_TYPE, t14.toByteArray());
    }
}
