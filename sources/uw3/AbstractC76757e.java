package uw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.KClass;
import nw3.InterfaceC56341c;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56356q;
import org.jetbrains.annotations.NotNull;

/* compiled from: SerializersModule.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b\"\b\b\u0000\u0010\u0004*\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0012\b\u0002\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007H'¢\u0006\u0004\b\n\u0010\u000bJ9\u0010\u000f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e\"\b\b\u0000\u0010\u0004*\u00020\u00012\u000e\u0010\f\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00052\u0006\u0010\r\u001a\u00028\u0000H'¢\u0006\u0004\b\u000f\u0010\u0010J;\u0010\u0014\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0013\"\b\b\u0000\u0010\u0004*\u00020\u00012\u000e\u0010\f\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H'¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H'¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001f\u001a\u00020\u001b8 X¡\u0004¢\u0006\f\u0012\u0004\b\u001e\u0010\u0003\u001a\u0004\b\u001c\u0010\u001d\u0082\u0001\u0001 ¨\u0006!"}, m122960d2 = {"Luw3/e;", "", "<init>", "()V", "T", "Lkotlin/reflect/KClass;", "kClass", "", "Lnw3/d;", "typeArgumentsSerializers", "b", "(Lkotlin/reflect/KClass;Ljava/util/List;)Lnw3/d;", "baseClass", "value", "Lnw3/q;", PhoneLaunchActivity.TAG, "(Lkotlin/reflect/KClass;Ljava/lang/Object;)Lnw3/q;", "", "serializedClassName", "Lnw3/c;", "e", "(Lkotlin/reflect/KClass;Ljava/lang/String;)Lnw3/c;", "Luw3/i;", "collector", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Luw3/i;)V", "", "d", "()Z", "getHasInterfaceContextualSerializers$kotlinx_serialization_core$annotations", "hasInterfaceContextualSerializers", "Luw3/c;", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uw3.e */
/* loaded from: classes11.dex */
public abstract class AbstractC76757e {
    public /* synthetic */ AbstractC76757e(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static /* synthetic */ InterfaceC56343d m240490c(AbstractC76757e abstractC76757e, KClass kClass, List list, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getContextual");
        }
        if ((i14 & 2) != 0) {
            list = C41063f.m123527n();
        }
        return abstractC76757e.mo240486b(kClass, list);
    }

    /* renamed from: a */
    public abstract void mo240485a(@NotNull InterfaceC76761i collector);

    /* renamed from: b */
    public abstract <T> InterfaceC56343d<T> mo240486b(@NotNull KClass<T> kClass, @NotNull List<? extends InterfaceC56343d<?>> typeArgumentsSerializers);

    /* renamed from: d */
    public abstract boolean mo240487d();

    /* renamed from: e */
    public abstract <T> InterfaceC56341c<T> mo240488e(@NotNull KClass<? super T> baseClass, String serializedClassName);

    /* renamed from: f */
    public abstract <T> InterfaceC56356q<T> mo240489f(@NotNull KClass<? super T> baseClass, @NotNull T value);

    public AbstractC76757e() {
    }
}
