package ej0;

import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: ConfigDefaults.java */
/* renamed from: ej0.f */
/* loaded from: classes17.dex */
public final class C24935f {

    /* renamed from: a */
    public static final BitSet f89646a;

    /* renamed from: b */
    public static final BitSet f89647b;

    /* renamed from: c */
    public static final BitSet f89648c;

    /* renamed from: d */
    public static final BitSet f89649d;

    /* renamed from: e */
    public static final BitSet f89650e;

    /* renamed from: f */
    public static final String f89651f;

    /* renamed from: g */
    public static final Set<EnumC24951v> f89652g;

    /* renamed from: h */
    public static final Set<EnumC24948s> f89653h;

    /* renamed from: i */
    public static final Set<String> f89654i;

    /* renamed from: j */
    public static final String f89655j;

    /* renamed from: k */
    public static final String f89656k;

    static {
        BitSet bitSet = new BitSet();
        f89646a = bitSet;
        bitSet.set(TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY, 600);
        BitSet bitSet2 = new BitSet();
        f89647b = bitSet2;
        bitSet2.set(400, TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
        BitSet bitSet3 = new BitSet();
        f89648c = bitSet3;
        bitSet3.set(2, 17);
        BitSet bitSet4 = new BitSet();
        f89649d = bitSet4;
        bitSet4.set(1, 17);
        BitSet bitSet5 = new BitSet();
        f89650e = bitSet5;
        bitSet5.set(0, 1);
        f89651f = null;
        f89652g = new LinkedHashSet(Arrays.asList(EnumC24951v.DATADOG, EnumC24951v.TRACECONTEXT));
        f89653h = new LinkedHashSet(Arrays.asList(EnumC24948s.DATADOG));
        f89654i = new HashSet(Arrays.asList("SHA1", "SHA-1", "MD2", "MD5", "RIPEMD128", "MD4"));
        f89655j = null;
        f89656k = null;
    }
}
