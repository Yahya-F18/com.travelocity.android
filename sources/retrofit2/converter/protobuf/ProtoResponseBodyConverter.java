package retrofit2.converter.protobuf;

import com.google.protobuf.C19500o;
import com.google.protobuf.InterfaceC19463b1;
import com.google.protobuf.InterfaceC19513s0;
import com.google.protobuf.InvalidProtocolBufferException;
import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.Converter;

/* loaded from: classes11.dex */
final class ProtoResponseBodyConverter<T extends InterfaceC19513s0> implements Converter<ResponseBody, T> {
    private final InterfaceC19463b1<T> parser;
    private final C19500o registry;

    public ProtoResponseBodyConverter(InterfaceC19463b1<T> interfaceC19463b1, C19500o c19500o) {
        this.parser = interfaceC19463b1;
        this.registry = c19500o;
    }

    @Override // retrofit2.Converter
    public T convert(ResponseBody responseBody) throws IOException {
        try {
            try {
                T tMo54162b = this.registry == null ? this.parser.mo54162b(responseBody.byteStream()) : this.parser.mo54163c(responseBody.byteStream(), this.registry);
                responseBody.close();
                return tMo54162b;
            } catch (InvalidProtocolBufferException e14) {
                throw new RuntimeException(e14);
            }
        } catch (Throwable th4) {
            responseBody.close();
            throw th4;
        }
    }
}
