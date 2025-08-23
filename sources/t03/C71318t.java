package t03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.Error;
import org.jetbrains.annotations.NotNull;

/* compiled from: ULResultState.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"", "Lma/h0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Ljava/util/List;", "Ljava/io/IOException;", "b", "(Lma/h0;)Ljava/io/IOException;", "networking_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: t03.t */
/* loaded from: classes3.dex */
public final class C71318t {
    @NotNull
    /* renamed from: a */
    public static final List<Throwable> m223031a(@NotNull List<Error> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<Error> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(m223032b((Error) it.next()));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: b */
    public static final IOException m223032b(@NotNull Error error) {
        Intrinsics.checkNotNullParameter(error, "<this>");
        return new IOException(error.getMessage());
    }
}
