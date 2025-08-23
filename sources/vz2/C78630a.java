package vz2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.http.HttpConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import na.C53879a;
import na.C53887i;
import na.EnumC53886h;
import na.HttpHeader;
import na.InterfaceC53883e;
import okio.Buffer;
import org.jetbrains.annotations.NotNull;
import qa.C62141c;

/* compiled from: BatchRequestParser.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u0004\u0018\u00010\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lvz2/a;", "", "<init>", "()V", "", "Lvz2/i;", "requests", "Lna/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Lna/i;", "Lna/f;", "b", "(Ljava/util/List;)Ljava/util/List;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vz2.a */
/* loaded from: classes2.dex */
public final class C78630a {
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final C53887i m246938a(@NotNull List<C78638i> requests) {
        Intrinsics.checkNotNullParameter(requests, "requests");
        String str = null;
        Object[] objArr = 0;
        if (requests.isEmpty()) {
            return null;
        }
        String url = ((C78638i) CollectionsKt.m123361v0(requests)).getRequest().getUrl();
        List<C78638i> list = requests;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            InterfaceC53883e body = ((C78638i) it.next()).getRequest().getBody();
            if (body == null) {
                throw new IllegalStateException("empty body while batching queries");
            }
            arrayList.add(body);
        }
        List<HttpHeader> listM246939b = m246939b(requests);
        Buffer buffer = new Buffer();
        try {
            C62141c c62141c = new C62141c(buffer, str, 2, objArr == true ? 1 : 0);
            Buffer buffer2 = new Buffer();
            c62141c.beginArray();
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                ((InterfaceC53883e) it4.next()).mo168821a(buffer2);
                c62141c.m193586f(buffer2.readUtf8());
                buffer2.flush();
            }
            c62141c.endArray();
            return new C53887i.a(EnumC53886h.f215977e, url).m168852d(new C53879a(HttpConstants.ContentTypes.JSON, buffer.readByteString())).m168854f(listM246939b).m168853e();
        } catch (IOException unused) {
            throw new IllegalStateException("error while batching queries");
        }
    }

    /* renamed from: b */
    public final List<HttpHeader> m246939b(List<C78638i> requests) {
        List<C78638i> list = requests;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((C78638i) it.next()).getRequest().m168845b());
        }
        Iterator it4 = arrayList.iterator();
        if (!it4.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next = it4.next();
        while (it4.hasNext()) {
            next = CollectionsKt.m123352q1(CollectionsKt.m123341l0(CollectionsKt.m123319V0((List) next, (List) it4.next())));
        }
        return (List) next;
    }
}
