package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* compiled from: VectorizedAnimationSpec.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aC\u0010\b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\f\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\u000b\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\f\u0010\r\u001a3\u0010\u0013\u001a\u00020\u0012\"\b\b\u0000\u0010\u0001*\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lv/q;", "V", "Lv/c2;", "", "playTimeMillis", "start", "end", "startVelocity", "d", "(Lv/c2;JLv/q;Lv/q;Lv/q;)Lv/q;", "Lv/f2;", "playTime", "b", "(Lv/f2;J)J", "visibilityThreshold", "", "dampingRatio", "stiffness", "Lv/s;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lv/q;FF)Lv/s;", "animation-core_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v.d2 */
/* loaded from: classes.dex */
public final class C76893d2 {

    /* compiled from: VectorizedAnimationSpec.kt */
    @Metadata(m122959d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\b¨\u0006\n"}, m122960d2 = {"v/d2$a", "Lv/s;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lv/r0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Lv/r0;", "", "Ljava/util/List;", "anims", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: v.d2$a */
    public static final class a implements InterfaceC76949s {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final List<C76947r0> anims;

        /* JADX WARN: Incorrect types in method signature: (TV;FF)V */
        public a(AbstractC76942q abstractC76942q, float f14, float f15) {
            IntRange intRangeM123966D = C41123b.m123966D(0, abstractC76942q.getSize());
            ArrayList arrayList = new ArrayList(C41064g.m123540y(intRangeM123966D, 10));
            Iterator<Integer> it = intRangeM123966D.iterator();
            while (it.hasNext()) {
                arrayList.add(new C76947r0(f14, f15, abstractC76942q.mo241032a(((IntIterator) it).nextInt())));
            }
            this.anims = arrayList;
        }

        @Override // kotlin.InterfaceC76949s
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C76947r0 get(int index) {
            return this.anims.get(index);
        }
    }

    /* compiled from: VectorizedAnimationSpec.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007¨\u0006\t"}, m122960d2 = {"v/d2$b", "Lv/s;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lv/r0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Lv/r0;", "Lv/r0;", "anim", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v.d2$b */
    public static final class b implements InterfaceC76949s {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C76947r0 anim;

        public b(float f14, float f15) {
            this.anim = new C76947r0(f14, f15, 0.0f, 4, null);
        }

        @Override // kotlin.InterfaceC76949s
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C76947r0 get(int index) {
            return this.anim;
        }
    }

    /* renamed from: b */
    public static final long m240918b(@NotNull InterfaceC76901f2<?> interfaceC76901f2, long j14) {
        return C41123b.m123981s(j14 - interfaceC76901f2.getDelayMillis(), 0L, interfaceC76901f2.getDurationMillis());
    }

    /* renamed from: c */
    public static final <V extends AbstractC76942q> InterfaceC76949s m240919c(V v14, float f14, float f15) {
        return v14 != null ? new a(v14, f14, f15) : new b(f14, f15);
    }

    @NotNull
    /* renamed from: d */
    public static final <V extends AbstractC76942q> V m240920d(@NotNull InterfaceC76889c2<V> interfaceC76889c2, long j14, @NotNull V v14, @NotNull V v15, @NotNull V v16) {
        return (V) interfaceC76889c2.mo240906c(j14 * 1000000, v14, v15, v16);
    }
}
