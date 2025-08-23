package vz2;

import com.apollographql.apollo.exception.ApolloHttpException;
import com.apollographql.apollo.exception.DefaultApolloException;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46463b;
import ma.C46466c0;
import na.C53889k;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import qa.C62141c;
import qa.C62142d;

/* compiled from: BatchedResponseHandler.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lvz2/c;", "", "<init>", "()V", "Lna/k;", ReqResponseLog.KEY_RESPONSE, "", "expectedResponseSize", "Lkotlin/Pair;", "", "Lokio/ByteString;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lna/k;I)Lkotlin/Pair;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vz2.c */
/* loaded from: classes2.dex */
public final class C78632c {
    @NotNull
    /* renamed from: a */
    public final Pair<Integer, List<ByteString>> m246944a(@NotNull C53889k response, int expectedResponseSize) throws IOException {
        Intrinsics.checkNotNullParameter(response, "response");
        int statusCode = response.getStatusCode();
        if (200 > statusCode || statusCode >= 300) {
            BufferedSource bufferedSourceM168855a = response.m168855a();
            throw new ApolloHttpException(response.getStatusCode(), response.m168856b(), bufferedSourceM168855a, "HTTP error " + response.getStatusCode() + " while executing batched query", null, 16, null);
        }
        BufferedSource bufferedSourceM168855a2 = response.m168855a();
        if (bufferedSourceM168855a2 == null) {
            throw new DefaultApolloException("null body when executing batched query", null, 2, null);
        }
        Object objFromJson = C46463b.f186413g.fromJson(new C62142d(bufferedSourceM168855a2), C46466c0.f186428i);
        if (!(objFromJson instanceof List)) {
            throw new DefaultApolloException("batched query response is not a list when executing batched query", null, 2, null);
        }
        List list = (List) objFromJson;
        if (list.size() != expectedResponseSize) {
            throw new DefaultApolloException("batched query response count (" + list.size() + ") does not match the requested queries (" + expectedResponseSize + ")", null, 2, null);
        }
        Integer numValueOf = Integer.valueOf(response.getStatusCode());
        Iterable iterable = (Iterable) objFromJson;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(iterable, 10));
        for (Object obj : iterable) {
            if (obj == null) {
                throw new DefaultApolloException("batched query response contains a null item", null, 2, null);
            }
            Buffer buffer = new Buffer();
            C46463b.f186413g.toJson(new C62141c(buffer, null), C46466c0.f186428i, obj);
            arrayList.add(buffer.readByteString());
        }
        return TuplesKt.m122991a(numValueOf, arrayList);
    }
}
