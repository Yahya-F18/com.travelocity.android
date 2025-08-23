package rw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.C41064g;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;

/* compiled from: Caching.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B5\u0012,\u0010\t\u001a(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b0\u0003¢\u0006\u0004\b\n\u0010\u000bJ9\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b0\u000e2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R:\u0010\t\u001a(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b0\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R \u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lrw3/u;", "T", "Lrw3/a2;", "Lkotlin/Function2;", "Lkotlin/reflect/KClass;", "", "", "Lkotlin/reflect/KType;", "Lnw3/d;", "compute", "<init>", "(Lkotlin/jvm/functions/Function2;)V", Element.JSON_PROPERTY_KEY, "types", "Lkotlin/Result;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/reflect/KClass;Ljava/util/List;)Ljava/lang/Object;", "Lkotlin/jvm/functions/Function2;", "Lrw3/v;", "Lrw3/z1;", "b", "Lrw3/v;", "classValue", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rw3.u */
/* loaded from: classes11.dex */
public final class C66287u<T> implements InterfaceC66191a2<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function2<KClass<Object>, List<? extends KType>, InterfaceC56343d<T>> compute;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C66291v<C66309z1<T>> classValue;

    /* compiled from: Caching.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: rw3.u$a */
    public static final class a implements Function0<T> {
        @Override // kotlin.jvm.functions.Function0
        public final T invoke() {
            return (T) new C66309z1();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C66287u(@NotNull Function2<? super KClass<Object>, ? super List<? extends KType>, ? extends InterfaceC56343d<T>> compute) {
        Intrinsics.checkNotNullParameter(compute, "compute");
        this.compute = compute;
        this.classValue = new C66291v<>();
    }

    @Override // rw3.InterfaceC66191a2
    @NotNull
    /* renamed from: a */
    public Object mo207568a(@NotNull KClass<Object> key, @NotNull List<? extends KType> types) {
        Object objM122974b;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(types, "types");
        Object obj = this.classValue.get(JvmClassMappingKt.m123762b(key));
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        C66250m1 c66250m1 = (C66250m1) obj;
        T t14 = c66250m1.reference.get();
        if (t14 == null) {
            t14 = (T) c66250m1.m207779a(new a());
        }
        C66309z1 c66309z1 = t14;
        List<? extends KType> list = types;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C66304y0((KType) it.next()));
        }
        ConcurrentHashMap concurrentHashMap = c66309z1.serializers;
        Object obj2 = concurrentHashMap.get(arrayList);
        if (obj2 == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM122974b = Result.m122974b(this.compute.invoke(key, types));
            } catch (Throwable th4) {
                Result.Companion companion2 = Result.INSTANCE;
                objM122974b = Result.m122974b(ResultKt.m122983a(th4));
            }
            Result resultM122973a = Result.m122973a(objM122974b);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(arrayList, resultM122973a);
            obj2 = objPutIfAbsent == null ? resultM122973a : objPutIfAbsent;
        }
        Intrinsics.checkNotNullExpressionValue(obj2, "getOrPut(...)");
        return ((Result) obj2).getValue();
    }
}
