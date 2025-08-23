package ow3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.UInt;
import kotlin.UIntArray;
import kotlin.ULong;
import kotlin.ULongArray;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.Unit;
import kotlin.jvm.internal.BooleanCompanionObject;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.CharCompanionObject;
import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.ShortCompanionObject;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KClass;
import kotlin.time.Duration;
import kotlin.uuid.ExperimentalUuidApi;
import kotlin.uuid.Uuid;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;
import rw3.C66194b0;
import rw3.C66195b1;
import rw3.C66199c0;
import rw3.C66204d0;
import rw3.C66205d1;
import rw3.C66207d3;
import rw3.C66213f;
import rw3.C66220g1;
import rw3.C66222g3;
import rw3.C66223h;
import rw3.C66225h1;
import rw3.C66227h3;
import rw3.C66228i;
import rw3.C66235j1;
import rw3.C66237j3;
import rw3.C66238k;
import rw3.C66242k3;
import rw3.C66243l;
import rw3.C66244l0;
import rw3.C66249m0;
import rw3.C66252m3;
import rw3.C66257n3;
import rw3.C66267p3;
import rw3.C66268q;
import rw3.C66271q2;
import rw3.C66272q3;
import rw3.C66273r;
import rw3.C66277r3;
import rw3.C66280s1;
import rw3.C66282s3;
import rw3.C66285t1;
import rw3.C66292v0;
import rw3.C66294v2;
import rw3.C66296w0;
import rw3.C66298w2;
import rw3.C66302x2;
import rw3.C66305y1;

