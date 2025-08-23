package com.expedia.bookings.interceptors;

import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41407m;
import ma.C46467d;
import na.HttpHeader;
import org.jetbrains.annotations.NotNull;

/* compiled from: FirebaseHttpTraceUrlProvider.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00060\u0004j\u0002`\u0005*\u00060\u0004j\u0002`\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00020\u00062\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/interceptors/FirebaseHttpTraceUrlProviderImpl;", "Lcom/expedia/bookings/interceptors/FirebaseHttpTraceUrlProvider;", "<init>", "()V", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "", "path", "appendPath", "(Ljava/lang/StringBuilder;Ljava/lang/String;)Ljava/lang/StringBuilder;", "Lma/d;", ReqResponseLog.KEY_REQUEST, "url", "(Lma/d;)Ljava/lang/String;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class FirebaseHttpTraceUrlProviderImpl implements FirebaseHttpTraceUrlProvider {
    public static final int $stable = 0;

    private final StringBuilder appendPath(StringBuilder sb4, String str) {
        if (C41407m.m130426E1(sb4) != '/') {
            sb4.append('/');
        }
        sb4.append(str);
        return sb4;
    }

    @Override // com.expedia.bookings.interceptors.FirebaseHttpTraceUrlProvider
    @NotNull
    public String url(@NotNull C46467d<?> request) {
        Object next;
        Intrinsics.checkNotNullParameter(request, "request");
        StringBuilder sb4 = new StringBuilder();
        sb4.append("https://www.gql.com");
        List<HttpHeader> listM146374e = request.m146374e();
        if (listM146374e != null) {
            Iterator<T> it = listM146374e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((HttpHeader) next).getName(), Constants.SERVICE_HEADER_NAME)) {
                    break;
                }
            }
            HttpHeader httpHeader = (HttpHeader) next;
            if (httpHeader != null) {
                appendPath(sb4, httpHeader.getValue());
            }
        }
        appendPath(sb4, request.m146376g().name());
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
