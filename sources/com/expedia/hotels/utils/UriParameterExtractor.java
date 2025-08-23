package com.expedia.hotels.utils;

import com.expedia.bookings.androidcommon.utils.Log;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: UriParameterExtractor.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\b\u0017\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\u0014\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\nH\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/hotels/utils/UriParameterExtractor;", "Lcom/expedia/hotels/utils/ParameterExtractor;", "uri", "Ljava/net/URI;", "<init>", "(Ljava/net/URI;)V", "urlString", "", "(Ljava/lang/String;)V", "extractParameters", "", "decodeUrlValue", "encoded", "Companion", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public class UriParameterExtractor implements ParameterExtractor {

    @NotNull
    private static final String URL_CHARACTER_ENCODING = "UTF-8";

    @NotNull
    private static final String URL_PARAMS_DELIMITER = "&";

    @NotNull
    private static final String URL_PARAMS_KEY_VALUE_DELIMITER = "=";

    @NotNull
    private final URI uri;
    public static final int $stable = 8;

    public UriParameterExtractor(@NotNull URI uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.uri = uri;
    }

    private final String decodeUrlValue(String encoded) {
        try {
            return URLDecoder.decode(encoded, URL_CHARACTER_ENCODING);
        } catch (UnsupportedEncodingException e14) {
            Log.m40570w(UriParameterExtractor.class.getSimpleName(), "Error decoding URL query param value: " + encoded, e14);
            return encoded;
        }
    }

    @Override // com.expedia.hotels.utils.ParameterExtractor
    @NotNull
    public Map<String, String> extractParameters() {
        if (this.uri.getQuery() == null) {
            return C41077t.m123590j();
        }
        String query = this.uri.getQuery();
        Intrinsics.checkNotNullExpressionValue(query, "getQuery(...)");
        List listSplit$default = StringsKt.split$default(query, new String[]{URL_PARAMS_DELIMITER}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (StringsKt.m130301U((String) obj, URL_PARAMS_KEY_VALUE_DELIMITER, false, 2, null)) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(arrayList, 10)), 16));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            List listSplit$default2 = StringsKt.split$default((String) it.next(), new String[]{URL_PARAMS_KEY_VALUE_DELIMITER}, false, 0, 6, null);
            Pair pairM122991a = TuplesKt.m122991a((String) listSplit$default2.get(0), decodeUrlValue((String) listSplit$default2.get(1)));
            linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
        }
        return linkedHashMap;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public UriParameterExtractor(@NotNull String urlString) {
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        URI uriCreate = URI.create(urlString);
        Intrinsics.checkNotNullExpressionValue(uriCreate, "create(...)");
        this(uriCreate);
    }
}
