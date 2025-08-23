package uw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.PublishedApi;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import nw3.InterfaceC56341c;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56356q;
import org.jetbrains.annotations.NotNull;

/* compiled from: PolymorphicModuleBuilder.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000*\n\b\u0000\u0010\u0002 \u0000*\u00020\u00012\u00020\u0001B)\b\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\r\u001a\u00020\f\"\b\b\u0001\u0010\t*\u00028\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\r\u0010\bJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013R6\u0010\u0018\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0003\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00050\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R,\u0010\u001d\u001a\u0018\u0012\u0004\u0012\u00028\u0000\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001a\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR.\u0010!\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001f\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001c¨\u0006\""}, m122960d2 = {"Luw3/b;", "", "Base", "Lkotlin/reflect/KClass;", "baseClass", "Lnw3/d;", "baseSerializer", "<init>", "(Lkotlin/reflect/KClass;Lnw3/d;)V", "T", "subclass", "serializer", "", "b", "Luw3/f;", "builder", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Luw3/f;)V", "Lkotlin/reflect/KClass;", "Lnw3/d;", "", "Lkotlin/Pair;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "subclasses", "Lkotlin/Function1;", "Lnw3/q;", "d", "Lkotlin/jvm/functions/Function1;", "defaultSerializerProvider", "", "Lnw3/c;", "e", "defaultDeserializerProvider", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uw3.b */
/* loaded from: classes11.dex */
public final class C76754b<Base> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final KClass<Base> baseClass;

    /* renamed from: b, reason: from kotlin metadata */
    public final InterfaceC56343d<Base> baseSerializer;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final List<Pair<KClass<? extends Base>, InterfaceC56343d<? extends Base>>> subclasses;

    /* renamed from: d, reason: from kotlin metadata */
    public Function1<? super Base, ? extends InterfaceC56356q<? super Base>> defaultSerializerProvider;

    /* renamed from: e, reason: from kotlin metadata */
    public Function1<? super String, ? extends InterfaceC56341c<? extends Base>> defaultDeserializerProvider;

    @PublishedApi
    public C76754b(@NotNull KClass<Base> baseClass, InterfaceC56343d<Base> interfaceC56343d) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        this.baseClass = baseClass;
        this.baseSerializer = interfaceC56343d;
        this.subclasses = new ArrayList();
    }

    @PublishedApi
    /* renamed from: a */
    public final void m240483a(@NotNull C76758f builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        InterfaceC56343d<Base> interfaceC56343d = this.baseSerializer;
        if (interfaceC56343d != null) {
            KClass<Base> kClass = this.baseClass;
            C76758f.m240491j(builder, kClass, kClass, interfaceC56343d, false, 8, null);
        }
        Iterator<T> it = this.subclasses.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            KClass kClass2 = (KClass) pair.m122967a();
            InterfaceC56343d interfaceC56343d2 = (InterfaceC56343d) pair.m122968b();
            KClass<Base> kClass3 = this.baseClass;
            Intrinsics.m123813h(kClass2, "null cannot be cast to non-null type kotlin.reflect.KClass<Base of kotlinx.serialization.modules.PolymorphicModuleBuilder>");
            Intrinsics.m123813h(interfaceC56343d2, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            C76758f.m240491j(builder, kClass3, kClass2, interfaceC56343d2, false, 8, null);
        }
        Function1<? super Base, ? extends InterfaceC56356q<? super Base>> function1 = this.defaultSerializerProvider;
        if (function1 != null) {
            builder.m240495h(this.baseClass, function1, false);
        }
        Function1<? super String, ? extends InterfaceC56341c<? extends Base>> function12 = this.defaultDeserializerProvider;
        if (function12 != null) {
            builder.m240494g(this.baseClass, function12, false);
        }
    }

    /* renamed from: b */
    public final <T extends Base> void m240484b(@NotNull KClass<T> subclass, @NotNull InterfaceC56343d<T> serializer) {
        Intrinsics.checkNotNullParameter(subclass, "subclass");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        this.subclasses.add(TuplesKt.m122991a(subclass, serializer));
    }
}
