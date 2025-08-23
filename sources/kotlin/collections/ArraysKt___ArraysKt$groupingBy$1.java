package kotlin.collections;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;

/* compiled from: _Arrays.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0006\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001J\u0015\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0006\u001a\u00028\u00012\u0006\u0010\u0005\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"kotlin/collections/ArraysKt___ArraysKt$groupingBy$1", "Lkotlin/collections/Grouping;", "", "b", "()Ljava/util/Iterator;", ModuleResponse.JSON_PROPERTY_ELEMENT, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 176)
/* loaded from: classes11.dex */
public final class ArraysKt___ArraysKt$groupingBy$1 implements Grouping<Object, Object> {

    /* renamed from: a */
    public final /* synthetic */ Object[] f160008a;

    /* renamed from: b */
    public final /* synthetic */ Function1<Object, Object> f160009b;

    @Override // kotlin.collections.Grouping
    /* renamed from: a */
    public Object mo123290a(Object element) {
        return this.f160009b.invoke(element);
    }

    @Override // kotlin.collections.Grouping
    /* renamed from: b */
    public Iterator<Object> mo123291b() {
        return ArrayIteratorKt.m123776a(this.f160008a);
    }
}
