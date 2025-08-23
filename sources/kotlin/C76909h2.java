package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.Iterator;
import kotlin.AbstractC76942q;
import kotlin.Metadata;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: VectorizedAnimationSpec.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0012\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0011\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ/\u0010\u0010\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0012\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0011J'\u0010\u0013\u001a\u00028\u00002\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019R\u0016\u0010\u001b\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019R\u0016\u0010\u001c\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0019¨\u0006\u001d"}, m122960d2 = {"Lv/h2;", "Lv/q;", "V", "Lv/g2;", "Lv/s;", "anims", "<init>", "(Lv/s;)V", "Lv/o0;", "anim", "(Lv/o0;)V", "", "playTimeNanos", "initialValue", "targetValue", "initialVelocity", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(JLv/q;Lv/q;Lv/q;)Lv/q;", "d", "e", "(Lv/q;Lv/q;Lv/q;)Lv/q;", "b", "(Lv/q;Lv/q;Lv/q;)J", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv/s;", "Lv/q;", "valueVector", "velocityVector", "endVelocityVector", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v.h2 */
/* loaded from: classes.dex */
public final class C76909h2<V extends AbstractC76942q> implements InterfaceC76905g2<V> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76949s anims;

    /* renamed from: b, reason: from kotlin metadata */
    public V valueVector;

    /* renamed from: c, reason: from kotlin metadata */
    public V velocityVector;

    /* renamed from: d, reason: from kotlin metadata */
    public V endVelocityVector;

    /* compiled from: VectorizedAnimationSpec.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"v/h2$a", "Lv/s;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lv/o0;", "get", "(I)Lv/o0;", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v.h2$a */
    public static final class a implements InterfaceC76949s {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC76935o0 f312172a;

        public a(InterfaceC76935o0 interfaceC76935o0) {
            this.f312172a = interfaceC76935o0;
        }

        @Override // kotlin.InterfaceC76949s
        @NotNull
        public InterfaceC76935o0 get(int index) {
            return this.f312172a;
        }
    }

    public C76909h2(@NotNull InterfaceC76949s interfaceC76949s) {
        this.anims = interfaceC76949s;
    }

    @Override // kotlin.InterfaceC76889c2
    /* renamed from: b */
    public long mo240905b(@NotNull V initialValue, @NotNull V targetValue, @NotNull V initialVelocity) {
        Iterator<Integer> it = C41123b.m123966D(0, initialValue.getSize()).iterator();
        long jMax = 0;
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            jMax = Math.max(jMax, this.anims.get(iNextInt).mo241061c(initialValue.mo241032a(iNextInt), targetValue.mo241032a(iNextInt), initialVelocity.mo241032a(iNextInt)));
        }
        return jMax;
    }

    @Override // kotlin.InterfaceC76889c2
    @NotNull
    /* renamed from: c */
    public V mo240906c(long playTimeNanos, @NotNull V initialValue, @NotNull V targetValue, @NotNull V initialVelocity) {
        if (this.valueVector == null) {
            this.valueVector = (V) C76946r.m241087g(initialValue);
        }
        V v14 = this.valueVector;
        if (v14 == null) {
            Intrinsics.m123828w("valueVector");
            v14 = null;
        }
        int size = v14.getSize();
        for (int i14 = 0; i14 < size; i14++) {
            V v15 = this.valueVector;
            if (v15 == null) {
                Intrinsics.m123828w("valueVector");
                v15 = null;
            }
            v15.mo241036e(i14, this.anims.get(i14).mo241063e(playTimeNanos, initialValue.mo241032a(i14), targetValue.mo241032a(i14), initialVelocity.mo241032a(i14)));
        }
        V v16 = this.valueVector;
        if (v16 != null) {
            return v16;
        }
        Intrinsics.m123828w("valueVector");
        return null;
    }

    @Override // kotlin.InterfaceC76889c2
    @NotNull
    /* renamed from: d */
    public V mo240907d(long playTimeNanos, @NotNull V initialValue, @NotNull V targetValue, @NotNull V initialVelocity) {
        if (this.velocityVector == null) {
            this.velocityVector = (V) C76946r.m241087g(initialVelocity);
        }
        V v14 = this.velocityVector;
        if (v14 == null) {
            Intrinsics.m123828w("velocityVector");
            v14 = null;
        }
        int size = v14.getSize();
        for (int i14 = 0; i14 < size; i14++) {
            V v15 = this.velocityVector;
            if (v15 == null) {
                Intrinsics.m123828w("velocityVector");
                v15 = null;
            }
            v15.mo241036e(i14, this.anims.get(i14).mo241060b(playTimeNanos, initialValue.mo241032a(i14), targetValue.mo241032a(i14), initialVelocity.mo241032a(i14)));
        }
        V v16 = this.velocityVector;
        if (v16 != null) {
            return v16;
        }
        Intrinsics.m123828w("velocityVector");
        return null;
    }

    @Override // kotlin.InterfaceC76889c2
    @NotNull
    /* renamed from: e */
    public V mo240908e(@NotNull V initialValue, @NotNull V targetValue, @NotNull V initialVelocity) {
        if (this.endVelocityVector == null) {
            this.endVelocityVector = (V) C76946r.m241087g(initialVelocity);
        }
        V v14 = this.endVelocityVector;
        if (v14 == null) {
            Intrinsics.m123828w("endVelocityVector");
            v14 = null;
        }
        int size = v14.getSize();
        for (int i14 = 0; i14 < size; i14++) {
            V v15 = this.endVelocityVector;
            if (v15 == null) {
                Intrinsics.m123828w("endVelocityVector");
                v15 = null;
            }
            v15.mo241036e(i14, this.anims.get(i14).mo241062d(initialValue.mo241032a(i14), targetValue.mo241032a(i14), initialVelocity.mo241032a(i14)));
        }
        V v16 = this.endVelocityVector;
        if (v16 != null) {
            return v16;
        }
        Intrinsics.m123828w("endVelocityVector");
        return null;
    }

    public C76909h2(@NotNull InterfaceC76935o0 interfaceC76935o0) {
        this(new a(interfaceC76935o0));
    }
}