/* compiled from: BuiltinSerializers.kt */
@Metadata(m122959d1 = {"\u0000Ô\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010&\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0006\u001aG\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00050\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001aG\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b0\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002¢\u0006\u0004\b\t\u0010\u0007\u001aa\u0010\u0011\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00100\u0002\"\u0004\b\u0000\u0010\n\"\u0004\b\u0001\u0010\u000b\"\u0004\b\u0002\u0010\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00140\u0002*\u00020\u0013¢\u0006\u0004\b\f\u0010\u0015\u001a\u0013\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0002*\u00020\u0019¢\u0006\u0004\b\u000b\u0010\u001b\u001a\u0013\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0002¢\u0006\u0004\b\u001d\u0010\u0018\u001a\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0002H\u0007¢\u0006\u0004\b\u001f\u0010\u0018\u001a\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u0002*\u00020 ¢\u0006\u0004\b\"\u0010#\u001a\u0013\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u0002¢\u0006\u0004\b%\u0010\u0018\u001a\u0015\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u0002H\u0007¢\u0006\u0004\b'\u0010\u0018\u001a\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u0002*\u00020(¢\u0006\u0004\b*\u0010+\u001a\u0013\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u0002¢\u0006\u0004\b-\u0010\u0018\u001a\u0015\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\u0002H\u0007¢\u0006\u0004\b/\u0010\u0018\u001a\u0017\u00102\u001a\b\u0012\u0004\u0012\u0002010\u0002*\u000200¢\u0006\u0004\b2\u00103\u001a\u0013\u00105\u001a\b\u0012\u0004\u0012\u0002040\u0002¢\u0006\u0004\b5\u0010\u0018\u001a\u0015\u00107\u001a\b\u0012\u0004\u0012\u0002060\u0002H\u0007¢\u0006\u0004\b7\u0010\u0018\u001a\u0017\u0010:\u001a\b\u0012\u0004\u0012\u0002090\u0002*\u000208¢\u0006\u0004\b:\u0010;\u001a\u0013\u0010=\u001a\b\u0012\u0004\u0012\u00020<0\u0002¢\u0006\u0004\b=\u0010\u0018\u001a\u0017\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\u0002*\u00020>¢\u0006\u0004\b@\u0010A\u001a\u0013\u0010C\u001a\b\u0012\u0004\u0012\u00020B0\u0002¢\u0006\u0004\bC\u0010\u0018\u001a\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020E0\u0002*\u00020D¢\u0006\u0004\b\n\u0010F\u001a\u0013\u0010H\u001a\b\u0012\u0004\u0012\u00020G0\u0002¢\u0006\u0004\bH\u0010\u0018\u001a\u0017\u0010J\u001a\b\u0012\u0004\u0012\u00020I0\u0002*\u00020I¢\u0006\u0004\bJ\u0010K\u001a\u0017\u0010N\u001a\b\u0012\u0004\u0012\u00020M0\u0002*\u00020L¢\u0006\u0004\bN\u0010O\u001aM\u0010V\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010U0\u0002\"\b\b\u0000\u0010Q*\u00020P\"\n\b\u0001\u0010:*\u0004\u0018\u00018\u00002\f\u0010S\u001a\b\u0012\u0004\u0012\u00028\u00000R2\f\u0010T\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002H\u0007¢\u0006\u0004\bV\u0010W\u001a-\u0010Y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000X0\u0002\"\u0004\b\u0000\u0010Q2\f\u0010T\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\bY\u0010Z\u001a-\u0010\\\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000[0\u0002\"\u0004\b\u0000\u0010Q2\f\u0010T\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\\\u0010Z\u001aG\u0010^\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010]0\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002¢\u0006\u0004\b^\u0010\u0007\u001a\u0017\u0010a\u001a\b\u0012\u0004\u0012\u00020`0\u0002*\u00020_¢\u0006\u0004\ba\u0010b\u001a\u0017\u0010e\u001a\b\u0012\u0004\u0012\u00020d0\u0002*\u00020c¢\u0006\u0004\be\u0010f\u001a\u0017\u0010i\u001a\b\u0012\u0004\u0012\u00020h0\u0002*\u00020g¢\u0006\u0004\bi\u0010j\u001a\u0017\u0010m\u001a\b\u0012\u0004\u0012\u00020l0\u0002*\u00020k¢\u0006\u0004\bm\u0010n\u001a\u0017\u0010q\u001a\b\u0012\u0004\u0012\u00020p0\u0002*\u00020o¢\u0006\u0004\bq\u0010r\u001a\u0019\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020t0\u0002*\u00020sH\u0007¢\u0006\u0004\b\u0000\u0010u\u001a\u0015\u0010w\u001a\b\u0012\u0004\u0012\u00020v0\u0002H\u0007¢\u0006\u0004\bw\u0010\u0018\"3\u0010{\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002\"\b\b\u0000\u0010Q*\u00020P*\b\u0012\u0004\u0012\u00028\u00000\u00028F¢\u0006\f\u0012\u0004\by\u0010z\u001a\u0004\bx\u0010Z¨\u0006|"}, m122960d2 = {"K", "V", "Lnw3/d;", "keySerializer", "valueSerializer", "Lkotlin/Pair;", "m", "(Lnw3/d;Lnw3/d;)Lnw3/d;", "", "j", "A", "B", "C", "aSerializer", "bSerializer", "cSerializer", "Lkotlin/Triple;", "p", "(Lnw3/d;Lnw3/d;Lnw3/d;)Lnw3/d;", "Lkotlin/Char$Companion;", "", "(Lkotlin/jvm/internal/CharCompanionObject;)Lnw3/d;", "", "d", "()Lnw3/d;", "Lkotlin/Byte$Companion;", "", "(Lkotlin/jvm/internal/ByteCompanionObject;)Lnw3/d;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/UByteArray;", "q", "Lkotlin/Short$Companion;", "", "H", "(Lkotlin/jvm/internal/ShortCompanionObject;)Lnw3/d;", "", "o", "Lkotlin/UShortArray;", "t", "Lkotlin/Int$Companion;", "", "F", "(Lkotlin/jvm/internal/IntCompanionObject;)Lnw3/d;", "", "g", "Lkotlin/UIntArray;", "r", "Lkotlin/Long$Companion;", "", "G", "(Lkotlin/jvm/internal/LongCompanionObject;)Lnw3/d;", "", "i", "Lkotlin/ULongArray;", "s", "Lkotlin/Float$Companion;", "", "E", "(Lkotlin/jvm/internal/FloatCompanionObject;)Lnw3/d;", "", PhoneLaunchActivity.TAG, "Lkotlin/Double$Companion;", "", "D", "(Lkotlin/jvm/internal/DoubleCompanionObject;)Lnw3/d;", "", "e", "Lkotlin/Boolean$Companion;", "", "(Lkotlin/jvm/internal/BooleanCompanionObject;)Lnw3/d;", "", "b", "", "z", "(Lkotlin/Unit;)Lnw3/d;", "Lkotlin/String$Companion;", "", "I", "(Lkotlin/jvm/internal/StringCompanionObject;)Lnw3/d;", "", "T", "Lkotlin/reflect/KClass;", "kClass", "elementSerializer", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/reflect/KClass;Lnw3/d;)Lnw3/d;", "", "h", "(Lnw3/d;)Lnw3/d;", "", "n", "", "k", "Lkotlin/UInt$Companion;", "Lkotlin/UInt;", "w", "(Lkotlin/UInt$Companion;)Lnw3/d;", "Lkotlin/ULong$Companion;", "Lkotlin/ULong;", "x", "(Lkotlin/ULong$Companion;)Lnw3/d;", "Lkotlin/UByte$Companion;", "Lkotlin/UByte;", Defaults.ABLY_VERSION_PARAM, "(Lkotlin/UByte$Companion;)Lnw3/d;", "Lkotlin/UShort$Companion;", "Lkotlin/UShort;", "y", "(Lkotlin/UShort$Companion;)Lnw3/d;", "Lkotlin/time/Duration$Companion;", "Lkotlin/time/Duration;", "J", "(Lkotlin/time/Duration$Companion;)Lnw3/d;", "Lkotlin/uuid/Uuid$Companion;", "Lkotlin/uuid/Uuid;", "(Lkotlin/uuid/Uuid$Companion;)Lnw3/d;", "", "l", "u", "getNullable$annotations", "(Lnw3/d;)V", "nullable", "kotlinx-serialization-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ow3.a */
/* loaded from: classes11.dex */
public final class C58471a {
    @NotNull
    /* renamed from: A */
    public static final InterfaceC56343d<Boolean> m182777A(@NotNull BooleanCompanionObject booleanCompanionObject) {
        Intrinsics.checkNotNullParameter(booleanCompanionObject, "<this>");
        return C66228i.f265743a;
    }

    @NotNull
    /* renamed from: B */
    public static final InterfaceC56343d<Byte> m182778B(@NotNull ByteCompanionObject byteCompanionObject) {
        Intrinsics.checkNotNullParameter(byteCompanionObject, "<this>");
        return C66243l.f265780a;
    }

    @NotNull
    /* renamed from: C */
    public static final InterfaceC56343d<Character> m182779C(@NotNull CharCompanionObject charCompanionObject) {
        Intrinsics.checkNotNullParameter(charCompanionObject, "<this>");
        return C66273r.f265813a;
    }

    @NotNull
    /* renamed from: D */
    public static final InterfaceC56343d<Double> m182780D(@NotNull DoubleCompanionObject doubleCompanionObject) {
        Intrinsics.checkNotNullParameter(doubleCompanionObject, "<this>");
        return C66199c0.f265698a;
    }

    @NotNull
    /* renamed from: E */
    public static final InterfaceC56343d<Float> m182781E(@NotNull FloatCompanionObject floatCompanionObject) {
        Intrinsics.checkNotNullParameter(floatCompanionObject, "<this>");
        return C66249m0.f265788a;
    }

    @NotNull
    /* renamed from: F */
    public static final InterfaceC56343d<Integer> m182782F(@NotNull IntCompanionObject intCompanionObject) {
        Intrinsics.checkNotNullParameter(intCompanionObject, "<this>");
        return C66296w0.f265848a;
    }

    @NotNull
    /* renamed from: G */
    public static final InterfaceC56343d<Long> m182783G(@NotNull LongCompanionObject longCompanionObject) {
        Intrinsics.checkNotNullParameter(longCompanionObject, "<this>");
        return C66225h1.f265738a;
    }

    @NotNull
    /* renamed from: H */
    public static final InterfaceC56343d<Short> m182784H(@NotNull ShortCompanionObject shortCompanionObject) {
        Intrinsics.checkNotNullParameter(shortCompanionObject, "<this>");
        return C66298w2.f265853a;
    }

    @NotNull
    /* renamed from: I */
    public static final InterfaceC56343d<String> m182785I(@NotNull StringCompanionObject stringCompanionObject) {
        Intrinsics.checkNotNullParameter(stringCompanionObject, "<this>");
        return C66302x2.f265857a;
    }

    @NotNull
    /* renamed from: J */
    public static final InterfaceC56343d<Duration> m182786J(@NotNull Duration.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return C66204d0.f265702a;
    }

    @ExperimentalUuidApi
    @NotNull
    /* renamed from: K */
    public static final InterfaceC56343d<Uuid> m182787K(@NotNull Uuid.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return C66282s3.f265827a;
    }

    @NotNull
    /* renamed from: a */
    public static final <T, E extends T> InterfaceC56343d<E[]> m182788a(@NotNull KClass<T> kClass, @NotNull InterfaceC56343d<E> elementSerializer) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        Intrinsics.checkNotNullParameter(elementSerializer, "elementSerializer");
        return new C66271q2(kClass, elementSerializer);
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC56343d<boolean[]> m182789b() {
        return C66223h.f265735c;
    }

    @NotNull
    /* renamed from: c */
    public static final InterfaceC56343d<byte[]> m182790c() {
        return C66238k.f265770c;
    }

    @NotNull
    /* renamed from: d */
    public static final InterfaceC56343d<char[]> m182791d() {
        return C66268q.f265806c;
    }

    @NotNull
    /* renamed from: e */
    public static final InterfaceC56343d<double[]> m182792e() {
        return C66194b0.f265695c;
    }

    @NotNull
    /* renamed from: f */
    public static final InterfaceC56343d<float[]> m182793f() {
        return C66244l0.f265782c;
    }

    @NotNull
    /* renamed from: g */
    public static final InterfaceC56343d<int[]> m182794g() {
        return C66292v0.f265844c;
    }

    @NotNull
    /* renamed from: h */
    public static final <T> InterfaceC56343d<List<T>> m182795h(@NotNull InterfaceC56343d<T> elementSerializer) {
        Intrinsics.checkNotNullParameter(elementSerializer, "elementSerializer");
        return new C66213f(elementSerializer);
    }

    @NotNull
    /* renamed from: i */
    public static final InterfaceC56343d<long[]> m182796i() {
        return C66220g1.f265732c;
    }

    @NotNull
    /* renamed from: j */
    public static final <K, V> InterfaceC56343d<Map.Entry<K, V>> m182797j(@NotNull InterfaceC56343d<K> keySerializer, @NotNull InterfaceC56343d<V> valueSerializer) {
        Intrinsics.checkNotNullParameter(keySerializer, "keySerializer");
        Intrinsics.checkNotNullParameter(valueSerializer, "valueSerializer");
        return new C66235j1(keySerializer, valueSerializer);
    }

    @NotNull
    /* renamed from: k */
    public static final <K, V> InterfaceC56343d<Map<K, V>> m182798k(@NotNull InterfaceC56343d<K> keySerializer, @NotNull InterfaceC56343d<V> valueSerializer) {
        Intrinsics.checkNotNullParameter(keySerializer, "keySerializer");
        Intrinsics.checkNotNullParameter(valueSerializer, "valueSerializer");
        return new C66195b1(keySerializer, valueSerializer);
    }

    @NotNull
    /* renamed from: l */
    public static final InterfaceC56343d m182799l() {
        return C66280s1.f265825a;
    }

    @NotNull
    /* renamed from: m */
    public static final <K, V> InterfaceC56343d<Pair<K, V>> m182800m(@NotNull InterfaceC56343d<K> keySerializer, @NotNull InterfaceC56343d<V> valueSerializer) {
        Intrinsics.checkNotNullParameter(keySerializer, "keySerializer");
        Intrinsics.checkNotNullParameter(valueSerializer, "valueSerializer");
        return new C66305y1(keySerializer, valueSerializer);
    }

    @NotNull
    /* renamed from: n */
    public static final <T> InterfaceC56343d<Set<T>> m182801n(@NotNull InterfaceC56343d<T> elementSerializer) {
        Intrinsics.checkNotNullParameter(elementSerializer, "elementSerializer");
        return new C66205d1(elementSerializer);
    }

    @NotNull
    /* renamed from: o */
    public static final InterfaceC56343d<short[]> m182802o() {
        return C66294v2.f265846c;
    }

    @NotNull
    /* renamed from: p */
    public static final <A, B, C> InterfaceC56343d<Triple<A, B, C>> m182803p(@NotNull InterfaceC56343d<A> aSerializer, @NotNull InterfaceC56343d<B> bSerializer, @NotNull InterfaceC56343d<C> cSerializer) {
        Intrinsics.checkNotNullParameter(aSerializer, "aSerializer");
        Intrinsics.checkNotNullParameter(bSerializer, "bSerializer");
        Intrinsics.checkNotNullParameter(cSerializer, "cSerializer");
        return new C66207d3(aSerializer, bSerializer, cSerializer);
    }

    @ExperimentalUnsignedTypes
    @NotNull
    /* renamed from: q */
    public static final InterfaceC56343d<UByteArray> m182804q() {
        return C66222g3.f265734c;
    }

    @ExperimentalUnsignedTypes
    @NotNull
    /* renamed from: r */
    public static final InterfaceC56343d<UIntArray> m182805r() {
        return C66237j3.f265769c;
    }

    @ExperimentalUnsignedTypes
    @NotNull
    /* renamed from: s */
    public static final InterfaceC56343d<ULongArray> m182806s() {
        return C66252m3.f265792c;
    }

    @ExperimentalUnsignedTypes
    @NotNull
    /* renamed from: t */
    public static final InterfaceC56343d<UShortArray> m182807t() {
        return C66267p3.f265805c;
    }

    @NotNull
    /* renamed from: u */
    public static final <T> InterfaceC56343d<T> m182808u(@NotNull InterfaceC56343d<T> interfaceC56343d) {
        Intrinsics.checkNotNullParameter(interfaceC56343d, "<this>");
        return interfaceC56343d.getDescriptor().mo192107b() ? interfaceC56343d : new C66285t1(interfaceC56343d);
    }

    @NotNull
    /* renamed from: v */
    public static final InterfaceC56343d<UByte> m182809v(@NotNull UByte.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return C66227h3.f265741a;
    }

    @NotNull
    /* renamed from: w */
    public static final InterfaceC56343d<UInt> m182810w(@NotNull UInt.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return C66242k3.f265778a;
    }

    @NotNull
    /* renamed from: x */
    public static final InterfaceC56343d<ULong> m182811x(@NotNull ULong.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return C66257n3.f265794a;
    }

    @NotNull
    /* renamed from: y */
    public static final InterfaceC56343d<UShort> m182812y(@NotNull UShort.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return C66272q3.f265811a;
    }

    @NotNull
    /* renamed from: z */
    public static final InterfaceC56343d<Unit> m182813z(@NotNull Unit unit) {
        Intrinsics.checkNotNullParameter(unit, "<this>");
        return C66277r3.f265822b;
    }
}
