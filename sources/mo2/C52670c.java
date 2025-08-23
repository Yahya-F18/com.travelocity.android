package mo2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivityErrorType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"", "Lmo2/b;", "b", "(Ljava/util/List;)Lmo2/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mo2.c */
/* loaded from: classes2.dex */
public final class C52670c {
    /* renamed from: a */
    public static final EnumC52669b m165448a(@NotNull List<? extends EnumC52669b> list) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            EnumC52669b enumC52669b = (EnumC52669b) next;
            if (enumC52669b == EnumC52669b.f210805f || enumC52669b == EnumC52669b.f210806g) {
                break;
            }
        }
        return (EnumC52669b) next;
    }

    /* renamed from: b */
    public static final EnumC52669b m165449b(@NotNull List<? extends EnumC52669b> list) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            EnumC52669b enumC52669b = (EnumC52669b) next;
            if (enumC52669b == EnumC52669b.f210803d || enumC52669b == EnumC52669b.f210804e) {
                break;
            }
        }
        return (EnumC52669b) next;
    }
}
