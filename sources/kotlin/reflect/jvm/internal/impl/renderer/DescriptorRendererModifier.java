package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DescriptorRenderer.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class DescriptorRendererModifier {

    /* renamed from: e */
    @NotNull
    public static final Companion f163172e;

    /* renamed from: f */
    @JvmField
    @NotNull
    public static final Set<DescriptorRendererModifier> f163173f;

    /* renamed from: g */
    @JvmField
    @NotNull
    public static final Set<DescriptorRendererModifier> f163174g;

    /* renamed from: h */
    public static final DescriptorRendererModifier f163175h = new DescriptorRendererModifier("VISIBILITY", 0, true);

    /* renamed from: i */
    public static final DescriptorRendererModifier f163176i = new DescriptorRendererModifier("MODALITY", 1, true);

    /* renamed from: j */
    public static final DescriptorRendererModifier f163177j = new DescriptorRendererModifier("OVERRIDE", 2, true);

    /* renamed from: k */
    public static final DescriptorRendererModifier f163178k = new DescriptorRendererModifier("ANNOTATIONS", 3, false);

    /* renamed from: l */
    public static final DescriptorRendererModifier f163179l = new DescriptorRendererModifier("INNER", 4, true);

    /* renamed from: m */
    public static final DescriptorRendererModifier f163180m = new DescriptorRendererModifier("MEMBER_KIND", 5, true);

    /* renamed from: n */
    public static final DescriptorRendererModifier f163181n = new DescriptorRendererModifier("DATA", 6, true);

    /* renamed from: o */
    public static final DescriptorRendererModifier f163182o = new DescriptorRendererModifier("INLINE", 7, true);

    /* renamed from: p */
    public static final DescriptorRendererModifier f163183p = new DescriptorRendererModifier("EXPECT", 8, true);

    /* renamed from: q */
    public static final DescriptorRendererModifier f163184q = new DescriptorRendererModifier("ACTUAL", 9, true);

    /* renamed from: r */
    public static final DescriptorRendererModifier f163185r = new DescriptorRendererModifier("CONST", 10, true);

    /* renamed from: s */
    public static final DescriptorRendererModifier f163186s = new DescriptorRendererModifier("LATEINIT", 11, true);

    /* renamed from: t */
    public static final DescriptorRendererModifier f163187t = new DescriptorRendererModifier("FUN", 12, true);

    /* renamed from: u */
    public static final DescriptorRendererModifier f163188u = new DescriptorRendererModifier("VALUE", 13, true);

    /* renamed from: v */
    public static final /* synthetic */ DescriptorRendererModifier[] f163189v;

    /* renamed from: w */
    public static final /* synthetic */ EnumEntries f163190w;

    /* renamed from: d */
    public final boolean f163191d;

    /* compiled from: DescriptorRenderer.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    static {
        DescriptorRendererModifier[] descriptorRendererModifierArrM128478a = m128478a();
        f163189v = descriptorRendererModifierArrM128478a;
        f163190w = EnumEntriesKt.m123683a(descriptorRendererModifierArrM128478a);
        f163172e = new Companion(null);
        DescriptorRendererModifier[] descriptorRendererModifierArrValues = values();
        ArrayList arrayList = new ArrayList();
        for (DescriptorRendererModifier descriptorRendererModifier : descriptorRendererModifierArrValues) {
            if (descriptorRendererModifier.f163191d) {
                arrayList.add(descriptorRendererModifier);
            }
        }
        f163173f = CollectionsKt.m123362v1(arrayList);
        f163174g = ArraysKt___ArraysKt.m123274o1(values());
    }

    public DescriptorRendererModifier(String str, int i14, boolean z14) {
        this.f163191d = z14;
    }

    /* renamed from: a */
    public static final /* synthetic */ DescriptorRendererModifier[] m128478a() {
        return new DescriptorRendererModifier[]{f163175h, f163176i, f163177j, f163178k, f163179l, f163180m, f163181n, f163182o, f163183p, f163184q, f163185r, f163186s, f163187t, f163188u};
    }

    public static DescriptorRendererModifier valueOf(String str) {
        return (DescriptorRendererModifier) Enum.valueOf(DescriptorRendererModifier.class, str);
    }

    public static DescriptorRendererModifier[] values() {
        return (DescriptorRendererModifier[]) f163189v.clone();
    }
}
