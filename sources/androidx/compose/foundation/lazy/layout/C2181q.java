package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.C53423d0;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p723x0.InterfaceC81227e;

/* compiled from: LazyLayoutItemContentFactory.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0012B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00012\b\u0010\t\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R$\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\b\u0012\u00060\u0018R\u00020\u00000\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/q;", "", "Lx0/e;", "saveableStateHolder", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/layout/s;", "itemProvider", "<init>", "(Lx0/e;Lkotlin/jvm/functions/Function0;)V", Element.JSON_PROPERTY_KEY, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/Object;)Ljava/lang/Object;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "contentType", "", "b", "(ILjava/lang/Object;Ljava/lang/Object;)Lkotlin/jvm/functions/Function2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lx0/e;", "Lkotlin/jvm/functions/Function0;", "d", "()Lkotlin/jvm/functions/Function0;", "", "Landroidx/compose/foundation/lazy/layout/q$a;", "Ljava/util/Map;", "lambdasCache", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.lazy.layout.q */
/* loaded from: classes.dex */
public final class C2181q {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC81227e saveableStateHolder;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<InterfaceC2185s> itemProvider;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Map<Object, a> lambdasCache = new LinkedHashMap();

    /* compiled from: LazyLayoutItemContentFactory.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0082\u0004\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR$\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\b8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000b¨\u0006\u001a"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/q$a;", "", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, Element.JSON_PROPERTY_KEY, "contentType", "<init>", "(Landroidx/compose/foundation/lazy/layout/q;ILjava/lang/Object;Ljava/lang/Object;)V", "Lkotlin/Function0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkotlin/jvm/functions/Function2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", "g", "()Ljava/lang/Object;", "b", "e", "<set-?>", "I", PhoneLaunchActivity.TAG, "()I", "d", "Lkotlin/jvm/functions/Function2;", "_content", "content", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.lazy.layout.q$a */
    public final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Object key;

        /* renamed from: b, reason: from kotlin metadata */
        public final Object contentType;

        /* renamed from: c, reason: from kotlin metadata */
        public int index;

        /* renamed from: d, reason: from kotlin metadata */
        public Function2<? super InterfaceC3048a, ? super Integer, Unit> _content;

        /* compiled from: LazyLayoutItemContentFactory.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.foundation.lazy.layout.q$a$a, reason: collision with other inner class name */
        public static final class C89097a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C2181q f10939d;

            /* renamed from: e */
            public final /* synthetic */ a f10940e;

            /* compiled from: LazyLayoutItemContentFactory.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 8, 0})
            @SourceDebugExtension
            /* renamed from: androidx.compose.foundation.lazy.layout.q$a$a$a, reason: collision with other inner class name */
            public static final class C89098a extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

                /* renamed from: d */
                public final /* synthetic */ a f10941d;

                /* compiled from: Effects.kt */
                @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"androidx/compose/foundation/lazy/layout/q$a$a$a$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: androidx.compose.foundation.lazy.layout.q$a$a$a$a, reason: collision with other inner class name */
                public static final class C89099a implements InterfaceC53418c0 {

                    /* renamed from: a */
                    public final /* synthetic */ a f10942a;

                    public C89099a(a aVar) {
                        this.f10942a = aVar;
                    }

                    @Override // kotlin.InterfaceC53418c0
                    public void dispose() {
                        this.f10942a._content = null;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89098a(a aVar) {
                    super(1);
                    this.f10941d = aVar;
                }

                @Override // kotlin.jvm.functions.Function1
                @NotNull
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final InterfaceC53418c0 invoke(@NotNull C53423d0 c53423d0) {
                    return new C89099a(this.f10941d);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89097a(C2181q c2181q, a aVar) {
                super(2);
                this.f10939d = c2181q;
                this.f10940e = aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                InterfaceC3048a interfaceC3048a2;
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1403994769, i14, -1, "androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory.CachedItemContent.createContentLambda.<anonymous> (LazyLayoutItemContentFactory.kt:91)");
                }
                InterfaceC2185s interfaceC2185sInvoke = this.f10939d.m8170d().invoke();
                int index = this.f10940e.getIndex();
                if ((index >= interfaceC2185sInvoke.getItemCount() || !Intrinsics.m123810e(interfaceC2185sInvoke.mo7894c(index), this.f10940e.getKey())) && (index = interfaceC2185sInvoke.mo7893b(this.f10940e.getKey())) != -1) {
                    this.f10940e.index = index;
                }
                int i15 = index;
                if (i15 != -1) {
                    interfaceC3048a.mo12271u(-660479623);
                    interfaceC3048a2 = interfaceC3048a;
                    C2183r.m8183a(interfaceC2185sInvoke, C2196x0.m8218a(this.f10939d.saveableStateHolder), i15, C2196x0.m8218a(this.f10940e.getKey()), interfaceC3048a2, 0);
                    interfaceC3048a2.mo12262r();
                } else {
                    interfaceC3048a2 = interfaceC3048a;
                    interfaceC3048a2.mo12271u(-660272047);
                    interfaceC3048a2.mo12262r();
                }
                Object key = this.f10940e.getKey();
                boolean zMo12203Q = interfaceC3048a2.mo12203Q(this.f10940e);
                a aVar = this.f10940e;
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new C89098a(aVar);
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                C90423g0.m167423c(key, (Function1) objMo12199O, interfaceC3048a2, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        public a(int i14, @NotNull Object obj, Object obj2) {
            this.key = obj;
            this.contentType = obj2;
            this.index = i14;
        }

        /* renamed from: c */
        public final Function2<InterfaceC3048a, Integer, Unit> m8173c() {
            return C76975c.m241306c(1403994769, true, new C89097a(C2181q.this, this));
        }

        @NotNull
        /* renamed from: d */
        public final Function2<InterfaceC3048a, Integer, Unit> m8174d() {
            Function2 function2 = this._content;
            if (function2 != null) {
                return function2;
            }
            Function2<InterfaceC3048a, Integer, Unit> function2M8173c = m8173c();
            this._content = function2M8173c;
            return function2M8173c;
        }

        /* renamed from: e, reason: from getter */
        public final Object getContentType() {
            return this.contentType;
        }

        /* renamed from: f, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final Object getKey() {
            return this.key;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2181q(@NotNull InterfaceC81227e interfaceC81227e, @NotNull Function0<? extends InterfaceC2185s> function0) {
        this.saveableStateHolder = interfaceC81227e;
        this.itemProvider = function0;
    }

    @NotNull
    /* renamed from: b */
    public final Function2<InterfaceC3048a, Integer, Unit> m8168b(int index, @NotNull Object key, Object contentType) {
        a aVar = this.lambdasCache.get(key);
        if (aVar != null && aVar.getIndex() == index && Intrinsics.m123810e(aVar.getContentType(), contentType)) {
            return aVar.m8174d();
        }
        a aVar2 = new a(index, key, contentType);
        this.lambdasCache.put(key, aVar2);
        return aVar2.m8174d();
    }

    /* renamed from: c */
    public final Object m8169c(Object key) {
        if (key == null) {
            return null;
        }
        a aVar = this.lambdasCache.get(key);
        if (aVar != null) {
            return aVar.getContentType();
        }
        InterfaceC2185s interfaceC2185sInvoke = this.itemProvider.invoke();
        int iMo7893b = interfaceC2185sInvoke.mo7893b(key);
        if (iMo7893b != -1) {
            return interfaceC2185sInvoke.mo7895d(iMo7893b);
        }
        return null;
    }

    @NotNull
    /* renamed from: d */
    public final Function0<InterfaceC2185s> m8170d() {
        return this.itemProvider;
    }
}
