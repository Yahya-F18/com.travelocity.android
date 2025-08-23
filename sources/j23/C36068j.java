package j23;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGComponentViewTypeHelperImpl.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bR'\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lj23/j;", "Lj23/h;", "<init>", "()V", "", "type", "Lj23/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Lj23/g;", "", "b", "(I)Z", "", "Lkotlin/Lazy;", "d", "()Ljava/util/Map;", "valueMap", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: j23.j */
/* loaded from: classes3.dex */
public final class C36068j implements InterfaceC36066h {

    /* renamed from: a */
    @NotNull
    public static final C36068j f138340a = new C36068j();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Lazy valueMap = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: j23.i
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C36068j.m107939e();
        }
    });

    /* renamed from: c */
    public static final int f138342c = 8;

    /* renamed from: e */
    public static final Map m107939e() {
        EnumC36065g[] enumC36065gArrValues = EnumC36065g.values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(enumC36065gArrValues.length), 16));
        for (EnumC36065g enumC36065g : enumC36065gArrValues) {
            linkedHashMap.put(Integer.valueOf(enumC36065g.ordinal()), enumC36065g);
        }
        return linkedHashMap;
    }

    @Override // j23.InterfaceC36066h
    @NotNull
    /* renamed from: a */
    public EnumC36065g mo107936a(int type) {
        return (EnumC36065g) C41077t.m123591k(m107940d(), Integer.valueOf(type));
    }

    @Override // j23.InterfaceC36066h
    /* renamed from: b */
    public boolean mo107937b(int type) {
        return m107940d().containsKey(Integer.valueOf(type));
    }

    /* renamed from: d */
    public final Map<Integer, EnumC36065g> m107940d() {
        return (Map) valueMap.getValue();
    }
}
