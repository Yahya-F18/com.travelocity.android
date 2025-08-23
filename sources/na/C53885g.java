package na;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* compiled from: HttpHeaders.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a!\u0010\u0004\u001a\u0004\u0018\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"", "Lna/f;", "", "name", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;", "apollo-api"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@JvmName
@SourceDebugExtension
/* renamed from: na.g */
/* loaded from: classes12.dex */
public final class C53885g {
    /* renamed from: a */
    public static final String m168841a(@NotNull List<HttpHeader> list, @NotNull String name) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (C41405k.m130398A(((HttpHeader) next).getName(), name, true)) {
                break;
            }
        }
        HttpHeader httpHeader = (HttpHeader) next;
        if (httpHeader != null) {
            return httpHeader.getValue();
        }
        return null;
    }
}
