package kotlin;

import androidx.collection.C1747d0;
import androidx.collection.C1750e0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnimationSpec.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0002\u000e\u0012B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J3\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000b\"\b\b\u0001\u0010\b*\u00020\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lv/z0;", "T", "Lv/c0;", "Lv/z0$b;", "config", "<init>", "(Lv/z0$b;)V", "Lv/q;", "V", "Lv/z1;", "converter", "Lv/l2;", PhoneLaunchActivity.TAG, "(Lv/z1;)Lv/l2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv/z0$b;", "getConfig", "()Lv/z0$b;", "b", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v.z0 */
/* loaded from: classes.dex */
public final class C76971z0<T> implements InterfaceC76887c0<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final b<T> config;

    /* compiled from: AnimationSpec.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B%\b\u0000\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R(\u0010\u0007\u001a\u00020\u00068\u0000@\u0000X\u0080\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0016\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0017"}, m122960d2 = {"Lv/z0$a;", "T", "Lv/y0;", "value", "Lv/d0;", "easing", "Lv/t;", "arcMode", "<init>", "(Ljava/lang/Object;Lv/d0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "d", "setArcMode-Rur9ykg$animation_core_release", "(I)V", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v.z0$a */
    public static final class a<T> extends AbstractC76968y0<T> {

        /* renamed from: c, reason: from kotlin metadata */
        public int arcMode;

        public /* synthetic */ a(Object obj, InterfaceC76891d0 interfaceC76891d0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, interfaceC76891d0, i14);
        }

        /* renamed from: d, reason: from getter */
        public final int getArcMode() {
            return this.arcMode;
        }

        public boolean equals(Object other) {
            if (other == this) {
                return true;
            }
            if (!(other instanceof a)) {
                return false;
            }
            a aVar = (a) other;
            return Intrinsics.m123810e(aVar.m241278b(), m241278b()) && Intrinsics.m123810e(aVar.getEasing(), getEasing()) && C76952t.m241099c(aVar.arcMode, this.arcMode);
        }

        public int hashCode() {
            T tM241278b = m241278b();
            return ((((tM241278b != null ? tM241278b.hashCode() : 0) * 31) + C76952t.m241100d(this.arcMode)) * 31) + getEasing().hashCode();
        }

        public /* synthetic */ a(Object obj, InterfaceC76891d0 interfaceC76891d0, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, (i15 & 2) != 0 ? C76927m0.m241043e() : interfaceC76891d0, (i15 & 4) != 0 ? C76952t.INSTANCE.m241102a() : i14, null);
        }

        public a(T t14, InterfaceC76891d0 interfaceC76891d0, int i14) {
            super(t14, interfaceC76891d0, null);
            this.arcMode = i14;
        }
    }

    /* compiled from: AnimationSpec.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000*\u0004\b\u0001\u0010\u00012\u0014\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00030\u0002B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003*\u00028\u00012\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0096\u0004¢\u0006\u0004\b\b\u0010\tJ\"\u0010\r\u001a\u00020\f*\b\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0087\u0004¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lv/z0$b;", "T", "Lv/a1;", "Lv/z0$a;", "<init>", "()V", "", "timeStamp", PhoneLaunchActivity.TAG, "(Ljava/lang/Object;I)Lv/z0$a;", "Lv/d0;", "easing", "", "g", "(Lv/z0$a;Lv/d0;)V", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: v.z0$b */
    public static final class b<T> extends AbstractC76880a1<T, a<T>> {
        public b() {
            super(null);
        }

        @NotNull
        /* renamed from: f */
        public a<T> m241283f(T t14, int i14) {
            a<T> aVar = new a<>(t14, null, 0, 6, null);
            m240836c().m6050t(i14, aVar);
            return aVar;
        }

        @Deprecated
        /* renamed from: g */
        public final void m241284g(@NotNull a<T> aVar, @NotNull InterfaceC76891d0 interfaceC76891d0) {
            aVar.m241279c(interfaceC76891d0);
        }
    }

    public C76971z0(@NotNull b<T> bVar) {
        this.config = bVar;
    }

    @Override // kotlin.InterfaceC76887c0, kotlin.InterfaceC76910i
    @NotNull
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public <V extends AbstractC76942q> C76925l2<V> mo240896a(@NotNull InterfaceC76972z1<T, V> converter) {
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        int[] iArr2;
        int i14;
        C1747d0 c1747d0 = new C1747d0(this.config.m240836c().get_size() + 2);
        C1750e0 c1750e0 = new C1750e0(this.config.m240836c().get_size());
        C1750e0<a<T>> c1750e0M240836c = this.config.m240836c();
        int[] iArr3 = c1750e0M240836c.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String;
        Object[] objArr = c1750e0M240836c.values;
        long[] jArr3 = c1750e0M240836c.metadata;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i15 = 0;
            while (true) {
                long j14 = jArr3[i15];
                if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i16 = 8;
                    int i17 = 8 - ((~(i15 - length)) >>> 31);
                    int i18 = 0;
                    while (i18 < i17) {
                        if ((255 & j14) < 128) {
                            int i19 = (i15 << 3) + i18;
                            int i24 = iArr3[i19];
                            a aVar = (a) objArr[i19];
                            c1747d0.m6024i(i24);
                            i14 = i16;
                            jArr2 = jArr3;
                            iArr2 = iArr3;
                            c1750e0.m6050t(i24, new VectorizedKeyframeSpecElementInfo(converter.mo240839a().invoke(aVar.m241278b()), aVar.getEasing(), aVar.getArcMode(), null));
                        } else {
                            jArr2 = jArr3;
                            iArr2 = iArr3;
                            i14 = i16;
                        }
                        j14 >>= i14;
                        i18++;
                        i16 = i14;
                        jArr3 = jArr2;
                        iArr3 = iArr2;
                    }
                    jArr = jArr3;
                    iArr = iArr3;
                    if (i17 != i16) {
                        break;
                    }
                } else {
                    jArr = jArr3;
                    iArr = iArr3;
                }
                if (i15 == length) {
                    break;
                }
                i15++;
                jArr3 = jArr;
                iArr3 = iArr;
            }
        }
        if (!this.config.m240836c().m6178a(0)) {
            c1747d0.m6023h(0, 0);
        }
        if (!this.config.m240836c().m6178a(this.config.getDurationMillis())) {
            c1747d0.m6024i(this.config.getDurationMillis());
        }
        c1747d0.m6031p();
        return new C76925l2<>(c1747d0, c1750e0, this.config.getDurationMillis(), this.config.getDelayMillis(), C76927m0.m241043e(), C76952t.INSTANCE.m241102a(), null);
    }
}
