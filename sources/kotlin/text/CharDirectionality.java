package kotlin.text;

import io.ably.lib.transport.Defaults;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CharDirectionality.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u001d\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001e¨\u0006\u001f"}, m122960d2 = {"Lkotlin/text/CharDirectionality;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "d", "I", "i", "()I", "e", "Companion", "g", "h", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "z", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class CharDirectionality {

    /* renamed from: A */
    public static final /* synthetic */ CharDirectionality[] f164377A;

    /* renamed from: B */
    public static final /* synthetic */ EnumEntries f164378B;

    /* renamed from: f */
    @NotNull
    public static final Lazy<Map<Integer, CharDirectionality>> f164380f;

    /* renamed from: g */
    public static final CharDirectionality f164381g = new CharDirectionality("UNDEFINED", 0, -1);

    /* renamed from: h */
    public static final CharDirectionality f164382h = new CharDirectionality("LEFT_TO_RIGHT", 1, 0);

    /* renamed from: i */
    public static final CharDirectionality f164383i = new CharDirectionality("RIGHT_TO_LEFT", 2, 1);

    /* renamed from: j */
    public static final CharDirectionality f164384j = new CharDirectionality("RIGHT_TO_LEFT_ARABIC", 3, 2);

    /* renamed from: k */
    public static final CharDirectionality f164385k = new CharDirectionality("EUROPEAN_NUMBER", 4, 3);

    /* renamed from: l */
    public static final CharDirectionality f164386l = new CharDirectionality("EUROPEAN_NUMBER_SEPARATOR", 5, 4);

    /* renamed from: m */
    public static final CharDirectionality f164387m = new CharDirectionality("EUROPEAN_NUMBER_TERMINATOR", 6, 5);

    /* renamed from: n */
    public static final CharDirectionality f164388n = new CharDirectionality("ARABIC_NUMBER", 7, 6);

    /* renamed from: o */
    public static final CharDirectionality f164389o = new CharDirectionality("COMMON_NUMBER_SEPARATOR", 8, 7);

    /* renamed from: p */
    public static final CharDirectionality f164390p = new CharDirectionality("NONSPACING_MARK", 9, 8);

    /* renamed from: q */
    public static final CharDirectionality f164391q = new CharDirectionality("BOUNDARY_NEUTRAL", 10, 9);

    /* renamed from: r */
    public static final CharDirectionality f164392r = new CharDirectionality("PARAGRAPH_SEPARATOR", 11, 10);

    /* renamed from: s */
    public static final CharDirectionality f164393s = new CharDirectionality("SEGMENT_SEPARATOR", 12, 11);

    /* renamed from: t */
    public static final CharDirectionality f164394t = new CharDirectionality("WHITESPACE", 13, 12);

    /* renamed from: u */
    public static final CharDirectionality f164395u = new CharDirectionality("OTHER_NEUTRALS", 14, 13);

    /* renamed from: v */
    public static final CharDirectionality f164396v = new CharDirectionality("LEFT_TO_RIGHT_EMBEDDING", 15, 14);

    /* renamed from: w */
    public static final CharDirectionality f164397w = new CharDirectionality("LEFT_TO_RIGHT_OVERRIDE", 16, 15);

    /* renamed from: x */
    public static final CharDirectionality f164398x = new CharDirectionality("RIGHT_TO_LEFT_EMBEDDING", 17, 16);

    /* renamed from: y */
    public static final CharDirectionality f164399y = new CharDirectionality("RIGHT_TO_LEFT_OVERRIDE", 18, 17);

    /* renamed from: z */
    public static final CharDirectionality f164400z = new CharDirectionality("POP_DIRECTIONAL_FORMAT", 19, 18);

    /* renamed from: d, reason: from kotlin metadata */
    public final int value;

    static {
        CharDirectionality[] charDirectionalityArrM130178a = m130178a();
        f164377A = charDirectionalityArrM130178a;
        f164378B = EnumEntriesKt.m123683a(charDirectionalityArrM130178a);
        INSTANCE = new Companion(null);
        f164380f = LazyKt__LazyJVMKt.m122956b(new Function0<Map<Integer, ? extends CharDirectionality>>() { // from class: kotlin.text.CharDirectionality.a
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Map<Integer, CharDirectionality> invoke() {
                EnumEntries<CharDirectionality> enumEntriesM130179b = CharDirectionality.m130179b();
                LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(enumEntriesM130179b, 10)), 16));
                for (CharDirectionality charDirectionality : enumEntriesM130179b) {
                    linkedHashMap.put(Integer.valueOf(charDirectionality.getValue()), charDirectionality);
                }
                return linkedHashMap;
            }
        });
    }

    public CharDirectionality(String str, int i14, int i15) {
        this.value = i15;
    }

    /* renamed from: a */
    public static final /* synthetic */ CharDirectionality[] m130178a() {
        return new CharDirectionality[]{f164381g, f164382h, f164383i, f164384j, f164385k, f164386l, f164387m, f164388n, f164389o, f164390p, f164391q, f164392r, f164393s, f164394t, f164395u, f164396v, f164397w, f164398x, f164399y, f164400z};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<CharDirectionality> m130179b() {
        return f164378B;
    }

    public static CharDirectionality valueOf(String str) {
        return (CharDirectionality) Enum.valueOf(CharDirectionality.class, str);
    }

    public static CharDirectionality[] values() {
        return (CharDirectionality[]) f164377A.clone();
    }

    /* renamed from: i, reason: from getter */
    public final int getValue() {
        return this.value;
    }
}
