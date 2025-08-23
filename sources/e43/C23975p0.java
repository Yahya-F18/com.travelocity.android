package e43;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceTableRowTypeHelper.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bR \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\r"}, m122960d2 = {"Le43/p0;", "", "<init>", "()V", "", "id", "Le43/o0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Le43/o0;", "b", "", "Ljava/util/Map;", "map", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: e43.p0 */
/* loaded from: classes3.dex */
public final class C23975p0 {

    /* renamed from: a */
    @NotNull
    public static final C23975p0 f84217a = new C23975p0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Map<Integer, EnumC23973o0> map;

    /* renamed from: c */
    public static final int f84219c;

    static {
        EnumC23973o0[] enumC23973o0ArrValues = EnumC23973o0.values();
        ArrayList arrayList = new ArrayList(enumC23973o0ArrValues.length);
        for (EnumC23973o0 enumC23973o0 : enumC23973o0ArrValues) {
            arrayList.add(TuplesKt.m122991a(Integer.valueOf(enumC23973o0.getId()), enumC23973o0));
        }
        map = C41077t.m123602v(arrayList);
        f84219c = 8;
    }

    @NotNull
    /* renamed from: a */
    public final EnumC23973o0 m70474a(int id4) {
        return (EnumC23973o0) C41077t.m123591k(map, Integer.valueOf(id4));
    }

    /* renamed from: b */
    public final EnumC23973o0 m70475b(int id4) {
        return map.get(Integer.valueOf(id4));
    }
}
