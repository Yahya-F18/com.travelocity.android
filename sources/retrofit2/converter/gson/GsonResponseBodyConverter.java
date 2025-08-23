package retrofit2.converter.gson;

import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import com.google.gson.JsonIOException;
import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.Converter;
import up3.C76131a;
import up3.EnumC76132b;

/* loaded from: classes11.dex */
final class GsonResponseBodyConverter<T> implements Converter<ResponseBody, T> {
    private final AbstractC19444v<T> adapter;
    private final C19427e gson;

    public GsonResponseBodyConverter(C19427e c19427e, AbstractC19444v<T> abstractC19444v) {
        this.gson = c19427e;
        this.adapter = abstractC19444v;
    }

    @Override // retrofit2.Converter
    public T convert(ResponseBody responseBody) throws IOException {
        C76131a c76131aM53914u = this.gson.m53914u(responseBody.charStream());
        try {
            T t14 = this.adapter.read(c76131aM53914u);
            if (c76131aM53914u.mo189855I() == EnumC76132b.END_DOCUMENT) {
                return t14;
            }
            throw new JsonIOException("JSON document was not fully consumed.");
        } finally {
            responseBody.close();
        }
    }
}
