package androidx.work;

import androidx.work.C4902g;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OverwritingInputMerger.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Landroidx/work/OverwritingInputMerger;", "Landroidx/work/n;", "<init>", "()V", "", "Landroidx/work/g;", "inputs", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Landroidx/work/g;", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class OverwritingInputMerger extends AbstractC4947n {
    @Override // androidx.work.AbstractC4947n
    @NotNull
    /* renamed from: a */
    public C4902g mo23308a(@NotNull List<C4902g> inputs) throws Throwable {
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        C4902g.a aVar = new C4902g.a();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<C4902g> it = inputs.iterator();
        while (it.hasNext()) {
            Map<String, Object> mapM23393i = it.next().m23393i();
            Intrinsics.checkNotNullExpressionValue(mapM23393i, "input.keyValueMap");
            linkedHashMap.putAll(mapM23393i);
        }
        aVar.m23398c(linkedHashMap);
        C4902g c4902gM23396a = aVar.m23396a();
        Intrinsics.checkNotNullExpressionValue(c4902gM23396a, "output.build()");
        return c4902gM23396a;
    }
}
