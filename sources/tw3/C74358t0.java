package tw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import nw3.InterfaceC56356q;
import org.jetbrains.annotations.NotNull;
import pw3.AbstractC61516e;
import pw3.AbstractC61524m;
import pw3.InterfaceC61517f;
import sw3.AbstractC70099b;
import sw3.AbstractC70113i;

/* compiled from: TreeJsonEncoder.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a3\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00028\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\"\u0018\u0010\r\u001a\u00020\n*\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m122960d2 = {"T", "Lsw3/b;", TypeaheadConstants.RESPONSE_FORMAT, "value", "Lnw3/q;", "serializer", "Lsw3/i;", "d", "(Lsw3/b;Ljava/lang/Object;Lnw3/q;)Lsw3/i;", "Lpw3/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lpw3/f;)Z", "requiresTopLevelTag", "kotlinx-serialization-json"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tw3.t0 */
/* loaded from: classes11.dex */
public final class C74358t0 {
    /* renamed from: c */
    public static final boolean m234304c(InterfaceC61517f interfaceC61517f) {
        return (interfaceC61517f.getKind() instanceof AbstractC61516e) || interfaceC61517f.getKind() == AbstractC61524m.b.f244614a;
    }

    @NotNull
    /* renamed from: d */
    public static final <T> AbstractC70113i m234305d(@NotNull AbstractC70099b json, T t14, @NotNull InterfaceC56356q<? super T> serializer) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        new C74324c0(json, new Function1() { // from class: tw3.s0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C74358t0.m234306e(objectRef, (AbstractC70113i) obj);
            }
        }).mo196967f(serializer, t14);
        T t15 = objectRef.f160328d;
        if (t15 != null) {
            return (AbstractC70113i) t15;
        }
        Intrinsics.m123828w("result");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public static final Unit m234306e(Ref.ObjectRef objectRef, AbstractC70113i it) {
        Intrinsics.checkNotNullParameter(it, "it");
        objectRef.f160328d = it;
        return Unit.f159932a;
    }
}
