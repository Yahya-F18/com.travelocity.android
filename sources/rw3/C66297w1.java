package rw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.SerializationException;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;
import pw3.AbstractC61525n;
import pw3.C61512a;
import pw3.C61523l;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63333c;
import qw3.InterfaceC63335e;
import qw3.InterfaceC63336f;

/* compiled from: ObjectSerializer.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\u0007\u0010\bB'\b\u0011\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00028\u0000\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u0007\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0006\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001b\u0010\"\u001a\u00020\u001d8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006#"}, m122960d2 = {"Lrw3/w1;", "", "T", "Lnw3/d;", "", "serialName", "objectInstance", "<init>", "(Ljava/lang/String;Ljava/lang/Object;)V", "", "", "classAnnotations", "(Ljava/lang/String;Ljava/lang/Object;[Ljava/lang/annotation/Annotation;)V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Ljava/lang/Object;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", "", "b", "Ljava/util/List;", "_annotations", "Lpw3/f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/Lazy;", "getDescriptor", "()Lpw3/f;", "descriptor", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@PublishedApi
@SourceDebugExtension
/* renamed from: rw3.w1 */
/* loaded from: classes11.dex */
public final class C66297w1<T> implements InterfaceC56343d<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final T objectInstance;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public List<? extends Annotation> _annotations;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy descriptor;

    public C66297w1(@NotNull final String serialName, @NotNull T objectInstance) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(objectInstance, "objectInstance");
        this.objectInstance = objectInstance;
        this._annotations = C41063f.m123527n();
        this.descriptor = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159890e, new Function0() { // from class: rw3.u1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C66297w1.m207880c(serialName, this);
            }
        });
    }

    /* renamed from: c */
    public static final InterfaceC61517f m207880c(String str, final C66297w1 c66297w1) {
        return C61523l.m192132d(str, AbstractC61525n.d.f244618a, new InterfaceC61517f[0], new Function1() { // from class: rw3.v1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C66297w1.m207881d(this.f265845d, (C61512a) obj);
            }
        });
    }

    /* renamed from: d */
    public static final Unit m207881d(C66297w1 c66297w1, C61512a buildSerialDescriptor) {
        Intrinsics.checkNotNullParameter(buildSerialDescriptor, "$this$buildSerialDescriptor");
        buildSerialDescriptor.m192103h(c66297w1._annotations);
        return Unit.f159932a;
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public T deserialize(@NotNull InterfaceC63335e decoder) {
        int iMo196988E;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f descriptor = getDescriptor();
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(descriptor);
        if (interfaceC63333cMo196933c.mo196938i() || (iMo196988E = interfaceC63333cMo196933c.mo196988E(getDescriptor())) == -1) {
            Unit unit = Unit.f159932a;
            interfaceC63333cMo196933c.mo196932b(descriptor);
            return this.objectInstance;
        }
        throw new SerializationException("Unexpected index " + iMo196988E);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public InterfaceC61517f getDescriptor() {
        return (InterfaceC61517f) this.descriptor.getValue();
    }

    @Override // nw3.InterfaceC56356q
    public void serialize(@NotNull InterfaceC63336f encoder, @NotNull T value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        encoder.mo196965c(getDescriptor()).mo196964b(getDescriptor());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @PublishedApi
    public C66297w1(@NotNull String serialName, @NotNull T objectInstance, @NotNull Annotation[] classAnnotations) {
        this(serialName, objectInstance);
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(objectInstance, "objectInstance");
        Intrinsics.checkNotNullParameter(classAnnotations, "classAnnotations");
        this._annotations = ArraysKt___ArraysJvmKt.m123146d(classAnnotations);
    }
}
